let classChartInstance = null;
let subjectChartInstance = null;
let gradeChartInstance = null;

document.addEventListener('DOMContentLoaded', () => {
    const semesterSelect = document.getElementById('semesterFilter');
    const classSelect = document.getElementById('classFilter');

    function reloadAll() {
        const semester = semesterSelect.value;
        const classId = classSelect.value;
        loadClassChart(semester);
        loadSubjectChart(semester);
        loadGradeChart(semester, classId);
        loadTopStudents(semester, classId);
    }

    semesterSelect.addEventListener('change', () => {
        // Cập nhật lại bảng cảnh báo theo học kỳ và tải lại biểu đồ
        const url = new URL(window.location.href);
        if (semesterSelect.value) {
            url.searchParams.set('semester', semesterSelect.value);
        } else {
            url.searchParams.delete('semester');
        }
        window.history.replaceState({}, '', url);
        reloadAll();
    });

    classSelect.addEventListener('change', reloadAll);

    // Chạy lần đầu khi mở trang
    reloadAll();
});

async function loadClassChart(semester) {
    const res = await fetch(`/api/statistics/class-average?semester=${encodeURIComponent(semester)}`);
    const data = await res.json();

    const labels = data.map(item => item.className);
    const values = data.map(item => item.avgScore);

    if (classChartInstance) classChartInstance.destroy();
    const ctx = document.getElementById('classChart').getContext('2d');
    classChartInstance = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: labels,
            datasets: [{
                label: 'Điểm trung bình',
                data: values,
                backgroundColor: 'rgba(54, 162, 235, 0.7)',
                borderColor: 'rgba(54, 162, 235, 1)',
                borderWidth: 1
            }]
        },
        options: { scales: { y: { beginAtZero: true, max: 10 } } }
    });
}

async function loadSubjectChart(semester) {
    const res = await fetch(`/api/statistics/subject-average?semester=${encodeURIComponent(semester)}`);
    const data = await res.json();

    const labels = data.map(item => item.subjectName);
    const avgScores = data.map(item => item.avgScore);
    const passRates = data.map(item => item.passRate);

    if (subjectChartInstance) subjectChartInstance.destroy();
    const ctx = document.getElementById('subjectChart').getContext('2d');
    subjectChartInstance = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: labels,
            datasets: [
                {
                    label: 'Điểm TB (thang 10)',
                    data: avgScores,
                    backgroundColor: 'rgba(75, 192, 192, 0.7)',
                    yAxisID: 'y'
                },
                {
                    label: 'Tỷ lệ đạt (%)',
                    data: passRates,
                    backgroundColor: 'rgba(255, 159, 64, 0.7)',
                    yAxisID: 'y1'
                }
            ]
        },
        options: {
            scales: {
                y: { type: 'linear', position: 'left', beginAtZero: true, max: 10 },
                y1: { type: 'linear', position: 'right', beginAtZero: true, max: 100, grid: { drawOnChartArea: false } }
            }
        }
    });
}

async function loadGradeChart(semester, classId) {
    const res = await fetch(`/api/statistics/grade-distribution?semester=${encodeURIComponent(semester)}&classId=${encodeURIComponent(classId)}`);
    const data = await res.json();

    const colorMap = {
        'Giỏi': '#28a745',
        'Khá': '#17a2b8',
        'Trung bình': '#ffc107',
        'Yếu': '#dc3545'
    };

    const labels = data.map(item => item.grade);
    const counts = data.map(item => item.count);
    const colors = labels.map(g => colorMap[g] || '#6c757d');

    if (gradeChartInstance) gradeChartInstance.destroy();
    const ctx = document.getElementById('gradeChart').getContext('2d');
    gradeChartInstance = new Chart(ctx, {
        type: 'pie',
        data: {
            labels: labels,
            datasets: [{
                data: counts,
                backgroundColor: colors
            }]
        }
    });
}

async function loadTopStudents(semester, classId) {
    const res = await fetch(`/api/statistics/top-students?semester=${encodeURIComponent(semester)}&classId=${encodeURIComponent(classId)}`);
    const data = await res.json();

    const tbody = document.getElementById('topStudentsBody');
    if (data.length === 0) {
        tbody.innerHTML = '<tr><td colspan="5" style="text-align:center;">Chưa có dữ liệu</td></tr>';
        return;
    }

    tbody.innerHTML = data.map((st, idx) => `
        <tr>
            <td><strong>#${idx + 1}</strong></td>
            <td>${st.studentCode}</td>
            <td>${st.fullName}</td>
            <td>${st.className}</td>
            <td><strong>${st.gpa}</strong></td>
        </tr>
    `).join('');
}