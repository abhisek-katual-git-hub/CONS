package SAPI.Day3;

public class Summary {
    Summary(){}
    int evenSum;
    int oddSum;
    int divisibleBy3Product;

    public Summary(int evenSum, int oddSum, int divisibleBy3Product) {
        this.evenSum = evenSum;
        this.oddSum = oddSum;
        this.divisibleBy3Product = divisibleBy3Product;
    }

    public int getEvenSum() {
        return evenSum;
    }

    public void setEvenSum(int evenSum) {
        this.evenSum = evenSum;
    }

    public int getOddSum() {
        return oddSum;
    }

    public void setOddSum(int oddSum) {
        this.oddSum = oddSum;
    }

    public int getDivisibleBy3Product() {
        return divisibleBy3Product;
    }

    public void setDivisibleBy3Product(int divisibleBy3Product) {
        this.divisibleBy3Product = divisibleBy3Product;
    }

    @Override
    public String toString() {
        return "Summary{" +
                "evenSum=" + evenSum +
                ", oddSum=" + oddSum +
                ", divisibleBy3Product=" + divisibleBy3Product +
                '}';
    }
}