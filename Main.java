import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<UniversityMember> members =
                new ArrayList<>();

        members.add(
                new Professor(
                        101,
                        "Dr. Rahman",
                        85000,
                        "ICT",
                        "Artificial Intelligence",
                        25
                )
        );

        members.add(
                new AdministrativeOfficer(
                        201,
                        "Mr. Karim",
                        50000,
                        "Examination"
                )
        );

        System.out.println("===== UNIVERSITY MEMBERS =====");

        for (UniversityMember member : members) {

            member.displayBasicInfo();

            member.performDuty();

            System.out.println();
        }

        System.out.println(
                "===== PROFESSOR RESEARCH PROFILE ====="
        );

        for (UniversityMember member : members) {

            if (member instanceof Professor) {

                Professor p =
                        (Professor) member;

                p.showResearchProfile();
            }
        }
    }
}