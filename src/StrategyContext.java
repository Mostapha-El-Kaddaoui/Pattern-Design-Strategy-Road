public class StrategyContext {
    private StrategyGPS strategyGPS;

    public void effectuerCalcule(){
        strategyGPS.calculateInit();
    }

    public void setStrategyGPS(StrategyGPS strategyGPS) {
        this.strategyGPS = strategyGPS;
    }
}
