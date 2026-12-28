public class percentage{
    public static void main(String[] args) {
        int tamil = 80;
        int english = 85;
        int maths = 90;
        int science = 75;
        int social = 70;

        int total = tamil + english + maths + science + social;

        double percentage = (total / 500.0) * 100;

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage);
    }
}

    

