Simulation sim;

void setup() {
  size(800,800);
  ellipseMode(RADIUS);

  sim = new Simulation(50);

  sim.addParticles(50);
}

void draw(){
  background(200, 200, 200);
  
  Obstacle obs = sim.getObstacle();


  double mouseXPos = (double)mouseX / width;
  double mouseYPos = (double)(height - mouseY) / height;
  sim.setObstaclePos(mouseXPos, mouseYPos);
  
  sim.update(0.01);
  Particle[] particles = sim.getParticles();
    for(Particle p: particles) {
      if(p != null) {
        fill(0, 0, 255);
        circle((int)(p.getX() * width), (int)(height - p.getY() * height), (int)(p.getRadius() * width));
      }
    }
    
  fill(255, 0, 0);
  circle((int)(obs.getX() * width), (int)(height - obs.getY() * height), (int)(obs.getRadius() * width));
}

void keyPressed() {
  if(key == '+') {
    sim.addParticles(50);
    draw();
  }
  else if(key == '-') {
    sim.removeParticles(50);
    draw();
  }
}
