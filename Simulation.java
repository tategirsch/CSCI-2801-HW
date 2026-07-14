import java.util.Random;

public class Simulation {
  private int numParticles;
  private Random rand = new Random();
  private Particle[] particles;
  private Obstacle obs;
  private ObstacleNode node;
  
  public Simulation(int n) {
    particles = new Particle[n];
    numParticles = n;
    for (int i = 0; i < numParticles; i++) {
      particles[i] = new Particle(rand.nextDouble(), 1, 0.02);
    }
    obs = new Obstacle(0.5, 0.5, 0.1);
    node = new ObstacleNode(obs);
  }
  
  public Particle[] getParticles() {  return particles;}
  public Obstacle getObstacle() {  return obs;}
  public int getNumParticles(){  return numParticles;}
  public ObstacleNode getObstacles() {  return node.getHead();}

  public void addParticles(int amount) {
    numParticles += amount;
    Particle[] temp;
    if(numParticles != 0) {
      temp = new Particle[particles.length * 2];
    }
    else {
      temp = new Particle[10];
      for (int i = 0; i < 10; i++) {
        temp[i] = new Particle(rand.nextDouble(), 1, 0.02);
      }
      numParticles = 20;
    }
    for(int i = 0; i < particles.length; i++) {
      temp[i] = particles[i];
    }
    
    if(temp.length != 0) {
      for(int i = numParticles - amount; i < numParticles; i++) {
        if(temp[i] == null) {
          temp[i] = new Particle(rand.nextDouble(), 1, 0.02);
        }  
      }
      particles = temp;
    }
  }
  
  public void removeParticles(int amount) {
    if(numParticles < amount) {
      numParticles = 0;
      particles = new Particle[0];
    }
    else {
      numParticles -= amount;
      Particle[] temp = new Particle[numParticles];
      for(int i = 0; i < numParticles; i++) {
        temp[i] = particles[i];
      }
      particles = temp;
    }
  }
  
  public void addObstacle(Obstacle obs) {
    ObstacleNode newNode = new ObstacleNode(obs);
    for(ObstacleNode n = node.getHead(); n != null; n = n.getNext()) {
      if(n.getNext() == null) {
        n.setNext(newNode);
      }
    }
  }

  public void setObstaclePos(double mouseX, double mouseY) {
    obs.setX(mouseX);
    obs.setY(mouseY);
  }
  
  public void removeObstacle(Obstacle obs) {
    for(ObstacleNode n = node.getHead(); n != null; n = n.getNext()) {
      if(n.getNext().getObstacle() == obs) {
        n.setNext(n.getNext().getNext());
      }
    }
  }

  public void update(double dt) {
    for(int i = 0; i < numParticles; i++) {
      particles[i].update(dt);
      particles[i].handleCollision(obs);
    }
  }
}
