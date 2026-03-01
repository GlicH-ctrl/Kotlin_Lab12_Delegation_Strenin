package outpostState

import java.io.File

object StateStorage {
    private const val FILE_NAME = "outpost_state.txt"
    
    fun save(resources: List<ObservableResource>) {
        val file = File(FILE_NAME)
        
        val content = resources.joinToString("\n") { resource ->
            "${resource.name};${resource.amount}"
        }
        
        file.writeText(content)
        println("СОХРАНЕНИЕ: Состояние сохранено в файл '$FILE_NAME'")
    }
    
    fun load(): List<ObservableResource> {
        val file = File(FILE_NAME)
        
        if (!file.exists()) {
            println("ЗАГРУЗКА: Файл состояния не найден, возвращаем пустой список")
            return emptyList()
        }
        
        val resources = file.readLines().map { line ->
            val parts = line.split(";")
            val name = parts[0]
            val amount = parts[1].toInt()
            ObservableResource(name, amount)
        }
        
        println("ЗАГРУЗКА: Загружено ${resources.size} ресурсов из файла")
        return resources
    }
}