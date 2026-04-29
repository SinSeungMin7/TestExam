package test2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

interface Ipo {
	void input();
	void process();
	void output();
}
/*
  [2단계: 자료구조 활용] - 아파트 관리비 계산 프로그램
○ 요구사항: 자바의 자료구조를 사용하고 자바 클래스를 활용하여 도서 대출 연체 처리 프로그
램을 아래 요구조건에 맞는 기능을 수행하는 프로그램을 작성합니다
/*
  101-1201,김도윤,250,18,50000,A
  102-1502,이하린,310,22,65000,B
  103-1803,박서아,420,30,80000,C
*/
class AptVo { //Field
	//입력data : 동호수,세대주명,전기사용량,수도사용량,기본관리비,평형코드
	//          dong, sd,    lamonut, wamount, basic, code
	private String dong; 
	private String sd;
	private int    lamount;
	private int    wamount;
	private int    basic;
	private char   code;
	//출력     : 동호수,세대주명,전기요금,수도요금,총관리비,평형명
	//           dong  sd , lp ,   wp ,    tp,  cn
	private double  lp;
	private double  wp;
	private double  tp;
	private String  cn;
	// 생산자
	public AptVo(String dong, String sd, int lamount, int wamount, int basic, char code) {
		this.dong = dong;
		this.sd = sd;
		this.lamount = lamount;
		this.wamount = wamount;
		this.basic = basic;
		this.code = code;
		
	}
	
	// getter/setter
	public String getDong() {
		return dong;
	}
	public void setDong(String dong) {
		this.dong = dong;
	}
	public String getSd() {
		return sd;
	}
	public void setSd(String sd) {
		this.sd = sd;
	}
	public int getLamount() {
		return lamount;
	}
	public void setLamount(int lamount) {
		this.lamount = lamount;
	}
	public int getWamount() {
		return wamount;
	}
	public void setWamount(int wamount) {
		this.wamount = wamount;
	}
	public int getBasic() {
		return basic;
	}
	public void setBasic(int basic) {
		this.basic = basic;
	}
	public char getCode() {
		return code;
	}
	public void setCode(char code) {
		this.code = code;
	}
	
	public double getLp() {
		return lp;
	}
	public void setLp(double lp) {
		this.lp = lp;
	}
	public double getWp() {
		return wp;
	}
	public void setWp(double wp) {
		this.wp = wp;
	}
	public double getTp() {
		return tp;
	}
	public void setTp(double tp) {
		this.tp = tp;
	}
	public String getCn() {
		return cn;
	}
	public void setCn(String cn) {
		this.cn = cn;
	}
	//toString
	@Override
	public String toString() {
		return "AptVo [dong=" + dong + ", sd=" + sd + ", lamount=" + lamount + ", wamount=" + wamount + ", basic="
				+ basic + ", code=" + code + "]";
	}
} //class AptVo end

class Apt implements Ipo{
	private AptVo vo;
	private ArrayList<AptVo> list = new ArrayList<>();  
	@Override
	public void input() {
		
		Scanner in = new Scanner(System.in);
			
			System.out.println("입력 : 동호수,세대주명,전기사용량,수도사용량,기본관리비,평형코드");
			//입력data : 동호수,세대주명,전기사용량,수도사용량,기본관리비,평형코드
			//          dong, sd,    lamonut, wamount, basic, code			
						 
			    String line   = in.nextLine().trim();
				String [] li  = line.trim().split(",");
				String dong   = li[0].trim();
				String sd     = li[1].trim();
				int lamount   = Integer.parseInt(li[2].trim());
				int wamount   = Integer.parseInt(li[3].trim());
				int basic     = Integer.parseInt(li[4].trim());
				char code     = li[5].toUpperCase().charAt(0);
					
				vo = new AptVo(dong, sd, lamount, wamount, basic, code);
				System.out.println(vo);
			}
		
	
	@Override
	public void process() {
		//입력data : 동호수,세대주명,전기사용량,수도사용량,기본관리비,평형코드
		//          dong, sd,    lamonut, wamount, basic, code	
		//출력     : 동호수,세대주명,전기요금,수도요금,총관리비,평형명
		//           dong  sdn , lp ,   wp ,    tp,  cn
		//전기요금 = 전기사용량 * 120
		double lp   = vo.getLp();
		int lamount = vo.getLamount();
		lp = lamount * 120.0;
		vo.setLp(lp);
		
		//수도요금 = 수도사용량 * 900.0
		double wp   = vo.getWp();
		int wamount = vo.getWamount();
		wp = wamount * 900.0;
		vo.setWp(wp);
		
		//총관리비 = 기본관리비 + 전기요금 + 수도요금
		double tp = vo.getTp();
		int basic = vo.getBasic();
		tp = basic + lp + wp;
		vo.setTp(tp);
		//평형명   = A:20평형, B:30평형, C:40평형, D:50평형
		Map< Character, String > map = new HashMap<>();
		
		map.put('A', "20평형");  // '' = char, "" = String
		map.put('B', "30평형");
		map.put('C', "40평형");
		char code = vo.getCode();
		String cn = map.get(code);
		vo.setCn(cn);
	
		// 금액은 소수이하 두자리로 반올림
		// 모든 기능은 class에 구현한다.
		// 선형자료구조인 ArrayList 를 사용하여 전체 데이터를 한번에 처리한다
		
	}

	@Override
	public void output() {
		String title = "   동호수, 세대주명, 전기요금,    수도요금,  총관리비,  평형명";
		//           dong  sdn , lp ,   wp ,    tp,  cn
		System.out.println(title);		
		
		String fmt = "%s  %s  %.2f  %.2f  %.2f  %s";
		System.out.printf(fmt,
				vo.getDong(),
				vo.getSd(),
				vo.getLp(),
				vo.getWp(),
				vo.getTp(),
				vo.getCn()
				);
	}
	
}
public class Test2 {

	public static void main(String[] args) {
		Apt apt = new Apt();
		apt.input();
		apt.process();
		apt.output();

	}

}
