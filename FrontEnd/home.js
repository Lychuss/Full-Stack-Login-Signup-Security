import { getToken } from "../FrontEnd/script.js"

const email = document.getElementById("user-email");

let timer;

window.addEventListener("DOMContentLoaded", () => {
    const userEmail = JSON.parse(localStorage.getItem("email"));

    email.textContent = userEmail;
});

document.addEventListener("visibilitychange", () => {
    if(document.hidden){
        timer = setTimeout(resetToken, 1800000);
    } else {
        clearTimeout(timer);
    }
});

function resetToken(){
    window.location.href = "login.html";
}

export async function setup(){
    const token = await getToken();

    console.log(token);
    console.log(token.token);

    const response = await fetch(`http://localhost:8080/api/webcom/welcome`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": `Bearer ${token.token}`
        },
        body: 
            JSON.stringify({
                token: token.token
            })
    });

    const data = await response.json();

    const user = JSON.stringify(data.username);

    console.log(user);

    return user;
}