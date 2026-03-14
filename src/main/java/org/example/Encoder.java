package org.example;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static java.nio.charset.StandardCharsets.UTF_8;


public class Encoder {
    static byte[] getBytess(InputStream inputStream, BufferedReader scanner) throws IOException {
        byte[] bytesRead;
        if (inputStream !=System.in) {
            bytesRead = inputStream.readAllBytes();
            return bytesRead;
        }
        else
        {
            return inputStream.readAllBytes();
        }
    }
    public static String getBinary(byte[] bytes) {
        StringBuilder res= new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            res.append(String.format("%8s", Integer.toBinaryString((bytes[i]) & 0xFF)).replace(' ', '0'));
        }
        return res.toString();
    }


    public static void Encode(String Message, String Stego, String Container, BufferedReader scanner) throws IOException {
        if (Objects.equals(Container, "йцукен")) {
            throw new RuntimeException("Container file not found");
        }
        InputStream inputStreamMessage = null;
        if (!Objects.equals(Message, "йцукен")) {
            File messageFile = new File(Message);
            try {
                inputStreamMessage = new FileInputStream(messageFile);
            } catch (FileNotFoundException e) {
                throw new RuntimeException("Message file not found");
            }
        } else {
            inputStreamMessage =  System.in;

        }
        byte[] messageByte = getBytess(inputStreamMessage,scanner);
        String messageString=getBinary(messageByte);
        File containerFile = new File(Container);
        FileInputStream inputStreamContainer = null;
        try {
            inputStreamContainer = new FileInputStream(containerFile);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Container file not found");
        }
        byte[] containerByte = getBytess(inputStreamContainer,scanner);
        String [] container= new String(containerByte, UTF_8).split("\\r?\\n");
        for (int m=0;m<container.length;m++)
        {
            while (container[m].endsWith(" "))
            {
                container[m]=container[m].substring(0, container[m].length()-1);
            }
        }
        if (!Objects.equals(Stego, "йцукен")) {
            File stegoFile = new File(Stego);
            FileWriter outputStreamStego = null;
            try {
                outputStreamStego = new FileWriter(stegoFile);

            } catch (FileNotFoundException e) {

                throw new RuntimeException("Stegocontainer not found");
            }
            char[] messageChar=messageString.toCharArray();
            if (container.length< messageChar.length)
            {
                throw new RuntimeException("Too small container for message");
            }
            for (int i=0;i< container.length;i++) {
                if (i<messageChar.length) {
                    if (messageChar[i] == '1') {
                        outputStreamStego.write(container[i] + " \n");
                    } else {
                        outputStreamStego.write(container[i] + "\n");
                    }
                }
                else if  (i==messageChar.length)
                {
                    outputStreamStego.write(container[i] + " \n");
                }
                else
                {
                    outputStreamStego.write(container[i] + "\n");
                }
            }

            outputStreamStego.close();
        } else {
            PrintStream outputStreamStego = new PrintStream(System.out,false,  UTF_8);
            char[] messageChar=messageString.toCharArray();
            if (container.length< messageChar.length)
            {
                throw new RuntimeException("Too small container for message");
            }
            for (int i=0;i< container.length;i++) {
                if (i<messageChar.length) {
                    if (messageChar[i] == '1') {
                        outputStreamStego.printf("%s \n", container[i]);
                    } else {
                        outputStreamStego.printf("%s\n", container[i]);
                    }
                }
                else if  (i==messageChar.length) {
                    outputStreamStego.printf("%s \n", container[i]);
                }
                else
                {
                    outputStreamStego.printf("%s\n", container[i]);
                }
            }

        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String[] Parts =args;
        int index = 0;
        String Message, Stego, Container;
        Stego = Message = Container = "йцукен";
        String Peleng = "йцукен";
        if (Objects.equals(Parts[index++], "put-message")) {
            if (Objects.equals(Parts[index], "-h")) {
                System.out.println("Ты что не разобрался?\n" +
                        "-m и --message – путь к файлу, содержащему сообщение. Если не указан, то\n" +
                        "сообщение передаётся через стандартный поток ввода.\n" +
                        "-s  и  --stego  –  путь по которому нужно записать  стегоконтейнер,  Если не\n" +
                        "указан, то результат выводится в стандартный поток вывода.\n" +
                        "-c и --container – путь к файлу-контейнеру. Обязательный параметр!");
            } else {
                if (Objects.equals(Parts[index], "-m")||Objects.equals(Parts[index], "--message")) {
                    Message = Parts[++index];
                    index++;
                }
                if (Objects.equals(Parts[index], "-s")|| Objects.equals(Parts[index], "--stego")) {
                    Stego = Parts[++index];
                    index++;
                }
                if (Objects.equals(Parts[index], "-c")||Objects.equals(Parts[index], "--container")) {
                    Container = Parts[++index];
                    index++;
                }
                if (Container.equals(Peleng)) {
                    System.out.println("System error. Shutdown Kernel");
                } else {
                    try {
                        Encode(Message, Stego, Container,reader);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }
}







