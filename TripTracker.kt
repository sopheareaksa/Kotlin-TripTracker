import java.io.BufferedReader
import java.io.InputStreamReader
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class TripTracker {
    private val trips = mutableListOf<Trip>()
    private val reader = BufferedReader(InputStreamReader(System.`in`))

    fun start() {
        var exit = false
        while (!exit) {
            println("\n--- Trip Tracker Menu ---")
            println("1. Add Trip")
            println("2. View Trips")
            println("3. Search Trips")
            println("4. Update Trips")
            println("5. Exit")
            print("Enter your choice: ")
            when (reader.readLine()) {
                "1" -> addTrip()
                "2" -> viewTrips()
                "3" -> searchTrip()
                "4" -> updateTrip()
                "5" -> exit = true
                else -> println("Invalid Input") 
            }
        }
    }
    private fun addTrip() {
        println("\n--- Add New Trip ---")
        print("Destination: ")
        val destination = reader.readLine() ?: ""
        print("Date (YYYY-MM-DD): ")
        val dateString = reader.readLine() ?: ""
        val date = try {
            LocalDate.parse(dateString)
        } catch (e: Exception) {
            LocalDate.now()
        }

        print("Experiences (comma separated): ")
        val experiencesString = reader.readLine() ?: ""
        val experiences = experiencesString.split(",").map { it.trim() }
        print("Expenses (name:amount, comma separated): ")
        val expensesString = reader.readLine() ?: ""
        val expenses = expensesString.split(",")
            .filter { it.contains(":") }
            .associate {
                val parts = it.split(":")
                parts[0].trim() to parts[1].trim().toDouble()
            }
        val newTrip = Trip(destination, date, experiences, expenses)
        trips.add(newTrip)
        println("Trip added successfully!")
    }
    private fun viewTrips() {
        println("\n--- Your Trips ---")
        if (trips.isEmpty()) {
            println("No trips recorded yet.")
        } else {
            trips.forEachIndexed { index, trip ->
                println("${index + 1}. ${trip.destination} - ${trip.date}")
                println("   Experiences: ${trip.experiences.joinToString(", ")}")
                println("   Total Expenses: ${trip.expenses.values.sum()}")
            }
        }
    }
    private fun searchTrip() {
        println("\n--- Search Trip ---")
        print("Enter destination to search: ")
        val query = reader.readLine() ?: ""
        val results = trips.filter { it.destination.contains(query, ignoreCase = true) }

        if (results.isEmpty()) {
            println("No trips found.")
        } else {
            println("Found ${results.size} trip(s):")
            results.forEach { println("- ${it.destination} on ${it.date}") }
        }
    }
    private fun updateTrip() {
        viewTrips()
        if (trips.isEmpty()) return
        
        print("\nEnter number of trip to update: ")
        val index = (reader.readLine()?.toIntOrNull() ?: return) - 1
        
        if (index in trips.indices) {
            val trip = trips[index]
            print("New Destination (press enter to keep '${trip.destination}'): ")
            val newDest = reader.readLine()
            if (!newDest.isNullOrBlank()) trip.destination = newDest

            print("New Date (YYYY-MM-DD, press enter to keep '${trip.date}'): ")
            val newDateStr = reader.readLine()
            if (!newDateStr.isNullOrBlank()) {
                try {
                    trip.date = LocalDate.parse(newDateStr)
                } catch (e: Exception) {
                    println("Invalid date format, keeping old date.")
                }
            }

            print("New Experiences (comma separated, press enter to keep '${trip.experiences.joinToString(", ")}'): ")
            val newExp = reader.readLine()
            if (!newExp.isNullOrBlank()) {
                trip.experiences = newExp.split(",").map { it.trim() }
            }
            print("New Expenses (name:amount, comma separated, press enter to keep '${trip.expenses.map { "${it.key}:${it.value}" }.joinToString(", ")}'): ")
            val newExpStr = reader.readLine()
            if (!newExpStr.isNullOrBlank()) {
                val newExpenses = newExpStr.split(",")
                    .filter { it.contains(":") }
                    .associate {
                        val parts = it.split(":")
                        parts[0].trim() to (parts[1].trim().toDoubleOrNull() ?: 0.0)
                    }
                trip.expenses = newExpenses
            }
            println("Trip updated successfully!")
        } else {
            println("Invalid number.")
        }
    }

}