package CreationOfThread;

public  class MyThread extends Thread{
	
	public synchronized void run(){
		System.out.println("running the thread");
		}
	

}

class Test{
	public static void main(String args[]) throws InterruptedException {
		MyThread mt = new MyThread();
		Thread t1 = new Thread(mt);
		t1.start();
		
		t1.sleep(1000);
		
		Thread t2 = new Thread(mt);
		t2.start();
	}
}
