package service;

// (Data 패키지의 클래스들을 import)
import data.ReservationFileHandler;
import data.RoomFileHandler;
// import data.model.Customer; // (Customer 모델이 어디 있는지 확인 필요)
// import data.model.Room; // (Room 모델이 어디 있는지 확인 필요)

/**
 * 체크인
 * @author wonsik
 */

public class CheckinService {
    // 파일 핸들러들을 멤버 변수로 선언
    private ReservationFileHandler reservationHandler;
    private RoomFileHandler roomHandler;

    // 생성자 (Service가 생성될 때 핸들러들도 준비시킴)
    public CheckinService() {
        // (실제 파일 경로를 넣어줘야 할 수도 있음)
        this.reservationHandler = new ReservationFileHandler(); 
        this.roomHandler = new RoomFileHandler();
    }
    
    // SFR-401: 이름으로 고객 검색
    public Customer searchCustomerByName(String name) {
        // TODO: (실제 구현)
        // 1. reservationHandler를 사용해서 모든 예약 목록을 불러옵니다.
        //    (예: List<Reservation> allReservations = reservationHandler.readReservations();)
        // 2. 'name'과 일치하는 고객이 포함된 예약을 찾습니다.
        // 3. 찾은 고객 객체(Customer)를 반환합니다.
        
        System.out.println(name + " 고객 검색 요청 받음 (백엔드)");
        // TODO: (연결 테스트 우선)
        //클라이언트-서버 간 '호출 연결' 테스트를 위해 임시로 null을 반환함.
        //연결 확인 후, 이 자리에 for문을 이용한 실제 파일 검색 로직을 구현할 예정
        
        return null;
    }

    
}
