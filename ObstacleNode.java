public class ObstacleNode {
  private Obstacle val;
  private ObstacleNode next;
  private static ObstacleNode head = null;
  
  public ObstacleNode(Obstacle obs) {
    val = obs;
    next = null;
    if(head == null) {
      head = this;
    }
  }

  public ObstacleNode getHead() {
    return head;
  }
  
  public Obstacle getObstacle() {
      return val;
  }
  
  public void addObstacle(Obstacle obs) {
    ObstacleNode newNode = new ObstacleNode(obs);
    for(ObstacleNode n = head; n != null; n = n.next) {
      if(n.next == null) {
        n.next = newNode;
      }
    }
  }

  public ObstacleNode getNext() {
    return next;
  }
  
  public void setNext(ObstacleNode next) {
    this.next = next;
  }
}
