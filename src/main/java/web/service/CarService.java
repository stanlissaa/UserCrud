package web.service;

import web.model.Car;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {

    private List<Car> cars;

    public CarService() {
        cars = new ArrayList<>();
        cars.add(new Car(1L, "Tesla", 2023));
        cars.add(new Car(2L, "BMW", 2022));
        cars.add(new Car(3L, "Audi", 2021));
        cars.add(new Car(4L, "Mercedes", 2020));
        cars.add(new Car(5L, "Ford", 2019));
    }
    public List<Car> getCars(Integer count) {
        if (count == null || count >= cars.size()) {
            return cars;
        }
        return cars.subList(0, count);
    }
}
