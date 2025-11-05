/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.SystemServer;

/**
 * 클라이언트 통신
 * @author wonsik
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {    // Runnable: 멀티 스레드 
    private Socket clientSocket;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));       // 읽기 
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)                             // 쓰기 
        ) {
            String request;
            
            // 요청이 올 때까지 대기 
            while ((request = in.readLine()) != null) {
                System.out.println("클라이언트 요청: " + request);
                String[] parts = request.split(":");            // 명령어와 데이터 분리 
                String command = parts[0];
                String response = "";

                switch (command) {
                    case "LOGIN":
                        // parts[1] = ID, parts[2] = Password
                        String role = UserFileHandler.checkLogin(parts[1], parts[2]);   // UserFileHandler에게 일 위임 
                        if (role != null) {
                            response = "로그인 성공! :" + role; // 로그인 성공 시 역할(Role) 반환
                        } else {
                            response = "로그인 실패!";
                        }
                        break;                        
                    default:
                        response = "등록되지 않은 사용자.";
                        break;
                }
                
                out.println(response); // 클라이언트에 결과 전송
            }
        } catch (IOException e) {
            System.err.println("클라이언트 핸들러 오류: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("클라이언트 연결 종료됨.");
        }
    }
}
