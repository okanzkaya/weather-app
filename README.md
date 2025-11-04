Simple Weather App 🌦️

Hey there! This is a straightforward little weather app I built for Android. It was a great project for learning the basics of networking in an Android app, handling API requests, and displaying the data in a clean UI.

What's it do?

It's pretty simple, but it gets the job done! You can:

Search for any city in the world.

See the current temperature (in Celsius).

View the weather condition (like "Clear sky" or "Broken clouds").

Get extra details in a nice grid:

Humidity

Min/Max temperature for the day

Sunrise time

Sunset time

Tech It Uses

This app is built with native Java and a few awesome libraries:

Java & Android SDK

Retrofit - For handling all the network API calls. It makes talking to a server so much easier.

Gson - To automatically parse the JSON data from the API into my Java objects.

Picasso - For loading the weather icons (like the little sun or cloud) from a URL straight into the app.

How to Run It

If you want to clone this and run it yourself, it's pretty easy:

Open the project in Android Studio.

Let it build and sync all the Gradle dependencies.

Get Your Own API Key: This app won't work without an API key from OpenWeatherMap.

Go sign up for a free account.

IMPORTANT: You must verify your email address with them, or your key won't be activated!

Go to your "My API Keys" tab and copy your key.

Put the key in the app:

Open app/src/main/java/com/example/weatherapp/MainActivity.java.

Find this line near the top:

private static final String API_KEY = "fdfef50fd281188587ce2baf6ab42985";


Replace that key with your new key.

That's it! You should be able to build and run the app on an emulator or your phone.

This was a really fun project. Feel free to use it or learn from it!
