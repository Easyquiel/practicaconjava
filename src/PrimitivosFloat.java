public class PrimitivosFloat {

    static void main(String[] args) {

        float realFloat = 1.5e-10F;//150000F;
        System.out.println("realFloat = " + realFloat);

        System.out.println("tipo float  corresponde en byte a" + Float.BYTES);
        System.out.println("tipo float  corresponde en bites a" + Float.SIZE);
        System.out.println("valor maximo de un float " + Float.MAX_VALUE);
        System.out.println("valor minimo de un float " + Float.MIN_VALUE);

        double realDouble = 3.4028235E39;
        System.out.println("realDouble = " + realDouble);

        System.out.println("tipo double  corresponde en byte a" + Double.BYTES);
        System.out.println("tipo double  corresponde en bites a" + Double.SIZE);
        System.out.println("valor maximo de un double " + Double.MAX_VALUE);
        System.out.println("valor minimo de un double " + Double.MIN_VALUE);

        float varFloat = 3.1416F;
        System.out.println("varFloat = " + varFloat);


    }

}
