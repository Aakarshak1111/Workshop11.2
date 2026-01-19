package Week11;


public class Maize extends Crop
{
    public Maize(double landArea) {
        super("Maize" , "Summer" , landArea);
    }
    
    @Override
    public double calculateYield(){
        return landArea * 2.8;
    }
    
    @Override
    public double calculateWaterRequirement(){
        return landArea * 5000;
    }
    
}