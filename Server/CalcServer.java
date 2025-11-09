package Server;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// 서버 메인 클래스: 클라이언트 연결을 받고 스레드풀로 각 접속을 분리 처리합니다.
public class CalcServer {
    public static void main(String[] args) throws IOException {
        int port = 1234; // 기본 포트 번호
        if (args.length > 0) port = Integer.parseInt(args[0]); // 실행 인자로 포트 지정 가능
        ExecutorService pool = Executors.newFixedThreadPool(8); // 최대 8명 동시 처리
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("서버가 포트 " + port + "에서 실행 중입니다.");
            while (true) {
                Socket client = server.accept(); // 클라이언트 연결 대기
                pool.execute(new ClientHandler(client)); // 연결마다 개별 스레드 처리
            }
        }
    }
}
