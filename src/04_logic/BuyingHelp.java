public class BuyingHelp {
    double lowerLimit;
    double upperLimit;

    public BuyingHelp(double limit1, double limit2) {
        if (limit1 > limit2) {
            double temp = limit1;
            limit1 = limit2;
            limit2 = temp;
        }
        lowerLimit = limit1;
        upperLimit = limit2;
    }

    public String checkPrice1(double price) {
        if (price >= lowerLimit && price <= upperLimit) {
            return "prix raisonnable";
        } else {
            return "prix anormal";
        }
    }

    public String checkPrice2(double price) {
        if (price < lowerLimit || price > upperLimit) {
            return "prix anormal";
        } else {
            return "prix raisonnable";
        }
    }
}
