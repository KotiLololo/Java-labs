import java.util.*;

// Класс для хранения информации о фильмах
class Movie {
    private String title;
    private int year;
    private String country;
    private String genre;
    private double rentalCost;

    // Конструктор
    public Movie(String title, int year, String country, String genre, double rentalCost) {
        this.title = title;
        this.year = year;
        this.country = country;
        this.genre = genre;
        this.rentalCost = rentalCost;
    }

    // Геттеры и сеттеры
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public double getRentalCost() { return rentalCost; }
    public void setRentalCost(double rentalCost) { this.rentalCost = rentalCost; }

    @Override
    public String toString() {
        return String.format("Название: %s, Год: %d, Страна: %s, Жанр: %s, Стоимость проката: %.2f", 
                           title, year, country, genre, rentalCost);
    }
}

public class Lab5 {
    private ArrayList<Movie> movies;

    public Lab5() {
        movies = new ArrayList<>();
    }

    // Добавление фильма
    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    // 1. Фильмы со стоимостью проката выше средней
    public ArrayList<Movie> getMoviesAboveAverageCost() {
        if (movies.isEmpty()) return new ArrayList<>();

        double average = movies.stream()
                .mapToDouble(Movie::getRentalCost)
                .average()
                .orElse(0.0);

        ArrayList<Movie> result = new ArrayList<>();
        for (Movie movie : movies) {
            if (movie.getRentalCost() > average) {
                result.add(movie);
            }
        }
        return result;
    }

    // 2. Фильм самого раннего года выпуска
    public Movie getEarliestMovie() {
        if (movies.isEmpty()) return null;

        Movie earliest = movies.get(0);
        for (Movie movie : movies) {
            if (movie.getYear() < earliest.getYear()) {
                earliest = movie;
            }
        }
        return earliest;
    }

    // 3. Сортировка по названиям в алфавитном порядке
    public void sortByTitle() {
        movies.sort(Comparator.comparing(Movie::getTitle));
    }

    // 4. Поиск по названию
    public Movie findMovieByTitle(String title) {
        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(title)) {
                return movie;
            }
        }
        return null;
    }

    // Вывод всех фильмов
    public void displayAllMovies() {
        if (movies.isEmpty()) {
            System.out.println("Список фильмов пуст.");
            return;
        }
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i));
        }
    }

    public static void main(String[] args) {
        Lab5 manager = new Lab5();
        Scanner scanner = new Scanner(System.in);

        // Добавляем тестовые данные
        manager.addMovie(new Movie("Интерстеллар", 2014, "США", "фантастика", 1500.0));
        manager.addMovie(new Movie("Крестный отец", 1972, "США", "криминал", 800.0));
        manager.addMovie(new Movie("Побег из Шоушенка", 1994, "США", "драма", 1200.0));
        manager.addMovie(new Movie("Начало", 2010, "США", "фантастика", 1300.0));
        manager.addMovie(new Movie("Леон", 1994, "Франция", "боевик", 700.0));

        while (true) {
            System.out.println("\n=== Управление фильмами ===");
            System.out.println("1. Показать все фильмы");
            System.out.println("2. Фильмы с стоимостью проката выше средней");
            System.out.println("3. Фильм самого раннего года выпуска");
            System.out.println("4. Отсортировать по названиям");
            System.out.println("5. Найти фильм по названию и редактировать");
            System.out.println("6. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // очистка буфера

            switch (choice) {
                case 1:
                    System.out.println("\nВсе фильмы:");
                    manager.displayAllMovies();
                    break;

                case 2:
                    System.out.println("\nФильмы со стоимостью проката выше средней:");
                    ArrayList<Movie> expensiveMovies = manager.getMoviesAboveAverageCost();
                    for (Movie movie : expensiveMovies) {
                        System.out.println(movie);
                    }
                    break;

                case 3:
                    System.out.println("\nФильм самого раннего года выпуска:");
                    Movie earliest = manager.getEarliestMovie();
                    if (earliest != null) {
                        System.out.println(earliest);
                    }
                    break;

                case 4:
                    manager.sortByTitle();
                    System.out.println("\nФильмы отсортированы по названиям:");
                    manager.displayAllMovies();
                    break;

                case 5:
                    System.out.print("\nВведите название фильма для поиска: ");
                    String searchTitle = scanner.nextLine();
                    Movie foundMovie = manager.findMovieByTitle(searchTitle);
                    
                    if (foundMovie != null) {
                        System.out.println("Найден фильм: " + foundMovie);
                        System.out.println("\nКакое поле вы хотите изменить?");
                        System.out.println("1. Название");
                        System.out.println("2. Год выпуска");
                        System.out.println("3. Страна");
                        System.out.println("4. Жанр");
                        System.out.println("5. Стоимость проката");
                        System.out.print("Выберите поле: ");
                        
                        int fieldChoice = scanner.nextInt();
                        scanner.nextLine(); // очистка буфера
                        
                        switch (fieldChoice) {
                            case 1:
                                System.out.print("Введите новое название: ");
                                foundMovie.setTitle(scanner.nextLine());
                                break;
                            case 2:
                                System.out.print("Введите новый год выпуска: ");
                                foundMovie.setYear(scanner.nextInt());
                                break;
                            case 3:
                                System.out.print("Введите новую страну: ");
                                foundMovie.setCountry(scanner.nextLine());
                                break;
                            case 4:
                                System.out.print("Введите новый жанр: ");
                                foundMovie.setGenre(scanner.nextLine());
                                break;
                            case 5:
                                System.out.print("Введите новую стоимость проката: ");
                                foundMovie.setRentalCost(scanner.nextDouble());
                                break;
                            default:
                                System.out.println("Неверный выбор.");
                        }
                        
                        System.out.println("\nИнформация после редактирования:");
                        System.out.println(foundMovie);
                    } else {
                        System.out.println("Фильм с названием '" + searchTitle + "' не найден.");
                    }
                    break;

                case 6:
                    System.out.println("Выход из программы.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }
}