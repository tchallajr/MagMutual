const API = 'http://localhost:8080/api';

async function fetchJson(url) {
    const r = await fetch(url);
    if (!r.ok) {
        const body = await r.json().catch(() => ({}));
        throw new Error(body.message || `HTTP ${r.status}`);
    }
    return r.json();
}

document.getElementById('findForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const id = new FormData(e.target).get('id');
    const out = document.getElementById('findResult');
    try {
        const user = await fetchJson(`${API}/users/${id}`);
        out.innerHTML = userCard(user);
    } catch (err) {
        out.innerHTML = `<div class="alert alert-danger mb-0">User ${escapeHtml(id)} not found.</div>`;
    }
});

document.getElementById('listForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const fd = new FormData(e.target);
    const params = new URLSearchParams({ page: '0', size: '50' });
    for (const [k, v] of fd) if (v) params.set(k, v);
    const out = document.getElementById('listResult');
    try {
        const page = await fetchJson(`${API}/users?${params}`);
        renderPage(out, page);
    } catch (err) {
        out.innerHTML = `<div class="alert alert-danger mb-0">${escapeHtml(err.message)}</div>`;
    }
});

async function loadTrivia() {
    const target = document.getElementById('triviaFact');
    try {
        const data = await fetchJson(`${API}/users/trivia`);
        target.textContent = data.fact;
    } catch (err) {
        target.textContent = "We're out of facts. Try again later.";
    }
}

document.getElementById('triviaRefresh').addEventListener('click', loadTrivia);
loadTrivia();

function userCard(u) {
    return `
        <div class="border rounded p-3 bg-white">
            <div class="d-flex justify-content-between">
                <h6 class="mb-1">${escapeHtml(u.firstName)} ${escapeHtml(u.lastName)}</h6>
                <span class="text-muted small">#${u.id}</span>
            </div>
            <div class="small text-muted">${escapeHtml(u.profession)} &middot; ${escapeHtml(u.city)}, ${escapeHtml(u.country)}</div>
            <div class="small text-muted">${escapeHtml(u.email)}</div>
            <div class="small text-muted">Joined ${u.dateCreated}</div>
        </div>`;
}

function renderPage(out, page) {
    if (page.content.length === 0) {
        out.innerHTML = '<div class="alert alert-secondary mb-0">No results.</div>';
        return;
    }
    const rows = page.content.map(u => `
        <tr>
            <td>${u.id}</td>
            <td>${escapeHtml(u.firstName)} ${escapeHtml(u.lastName)}</td>
            <td>${escapeHtml(u.profession)}</td>
            <td>${u.dateCreated}</td>
            <td>${escapeHtml(u.country)}</td>
            <td>${escapeHtml(u.city)}</td>
        </tr>`).join('');
    out.innerHTML = `
        <p class="text-muted small mb-1">
            Showing first ${page.content.length} of ${page.totalElements} result(s).
        </p>
        <p class="text-muted small fst-italic mb-2">
            Note: I fully implemented pagination on the API, but the UI only renders the first page due to time constraints.
            I wanted to keep the UI simple and the API returning the entire database at one time is bad practice. I can
            work further on the UI to finish the pagination
        </p>
        <div class="table-responsive">
            <table class="table table-sm table-hover mb-0">
                <thead><tr><th>ID</th><th>Name</th><th>Profession</th><th>Created</th><th>Country</th><th>City</th></tr></thead>
                <tbody>${rows}</tbody>
            </table>
        </div>`;
}

function escapeHtml(s) {
    if (s == null) return '';
    return String(s).replace(/[&<>"']/g, c => ({
        '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;'
    }[c]));
}
