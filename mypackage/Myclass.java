package mypackage;

public class Myclass implements MathCalculable{
    @Override
    public double pow(double base, double e){
        return Math.pow(base, e);
    }

    @Override
    public double mod(double real, double i){
        return Math.sqrt(Math.pow(real, 2) + Math.pow(i, 2));
    }
}
