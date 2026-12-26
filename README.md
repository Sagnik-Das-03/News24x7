<img src="screenshots/icon.webp" width="96" alt="App icon" />

# News24x7

An Android app for the latest news from 54 countries, written in Kotlin.

## Demo

<p>
  <img src="screenshots/demo.webp" width="200" alt="Demo of the app" />
  <img src="screenshots/1.webp" width="200" alt="Technology headlines" />
  <img src="screenshots/2.webp" width="200" alt="Light mode" />
</p>

## Features

- Choose from 54 countries and 7 categories, and the app remembers your choice
- Tap a story to read it in the browser
- Share a story with any app
- Light and dark mode

The free news service only has top headlines for the US. For other countries, the app searches for recent articles in English that mention the country, so some may be only loosely related.

## Built with

- Kotlin and Material Components
- Volley to load the news, and Glide for the pictures

News comes from [News API](https://newsapi.org/).

## Run it

1. Clone the repo and open it in Android Studio.
2. Get a free key from [News API](https://newsapi.org/register).
3. Add it to `local.properties` in the project folder. Git ignores this file, so the key stays on your computer:

   ```properties
   NEWS_API_KEY=your_key
   ```

4. Run it on a phone or emulator with Android 8.0 or newer.

The free key allows 100 requests a day.

## License

    Copyright [2022] [SAGNIK DAS]

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

        http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.
