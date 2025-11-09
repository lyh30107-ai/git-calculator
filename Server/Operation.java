package Server;

// 실제 산술 연산 처리를 담당하는 클래스입니다.
public class Operation {
    public static String handle(String line) {
        try {
            // 입력값 검증: null 또는 빈 문자열 확인
            if (line == null || line.trim().isEmpty()) return Protocol.err(Protocol.E400, "empty");
            String[] p = line.trim().split("\\s+"); // 공백으로 분리
            if (p.length != 3) return Protocol.err(Protocol.E400, "invalid-arity"); // 인자 개수 확인
            String op = p[0].toUpperCase(); // 연산자명 대문자로 변환
            double a, b;
            try {
                a = Double.parseDouble(p[1]);
                b = Double.parseDouble(p[2]);
            } catch (Exception e) { return Protocol.err(Protocol.E400, "nan"); } // 숫자 변환 실패
            // 연산자 종류에 따라 계산
            switch (op) {
                case "ADD": return Protocol.ok(a + b);
                case "SUB": return Protocol.ok(a - b);
                case "MUL": return Protocol.ok(a * b);
                case "DIV":
                    if (b == 0) return Protocol.err(Protocol.E422, "div-by-zero"); // 0 나눗셈 에러
                    return Protocol.ok(a / b);
                default: return Protocol.err(Protocol.E404, "unsupported-op"); // 지원하지 않는 연산자
            }
        } catch (Exception e) {
            return Protocol.err(Protocol.E500, "server-error"); // 내부 예외
        }
    }
}
