/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package toy_rsa_project;

import java.math.BigInteger;

public class Toy_RSA_Project {

    public static void main(String[] args) {
        
        //1.بداية تشغيل البرنامج
        
        System.out.println("=== بدء تنفيذ خوارزمية RSA المبسطة (Toy RSA) ===");
        
        //2.أختيار عددين أوليين
        int p = 61;
        int q = 53;
        
        // 3.حساب دالة أويلر
        int n = p * q;
        int phi = (p - 1) * (q - 1);
        
        // 4.أختيار المفتاح العام
        int e = 17;
        
        //5.أختيار المفتاح الخاص
        BigInteger E = BigInteger.valueOf(e);
        BigInteger PHI = BigInteger.valueOf(phi);
        int d = E.modInverse(PHI).intValue();
        
        //6. تحديد الرسالة الأصلية
        int m = (int) 'A';
        
        //7.تشفير الرسالة
        int C = BigInteger.valueOf(m)
                .modPow(BigInteger.valueOf(e),
                      BigInteger.valueOf(n)).intValue();
        
        //8.فك تشفير الرسالة
        int recovered = BigInteger.valueOf(C)
                .modPow(BigInteger.valueOf(d),
                      BigInteger.valueOf(n)).intValue();
        
        //9.عرض المفاتيح
        System.out.println("\n=== نتائج توليد المفاتيح (Key Generation) ===");
        System.out.println("p = " + p);
        System.out.println("q = " + q);
        System.out.println("n = p * q = " + n);
        System.out.println("phi(n) = " + phi);
        System.out.println("Public Key (المفتاح العام e, n) = (" + e + ", " + n + ")");
        System.out.println("Private Key (المفتاح الخاص d, n) = (" + d + ", " + n + ")");
        
        //10.عرض نتائج التشفير وفك الشفير
        System.out.println("\n=== نتائج التشفير وفك التشفير (Encryption & Decryption) ===");
        System.out.println("Original Message = " + m);
        System.out.println("Encrypted Message = " + C);
        System.out.println("Decrypted Message = " + recovered);
        System.out.println("Recovered Character = " + (char) recovered);
        
        //11.التحقق من صحة النتائج
        System.out.println("\n=== التحقق من صحة الخوارزمية ===");
        System.out.println("Successful (هل التطابق ناجح؟) = " + (m == recovered));
    }
}
