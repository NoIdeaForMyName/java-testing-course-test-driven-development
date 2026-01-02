package guru.springframework;

public class Sum implements Expression {

    public final Expression augment;
    public final Expression addend;

    public Sum(Expression augment, Expression addend) {
        this.augment = augment;
        this.addend = addend;
    }

    public Money reduce(Bank bank, String to) {
        int amount = bank.reduce(augment, to).amount + bank.reduce(addend, to).amount ;
        return new Money(amount, to);
    }

    @Override
    public Expression times(int multiplier) {
        return new Sum(augment.times(multiplier), addend.times(multiplier));
    }

    @Override
    public Expression plus(Expression addend) {
        return new Sum(this, addend);
    }
}
