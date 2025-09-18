package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {

    private final List<Car> cars;

    public CarService() {
        cars = new ArrayList<>();
        cars.add(new Car("Toyota", "Red", 2019));
        cars.add(new Car("Honda", "Blue", 2020));
        cars.add(new Car("Ford", "Black", 2018));
        cars.add(new Car("BMW", "White", 2021));
        cars.add(new Car("Audi", "Grey", 2022));
    }

    public CarService(List<Car> cars) {
        this.cars = cars;
    }

    public List<Car> getCars(int count) {
        if (count >= cars.size()) {
            return cars;
        }
        return cars.subList(0, count);
    }
}
