package payments
class Admin {
    var name: String = ""
    fun PrintInfo() {
        println("Администратор: $name")
    }
    fun BlockCardForOverspending(card: BankCard, paymentAmount: Int) {
        if (paymentAmount > card.balance + 10000) {
            card.BlockCard()
            println("Администратор $name заблокировал карту ${card.number} за превышение платежа")
        } else {
            println("Превышения нет, карта не блокируется")
        }
    }
}