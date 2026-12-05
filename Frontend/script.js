
const API_URL = "http://localhost:9990/api/attendance";

async function getAttendance() {

    const table = document.getElementById("attendanceTable");
    const message = document.getElementById("message");
    const totalCount = document.getElementById("totalCount");

    try {

        message.textContent = "Loading data...";
        table.innerHTML = "";

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to fetch attendance data");
        }

        const attendanceList = await response.json();

        totalCount.textContent = attendanceList.length;

        if (attendanceList.length === 0) {
            table.innerHTML = `
                <tr>
                    <td colspan="8">No attendance records found</td>
                </tr>
            `;
            message.textContent = "";
            return;
        }

        attendanceList.forEach(attendance => {

            const row = document.createElement("tr");

            const values = [
                attendance.attendanceId,
                attendance.studentName,
                attendance.studentRollNumber,
                attendance.courseName,
                attendance.sessionDate,
                attendance.sessionTopic,
                attendance.attendanceStatus,
                attendance.trainerName
            ];

            values.forEach((value, index) => {

                const cell = document.createElement("td");

                if (index === 6) {
                    const span = document.createElement("span");
                    span.textContent = value;
                    span.className = "status";
                    cell.appendChild(span);
                } else {
                    cell.textContent = value ?? "";
                }

                row.appendChild(cell);
            });

            table.appendChild(row);
        });

        message.textContent = "";

    } catch (error) {

        console.error(error);

        totalCount.textContent = "0";
        table.innerHTML = `
            <tr>
                <td colspan="8">Unable to load attendance records</td>
            </tr>
        `;

        message.textContent =
            "Please check whether your Spring Boot server is running.";
    }
}

getAttendance();
