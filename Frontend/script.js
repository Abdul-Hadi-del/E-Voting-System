document.addEventListener("DOMContentLoaded", function() {
    let voterId = null;

    function showSection(id) {
        document.querySelectorAll("section").forEach(s => s.classList.remove("visible"));
        document.getElementById(id).classList.add("visible");
    }

    showSection("home");

    // START VOTING BUTTON
    const startVotingBtn = document.getElementById("startVotingBtn");
    if(startVotingBtn) startVotingBtn.addEventListener("click", e => { e.preventDefault(); showSection("login"); });

    // LOGIN FORM
    const loginForm = document.getElementById("loginForm");
    if(loginForm) loginForm.addEventListener("submit", function(e){
        e.preventDefault();
        const data = {
            username: e.target.username.value,
            cnic: e.target.cnic.value,
            password: e.target.password.value
        };
        fetch("http://localhost:8080/api/auth/login", {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(data)
        }).then(res => res.text()).then(result => {
            if(result.startsWith("LOGIN_SUCCESS")){
                voterId = result.split(":")[1];
                showSection("voteselect");
            } else { showSection("error"); }
        });
    });

    // VOTE TYPE NAVIGATION
    const presBtn = document.getElementById("presBtn");
    const natBtn = document.getElementById("natBtn");
    const provBtn = document.getElementById("provBtn");
    if(presBtn) presBtn.addEventListener("click", e=>{e.preventDefault(); showSection("presidential");});
    if(natBtn) natBtn.addEventListener("click", e=>{e.preventDefault(); showSection("national");});
    if(provBtn) provBtn.addEventListener("click", e=>{e.preventDefault(); showSection("provincial");});

    // FORM SUBMISSION
    function submitVote(type, formId){
        const selected = document.querySelector(`#${formId} input:checked`);
        if(!selected) return alert("Select a candidate!");
        const candidate = selected.parentElement.innerText.trim();
        fetch(`http://localhost:8080/api/vote/${type}?voterId=${voterId}&candidate=${encodeURIComponent(candidate)}`, {
            method: "POST"
        })
        .then(res => res.text())
        .then(result => {
            if(result==="VOTE_SUCCESS") showSection("success");
            else showSection("error");
        });
    }

    const presForm = document.getElementById("presForm");
    const natForm = document.getElementById("natForm");
    const provForm = document.getElementById("provForm");
    if(presForm) presForm.addEventListener("submit", e=>{e.preventDefault(); submitVote("presidential","presForm");});
    if(natForm) natForm.addEventListener("submit", e=>{e.preventDefault(); submitVote("national","natForm");});
    if(provForm) provForm.addEventListener("submit", e=>{e.preventDefault(); submitVote("provincial","provForm");});

    // BACK HOME BUTTONS
    const returnHomeBtn = document.getElementById("returnHomeBtn");
    const backHomeBtn = document.getElementById("backHomeBtn");
    if(returnHomeBtn) returnHomeBtn.addEventListener("click", e=>{e.preventDefault(); showSection("home");});
    if(backHomeBtn) backHomeBtn.addEventListener("click", e=>{e.preventDefault(); showSection("home");});
});
