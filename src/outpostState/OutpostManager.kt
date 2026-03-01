package outpostState

class OutpostManager {
    
    val resources: MutableList<ObservableResource> by lazy {
        println("ИНИЦИАЛИЗАЦИЯ: Менеджер ресурсов создаётся впервые!")
        mutableListOf()
    }
    
    fun addResource(name: String, amount: Int) {
        resources.add(ObservableResource(name, amount))
        println("Добавлен ресурс: $name = $amount")
    }
    
    fun findResource(name: String): ObservableResource? {
        return resources.find { it.name == name }
    }
    
    fun printAll() {
        println("\n=== ВСЕ РЕСУРСЫ ===")
        if (resources.isEmpty()) {
            println("Ресурсы отсутствуют")
        } else {
            resources.forEach { println(it) }
        }
    }
}