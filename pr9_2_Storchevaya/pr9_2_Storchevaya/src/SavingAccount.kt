package payments

class SavingAccount:  BankAccount() {
    var interestRate: Double = 0.0
    override fun PrintInfo() {
        println("Сберсчет №$number, баланс: $balance руб., ставка: $interestRate%")
    }
    fun AddInterest(): Pair<Int, Int> {
        val interest = (balance * interestRate / 100).toInt()
        balance += interest
        return Pair(interest, balance)
    }
}