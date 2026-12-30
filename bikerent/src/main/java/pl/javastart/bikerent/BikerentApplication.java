package pl.javastart.bikerent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class BikerentApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(BikerentApplication.class, args);
        BikeDto bike1 = new BikeDto(1L, "Kross Esker 4.0", "KRS12345", 30, 100);
        BikeDto bike2 = new BikeDto(2L, "Gazela", "AAA234", 40, 200);
        BikeDto bike3 = new BikeDto(3L, "Wigry 3", "MRS2233", 20, 300);
        BikeDto bike4 = new BikeDto(4L, "Moto Cross", "ZCX223", 35, 200);
        BikeService bikeService = context.getBean(BikeService.class);
        bikeService.add(bike1);
        bikeService.add(bike2);
        bikeService.add(bike3);
        bikeService.add(bike4);
        double payment = bikeService.rentForDay("MRS2233", "ABC1234");
        System.out.println("Wypożyczono rower za kwotę: " + payment);

        int borrowedBikes = bikeService.countBorrowedBikes();
        System.out.println("Liczba wypożyczonych rowerów: " + borrowedBikes);

        System.out.println("Dostępne rowery (cena rosnąco):");
        bikeService.findAllAvailableBikes().forEach(System.out::println);
    }
}