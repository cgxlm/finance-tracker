# FinancePro - Personal Finance Tracker 💷

A full-stack Spring Boot application to track income, expenses, and calculate net worth. I built this to practice full-stack Java development, specifically focusing on data persistence and MVC architecture.

## Features
- **Dashboard:** Real-time calculation of total balance, income, and expenses.
- **Data Visualization:** Doughnut chart (Chart.js) dynamically updates based on spending.
- **Categorization:** Tag transactions (Food, Rent, Salary, etc.) for better tracking.
- **Persistence:** Saves data to the local user directory (works on Windows/Mac/Linux) using H2 file storage.
- **Smart Login:** Simple "Wallet Name" authentication, creates a new wallet if it doesn't exist, or logs you in if it does.

## Tech Stack
- **Backend:** Java, Spring Boot, Spring Data JPA
- **Database:** H2 (SQL) - Configured for local file storage
- **Frontend:** HTML5, Thymeleaf, Bootstrap 5
- **Tools:** Maven, IntelliJ IDEA

## How to Run
1. Clone the repo:
   git clone https://github.com/YOUR_USERNAME/tracker.git

2. Open the project in **IntelliJ IDEA**.

3. Let Maven download the dependencies.

4. Run `TrackerApplication.java`.

5. Open your browser to: `http://localhost:8080/`

**Note:** The database file is automatically created in your user home directory (`~/finance_app_data`), so your data won't be lost when you restart the app.

## Screenshots
<img width="1108" height="569" alt="image" src="https://github.com/user-attachments/assets/511e141f-a057-4916-9593-ca6067de6654" />

## Future Improvements
- [ ] Add password authentication (Spring Security).
- [ ] Add ability to export data to CSV.
- [ ] Dark mode toggle.
