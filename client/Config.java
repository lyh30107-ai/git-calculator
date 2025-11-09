package client;
import java.io.*;
import java.util.Properties;

// 서버 IP/포트 정보를 설정 파일에서 읽고 없으면 기본값 반환하는 클래스
public class Config {
    public final String host;
    public final int port;
    public Config(String host, int port) {
        this.host = host;
        this.port = port;
    }
    // 설정 파일(server_info.dat)에서 정보 읽기, 없으면 기본값 사용
    public static Config load(File f) {
        String host = "localhost";
        int port = 1234;
        if (f == null || !f.exists()) return new Config(host, port);
        Properties p = new Properties();
        try (FileInputStream fis = new FileInputStream(f)) {
            p.load(fis);
            host = p.getProperty("host", host);
            String ps = p.getProperty("port");
            if (ps != null) port = Integer.parseInt(ps);
        } catch (Exception ignored) {}
        return new Config(host, port);
    }
}
