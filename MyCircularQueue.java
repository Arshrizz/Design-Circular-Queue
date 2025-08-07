class MyCircularQueue 
{
  int size, f, r;
  int cq[];
  MyCircularQueue(int k) 
  {
    size = k + 1;
    f = 0;
    r = 0;
    cq = new int[size];
  }
  public boolean enQueue(int value) 
  {
    if (isFull()) 
      return false; 
    cq[r] = value;
    r = (r + 1) % size;
    return true;
  }
  public boolean deQueue() 
  {
    if (isEmpty()) 
      return false;
    f = (f + 1) % size;
    return true;
  }
  public int Front() 
  {
    if (isEmpty()) 
      return -1;  
    return cq[f];
  }
  public int Rear() 
  {
    if (isEmpty()) 
      return -1;
    int rearIndex = (r - 1 + size) % size;
    return cq[rearIndex];
  }
  public boolean isEmpty() 
  {
    return f == r;
  }
  public boolean isFull() 
  {
    return (r + 1) % size == f;
  }
  public static void main(String args[]) 
  {
    MyCircularQueue myCircularQueue = new MyCircularQueue(3);
    System.out.println("enQueue(1): " + myCircularQueue.enQueue(1));
    System.out.println("enQueue(2): " + myCircularQueue.enQueue(2));
    System.out.println("enQueue(3): " + myCircularQueue.enQueue(3));
    System.out.println("enQueue(4): " + myCircularQueue.enQueue(4));
    System.out.println("Rear(): " + myCircularQueue.Rear());
    System.out.println("isFull(): " + myCircularQueue.isFull());
    System.out.println("deQueue(): " + myCircularQueue.deQueue());
    System.out.println("enQueue(4): " + myCircularQueue.enQueue(4));
    System.out.println("Rear(): " + myCircularQueue.Rear());
  }
}
