import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class BurgerOrderApp extends Application {

    ComboBox<String> burgerBox = new ComboBox<>();
    ComboBox<Ingredient> ingredientBox = new ComboBox<>();
    ListView<Ingredient> ingredientList = new ListView<>();

    Spinner<Integer> quantitySpinner = new Spinner<>(1, 5, 1);

    Label priceLabel = new Label("Total Price: RM 0.00");
    Label calorieLabel = new Label("Total Calories: 0 kcal");
    Label messageLabel = new Label("");

    TextArea summaryArea = new TextArea();

    Burger currentBurger;

    ArrayList<Ingredient> availableIngredients = new ArrayList<>();

    @Override
    public void start(Stage stage) {

        availableIngredients.add(
            new Ingredient("Cheese", 2.00, 80, "Dairy", false)
        );

        availableIngredients.add(
            new Ingredient("Lettuce", 1.00, 10, "Vegetable", false)
        );

        availableIngredients.add(
            new Ingredient("Tomato", 1.00, 15, "Vegetable", false)
        );

        availableIngredients.add(
            new Ingredient("Onion", 0.50, 10, "Vegetable", false)
        );

        availableIngredients.add(
            new Ingredient("Egg", 2.00, 90, "Protein", false)
        );

        availableIngredients.add(
            new Ingredient("Mushroom", 1.50, 20, "Vegetable", false)
        );

        burgerBox.getItems().addAll(
            "Beef Burger",
            "Chicken Burger",
            "Fish Burger"
        );

        burgerBox.setPromptText("Select a Burger");

        ingredientBox.setPromptText("Select Ingredient");

        Button addButton = new Button("Add Ingredient");
        Button removeButton = new Button("Remove Ingredient");
        Button calculateButton = new Button("Calculate Order");
        Button clearButton = new Button("Clear Order");

        summaryArea.setEditable(false);
        summaryArea.setPrefHeight(200);

        ingredientList.setPrefHeight(150);

        burgerBox.setOnAction(e -> {

            String selected = burgerBox.getValue();

            if (selected != null) {

                currentBurger = createBurger(selected);

                quantitySpinner.getValueFactory().setValue(1);
                summaryArea.clear();

                messageLabel.setText("Burger selected successfully!");

                updateDisplay();
            }
        });

        addButton.setOnAction(e -> {

            if (currentBurger == null) {
                showMessage("Please select a burger first!");
                return;
            }

            Ingredient ingredient = ingredientBox.getValue();

            if (ingredient == null) {
                showMessage("Please select an ingredient!");
                return;
            }

            boolean added = currentBurger.addIngredient(ingredient);

            if (added) {
                showMessage("Ingredient added successfully!");
            } else {
                showMessage("Ingredient already exists!");
            }

            updateDisplay();
        });

        removeButton.setOnAction(e -> {

            if (currentBurger == null) {
                showMessage("Please select a burger first!");
                return;
            }

            Ingredient selected = ingredientList.getSelectionModel()
                                                .getSelectedItem();

            if (selected == null) {
                showMessage("Please select an ingredient to remove!");
                return;
            }

            boolean removed = currentBurger.removeIngredient(selected);

            if (removed) {
                showMessage("Ingredient removed successfully!");
            } else {
                showMessage("Required ingredients cannot be removed!");
            }

            updateDisplay();
        });

        calculateButton.setOnAction(e -> {

            if (currentBurger == null) {
                showMessage("Please select a burger first!");
                return;
            }

            int quantity = quantitySpinner.getValue();

            double totalPrice = currentBurger.calculatePrice() * quantity;
            int totalCalories = currentBurger.calculateCalories() * quantity;

            String summary = "===== ORDER SUMMARY =====\n";

            summary += "Burger: " + currentBurger.getName() + "\n\n";

            summary += "Ingredients:\n";

            for (Ingredient ingredient : currentBurger.getIngredients()) {
                summary += "- " + ingredient.getName()
                        + " (RM "
                        + String.format("%.2f", ingredient.getPrice())
                        + ", " + ingredient.getCalories()
                        + " kcal)\n";
            }

            summary += "\nQuantity: " + quantity;

            summary += "\nPrice per Burger: RM "
                    + String.format("%.2f", currentBurger.calculatePrice());

            summary += "\nCalories per Burger: "
                    + currentBurger.calculateCalories() + " kcal";

            summary += "\n\nTotal Price: RM "
                    + String.format("%.2f", totalPrice);

            summary += "\nTotal Calories: "
                    + totalCalories + " kcal";

            summaryArea.setText(summary);

            showMessage("Order calculated successfully!");
        });

        clearButton.setOnAction(e -> {

            currentBurger = null;

            burgerBox.setValue(null);

            ingredientBox.setValue(null);
            ingredientBox.getItems().clear();

            ingredientList.getItems().clear();

            quantitySpinner.getValueFactory().setValue(1);

            summaryArea.clear();

            priceLabel.setText("Total Price: RM 0.00");
            calorieLabel.setText("Total Calories: 0 kcal");

            showMessage("Order cleared successfully!");
        });

        quantitySpinner.valueProperty().addListener(
            (observable, oldValue, newValue) -> updateDisplay()
        );

        VBox root = new VBox(10);

        root.setPadding(new Insets(20));

        root.getChildren().addAll(
            new Label("BURGER ORDER SYSTEM"),

            new Label("1. Select Burger"),
            burgerBox,

            new Label("2. Current Ingredients"),
            ingredientList,

            new Label("3. Add Ingredient"),
            ingredientBox,
            addButton,

            removeButton,

            new Label("4. Select Quantity"),
            quantitySpinner,

            priceLabel,
            calorieLabel,

            calculateButton,
            clearButton,

            messageLabel,

            new Label("5. Order Summary"),
            summaryArea
        );

        Scene scene = new Scene(root, 450, 750);

        stage.setTitle("Burger Order System");
        stage.setScene(scene);
        stage.show();
    }

    public Burger createBurger(String name) {

        Burger burger = new Burger(name);

        burger.addIngredient(
            new Ingredient("Bun", 2.00, 150, "Bread", true)
        );

        if (name.equals("Beef Burger")) {

            burger.addIngredient(
                new Ingredient("Beef Patty", 8.00, 250, "Meat", true)
            );

        } else if (name.equals("Chicken Burger")) {

            burger.addIngredient(
                new Ingredient("Chicken Patty", 7.00, 200, "Meat", true)
            );

        } else if (name.equals("Fish Burger")) {

            burger.addIngredient(
                new Ingredient("Fish Patty", 6.00, 180, "Seafood", true)
            );
        }

        burger.addIngredient(
            new Ingredient("Lettuce", 1.00, 10, "Vegetable", false)
        );

        return burger;
    }

    public void updateDisplay() {

        ingredientList.getItems().clear();
        ingredientBox.getItems().clear();

        if (currentBurger == null) {
            return;
        }

        ingredientList.getItems().addAll(
            currentBurger.getIngredients()
        );

        for (Ingredient ingredient : availableIngredients) {

            if (!currentBurger.hasIngredient(ingredient.getName())) {
                ingredientBox.getItems().add(ingredient);
            }
        }

        int quantity = quantitySpinner.getValue();

        double price = currentBurger.calculatePrice() * quantity;

        int calories = currentBurger.calculateCalories() * quantity;

        priceLabel.setText(
            "Total Price: RM " + String.format("%.2f", price)
        );

        calorieLabel.setText(
            "Total Calories: " + calories + " kcal"
        );

        summaryArea.clear();
    }

    public void showMessage(String message) {
        messageLabel.setText(message);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

class Ingredient {

    private String name;
    private double price;
    private int calories;
    private String category;
    private boolean required;

    public Ingredient(String name, double price,
                      int calories, String category,
                      boolean required) {

        this.name = name;
        this.price = price;
        this.calories = calories;
        this.category = category;
        this.required = required;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getCalories() {
        return calories;
    }

    public String getCategory() {
        return category;
    }

    public boolean isRequired() {
        return required;
    }

    @Override
    public String toString() {

        if (required) {
            return name + " (Required)";
        }

        return name + " (RM "
                + String.format("%.2f", price) + ")";
    }
}

class Burger {

    private String name;

    private ArrayList<Ingredient> ingredients;

    public Burger(String name) {

        this.name = name;

        ingredients = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Ingredient> getIngredients() {
        return new ArrayList<>(ingredients);
    }
    
    public boolean hasIngredient(String ingredientName) {

        for (Ingredient ingredient : ingredients) {

            if (ingredient.getName().equalsIgnoreCase(ingredientName)) {
                return true;
            }
        }

        return false;
    }

    public boolean addIngredient(Ingredient ingredient) {

        if (ingredient == null) {
            return false;
        }

        if (hasIngredient(ingredient.getName())) {
            return false;
        }

        ingredients.add(ingredient);

        return true;
    }

    public boolean removeIngredient(Ingredient ingredient) {

        if (ingredient == null) {
            return false;
        }

        if (ingredient.isRequired()) {
            return false;
        }

        return ingredients.remove(ingredient);
    }

    public double calculatePrice() {

        double total = 0;

        for (Ingredient ingredient : ingredients) {

            total += ingredient.getPrice();
        }

        return total;
    }

    public int calculateCalories() {

        int total = 0;

        for (Ingredient ingredient : ingredients) {

            total += ingredient.getCalories();
        }

        return total;
    }
}