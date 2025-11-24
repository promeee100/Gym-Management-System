package gym_management;

public class Management extends Gym {

    void gender() {
        System.out.println("1. Male");
        System.out.println("2. Female");
    }

    @Override
    void ageMen() {
        System.out.println("=======>Welcome to Home Workout<======");
        System.out.println("______________________________________");
        System.out.println("1.14-17 years");
        System.out.println("2.18-25 years");
        System.out.println("3.26-45 years");
        System.out.println("4.46-60 years");
        System.out.println("5.61-80 years");
        System.out.println("6.Children");
    }

    @Override
    void exerciseMen(int ageGroup) {
        switch (ageGroup) {
            case 1:
                System.out.println("7 Workouts (10 mins)");
                System.out.println("------------------");
                System.out.println("Mountain Climber : 30 sec");
                System.out.println("Squats : x16");
                System.out.println("High Stepping : 30 sec");
                System.out.println("Push-Ups : x10");
                System.out.println("Reverse Crunches : x16");
                System.out.println("Plank : 30 sec");
                System.out.println("Cobra Stretch : 30 sec");

                break;
            case 2:
                System.out.println("11 Workouts (20 mins)");
                System.out.println("--------------------");
                System.out.println("Jumping Jacks : 20 sec");
                System.out.println("Incline Push-Ups : x16");
                System.out.println("Knee Push-Ups : x10");
                System.out.println("Push-Ups : x8");
                System.out.println("Wide Arm Push-Ups : x8");
                System.out.println("Incline Push-Ups : x16");
                System.out.println("Knee Push-Ups : x10");
                System.out.println("Push-Ups : x8");
                System.out.println("Wide Arm Push-Ups : x8");
                System.out.println("Cobra Stretch : 20 sec");
                System.out.println("Chest Stretch : 20 sec");
                break;
            case 3:
                System.out.println("15 Workouts (25 mins)");
                System.out.println("--------------------");
                System.out.println("Abdominal Crunches : x16");
                System.out.println("Russian Twist : x20");
                System.out.println("Leg Raise : x16");
                System.out.println("Plank : 20 sec");
                System.out.println("Incline Push-Ups : x16");
                System.out.println("Push-Ups : x10");
                System.out.println("Wide Arm Push-Ups : x10");
                System.out.println("Box Push-Ups : x12");
                System.out.println("Triceps Dips : x10");
                System.out.println("Diamond Push-Ups : x6");
                System.out.println("Side Hop : 30 sec");
                System.out.println("Squats : x12");
                System.out.println("Backward Lunge : x14");
                System.out.println("Floor Tricep Dips : x16");
                System.out.println("Hover Push-Ups : x12");
                break;
            case 4:
                System.out.println("7 Workouts (10 mins)");
                System.out.println("------------------");
                System.out.println("Skipping : 40 sec");
                System.out.println("Lunges : x16");
                System.out.println("Push-Ups : x10");
                System.out.println("Reverse Crunches : x16");
                System.out.println("Heel Touch : x16");
                System.out.println("Plank : 30 sec");
                System.out.println("Chest Stretch : 30 sec");
                break;
            case 5:
                System.out.println("7 Workouts");
                System.out.println("----------");
                System.out.println("Water aerobics");
                System.out.println("Chair yoga");
                System.out.println("Resistance band workouts");
                System.out.println("Pilates");
                System.out.println("Walking");
                System.out.println("Body weight workouts");
                System.out.println("Dumbbell strength training");
                break;
            case 6:
                System.out.println("8 Workouts");
                System.out.println("----------");
                System.out.println("Running");
                System.out.println("Jumping");
                System.out.println("Skipping");
                System.out.println("Bear crawls");
                System.out.println("Crab walks");
                System.out.println("Squats");
                System.out.println("Yoga");
                System.out.println("Superman");
                break;
            default:
                System.out.println("Invalid selection.");
                break;
        }
    }

    @Override
    void ageWomen() {
        System.out.println("=======>Welcome to Home Workout<======");
        System.out.println("______________________________________");
        System.out.println("1.14-17 years");
        System.out.println("2.18-38 years");
        System.out.println("3.39-60 years");
        System.out.println("4.61-80 years");
        System.out.println("5.Children");
    }

    @Override
    void exerciseWomen(int ageGroup) {
        switch (ageGroup) {
            case 1:
                System.out.println("4 Workouts (15 mins)");
                System.out.println("-------------------");
                System.out.println("Push-Ups : 3 x (8-10)");
                System.out.println("Pull-Ups : 3 x (8-10)");
                System.out.println("Get-Ups : 8-15 reps");
                System.out.println("Crunches : 8-15 reps");
                break;
            case 2:
                System.out.println("10 Workouts (25 mins)");
                System.out.println("--------------------");
                System.out.println("Crunch Kicks : 30 sec");
                System.out.println("Abdominal Crunches : 30 sec");
                System.out.println("Reverse Crunches : 30 sec");
                System.out.println("Slow Mountain Climber : 30 sec");
                System.out.println("Russian Twist : 30 sec");
                System.out.println("Side-Lying Leg Lift (Left & Right) : 30+30 sec");
                System.out.println("Fire Hydrant Left (Left & Right) : 30+30 sec");
                System.out.println("Prone Flutter Kicks : 30 sec");
                System.out.println("Pile Squats : 30 sec");
                System.out.println("Frog press : 30 sec");
                break;
            case 3:
                System.out.println("7 Workouts (20 mins)");
                System.out.println("-------------------");
                System.out.println("Crunches : 20 reps");
                System.out.println("Plank : 30 sec");
                System.out.println("Kneeling press-ups : 20 reps");
                System.out.println("Running on the spot : 60 sec");
                System.out.println("Bicycle crunches : 60 sec");
                System.out.println("Sumo squats : 20 reps");
                System.out.println("Lying leg raises : 20 reps");
                break;
            case 4:
                System.out.println("7 Workouts");
                System.out.println("----------");
                System.out.println("Water aerobics");
                System.out.println("Chair yoga");
                System.out.println("Resistance band workouts");
                System.out.println("Pilates");
                System.out.println("Walking");
                System.out.println("Body weight workouts");
                System.out.println("Dumbbell strength training");
                break;
            case 5:
                System.out.println("8 Workouts");
                System.out.println("----------");
                System.out.println("Running");
                System.out.println("Jumping");
                System.out.println("Skipping");
                System.out.println("Bear crawls");
                System.out.println("Crab walks");
                System.out.println("Squats");
                System.out.println("Yoga");
                System.out.println("Superman");
                break;
            default:
                System.out.println("Invalid selection.");
                break;
        }
    }
}
