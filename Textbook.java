public class Textbook{
    public static void main(String[] args)
    {
        StdDraw.setCanvasSize(400, 400);
        StdDraw.setPenRadius(0.01);
        // StdDraw.circle(0.0+.5,0.0+.5,1.0);
        // StdDraw.circle(0.0+.5,0.0+.5,0.2);
        // StdDraw.circle(0.0+.5,0.0+.5,0.1);
        // spirograph(1,2,4);
    }

    // 1.5.1
    public static void biggestUndSmallest(){
        StdArrayIO.print(big_small(StdIn.readAllInts()));
    }

    // 1.5.21
    public static void petal(int n){
        double r;
        for(double i=0;i<360;i = i+0.1){
            r = Math.sin(n*i);
            StdDraw.point((r*Math.cos(i)/2)+0.5, (r*Math.sin(i)/2)+0.5);
        }
    }

    
    // 1.5.31

    public static void spirograph(int r, int R, int a){
        for(double t = 0; t<360; t = t+0.01){
            StdDraw.point(x(r, R, a, t)/50+0.5,y(r, R, a, t)/50+0.5);
            StdOut.println(y(r, R, a, t));
        }
    }

    public static double x(int r, int R, int a, double t){
        return (R+r)*Math.cos(t) - (r+a) * Math.cos((R+r)*t/r);
    }

    public static double y(int r, int R, int a, double t){
        return (R+r)*Math.sin(t) - (r+a) * Math.sin((R+r)*t/r);
    }


    // Helpers
    public static int[] big_small(int[] a){
        int max = a[0];
        int min = a[0];
        for(int i=0; i<a.length; i++){
            if(a[i] > max) max = a[i];
            if(a[i] < min) min = a[i];
        }
        int[] arr = new int[2];
        arr[0] = min;
        arr[1] = max;
        return arr;
    }

}