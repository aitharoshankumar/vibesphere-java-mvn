document.addEventListener("DOMContentLoaded", function() {
    // Add Mocha (like) to a vibe
    document.querySelectorAll(".mocha-btn").forEach(btn => {
        btn.addEventListener("click", function() {
            const vibeId = this.dataset.vibeId;
            fetch(`/vibesphere/mocha?vibeId=${vibeId}`, {
                method: "POST"
            })
            .then(res => res.json())
            .then(data => {
                if(data.success){
                    this.querySelector(".mocha-count").innerText = data.newCount + " ☕";
                }
            });
        });
    });

    // Submit new vibe
    const vibeForm = document.getElementById("vibeForm");
    if(vibeForm){
        vibeForm.addEventListener("submit", function(e){
            e.preventDefault();
            const formData = new FormData(vibeForm);
            fetch("/vibesphere/createVibe", {
                method: "POST",
                body: formData
            })
            .then(res => res.json())
            .then(data => {
                if(data.success){
                    // prepend new vibe to vibefeed
                    const feed = document.getElementById("vibefeed");
                    feed.insertAdjacentHTML('afterbegin', data.html);
                    vibeForm.reset();
                } else {
                    alert("Error posting vibe!");
                }
            });
        });
    }

    // Add comment
    document.querySelectorAll(".comment-form").forEach(form => {
        form.addEventListener("submit", function(e){
            e.preventDefault();
            const vibeId = this.dataset.vibeId;
            const commentText = this.querySelector("input[name='comment']").value;

            fetch(`/vibesphere/comment?vibeId=${vibeId}`, {
                method: "POST",
                headers: {'Content-Type':'application/x-www-form-urlencoded'},
                body: `text=${encodeURIComponent(commentText)}`
            })
            .then(res => res.json())
            .then(data => {
                if(data.success){
                    const commentList = document.querySelector(`#comments-${vibeId}`);
                    commentList.insertAdjacentHTML('beforeend', `<li>${data.username}: ${commentText}</li>`);
                    this.reset();
                }
            });
        });
    });
});
