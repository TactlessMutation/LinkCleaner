const API_BASE = "/api";

async function cleanYoutube() {
    const url = document.getElementById("urlInput").value;

    const response = await fetch(`${API_BASE}/youtube`, {
        method: "POST",
        headers: {
            "Content-Type": "text/plain"
        },
        body: url
    });

    const result = await response.text();
    document.getElementById("output").innerText = result;
}

async function cleanReddit() {
    const url = document.getElementById("urlInput").value;

    const response = await fetch(`${API_BASE}/reddit`, {
        method: "POST",
        headers: {
            "Content-Type": "text/plain"
        },
        body: url
    });

    const result = await response.text();
    document.getElementById("output").innerText = result;
}
