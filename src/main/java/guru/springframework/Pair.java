package guru.springframework;

import java.util.Objects;

public class Pair {
    public final String from;
    public final String to;

    public Pair(String from, String to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != this.getClass()) {
            return false;
        }
        Pair pairObj = (Pair) obj;
        return Objects.equals(from, pairObj.from) && Objects.equals(to, pairObj.to);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to);
    }
}
