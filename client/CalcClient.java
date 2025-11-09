package client;
import java.io.*;
import java.net.Socket;
import java.util.Scanner;

// 클라이언트 메인 클래스: 서버에 접속하고 사용자 입력을 반복적으로 처리
public class CalcClient {
    public static void main(String[] args) throws IOException {
        // 설정 파일에서 서버 IP와 포트 읽기
        Config config = Config.load(new File("resources/server_info.dat"));
        // 명령행 인자로 서버 정보 override 가능
        if (args.length > 0) config = new Config(args[0], (args.length>1?Integer.parseInt(args[1]):config.port));
        try (
            Socket sock = new Socket(config.host, config.port); // 서버 소켓 연결
            BufferedReader in = new BufferedReader(new InputStreamReader(sock.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(sock.getOutputStream()));
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.println("서버에 접속: " + config.host + ":" + config.port);
            while (true) { // 사용자 입력 반복
                System.out.print("> ");
                if (!sc.hasNextLine()) break; // 입력 끝나면 종료
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue; // 공백 무시
                out.write(line + "\n");
                out.flush();
                String resp = in.readLine(); // 서버 응답 수신
                if (resp == null) break;
                System.out.println(resp); // 응답 출력
            }
        }
    }
}
