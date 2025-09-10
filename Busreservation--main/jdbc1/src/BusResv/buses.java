package BusResv;
import java.util.*;
public class buses {

	
	private int busno;
	private boolean ac ;
    private	int cap;
	buses( int no , boolean ac , int cap){
		this.busno=no;
		this.ac=ac;
		this.cap=cap;
	}
	public int getcap()
	{
		return cap;
	}
	public int getbusno() {
	return busno;}
	public void setcap(int cap) {
		this.cap = cap;
	}
	public boolean getac() {
		return ac;
	}
	public void setac(boolean ac) {
		this.ac=ac;
	}
	public void displayinfo() {
		System.out.println("Busno is "+busno+" Ac :"+ac+" Capacity :"+cap);
	}
	
}
