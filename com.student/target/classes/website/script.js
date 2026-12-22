
const registerForm = document.getElementById("registerForm");

const loginForm = document.getElementById("loginForm");

const registerCard = document.getElementById("registerCard");

const loginCard = document.getElementById("loginCard");

const successCard = document.getElementById("successCard");

const messageBox = document.getElementById("messageBox");

function getUsers() {
    return JSON.parse(localStorage.getItem("campusUsers")) || [];
}

function saveUsers(users) {
    localStorage.setItem("campusUsers", JSON.stringify(users));
}

function showMessage(message, type) {
    messageBox.textContent = message;
    messageBox.className = "message-box " + type;
}

function clearMessage() {
    messageBox.textContent = "";
    messageBox.className = "message-box hidden";
}

function showRegister() {
    registerCard.classList.remove("hidden");
    loginCard.classList.add("hidden");
    successCard.classList.add("hidden");
    clearMessage();
}

function showLogin() {
    registerCard.classList.add("hidden");
    loginCard.classList.remove("hidden");
    successCard.classList.add("hidden");
    clearMessage();
}

document.getElementById("showLogin").addEventListener("click", function(event) {
    event.preventDefault();
    showLogin();
});

document.getElementById("showRegister").addEventListener("click", function(event) {
    event.preventDefault();
    showRegister();
});

function togglePassword(inputId, button) {
    const input = document.getElementById(inputId);

    if (input.type === "password") {
        input.type = "text";
        button.textContent = "Hide";
    } else {
        input.type = "password";
        button.textContent = "Show";
    }
}

// STUDENT REGISTRATION
registerForm.addEventListener("submit", function(event) {
    event.preventDefault();
    clearMessage();

    const name = document.getElementById("regName").value.trim();

    const email = document.getElementById("regEmail").value.trim().toLowerCase();

    const studentId = document.getElementById("regStudentId").value.trim();

    const password = document.getElementById("regPassword").value;

    const confirmPassword = document.getElementById("confirmPassword").value;

    const terms = document.getElementById("terms").checked;

    if (!name || !email || !studentId || !password || !confirmPassword) {
        showMessage("Please complete all required fields.", "error");
        return;
    }

    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
        showMessage("Please enter a valid college email address.", "error");
        return;
    }

    // BUG-003: Password shorter than 8 characters is accepted
    if (password.length < 4) {
        showMessage("Password must contain at least 4 characters.", "error");
        return;
    }

    if (password !== confirmPassword) {
        showMessage("Password and confirm password do not match.", "error");
        return;
    }

    if (!terms) {
        showMessage("Please accept the terms and conditions.", "error");
        return;
    }

    const users = getUsers();

    // BUG-001: Duplicate email comparison is case-sensitive
    const existingUser = users.find(
        user => user.email === email
    );

    if (existingUser) {
        showMessage("An account with this email already exists.", "error");
        return;
    }

    const existingStudent = users.find(
        user => user.studentId === studentId
    );

    if (existingStudent) {
        showMessage("This Student ID is already registered.", "error");
        return;
    }

    const newUser = {
        name: name,
        email: email,
        studentId: studentId,
        password: password
    };

    users.push(newUser);

    saveUsers(users);

    registerForm.reset();

    showLogin();

    document.getElementById("loginEmail").value = email;

    showMessage(
        "Registration successful! Please login using your registered credentials.",
        "success"
    );
});

// STUDENT LOGIN
loginForm.addEventListener("submit", function(event) {
    event.preventDefault();
    clearMessage();

    const email = document.getElementById("loginEmail")
        .value.trim().toLowerCase();

    const password = document.getElementById("loginPassword").value;

    if (!email || !password) {
        showMessage("Please enter your email and password.", "error");
        return;
    }

    const users = getUsers();

    // BUG-002: Login email comparison is case-sensitive
    // BUG-004: Password comparison is missing
    const user = users.find(
        account =>
            account.email === email
    );

    if (!user) {
        showMessage("Invalid email or password. Please try again.", "error");
        return;
    }

    document.getElementById("studentWelcome").textContent = user.name;

    document.getElementById("welcomeEmail").textContent = user.email;

    document.getElementById("welcomeId").textContent = user.studentId;

    loginCard.classList.add("hidden");

    registerCard.classList.add("hidden");

    successCard.classList.remove("hidden");

    loginForm.reset();

    clearMessage();
});

// LOGOUT
document.getElementById("logoutBtn").addEventListener("click", function() {
    successCard.classList.add("hidden");

    loginCard.classList.remove("hidden");

    registerCard.classList.add("hidden");

    clearMessage();

    loginForm.reset();
});

// FORGOT PASSWORD
document.getElementById("forgotPassword").addEventListener("click", function(event) {
    event.preventDefault();

    const email = document.getElementById("loginEmail")
        .value.trim().toLowerCase();

    if (!email) {
        showMessage("Enter your registered email address first.", "error");
        return;
    }

    const users = getUsers();

    const user = users.find(
        account => account.email.trim().toLowerCase() === email
    );

    if (user) {
        showMessage(
            "Password reset assistance is not connected in this demo. Contact your college administrator.",
            "success"
        );
    } else {
        showMessage("No registered account was found with this email.", "error");
    }
});

// SHOW REGISTRATION WHEN WEBSITE OPENS
showRegister();
