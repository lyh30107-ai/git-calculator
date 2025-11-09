package Server;
import java.io.*;
import java.net.Socket;

// 개별 클라이언트 처리 클래스. Runnable을 구현하여 스레드풀에서 실행
public class ClientHandler implements Runnable {
    private final Socket socket;
    public ClientHandler(Socket socket) { this.socket = socket; }
    public void run() {
        try (
            // 클라이언트와 입출력 스트림 설정
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()))
        ) {
            String line;
            // 클라이언트로부터 한 줄씩 메시지 수신
            while ((line = in.readLine()) != null) {
                String resp = Operation.handle(line); // 산술 연산 수행 및 응답 생성
                out.write(resp); // 결과 전송
                out.flush();
            }
        } catch (IOException e) {}
        finally { try { socket.close(); } catch (IOException ignored) {} } // 연결 종료
    }
}
