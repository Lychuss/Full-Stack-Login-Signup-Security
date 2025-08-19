import { setup } from "../FrontEnd/home.js";
const loginBtn = document.getElementById("loginBtn");
const loginUsername = document.getElementById("loginUsername");
const loginPassword = document.getElementById("loginPassword");

if(loginBtn) {
    loginBtn.addEventListener("click", function(e) {
        e.preventDefault();
        login(loginUsername.value, loginPassword.value);
        console.log("Hello");
    })
};

async function login(usernames, passwords) {
    const users = {
        username: usernames,
        password: passwords
    }
    
    const response = await fetch("http://localhost:8080/api/webcom/auth/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(users)
    });

    const data = await response.json();

    console.log(data);

    localStorage.setItem("token", JSON.stringify(data));

    if(localStorage.getItem("token")){
        const email = await setup();

        if(email) {
            localStorage.setItem("email", email);
            window.location.href = "home.html";
        } else {
            window.location.href = "login.html";
        }

    } else {
        window.location.href = "login.html";
    }    
}

export async function getToken(){
   const token = localStorage.getItem("token");
   console.log(JSON.parse(token));
   return JSON.parse(token);
}

