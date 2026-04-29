package test3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/*
[3단계: 프로그래밍 언어 응용] - 영화 예매 처리 프로그램
○ 요구사항: 자바의 인터페이스를 implement 하여 자바 클래스를 활용하여 도서 대출 연체 처
리 프로그램을 아래 요구조건에 맞는 기능을 수행하는 프로그램을 작성합니다
○ 조건:
*/  
interface Ipo {
	void input();
	void process();
	void output();
}
/*
T1001,유지호,A1,2,12000.0,M
T1002,한예린,R1,3,14000.0,D
T1003,송민준,H1,1,15000.0,N
quit
 */
class MVo { // Fields
	// 입력data : 예매번호,이름,영화코드,관람인원,기본요금,시간대코드
	//            num, name,mc,     hc,   basic, tcode
	private String num;
	private String name;
	private String mc;
	private int hc;
	private double basic;
	private char tcode;
	// 출력     : 예매번호,이름,영화명,총요금,할증액,최종결제금액,시간대명
	//            num,  name, mm,tot,  dc,  ltot,      tn
	private String mm;
	private double tot;
	private double dc;
	private double ltot;
	private String tn;
	//생성자
	public MVo(String num, String name, String mc, int hc, double basic, char tcode) {
		this.num = num;
		this.name = name;
		this.mc = mc;
		this.hc = hc;
		this.basic = basic;
		this.tcode = tcode;
	}
	// getter/setter
	public String getNum() {
		return num;
	}
	public void setNum(String num) {
		this.num = num;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMc() {
		return mc;
	}
	public void setMc(String mc) {
		this.mc = mc;
	}
	public int getHc() {
		return hc;
	}
	public void setHc(int hc) {
		this.hc = hc;
	}
	public double getBasic() {
		return basic;
	}
	public void setBasic(double basic) {
		this.basic = basic;
	}
	public char getTcode() {
		return tcode;
	}
	public void setTcode(char tcode) {
		this.tcode = tcode;
	}
	public String getMm() {
		return mm;
	}
	public void setMm(String mm) {
		this.mm = mm;
	}
	public double getTot() {
		return tot;
	}
	public void setTot(double tot) {
		this.tot = tot;
	}
	public double getDc() {
		return dc;
	}
	public void setDc(double dc) {
		this.dc = dc;
	}
	public double getLtot() {
		return ltot;
	}
	public void setLtot(double ltot) {
		this.ltot = ltot;
	}
	public String getTn() {
		return tn;
	}
	public void setTn(String tn) {
		this.tn = tn;
	}
	// ToString
	@Override
	public String toString() {
		return "MVo [num=" + num + ", name=" + name + ", mc=" + mc + ", hc=" + hc + ", basic=" + basic + ", tcode="
				+ tcode + ", mm=" + mm + ", tot=" + tot + ", dc=" + dc + ", ltot=" + ltot + ", tn=" + tn + "]";
	}
	
}
class MOder implements Ipo{
	private List<MVo> movieList = new ArrayList<>();
	@Override
	public void input() {
		Scanner in = new Scanner(System.in);
		
		System.out.println("입력 : 예매번호,이름,영화코드,관람인원,기본요금,시간대코드");
		int i = 0;
		while(true) { // while 무한루프
			String line = in.nextLine();
			if (line.equals("quit")) {
			System.out.println(  );
			break;
			}
		// 입력data : 예매번호,이름,영화코드,관람인원,기본요금,시간대코드
		//            num, name,mc,     hc,   basic, tcode
			String [] li  = line.trim().split(",");
			String num    = li[0].trim();
			String name   = li[1].trim();
			String mc     = li[2].trim();
			int hc        = Integer.parseInt(li[3].trim());
			double basic  = Double.parseDouble(li[4].trim());
			char tcode    = li[5].toUpperCase().charAt(0);
				
			MVo mVo = new MVo(num, name, mc, hc, basic, tcode);
			// 한번에 여러개 입력 받기 위해
			movieList.add(mVo);
			i++;
		}
	}

	@Override
	public void process() {
		for (int i = 0; i < movieList.size(); i++) {
			MVo vo = movieList.get(i);
			// 입력data : 예매번호,이름,영화코드,관람인원,기본요금,시간대코드
			//            num, name,mc,     hc,   basic, tcode
			// 출력     : 예매번호,이름,영화명,총요금,할증액,최종결제금액,시간대명
			//            num,  name, mm,tot,  dc,  ltot,      tn
			// 총요금       = 기본요금 * 관람인원
			double basic = vo.getBasic();
			int hc = vo.getHc();
			double tot = basic * hc;
			vo.setTot(tot);
			// 할증액       = 시간대코드에 따라 총요금의 비율 적용
			//               M:조조 0%, D:일반 5%, N:심야 10%
			// 시간대명     = M:조조, D:일반, N:심야
			double rate = 0.0;
			String tn = "";
			switch (vo.getTcode()) {
				case 'M': rate = 0.00; tn = "조조"; break;
				case 'D': rate = 0.05; tn = "일반"; break;
				case 'N': rate = 0.10; tn = "심야"; break;
			}
			double dc = tot * rate;
			vo.setDc(dc);
			vo.setTn(tn);
				
			// 최종결제금액 = 총요금 + 할증액
			double ltot = tot + dc;
			vo.setLtot(ltot);
			// 영화명       = A1:액션대작, R1:로맨스극장, C1:코미디쇼, H1:공포특집
			Map< String, String > map = new HashMap<>();
			map.put("A1", "액션대작");
			map.put("R1", "로맨스극장");
			map.put("C1", "코미디쇼");
			map.put("H1", "공포특집");
			String mc = vo.getMc();
			String mm = map.get( mc );
			vo.setMm(mm);

		}
		movieList.sort((a, b) -> Double.compare(b.getLtot(), a.getLtot()));

	}

	@Override
	public void output() {
		// 출력     : 예매번호,이름,영화명,총요금,할증액,최종결제금액,시간대명
		//               num,  name, mm, tot,  dc,  ltot,      tn
		String title = "예매번호,  이름,    영화명,      총요금,      할증액,    최종결제금액,   시간대명";
		System.out.println(title);
		
		String fmt = "%s   %s    %s   %.2f    %.2f       %.2f    %s";
		for (MVo mVo : movieList) { // 교수님 방법 : for each 사용
			String num    = mVo.getNum();
			String name   = mVo.getName();
			String mm     = mVo.getMm();
			double tot    = mVo.getTot();
			double dc     = mVo.getDc();
			double ltot   = mVo.getLtot();
			String tn     = mVo.getTn();
			
			String msg = String.format(fmt,
					 num,  name, mm, tot,  dc,  ltot,      tn);
			System.out.println(msg);
	}
		
	}
}
   // 금액은 소수이하 두자리로 반올림
   // 모든 기능은 class에 구현한다.
   // 인터페이스 Ipo 기능 : input(), process(), output() 기능을 반드시 포함할 것
   // 선형자료구조인 ArrayList 를 사용하여 전체 데이터를 한번에 처리한다
   // 자료의 순서를 최종결제금액 기준 내림차순으로 정렬하여 출력

public class Test3 {

	public static void main(String[] args) {
		MOder moder = new MOder();
		moder.input();
		moder.process();
		moder.output();
		 
	}

}
