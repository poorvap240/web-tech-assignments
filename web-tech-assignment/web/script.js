function validateForm() {
    let name = document.getElementById("name").value.trim();
    let email = document.getElementById("email").value.trim();
    let age = document.getElementById("age").value.trim();
    let course = document.getElementById("course").value;
    let message = document.getElementById("message");

    if (name === "" || email === "" || age === "" || course === "") {
        message.style.color = "red";
        message.innerText = "Please fill all fields.";
        return;
    }

    if (age < 18) {
        message.style.color = "red";
        message.innerText = "Age must be 18 or above.";
        return;
    }

    message.style.color = "green";
    message.innerText = "Form submitted successfully!";
}
