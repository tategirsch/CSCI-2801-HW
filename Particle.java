public class Particle {
    double x;
    double y;
    double radius;
    double velocityX;
    double velocityY;
    double gravity;

    public Particle(double xPos, double yPos, double initRadius) {
        this.x = xPos;
        this.y = yPos;
        this.radius = initRadius;
        velocityX = 0.0;
        velocityY = 0.0;
        gravity = -1;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getRadius() { return radius; }
    public double getVelocityX() { return velocityX; }
    public double getVelocityY() { return velocityY; }

    public void setX(double xPos) { this.x = xPos; }
    public void setY(double yPos) { this.y = yPos; }
    public void setRadius(double r) { this.radius = r; }
    public void setVelocityX(double vx) { this.velocityX = vx; }
    public void setVelocityY(double vy) { this.velocityY = vy; }
    public void setGravity(double g) { this.gravity = g; }
    
    public void update(double dt) {
        velocityY = velocityY + gravity * dt;
        
        x = x + velocityX * dt;
        y = y + velocityY * dt;

        if (y <= radius) {
            y = radius;
            velocityY = -1.0 * velocityY * 0.6;
        }
    }

    public void handleCollision(Obstacle obstacle) {
        if (obstacle.checkCollision(this)) {
            double[] normal = obstacle.collide(this);
        
            if (Vector2DMath.magnitude(velocityX, velocityY) < 0.2) {
                velocityX = normal[0] * 0.5;
                velocityY = normal[1] * 0.5;
            }
            else {
                double[] reflect = Vector2DMath.reflect(normal, velocityX, velocityY);
                velocityX = reflect[0] * 0.6;
                velocityY = reflect[1] * 0.6;
            }
        }
    }

    public void setVelocity(double vx, double vy) {
        velocityX = vx;
        velocityY = vy;
    }

    public double print() {
        return radius;
    }
}
