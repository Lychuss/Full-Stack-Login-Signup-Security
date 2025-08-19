const signupBtn = document.getElementById("signupBtn");
const headerSign = document.getElementById("headersign");
const signupUsername = document.getElementById("signupUsername");
const signupPassword = document.getElementById("signupPassword");
const signupNickname = document.getElementById("signupNickname");

if(signupBtn){
    signupBtn.addEventListener("click", function(e) {
        e.preventDefault();
        signUp(signupUsername.value, signupPassword.value);
    })
};

async function signUp(usernames, passwords) {
    const users = {
        username: usernames,
        password: passwords
    }

    const response = await fetch("http://localhost:8080/api/webcom/auth/signup", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(users)
    });

    window.location.href = "login.html";
}



