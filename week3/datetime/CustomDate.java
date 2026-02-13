package week3.datetime;

public class CustomDate {

    private int year;
    private int month;
    private int day;

    public CustomDate(int year, int month, int day) {
        if(month < 1 || month > 12 || day < 1 || day > 31 || year < 0) {
            System.out.println("Invalid input!");
            throw new IllegalArgumentException();
        }
        if((month == 4 || month == 6 || month == 9 || month == 11) && day > 30) {
            System.out.println("Invalid input!");
            throw new IllegalArgumentException();
        }
        if(month == 2 && day > 28){ // did not have time to work on leap years
            System.out.println("Invalid input!");
            throw new IllegalArgumentException();
        }
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if(year < 0) throw new IllegalArgumentException();
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        if(month < 1 || month > 12) {
            System.out.println("Invalid input!");
            throw new IllegalArgumentException();
        }
        if((month == 4 || month == 6 || month == 9 || month == 11) && day > 30) {
            System.out.println("Invalid input!");
            throw new IllegalArgumentException();
        }
        if(month == 2 && day > 28){
            System.out.println("Invalid input!");
            throw new IllegalArgumentException();
        }
        this.month = month;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        if(day < 1 || day > 31){
            System.out.println("Invalid input!");
        }
        this.day = day;
    }

    public void displayDate(){
        System.out.printf("%d/%d/%d\n", month, day, year);
    }

    public static int compare(CustomDate d1, CustomDate d2) {
        if (d1.day == d2.day && d1.month == d2.month && d1.year == d2.year) return 0;

        if (d1.year < d2.year) return 1;
        if (d1.year > d2.year) return -1;

        if (d1.month < d2.month) return 1;
        if (d1.month > d2.month) return -1;

        if (d1.day < d2.day) return 1;
        return -1;
    }

    public void displayFormatted() {
        String[] monthNames = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        if (this.month >= 1 && this.month <= 12) {
            System.out.println(this.day + " " + monthNames[this.month-1] + " " + this.year);
        }
    }
}
