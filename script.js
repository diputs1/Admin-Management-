// Mock Data Stores
let groups = [
    { id: 1, name: 'Administrators', date: '2024-01-01', members: 1 },
    { id: 2, name: 'Development Team', date: '2024-02-15', members: 1 },
    { id: 3, name: 'Marketing Squad', date: '2024-03-10', members: 0 }
];

let accounts = [
    { id: 1, username: 'admin', fullName: 'System Admin', groupIds: [1, 2] },
    { id: 2, username: 'dev_tung', fullName: 'Tung Nguyen', groupIds: [2] }
];

document.addEventListener('DOMContentLoaded', () => {
    const isAccountPage = window.location.pathname.includes('account.html');
    const isGroupPage = window.location.pathname.includes('index.html') || window.location.pathname.endsWith('/');

    if (isAccountPage) initAccountPage();
    if (isGroupPage) initGroupPage();
});

// --- Group Page Logic ---
function initGroupPage() {
    renderGroupTable();
    const btnOpen = document.getElementById('btnOpenAddGroup');
    const form = document.getElementById('groupForm');
    
    if (btnOpen) btnOpen.onclick = () => document.getElementById('groupModal').style.display = 'block';
    if (form) {
        form.onsubmit = (e) => {
            e.preventDefault();
            const name = document.getElementById('g-name').value;
            groups.push({ id: Date.now(), name, date: new Date().toISOString().split('T')[0], members: 0 });
            renderGroupTable();
            closeGroupModal();
        }
    }
}

function renderGroupTable() {
    const body = document.getElementById('groupTableBody');
    if (!body) return;
    body.innerHTML = groups.map((g, idx) => `
        <tr>
            <td>${idx + 1}</td>
            <td><strong>${g.name}</strong></td>
            <td>${g.date}</td>
            <td><span class="badge-group">${g.members} members</span></td>
            <td>
                <button class="btn btn-primary" style="padding: 5px 10px; background: #3b82f6;"><i class="fas fa-edit"></i></button>
                <button class="btn btn-primary" style="padding: 5px 10px; background: #ef4444;" onclick="deleteGroup(${g.id})"><i class="fas fa-trash"></i></button>
            </td>
        </tr>
    `).join('');
}

function closeGroupModal() {
    document.getElementById('groupModal').style.display = 'none';
}

// --- Account Page Logic ---
function initAccountPage() {
    renderAccountTable();
    const btnOpen = document.getElementById('btnOpenAddAccount');
    const form = document.getElementById('accountForm');
    
    if (btnOpen) btnOpen.onclick = () => document.getElementById('accountModal').style.display = 'block';
    
    if (form) {
        form.onsubmit = (e) => {
            e.preventDefault();
            const username = document.getElementById('username').value;
            const fullName = document.getElementById('fullName').value;
            const groupSelect = document.getElementById('groupSelect');
            const selectedGroups = Array.from(groupSelect.selectedOptions).map(opt => parseInt(opt.value));
            
            accounts.push({ id: Date.now(), username, fullName, groupIds: selectedGroups });
            renderAccountTable();
            closeModal();
            updateGroupMemberCount();
        };
    }
}

function renderAccountTable() {
    const body = document.getElementById('accountTableBody');
    if (!body) return;
    body.innerHTML = accounts.map((acc, idx) => {
        const accGroups = groups.filter(g => acc.groupIds.includes(g.id));
        const badges = accGroups.map(g => `<span class="badge-group">${g.name}</span>`).join('');
        
        return `
            <tr>
                <td>${idx + 1}</td>
                <td><strong>${acc.username}</strong></td>
                <td>${acc.fullName}</td>
                <td>${badges || '<span style="color:#aaa">No group</span>'}</td>
                <td>
                    <button class="btn btn-primary" style="padding: 5px 10px; background: #3b82f6;"><i class="fas fa-edit"></i></button>
                    <button class="btn btn-primary" style="padding: 5px 10px; background: #ef4444;" onclick="deleteAccount(${acc.id})"><i class="fas fa-trash"></i></button>
                </td>
            </tr>
        `;
    }).join('');
}

function deleteAccount(id) {
    if (confirm('Delete this account?')) {
        accounts = accounts.filter(a => a.id !== id);
        renderAccountTable();
    }
}

function closeModal() {
    document.getElementById('accountModal').style.display = 'none';
}
