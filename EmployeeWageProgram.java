import java.util.Random;

public class EmployeeWageProgram {

    // constants
    static final int WAGE_PER_HOUR = 20;
    static final int FULL_DAY_HOUR = 8;
    static final int PART_TIME_HOUR = 8; // per your assumption (can be changed)
    static final int WORKING_DAYS_PER_MONTH = 20;
    static final int MAX_MONTH_HOURS = 100;

    static Random rand = new Random();

    public static void main(String[] args) {
        // Header (as you requested)
        System.out.println("Welcome to Employee");
        System.out.println("Wage Computation");
        System.out.println("Program on Master Branch\n");
        System.out.println("START\n");

        System.out.println("Check Employee is");
        System.out.println("Present or Absent");
        System.out.println("- Use ((RANDOM)) for Attendance");
        System.out.println("Check\n");

        // UC 1 - Daily Employee Wage (Full day assumed)
        System.out.println("UC 1");
        int dailyWage = calculateDailyWage();
        System.out.println("Daily Wage (full day): " + dailyWage + "\n");

        // UC 2 - Add Part time Employee & Wage
        System.out.println("UC 2");
        int partTimeWage = calculatePartTimeWage();
        System.out.println("Part-time Wage (per day using PART_TIME_HOUR = " + PART_TIME_HOUR + "): " + partTimeWage + "\n");

        // UC 3 - Solving using Switch Case
        System.out.println("UC 3");
        int wageUsingSwitch = computeWageUsingSwitch(); // uses random attendance (absent/part/full)
        System.out.println("Wage calculated by switch-case for the day: " + wageUsingSwitch + "\n");

        // UC 4 - Calculating Wages for a Month (20 working days)
        System.out.println("UC 4");
        int monthlyWage = calculateMonthlyWage(WORKING_DAYS_PER_MONTH);
        System.out.println("Monthly Wage (for " + WORKING_DAYS_PER_MONTH + " working days): " + monthlyWage + "\n");

        // UC 5 - Calculate Wages till total hours or days reached (100 hours or 20 days)
        System.out.println("UC 5");
        calculateWagesTillCondition(MAX_MONTH_HOURS, WORKING_DAYS_PER_MONTH);
    }

    // UC 1: Calculate daily wage for full day (assume full day hour is 8)
    static int calculateDailyWage() {
        return WAGE_PER_HOUR * FULL_DAY_HOUR;
    }

    // UC 2: Part-time wage (per day)
    static int calculatePartTimeWage() {
        return WAGE_PER_HOUR * PART_TIME_HOUR;
    }

    // UC 3: Use switch-case to determine hours by random attendance
    // 0 -> Absent (0 hours), 1 -> Part-time, 2 -> Full-time
    static int computeWageUsingSwitch() {
        int attendance = rand.nextInt(3); // 0,1,2
        int hours = 0;
        switch (attendance) {
            case 0:
                hours = 0;
                System.out.println("Attendance: Absent");
                break;
            case 1:
                hours = PART_TIME_HOUR;
                System.out.println("Attendance: Part-time");
                break;
            case 2:
                hours = FULL_DAY_HOUR;
                System.out.println("Attendance: Full-time");
                break;
            default:
                hours = 0;
        }
        int wage = hours * WAGE_PER_HOUR;
        System.out.println("Hours worked today: " + hours);
        return wage;
    }

    // UC 4: Calculate total wage for a month assuming fixed number of working days.
    // Each day we randomly decide absent/part/full.
    static int calculateMonthlyWage(int workingDays) {
        int totalWage = 0;
        for (int day = 1; day <= workingDays; day++) {
            int attendance = rand.nextInt(3); // 0,1,2
            int hours = 0;
            if (attendance == 2) hours = FULL_DAY_HOUR;
            else if (attendance == 1) hours = PART_TIME_HOUR;
            // else 0 hours for absent

            int dayWage = hours * WAGE_PER_HOUR;
            totalWage += dayWage;
            System.out.println("Day " + day + ": attendance=" + attendanceToString(attendance) + ", hours=" + hours + ", wage=" + dayWage);
        }
        return totalWage;
    }

    // UC 5: Keep calculating daily wages until total working hours reach MAX_HOURS or total days reach MAX_DAYS
    static void calculateWagesTillCondition(int maxHours, int maxDays) {
        int totalHours = 0;
        int totalDays = 0;
        int totalWage = 0;

        while (totalHours < maxHours && totalDays < maxDays) {
            totalDays++;
            int attendance = rand.nextInt(3); // 0 absent, 1 part-time, 2 full-time
            int hours = 0;
            if (attendance == 2) hours = FULL_DAY_HOUR;
            else if (attendance == 1) hours = PART_TIME_HOUR;

            // If adding hours exceeds maxHours, cap it
            if (totalHours + hours > maxHours) {
                hours = maxHours - totalHours;
            }

            totalHours += hours;
            int dayWage = hours * WAGE_PER_HOUR;
            totalWage += dayWage;

            System.out.println("Day " + totalDays + ": " + attendanceToString(attendance) +
                    ", hoursWorkedToday=" + hours +
                    ", totalHoursSoFar=" + totalHours +
                    ", dayWage=" + dayWage +
                    ", totalWageSoFar=" + totalWage);
        }

        System.out.println("\nFinished: totalDays = " + totalDays + ", totalHours = " + totalHours + ", totalWage = " + totalWage);
    }

    static String attendanceToString(int code) {
        switch (code) {
            case 0: return "Absent";
            case 1: return "Part-time";
            case 2: return "Full-time";
            default: return "Unknown";
        }
    }
}
