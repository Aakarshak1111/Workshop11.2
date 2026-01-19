package Week11;


public class Wheat extends Crop
{
    public Wheat(double landArea){
        super("Wheat" , "Winter" , landArea);
    }
    
    @Override
    public double calculateYield(){
        return landArea * 3.2;
    }
    
    @Override
    public double calculateWaterRequirement(){
        return landArea * 8000;
    }
}