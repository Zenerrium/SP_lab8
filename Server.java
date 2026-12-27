import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.ServerSocket;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(8080); // создаём сетевой сокет на порт 8080
        System.out.println("Сервер ждет клиента...");
        Socket clientSocket = serverSocket.accept(); // accept() блокирует выполнение потока до тех пор, пока не подключится клиент, а затем возвращает объект Socket
        InputStream inputStream = clientSocket.getInputStream(); // входной поток данных от клента
        OutputStream outputStream = clientSocket.getOutputStream(); // выходной поток данных к клиенту
        System.out.println("Новое соединение: " + clientSocket.getInetAddress().toString()); // вывод IP-адреса клиента
        int request;
        
        while ((request = inputStream.read()) != -1) { // читаем по 1 байту от клиента. Если он разорвёт соединение, вернётся -1 и цикл завершится
            System.out.println("прислал клиент: " + request);
            outputStream.write(++request); // увеличиваем request на 1 и отправляем клиенту
            System.out.println("отправлено клиенту: " + request);
            outputStream.flush(); // flush() выталкивает данные из буфера в сеть, чтобы минимизировать задержку
        }
        System.out.println("клиент отключился");
    }
}
