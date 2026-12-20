# Car Dealership API

For my workshop, I built a Spring Boot API for a car dealership. You can add a car to the inventory, look one up, update its mileage, or remove it once it’s sold. I used MySQL to store the vehicles and Insomnia to try out each request.

## Run locally

1. Open the Maven project in IntelliJ and let Maven load the dependencies.
2. Start MySQL and run the project's database setup script. The workshop app connects to `jdbc:mysql://localhost:3306/vehicledb`. Configure the Spring datasource with your local MySQL credentials.
3. Run `DealershipApiApplication`. In Insomnia, send `GET http://localhost:8080/api/vehicles` to see the inventory.

## Vehicle endpoints

| Method | Path | Purpose |
| --- | --- | --- |
| GET | `/api/vehicles` | List vehicles or filter the inventory |
| GET | `/api/vehicles/{id}` | Look up one vehicle |
| POST | `/api/vehicles` | Add a vehicle and get its generated ID |
| PUT | `/api/vehicles/{id}` | Update a vehicle using its full details |
| PATCH | `/api/vehicles/{id}` | Update individual fields, such as the odometer |
| DELETE | `/api/vehicles/{id}` | Remove a vehicle and return 204 No Content |

To find Honda cars, I used `GET /api/vehicles?make=honda&vehicleType=CAR`. With my test data, that brought back the Civic. When I changed `CAR` to `SUV`, I got `200 OK` and an empty list (`[]`) because there were no matching Honda SUVs.

## All vehicles in the database

Here’s what the inventory looked like early in the workshop. Calling `GET /api/vehicles` with no filters brought back every vehicle, including the Mustang and the Camry. I added generated IDs later.

![Insomnia showing an unfiltered GET request and an inventory list including a Ford Mustang and a Toyota Camry](screenshots/list-vehicles.webp)

## Adding a car in Insomnia

I used this request body to add a blue 2019 Honda Civic with `POST /api/vehicles`. You can see the `201 Created` response on the right. The API gave the Civic an ID of `1`. If you try this yourself, use the ID you get back when you update the car.

```json
{
  "vin": "1HGCM82633A004352",
  "year": 2019,
  "make": "Honda",
  "model": "Civic",
  "color": "Blue",
  "vehicleType": "CAR",
  "odometer": 42150,
  "price": 17499.00
}
```

![Insomnia showing the Honda Civic request on the left and the 201 Created response with its generated ID on the right](screenshots/create-vehicle.webp)

## Updating just the odometer

One piece of code I liked was the `patch` method in `VehicleService.java`. A car’s mileage changes all the time, and it made sense to be able to update it without sending the VIN, price, and everything else again.

```java
@Transactional
public Optional<VehicleResponse> patch(Long id, VehiclePatchRequest request) {
    return vehicleRepository.findById(id).map(vehicle -> {
        VehicleMapper.applyPatch(vehicle, request);
        return VehicleMapper.toResponse(vehicle);
    });
}
```

I tested this by sending just `{"odometer": 43500}` to `PATCH /api/vehicles/2`. The method looks up the car by ID, and the mapper copies over the fields I sent. When I fetched the Civic again, the odometer read 43,500 and the price was still $17,499.
