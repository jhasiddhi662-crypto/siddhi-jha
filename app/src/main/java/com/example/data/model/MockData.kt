package com.example.data.model

object MockData {
    val items = listOf(
        Restaurant(
            id = "rest_heritage",
            name = "The Heritage Kitchen",
            cuisines = listOf("North Indian", "Mughlai", "Desserts"),
            averageCostForTwo = 600,
            rating = 4.4,
            reviewsCount = 420,
            deliveryTimeMins = 25,
            distanceKm = 2.0,
            promoLabel = "50% OFF up to ₹120",
            imageUrl = "https://images.unsplash.com/photo-1589301760014-d929f3979dbc?w=500&q=80",
            menuItems = listOf(
                MenuItem(
                    id = "heritage_1",
                    name = "Mughlai Butter Chicken",
                    category = "Non-Veg",
                    description = "Tandoori grilled chicken chunks simmered in a luscious rich tomato-butter gravy with aromatic spices.",
                    price = 380.0,
                    rating = 4.8,
                    isBestSeller = true,
                    imageUrl = "https://images.unsplash.com/photo-1603894584373-5ac82b2ae398?w=500&q=80"
                ),
                MenuItem(
                    id = "heritage_2",
                    name = "Kadhai Paneer Shakahari",
                    category = "Veg",
                    description = "Cottage cheese pieces tossed with vibrant bell peppers, whole spices in a freshly ground kadhai masala sauce.",
                    price = 310.0,
                    rating = 4.5,
                    imageUrl = "https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=500&q=80"
                ),
                MenuItem(
                    id = "heritage_3",
                    name = "Butter Garlic Tandoori Naan",
                    category = "Veg",
                    description = "Traditional leavened flatbread baked in tandoor, loaded with butter and roasted minced garlic.",
                    price = 70.0,
                    rating = 4.7,
                    imageUrl = "https://images.unsplash.com/photo-1601050690597-df056fb4ce78?w=500&q=80"
                ),
                MenuItem(
                    id = "heritage_4",
                    name = "Saffron Phirni Cup",
                    category = "Dessert",
                    description = "Classic ground rice pudding flavored with real saffron threads, cardamom, and garnished with crushed almonds.",
                    price = 110.0,
                    rating = 4.6,
                    imageUrl = "https://images.unsplash.com/photo-1587314168485-3236d6710814?w=500&q=80"
                )
            )
        ),
        Restaurant(
            id = "rest_piazza",
            name = "La Piazza Bella",
            cuisines = listOf("Italian", "Woodfired Pizzas", "Pastas"),
            averageCostForTwo = 800,
            rating = 4.6,
            reviewsCount = 310,
            deliveryTimeMins = 30,
            distanceKm = 3.5,
            promoLabel = "FREE Delivery over ₹499",
            imageUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=500&q=80",
            menuItems = listOf(
                MenuItem(
                    id = "piazza_1",
                    name = "Truffle Overload Sourdough Pizza",
                    category = "Veg",
                    description = "A house-crafted 48hr sourdough crust topped with wild woodland mushrooms, creamy fior di latte and black truffle oil.",
                    price = 490.0,
                    rating = 4.9,
                    isBestSeller = true,
                    imageUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=500&q=80"
                ),
                MenuItem(
                    id = "piazza_2",
                    name = "Fettuccine Alfredo with Grilled Chicken",
                    category = "Non-Veg",
                    description = "Rich, velvety parmigiano cream sauce over homemade flat egg noodles topped with sliced seasoned grilled chicken.",
                    price = 420.0,
                    rating = 4.4,
                    imageUrl = "https://images.unsplash.com/photo-1645112411341-6c4fd023714a?w=500&q=80"
                ),
                MenuItem(
                    id = "piazza_3",
                    name = "Earthy Espresso Tiramisu",
                    category = "Dessert",
                    description = "Espresso-soaked savoiardi sponge layers filled with sweet whipped mascarpone eggs and organic dark cocoa dust.",
                    price = 220.0,
                    rating = 4.8,
                    imageUrl = "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=500&q=80"
                )
            )
        ),
        Restaurant(
            id = "rest_asian",
            name = "Asian Street Bites",
            cuisines = listOf("Pan-Asian", "Dim Sum", "Sushi", "Ramen"),
            averageCostForTwo = 500,
            rating = 4.2,
            reviewsCount = 180,
            deliveryTimeMins = 20,
            distanceKm = 1.5,
            promoLabel = "Buy 1 Get 1 on Dim sums",
            imageUrl = "https://images.unsplash.com/photo-1563245372-f21724e3856d?w=500&q=80",
            menuItems = listOf(
                MenuItem(
                    id = "asian_1",
                    name = "Steamed Truffle Edamame Gyoza (6 pcs)",
                    category = "Veg",
                    description = "Delicate translucent skin dumplings filled with crushed edamame, water chestnut, drizzled with truffle garlic soy dip.",
                    price = 280.0,
                    rating = 4.6,
                    imageUrl = "https://images.unsplash.com/photo-1541696432-82c6da8ce7bf?w=500&q=80"
                ),
                MenuItem(
                    id = "asian_2",
                    name = "Crispy Spicy Tuna Futomaki Roll (8 pcs)",
                    category = "Non-Veg",
                    description = "Freshly sliced yellowtail tuna, cucumber, toasted sesame, dressed in house chili mayo and rolled inside toasted nori.",
                    price = 390.0,
                    rating = 4.5,
                    isBestSeller = true,
                    imageUrl = "https://images.unsplash.com/photo-1611143669185-af224c5e3252?w=500&q=80"
                )
            )
        ),
        Restaurant(
            id = "rest_oasis",
            name = "The Green Oasis Organic",
            cuisines = listOf("Healthy Eats", "Salads", "Acai Bowls", "Juices"),
            averageCostForTwo = 700,
            rating = 4.5,
            reviewsCount = 290,
            deliveryTimeMins = 35,
            distanceKm = 4.1,
            promoLabel = "Up to 30% Off on Superfoods",
            imageUrl = "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=500&q=80",
            menuItems = listOf(
                MenuItem(
                    id = "oasis_1",
                    name = "Avocado Wild Berry Quinoa Salad",
                    category = "Veg",
                    description = "Tricolor organic quinoa, creamy Hass avocado slices, baby spinach, pomegranate seeds and a light lime-herb glaze.",
                    price = 290.0,
                    rating = 4.6,
                    isBestSeller = true,
                    imageUrl = "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=500&q=80"
                ),
                MenuItem(
                    id = "oasis_2",
                    name = "Cold-Pressed Green Alchemist",
                    category = "Beverage",
                    description = "Nutrient-packed blend of celery, organic cucumber, green apple, fresh ginger root, and spirulina drops.",
                    price = 140.0,
                    rating = 4.2,
                    imageUrl = "https://images.unsplash.com/photo-1610970881699-44a5587caa90?w=500&q=80"
                )
            )
        ),
        Restaurant(
            id = "rest_biryani",
            name = "Royal Biryani & Kebabs",
            cuisines = listOf("Biryani", "Mughlai", "North Indian"),
            averageCostForTwo = 400,
            rating = 4.3,
            reviewsCount = 540,
            deliveryTimeMins = 28,
            distanceKm = 2.4,
            promoLabel = "Flat ₹100 Off on orders above ₹399",
            imageUrl = "https://images.unsplash.com/photo-1633945274405-b6c8069047b0?w=500&q=80",
            menuItems = listOf(
                MenuItem(
                    id = "biryani_1",
                    name = "Royal Dum Mutton Biryani",
                    category = "Non-Veg",
                    description = "Slow slow-cooked basmati rice with extremely tender pieces of mutton, real Kashmiri saffron and hardboiled egg.",
                    price = 390.0,
                    rating = 4.9,
                    isBestSeller = true,
                    imageUrl = "https://images.unsplash.com/photo-1633945274405-b6c8069047b0?w=500&q=80"
                ),
                MenuItem(
                    id = "biryani_2",
                    name = "Gwalior Paneer Tikka Dum Biryani",
                    category = "Veg",
                    description = "Smoked cottage cheese cubes layered with basmati grains, fried crispy onions, mint leaves, and a cool yogurt dip.",
                    price = 320.0,
                    rating = 4.4,
                    imageUrl = "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?w=500&q=80"
                )
            )
        )
    )
}
