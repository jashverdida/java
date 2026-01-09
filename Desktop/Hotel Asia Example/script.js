/* =========================================
   1. GLOBAL NAVIGATION & UI LOGIC
   ========================================= */
document.addEventListener('DOMContentLoaded', () => {
    // Mobile Menu Toggle
    const menuToggle = document.querySelector('.menu-toggle');
    const navLinks = document.querySelector('.nav-links');

    if(menuToggle && navLinks){
        menuToggle.addEventListener('click', () => {
            if (navLinks.style.display === "flex") {
                navLinks.style.display = "none";
            } else {
                navLinks.style.display = "flex";
                navLinks.style.flexDirection = "column";
                navLinks.style.position = "absolute";
                navLinks.style.top = "60px";
                navLinks.style.right = "0";
                navLinks.style.width = "100%";
                navLinks.style.background = "#0f172a";
                navLinks.style.padding = "20px";
                navLinks.style.zIndex = "999";
            }
        });
    }
});


/* =========================================
   2. CHATBOT AUTOMATION LOGIC
   ========================================= */

// --- A. KNOWLEDGE BASE (Formal Responses) ---
const botKnowledge = [
    {
        triggers: ["hello", "hi", "good morning", "good afternoon", "hey"],
        response: "Good day! Welcome to Hotel Asia. I am your Virtual Assistant. How may I be of service to you regarding your stay?"
    },
    {
        triggers: ["price", "rate", "cost", "how much", "tariff", "expensive"],
        response: "Our room rates start at ₱1,650 (Net) for Economy Plus. All rates include breakfast and tax. For a detailed list, please view our <a href='rates.html' style='color:#0f172a; text-decoration:underline; font-weight:bold;'>Room Rates Page</a>."
    },
    {
        triggers: ["check in", "check-in", "check out", "checkout", "time", "arrival"],
        response: "Our standard Check-in time is at 2:00 PM, and Check-out is at 12:00 PM. Early check-in requests are subject to room availability."
    },
    {
        triggers: ["wifi", "internet", "connection", "speed"],
        response: "We are pleased to offer complimentary high-speed Fiber Optic WiFi in all guest rooms and public areas for your convenience."
    },
    {
        triggers: ["food", "restaurant", "dining", "breakfast", "eat", "menu", "japanese"],
        response: "Our in-house dining, Han-nya Japanese Restaurant, is open 24 hours a day serving authentic cuisine. Breakfast is included with your room rate."
    },
    {
        triggers: ["location", "where", "address", "map", "near", "hospital"],
        response: "We are conveniently located at 11 Don Jose Avila St., Capitol Site, Cebu City. We are within walking distance of Cebu Doctors' Hospital and Chong Hua Hospital."
    },
    {
        triggers: ["contact", "phone", "email", "number", "call"],
        response: "You may reach our front desk directly at (63.32) 255-8533 or via email at info@hotelasiacebu.com."
    },
    {
        triggers: ["book", "reservation", "reserve"],
        response: "To secure a room, please proceed to our <a href='booking.html' style='color:#0f172a; text-decoration:underline; font-weight:bold;'>Booking Form</a>. Advanced reservation is recommended."
    },
    {
        triggers: ["sinulog", "festival", "january"],
        response: "Please be advised that for the Sinulog Festival (Jan 16-19), a surcharge of ₱500 per night applies. Bookings for these dates require a minimum 3-night prepayment and are non-refundable."
    },
    {
        triggers: ["amenity", "amenities", "bath", "toilet"],
        response: "All rooms feature split-type air conditioning, refrigerators, and Washlets (bidets). Deluxe rooms and above feature our signature Ishiburo (Stone Bathtubs)."
    }
];

// --- B. TOGGLE LOGIC (Open/Close) ---
function toggleChat() {
    const chatWindow = document.getElementById('chatWindow');
    const overlay = document.getElementById('chatOverlay');

    if (chatWindow.style.display === "none" || chatWindow.style.display === "") {
        chatWindow.style.display = "flex";
        if(overlay) overlay.style.display = "block";
        // Focus on input when opened
        setTimeout(() => document.getElementById('chatInput').focus(), 100);
    } else {
        chatWindow.style.display = "none";
        if(overlay) overlay.style.display = "none";
    }
}

// --- C. SENDING LOGIC ---
function handleEnter(e) {
    if (e.key === 'Enter') {
        sendMessage();
    }
}

function sendMessage() {
    const inputField = document.getElementById('chatInput');
    const chatBody = document.getElementById('chatBody');
    const userText = inputField.value.trim().toLowerCase();

    // 1. Validate Input
    if (userText === "") return;

    // 2. Add User Message to Chat
    chatBody.innerHTML += `<div class="user-msg">${inputField.value}</div>`;
    inputField.value = ""; // Clear input box

    // 3. Find Best Match
    let botResponse = "I apologize, but I did not fully understand your query. Could you please rephrase or ask about Rates, Location, or Dining?";
    
    // Loop through knowledge base to find a match
    for (let i = 0; i < botKnowledge.length; i++) {
        const category = botKnowledge[i];
        // Check if any trigger word exists in user text
        const match = category.triggers.some(trigger => userText.includes(trigger));
        
        if (match) {
            botResponse = category.response;
            break; // Stop looking once found
        }
    }

    // 4. Add Bot Response (with typing delay simulation)
    // Add a temporary "Typing..." indicator
    const loadingID = "loading-" + Date.now();
    chatBody.innerHTML += `<div class="bot-msg" id="${loadingID}" style="color:#888; font-style:italic;">Typing...</div>`;
    chatBody.scrollTop = chatBody.scrollHeight;

    setTimeout(() => {
        // Remove typing indicator
        const loadingMsg = document.getElementById(loadingID);
        if(loadingMsg) loadingMsg.remove();

        // Show actual message
        chatBody.innerHTML += `<div class="bot-msg">${botResponse}</div>`;
        chatBody.scrollTop = chatBody.scrollHeight;
    }, 600); // 600ms delay for realism
}