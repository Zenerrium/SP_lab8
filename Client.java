import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

class Client {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 8080); // подключаемся к серверу localhost (прямо на устройстве)
        InputStream inputStream = socket.getInputStream(); // входной поток данных от сервера
        OutputStream outputStream = socket.getOutputStream(); // выходной поток данных серверу
        int response = 1;
        outputStream.write(response); // отправляем серверу ответ 1
        System.out.println("отправлено серверу: " + response);
        // ждём ответы от сервера, если он пришлёт 10 и больше, то прерываем цикл
        while ((response = inputStream.read()) != -1) {
            System.out.println("прислал сервер: " + response);
            if (response >= 10) {
                break;
            }
            outputStream.write(response++);
            System.out.println("отправлено серверу: " + response);
            outputStream.flush();
        }
    }
}
