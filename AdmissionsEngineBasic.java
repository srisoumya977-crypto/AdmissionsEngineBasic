class Applicant {
    String name;
    String category;      
    double[] marks;      
    double[] normMarks;   
    double finalScore;

    Applicant(String name, String category, double[] marks) {
        this.name = name;
        this.category = category;
        this.marks = marks;
        this.normMarks = new double[marks.length];
    }
}

public class AdmissionsEngineBasic {

    public static void main(String[] args) {

        Applicant[] applicants = {
            new Applicant("Alice",  "GEN", new double[]{85, 90, 78}),
            new Applicant("Bharat", "OBC", new double[]{70, 88, 80}),
            new Applicant("Chloe",  "SC",  new double[]{92, 75, 85}),
            new Applicant("Dev",    "GEN", new double[]{60, 65, 70}),
            new Applicant("Esha",   "OBC", new double[]{88, 82, 79})
        };

       
        double[] weights = {0.4, 0.3, 0.3};

       
        int genSeats = 2, obcSeats = 2, scSeats = 1;

        int n = applicants.length;
        int subjects = applicants[0].marks.length;

        
        for (int j = 0; j < subjects; j++) {

            double min = applicants[0].marks[j];
            double max = applicants[0].marks[j];

            for (int i = 0; i < n; i++) {
                double m = applicants[i].marks[j];
                if (m < min) min = m;
                if (m > max) max = m;
            }

            
            for (int i = 0; i < n; i++) {
                double x = applicants[i].marks[j];
                applicants[i].normMarks[j] =
                        (max == min) ? 0 : (x - min) / (max - min);
            }
        }

       
        for (int i = 0; i < n; i++) {
            double total = 0;
            for (int j = 0; j < subjects; j++) {
                total += applicants[i].normMarks[j] * weights[j];
            }
            applicants[i].finalScore = total;
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (applicants[i].finalScore < applicants[j].finalScore) {
                    Applicant temp = applicants[i];
                    applicants[i] = applicants[j];
                    applicants[j] = temp;
                }
            }
        }
    System.out.println(" Selected Candidates ");

        for (Applicant a : applicants) {
            if (a.category.equals("GEN") && genSeats > 0) {
                System.out.println(a.name + " (GEN) Score: " + a.finalScore);
                genSeats--;
            } else if (a.category.equals("OBC") && obcSeats > 0) {
                System.out.println(a.name + " (OBC) Score: " + a.finalScore);
                obcSeats--;
            } else if (a.category.equals("SC") && scSeats > 0) {
                System.out.println(a.name + " (SC) Score: " + a.finalScore);
                scSeats--;
            }
        }
    }
}