/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.HotelServer to edit this template
 */
package main;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * 호텔 관리 시스템 메인 서버
 * @author wonsik
 */
public class HotelServer {
    public static final int PORT = 9090; // 서버 포트 지정 
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // 서버 시작 시 사용자 데이터 파일이 없으면 미리 정의된 계정으로 생성
        // 초기 시작 시 디폴트 계정 생성
        UserFileHandler.createFileIfNotExists();
        
    }
    
}
