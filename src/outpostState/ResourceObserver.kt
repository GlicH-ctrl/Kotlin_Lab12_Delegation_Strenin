package outpostState

class ResourceObserver {
    
    fun onResourceChanged(resource: ObservableResource, oldValue: Int, newValue: Int) {
        println("[НАБЛЮДАТЕЛЬ] Ресурс ${resource.name} изменился: $oldValue → $newValue")
    }
    
    fun attachToResource(resource: ObservableResource) {
        println("Наблюдатель подключён к ресурсу ${resource.name}")
    }
}