package org.example;


import java.io.*;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;


public class Decoder {

    static byte[] getBytess(InputStream inputStream, BufferedReader scanner) throws IOException {
        byte[] bytesRead;
        if (inputStream != System.in) {
            bytesRead = inputStream.readAllBytes();
            return bytesRead;
        } else {
            return inputStream.readAllBytes();
        }
    }
    public static int StringBinaryToDecimal(String s)
    {
        int ans = 0, i, p = 0;

        // length of String
        int len = s.length();

        // Traversing the String
        for (i = len - 1; i >= 0; i--) {

            if (s.charAt(i) == '1') {
                // Calculating Decimal Number
                ans += Math.pow(2, p);
            }
            // incrementing value of p
            p++;
        }
        return ans;
    }
    public static void Decode(String Stego, String Message,BufferedReader reader) {
        byte[] stegoByte;
        if (!Objects.equals(Stego, "йцукен")) {
            FileInputStream inputStreamStego = null;
            File stegoFile = new File(Stego);
            try {
                inputStreamStego = new FileInputStream(stegoFile);
            } catch (FileNotFoundException e) {
                throw new RuntimeException("Stegocontainer not found");
            }
            try {
                stegoByte = Decoder.getBytess(inputStreamStego,reader);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            InputStream inputStreamStegosec = null;
            inputStreamStegosec = System.in;
            try {
                stegoByte = Decoder.getBytess(inputStreamStegosec,reader);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }

        String[] stegoContainer = new String(stegoByte, StandardCharsets.UTF_8).split("\\r?\\n");

        char[] message= new char[stegoContainer.length];
        int indexlast=0;
        for (int i=0;i<stegoContainer.length;i++) {
            if (stegoContainer[i].endsWith(" ")) {
                indexlast = i;
            }
            }
        stegoContainer[indexlast].substring(0, stegoContainer[indexlast].length() - 1);
        while (indexlast%8!=0)
        {
            indexlast++;
        }
        for (int i = 0; i < indexlast; i++) {
            if (stegoContainer[i].endsWith(" "))
            {
                message[i]='1';
            }
            else {
                message[i] = '0';
            }
        }
        byte[] Bytes = new byte[stegoContainer.length];
        int j=0;
        String temp="";
        for (int i=0;i<indexlast;i++)
        { if (i>0 &&i%8==0) {
            Bytes[j]= (byte)((Integer.parseInt(temp,2)));
            j+=1;
            temp="";
            temp+=message[i];
        }
        else
        {
            temp+=message[i];
        }
        }
        if (temp!="") {
            for (int i = 0; i < 8 - temp.length(); i++) {
                temp += '0';
            }
        }
        Bytes[j]=(byte)((Integer.parseInt(temp,2)));
        j+=1;
        temp="";
        if (!Objects.equals(Message, "йцукен")) {
            FileOutputStream outputStreamMessage = null;
            File messageFile = new File(Message);
            try {
                 outputStreamMessage =  new FileOutputStream(messageFile);
            } catch (FileNotFoundException e) {
                throw new RuntimeException("Message file not found");
            }
            try {
                outputStreamMessage.write(Bytes,0,indexlast/8);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            OutputStream outputStreamMessageSec = null;
            outputStreamMessageSec =  System.out;
            try {
                outputStreamMessageSec.write(Bytes,0,indexlast/8);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }


        }

    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String[] Parts = args;
        int index = 0;
        String Message, Stego;
        Stego = Message  = "йцукен";
        if (Parts.length!=0) {
            if (Objects.equals(Parts[index++], "get-message")) {

                if (Parts.length > 1 && Objects.equals(Parts[index], "-h")) {
                    System.out.println("Ты что не разобрался?\n" +
                            "-m и --message – путь к файлу, куда следует сложить сообщение. Если не указан, то\n" +
                            "сообщение выводится через стандартный поток вывода.\n" +
                            "-s  и  --stego  –  путь по которому лежит стегоконтейнер.  Если не\n" +
                            "указан, то  вводится через стандартный поток вввода.\n");
                } else {
                    if (Parts.length > 1) {
                        if (Objects.equals(Parts[index], "-s") || Objects.equals(Parts[index], "--stego")) {
                            Stego = Parts[++index];
                            index++;
                        }
                        if (Objects.equals(Parts[index], "-m") || Objects.equals(Parts[index], "--message")) {
                            Message = Parts[++index];
                            index++;
                        }


                        Decode(Stego, Message,reader);
                    }
                    else
                    {
                        Decode(Stego, Message,reader);
                    }


                }
            }
        }
    }
}

