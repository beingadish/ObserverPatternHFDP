# Observer Pattern Weather Station

Learning inspired by *Head First Design Patterns* (Eric Freeman, Elisabeth Robson).

## What this project demonstrates

- A minimal Observer pattern applied to a weather station feed and console displays.
- Clear separation between the data producer (subject) and independent consumers (observers).
- How pushing immutable snapshots keeps observers in sync without tight coupling.

## Pattern and problem it solves

- Pattern: Observer.
- Problem: Multiple displays need the same changing data without the producer knowing about their concrete types.
- Solution: The subject exposes subscription hooks and pushes updates to any observer that implements the agreed contract.

## Code structure

- `WeatherORama.observercore`: small Observer and Subject interfaces defining the contract.
- `WeatherORama`: `WeatherData` concrete subject that holds readings and notifies observers.
- `WeatherORama.dataholder`: `WeatherDataHolder` snapshot passed to observers so the subject does not leak its mutable state.
- `WeatherORama.displays`: UI-oriented observers such as `CurrentConditionsDisplay` plus placeholders for `ForecastDisplay` and `StatisticsDisplay`.
- `ObserverPatternHFDP`: entry point wiring a subject with a display for the demo run.

## Runtime interaction (control flow)

1. Main creates `WeatherData` and registers `CurrentConditionsDisplay`.
2. When `setTemp`, `setHumid`, or `setPressure` is called, `WeatherData` calls `measurementChanged`.
3. `measurementChanged` builds a `WeatherDataHolder` snapshot and calls `notifyChange`.
4. Each registered observer receives `update(data)` and decides how to render via `displayElement()`.

## How to read the code step-by-step

1. Start with `WeatherORama.observercore.Subject` and `Observer` to see the contracts.
2. Open `WeatherORama.WeatherData` to see how the subject stores state and notifies observers.
3. Skim `WeatherORama.dataholder.WeatherDataHolder` to understand the snapshot payload.
4. Read `WeatherORama.displays.CurrentConditionsDisplay` to see a concrete observer reacting to updates.
5. Look at `ObserverPatternHFDP` to follow wiring and sample data mutations.
6. Check `ForecastDisplay` and `StatisticsDisplay` to see where new behavior can be added without touching the subject.

## How this relates to real-world systems

- Fits event-driven pipelines where data producers publish to many consumers (logging sinks, analytics, dashboards).
- Mirrors UI update flows where models push changes to multiple views.
- Similar to pub-sub messaging but implemented in-process for small systems or demos.

## Running the demo

- Prerequisite: JDK 17 and Maven.
- Build: `mvn -q compile`
- Run: `java -cp target/classes ObserverPatternHFDP`

## Extending the exercise

- Implement trend logic inside `ForecastDisplay` and aggregation in `StatisticsDisplay`.
- Add pull style accessors if you want observers to decide when to fetch data instead of receiving a push.
- Introduce tests that assert observer state after notifications to practice TDD with patterns.
