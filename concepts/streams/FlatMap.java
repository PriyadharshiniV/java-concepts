package concepts.streams;

import java.util.List;

public class FlatMap {
    public static void main(String[] args) {
        record City(String name, int population) {}
        record Country(String name, List<City> cities) {}
        /**
         * flatMap() method takes a special function as an argument that returns a Stream object
         * Function<InputObj, Stream<OutputObj>>
         * 
         * Function<Country, Stream<City>> countryToCity = country -> country.cities().stream();
         * 
         */

        City newYork = new City("New York", 8_258);
        City losAngeles = new City("Los Angeles", 3_821);
        Country usa = new Country("USA", List.of(newYork, losAngeles));

        City london = new City("London", 8_866);
        City manchester = new City("Manchester", 568);
        Country uk = new Country("UK", List.of(london, manchester));

        City paris = new City("Paris", 2_314);
        City marseille = new City("Marseille", 877);
        Country france = new Country("France", List.of(paris, marseille));

        List<Country> countries = List.of(usa, uk, france);
        int totalPopulation = countries.stream().flatMap(country -> country.cities.stream()).mapToInt(City::population).sum();
        IO.println("Total population: " + totalPopulation);

        // skip() and limit()
        List<Integer> ints = List.of(1,2,3,4,5,6,7,8,9);
        List<Integer> result = ints.stream().skip(2).limit(6).toList();
        IO.println("result : " +result);
    }
    
}
