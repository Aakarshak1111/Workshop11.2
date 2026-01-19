package Week11;


public class FarmCalculator
{
    public static void main(String[] args){
        
        Crop crop = new Rice(1.5);
        
        crop.displayCropInfo();
        System.out.println("Estimated Yield: " + crop.calculateYield() + "tons");
        System.out.println("Water Requirement: " + crop.calculateWaterRequirement() + "liters");
        
        if (crop instanceof Transportable) {
            Transportable t = (Transportable) crop;
            System.out.println("Transport Method: " + t.getTransportMethod());
            System.out.println("Transport cost: NPR " + t.calculateTransportCost());
        }
    }
}