package guru.springframework;

import java.util.HashMap;
import java.util.Map;

public class Bank {

    final Map<Pair, Integer> rateMap = new HashMap<>();

    public Money reduce(Expression source, String toCurrency) {
        return source.reduce(this, toCurrency);
    }

    public void addRate(String currencyFrom, String currencyTo, int rate) {
        rateMap.put(new Pair(currencyFrom, currencyTo), rate);
    }

    public int rate(String currencyFrom, String currencyTo) {
        if (currencyFrom.equals(currencyTo)) {
            return 1;
        }
        return rateMap.get(new Pair(currencyFrom, currencyTo));
    }
}
