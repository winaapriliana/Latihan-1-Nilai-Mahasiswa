// Ambil elemen DOM
const cityInput = document.getElementById("city");
const getWeatherButton = document.getElementById("getWeather");
const weatherDisplay = document.getElementById("weather");
const locationDisplay = document.getElementById("location");
const temperatureDisplay = document.getElementById("temperature");
const descriptionDisplay = document.getElementById("description");
const iconDisplay = document.getElementById("icon");

// API Key OpenWeather (gunakan yang valid)
const API_KEY = "adcc902d4d5edc0bce8f0bdf4a1d6713";

// Fungsi ambil data cuaca
async function getWeather(city) {
  try {
    const response = await fetch(
      https://api.openweathermap.org/data/2.5/weather?q=${encodeURIComponent(city)}&units=metric&lang=id&appid=${API_KEY}
    );

    if (!response.ok) throw new Error("Kota tidak ditemukan atau kesalahan koneksi.");

    const data = await response.json();

    // Update tampilan
    locationDisplay.textContent = ${data.name}, ${data.sys.country};
    temperatureDisplay.textContent = Suhu: ${data.main.temp}°C;
    descriptionDisplay.textContent = Kondisi: ${data.weather[0].description};
    iconDisplay.src = https://openweathermap.org/img/wn/${data.weather[0].icon}@2x.png;
    iconDisplay.alt = data.weather[0].description;

    weatherDisplay.classList.remove("hidden");
  } catch (error) {
    alert(error.message);
    weatherDisplay.classList.add("hidden");
  }
}

// Event saat tombol diklik
getWeatherButton.addEventListener("click", () => {
  const city = cityInput.value.trim();
  if (city) {
    getWeather(city);
  } else {
    alert("Silakan masukkan nama kota.");
  }
});
