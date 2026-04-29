package test1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
/*
	101,최수빈,자바의정석,20260110,20260117,A
	102,한지호,스프링입문,20260201,20260208,B
	103,오세라,파이썬기초,20260301,20260308,C
	*/
interface Ipo {
	void input();
	void process();
	void output();
}

class BookVo {
	// Field
	// 입력data : 회원번호,이름,도서명,대출일,반납예정일,회원구분
	//          num, name, bname,bday,rday,  hname 
	private int    num;   // 회원번호
	private String name;  // 이름
	private String bname; // 도서명
	private int    bday;  // 대출일
	private int    rday;  // 반납예정일
	private char   hname; // 회원구분
	// 출력 	: 회원번호,이름,도서명,대출일수,대출등급,회원구분명
	//         num, name,bname,bdday,rnk,  whname
	private int bdday; // 대출일수
	private String rnk; // 대출등급
	private String whname; // 회원구분명
	// Constructor
	public BookVo(int num, String name, String bname, int bday, int rday, char hname
		) {
		this.num = num;
		this.name = name;
		this.bname = bname;
		this.bday = bday;
		this.rday = rday;
		this.hname = hname;

	}
	
	// Getter/Setter
	
	public int getNum() {
		return num;
	}
	public int getBdday() {
		return bdday;
	}

	public void setBdday(int bdday) {
		this.bdday = bdday;
	}

	public String getRnk() {
		return rnk;
	}

	public void setRnk(String rnk) {
		this.rnk = rnk;
	}

	public String getWhname() {
		return whname;
	}

	public void setWhname(String whname) {
		this.whname = whname;
	}

	public void setNum(int num) {
		this.num = num;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public int getBday() {
		return bday;
	}
	public void setBday(int bday) {
		this.bday = bday;
	}
	public int getRday() {
		return rday;
	}
	public void setRday(int rday) {
		this.rday = rday;
	}
	public char getHname() {
		return hname;
	}
	public void setHname(char hname) {
		this.hname = hname;
	}
	// toString
	@Override
	public String toString() {
		return "BookVo [num=" + num + ", name=" + name + ", bname=" + bname + ", bday=" + bday + ", rday=" + rday
				+ ", hname=" + hname + "]";
	}
	
}// class BookVo end

class BookOrder implements Ipo{
	
	private BookVo vo;	
	
	@Override
	public void input() {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("입력 : 회원번호,이름,도서명,대출일,반납예정일,회원구분");
		// 한개만 입력받는것이 아니므로 무한루프물 사용
			// 입력data : 회원번호,이름,도서명,대출일,반납예정일,회원구분
			//          num, name, bname,bday,rday,  hname 
		    String line   = in.nextLine().trim();
			String [] li  = line.trim().split(",");
			int num       = Integer.parseInt(li[0].trim());
			String name   = li[1].trim();
			String bname  = li[2].trim();
			int bday      = Integer.parseInt(li[3].trim());
			int rday      = Integer.parseInt(li[4].trim());
			char hname    = li[5].toUpperCase().charAt(0);
			
			vo = new BookVo(num, name, bname, bday, rday, hname );
			System.out.println(vo);
		}
		
	

	@Override
	public void process() {
		// 입력data : 회원번호,이름,도서명,대출일,반납예정일,회원구분
		//          num, name, bname,bday,rday,  hname 
			// 출력 	: ,대출일수,대출등급,회원구분명
			//         ,bdday,  rnk,  whname
			
			//대출일수 = 현재날짜 기준으로 대출일로부터 지난 일수;
			int y = 2026;
			int m = 4;
			int d = 1;
			
			int date = vo.getBday();
			int by = date / 10000;
			int bm = (date % 10000) / 100;
			int bd = date % 100;
			
			long totalToday = (y * 365) + (m * 30) + d;
		    long totalBday = (by * 365) + (bm * 30) + bd;
		    
		    int bbday = (int)(totalToday - totalBday); 
		    
		    vo.setBdday(bbday);
			
			
			//대출등급 = 7일 이하 정상, 8~14일 주의, 15일 이상 연체
			
			String rnk = " ";
			if (bbday <= 7) {
				rnk = "정상";
			}else
				if(bbday >= 8 && bbday <= 14) {
					rnk = "주의";
				}else
					rnk = "연체";
			vo.setRnk(rnk);
			
			//회원구분명 = A:일반회원, B:우수회원, C:특별회원
			Map< Character, String > map = new HashMap<>();
						
			map.put('A', "일반회원");  // '' = char, "" = String
			map.put('B', "우수회원");
			map.put('C', "특별회원");
			char hname = vo.getHname();
			String whname = map.get(hname);
			vo.setWhname(whname);
		}
		//날짜 형식은 yyyyMMdd
		//모든 기능은 class에 구현한다.
		//입력 DATA 1줄을 입력받고  결과 1줄로 출력합니다		


	@Override
	public void output() {
		// 출력 	: 회원번호,이름,도서명,대출일수,대출등급,회원구분명
		//         num, name,bname,bdday,rnk,  whname
		System.out.println("기준일 2026-04-01");
		String title = "회원번호,  이름,    도서명,  대출일수,  대출등급,  회원구분명";
		System.out.println(title);		
		
		String fmt = " %d    %s   %s    %d       %s     %s";
		System.out.printf(fmt,
				vo.getNum(),
				vo.getName(),
				vo.getBname(),
				vo.getBdday(),
				vo.getRnk(),
				vo.getWhname()
				);
	}
	
}

public class Test1 {

	public static void main(String[] args) {
		// 출력
		BookOrder bookOrder = new BookOrder();
		bookOrder.input();
		bookOrder.process();
		bookOrder.output();
	} // main end

} // class test1 end
