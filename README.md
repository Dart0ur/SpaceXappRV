# 🚀 SpaceX Rockets App

**VariantCode:** `SPACEX-ROCKETS-MOD_A4_DETAIL_TABS`

Android приложение для просмотра информации о ракетах SpaceX.

---

## 📡 Endpoints

| Метод | URL | Описание |
|-------|-----|----------|
| GET | `https://api.spacexdata.com/v4/rockets` | Список всех ракет |
| GET | `https://api.spacexdata.com/v4/rockets/{id}` | Детали ракеты по ID |

Первый используется на главном экране — загружает список всех ракет.  
Второй — на экране деталей, загружает информацию о конкретной ракете.

---

## 🔧 Модификатор: DETAIL_TABS

Экран деталей ракеты разделён на 3 вкладки:

| Вкладка | Содержимое |
|---------|------------|
| ℹ️ Info | Описание, характеристики, двигатели, полезная нагрузка |
| 🔗 Related | Галерея фото, быстрые факты |
| 🌐 Links | Wikipedia, SpaceX API, Flickr изображения |

---

## 📱 Скриншоты

### Главный экран
![list.png](screenshots/list.png)

### Экран деталей
![details.png](screenshots/details.png)

---

## 🏗️ Архитектура

- **MVVM** — ViewModel + StateFlow
- **Hilt** — Dependency Injection
- **Retrofit** — сетевые запросы
- **Coil** — загрузка изображений
- **Jetpack Compose** — UI
- **Navigation Compose** — навигация

---

## 🚀 Как запустить

1. Клонируй репозиторий
2. Открой в Android Studio
3. Запусти на эмуляторе или устройстве (API 26+)

