import java.io.Serializable
import java.time.LocalDate

data class Trip(
    var destination: String,  
    var date: LocalDate,          
    var experiences: List<String>,  
    var expenses: Map<String, Double> 
) : Serializable