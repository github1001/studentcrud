$(document).ready(function () {

    $("#studentForm").submit(function () {
        let name = $("input[name='name']").val().trim();
        let email = $("input[name='email']").val().trim();

        if (name.length === 0) {
            alert("Name is required");
            return false;
        }

        if (email.length > 0 && !email.includes("@")) {
            alert("Please enter a valid email address");
            return false;
        }

        return true;
    });

    $(".delete-link").click(function () {
        return confirm("Are you sure you want to delete this student?");
    });

});