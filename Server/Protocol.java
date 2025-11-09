package Server;

// 프로토콜 상수 및 응답 포맷 생성 클래스 (OK/ERR)
public class Protocol {
    // 성공 응답 생성: 정수는 .0 제거
    public static String ok(double value) {
        return "OK " + ((value % 1 == 0) ? (long) value : value) + "\n";
    }
    // 오류 응답 생성: 에러코드와 메시지 포함
    public static String err(String code, String msg) {
        return "ERR " + code + " " + msg + "\n";
    }
    // 에러 코드 정의
    public static final String E400 = "E400"; // 잘못된 요청
    public static final String E404 = "E404"; // 지원하지 않는 연산
    public static final String E422 = "E422"; // 계산 불가 상황
    public static final String E500 = "E500"; // 서버 내부 에러
}
