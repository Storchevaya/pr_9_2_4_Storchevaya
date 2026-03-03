package payments

class CreditCard: BankCard() {
    var creditLimit: Int = 0
    override fun PrintInfo() {
        println("Кред.карта №$number, баланс: $balance руб., лимит: $creditLimit руб.")
    }
}