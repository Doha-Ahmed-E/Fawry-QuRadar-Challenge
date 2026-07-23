import java.time.LocalDateTime;

import models.*;
import rules.*;

public class Main {

        public static void main(String[] args) {

                // Create radar
                QuRadar radar = new QuRadar();

                // Register traffic rules
                radar.addRule(new SpeedRule(Car.Type.TRUCK, 60, 300));
                radar.addRule(new SpeedRule(Car.Type.PRIVATE, 80, 300));
                radar.addRule(new SeatbeltRule(100));

                // Sample observations
                Car car1 = new Car(
                                "ABC1234",
                                LocalDateTime.now(),
                                Car.Type.PRIVATE,
                                94,
                                false);

                Car car2 = new Car(
                                "TRK5678",
                                LocalDateTime.now(),
                                Car.Type.TRUCK,
                                75,
                                true);

                Car car3 = new Car(
                                "BUS9999",
                                LocalDateTime.now(),
                                Car.Type.BUS,
                                50,
                                false);

                Car car4 = new Car(
                                "XYZ1111",
                                LocalDateTime.now(),
                                Car.Type.PRIVATE,
                                80,
                                true);

                // Observe cars
                radar.observe(car1);
                System.out.println();

                radar.observe(car2);
                System.out.println();

                radar.observe(car3);
                System.out.println();

                radar.observe(car4);
                System.out.println();

                // Reports
                radar.getAllPossibleFines();
                System.out.println();

                radar.getAllViolatedRulesWithCount();
        }
}