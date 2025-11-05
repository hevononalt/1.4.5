public class spiral{
    public static void main(String[] args){
        StdDraw.setCanvasSize(400,400);
        StdDraw.setXscale(0,400);
        StdDraw.setYscale(0,400);
        StdDraw.setPenRadius(0.01);

        double[] p1 = {200-100,200+100};
        double[] p2 = {200+100,200+100};
        double[] p3 = {200+100,200-100};
        double[] p4 = {200-100,200-100};

        for(int t=0;t<361;t++){
            StdDraw.point(Math.pow(Math.E, (double) t)*Math.cos(t),Math.pow(Math.E, (double) t)*Math.sin(t) );
        }

    }

    


}