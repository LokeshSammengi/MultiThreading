package CreationOfThread;

public class MyThread2 extends MyThread implements Runnable 
{

	@Override
	public void run() {
		System.out.println("runnable interface thread run method");
	}
	
	public static void main(String args[]) {
		MyThread2 mt2 = new MyThread2();
		Thread t1 = new Thread(mt2);
		t1.run();
	}



}
