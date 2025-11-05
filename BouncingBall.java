public class BouncingBall
{
    public static void main(String[] args)
    { // Simulate the motion of a bouncing ball.
        StdDraw.setXscale(-1.0, 1.0);
        StdDraw.setYscale(-1.0, 1.0);
        StdDraw.enableDoubleBuffering();
        double x = 0.5, y=0.5;
        double vx= 0.5, vy=0;
        double r = 0.05;
        while(true)
        { // Update ball position and draw it.
            if((x+r) > 1.0) vx = -vx;
            if((x-r) < 0.0) vx = -vx;
            if()
        }
    }
}