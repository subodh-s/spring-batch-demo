# Spring Batch Demo

This is a **Spring Boot 3.x** demo project showcasing how to use **Spring Batch** for batch processing.  
It reads data from a CSV file, processes it, and writes the output to another CSV file. The batch job can be triggered via REST API.

---

## Features

- Built with **Spring Boot 3.5.5** and **Java 17**  
- Uses **Spring Batch** for:
  - Reading data from `data/input.csv`
  - Processing data using a custom processor (`PersonItemProcessor`)
  - Writing processed data into an output file (`output.csv`)
- Provides a REST API (`JobController`) to trigger jobs on demand
- Example domain model: `Person` (first name, last name, etc.)

---

## Project Structure

```
spring-batch-demo/
├── src/main/java/com/example/batchdemo/
│   ├── BatchDemoApplication.java       # Main Spring Boot app
│   ├── config/BatchConfig.java         # Batch job & step configuration
│   ├── processor/PersonItemProcessor.java # Custom processor
│   ├── writer/CsvPersonItemWriter.java    # Custom writer
│   ├── web/JobController.java             # REST controller to start jobs
│   └── model/Person.java                  # Entity/model class
├── src/main/resources/
│   ├── application.properties             # Spring Boot config
│   └── data/input.csv                     # Sample input file
├── pom.xml                                # Maven dependencies & plugins
```

---

## Prerequisites

- **Java 17**
- **Maven 3.8+**

---

## Running the Application

1. Clone the repository:

   ```bash
   git clone <your-repo-url>
   cd spring-batch-demo
   ```

2. Build the project:

   ```bash
   ./mvnw clean install
   ```

3. Run the application:

   ```bash
   ./mvnw spring-boot:run
   ```

4. Trigger the batch job using REST API (e.g., with cURL or Postman):

   ```bash
   curl -X POST http://localhost:8080/job/start
   ```

5. Processed output will be available at:

   ```
   target/output.csv
   ```

---

## Example Input

`src/main/resources/data/input.csv`

```csv
firstName,lastName
John,Doe
Jane,Smith
```

## Example Output

`target/output.csv`

```csv
FIRSTNAME,LASTNAME
JOHN,DOE
JANE,SMITH
```

---

## Useful Commands

- Run tests:

  ```bash
  ./mvnw test
  ```

- Clean target folder:

  ```bash
  ./mvnw clean
  ```

---

## Notes

- The project is meant as a **learning/demo application** for Spring Batch concepts.
- Extend `PersonItemProcessor` to add more business logic.
- Modify `BatchConfig` to switch to database-based jobs instead of CSV.
