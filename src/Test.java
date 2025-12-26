public class Test {
    static void main(String[] args) {
        StrategyContext strategyContext = new StrategyContext();
        strategyContext.setStrategyGPS(new plusCourt());
        strategyContext.effectuerCalcule();
    }
}
