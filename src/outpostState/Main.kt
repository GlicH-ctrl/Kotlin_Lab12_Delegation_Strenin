package outpostState

fun main() {
    println("=== СИСТЕМА СОСТОЯНИЯ БАЗЫ АВАНПОСТА ===\n")
    
    println("Шаг 1: Создание менеджера (без обращения к ресурсам)")
    val manager = OutpostManager()
    
    println("\nШаг 2: Добавление ресурсов (менеджер инициализируется сейчас)")
    manager.addResource("Minerals", 300)
    manager.addResource("Gas", 100)
    manager.addResource("Energy", 500)
    
    println("\nШаг 3: Изменение ресурсов с наблюдателем")
    val minerals = manager.findResource("Minerals")!!
    val observer = ResourceObserver()
    observer.attachToResource(minerals)
    
    minerals.amount = 350
    minerals.amount = 400
    minerals.amount = 200
    
    println("\nШаг 4: Текущее состояние")
    manager.printAll()
    
    println("\nШаг 5: Сохранение состояния в файл")
    StateStorage.save(manager.resources)
    
    println("\nШаг 6: Демонстрация ленивой инициализации")
    println("Создаём второго менеджера (инициализация не происходит)")
    val manager2 = OutpostManager()
    
    println("\nОбращаемся к ресурсам второго менеджера (инициализация сейчас)")
    manager2.printAll()
    
    println("\nШаг 7: Загрузка состояния из файла")
    val loadedResources = StateStorage.load()
    println("Загруженные ресурсы:")
    loadedResources.forEach { println(it) }
    
    println("\nШаг 8: Добавление загруженных ресурсов в новый менеджер")
    val manager3 = OutpostManager()
    loadedResources.forEach { resource ->
        manager3.addResource(resource.name, resource.amount)
    }
    manager3.printAll()
    
    println("\n=== ДЕМОНСТРАЦИЯ Lazy Инициализации ===")
    val heavyObject: String by lazy {
        println("Тяжёлый объект создаётся...")
        "Результат сложных вычислений"
    }
    
    println("До обращения к heavyObject")
    println("Значение: $heavyObject")
    println("Повторное обращение: $heavyObject")
}