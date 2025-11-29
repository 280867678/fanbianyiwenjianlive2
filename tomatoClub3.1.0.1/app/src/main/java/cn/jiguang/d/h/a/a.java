package cn.jiguang.d.h.a;

import android.support.v4.view.ViewCompat;
import android.util.Base64;
import cn.jiguang.d.a.d;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class a {
    private static String a = "";
    private static int b;

    public static String a() {
        return a(c());
    }

    public static String a(long j) {
        long j2;
        long j3;
        switch (((int) j) % 10) {
            case 1:
                j2 = 5 * j;
                j3 = 88;
                break;
            case 2:
                j2 = 23 * j;
                j3 = 15;
                break;
            case 3:
                j2 = 3 * j;
                j3 = 73;
                break;
            case 4:
                j2 = 13 * j;
                j3 = 96;
                break;
            case 5:
                j2 = 17 * j;
                j3 = 49;
                break;
            case 6:
                j2 = 7 * j;
                j3 = 68;
                break;
            case 7:
                j2 = 31 * j;
                j3 = 39;
                break;
            case 8:
                j2 = 29 * j;
                j3 = 41;
                break;
            case 9:
                j2 = 37 * j;
                j3 = 91;
                break;
            default:
                j2 = 8 * j;
                j3 = 74;
                break;
        }
        long j4 = j2 + (j % j3);
        return cn.jiguang.g.a.a("JCKP" + String.valueOf(j4));
    }

    public static String a(String str) {
        try {
            byte[] c = c("DFA84B10B7ACDD25", "ASCII");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, new SecretKeySpec(c, "AES"), a(c));
            return Base64.encodeToString(cipher.doFinal(str.getBytes()), 2);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String a(String str, String str2) {
        if (str2 == null) {
            return null;
        }
        try {
            if (str2.length() != 16) {
                return null;
            }
            byte[] c = c(str2, "ASCII");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(c, "AES"), a(c));
            return new String(cipher.doFinal(Base64.decode(str, 2)));
        } catch (Exception unused) {
            return null;
        }
    }

    private static IvParameterSpec a(byte[] bArr) {
        try {
            return (IvParameterSpec) cn.jiguang.f.a.a(IvParameterSpec.class, new Object[]{bArr}, new Class[]{byte[].class});
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void a(int i) {
        b = i;
    }

    public static byte[] a(String str, byte[] bArr) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(c(str, "utf-8"), "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
        cipher.init(1, secretKeySpec);
        return cipher.doFinal(bArr);
    }

    public static byte[] a(byte[] bArr, int i) {
        String str;
        long j;
        int length = bArr.length - 24;
        byte[] bArr2 = new byte[24];
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, 24);
        System.arraycopy(bArr, 24, bArr3, 0, length);
        byte[] bArr4 = null;
        try {
            if (i == 1) {
                j = d.c(null);
            } else if (i == 0) {
                j = b;
            } else {
                str = "";
                byte[] a2 = a(str, bArr3);
                int length2 = a2.length + 24;
                bArr4 = new byte[length2];
                System.arraycopy(bArr2, 0, bArr4, 0, 24);
                System.arraycopy(a2, 0, bArr4, 24, a2.length);
                bArr4[0] = (byte) ((length2 >>> 8) & 255);
                bArr4[1] = (byte) (length2 & 255);
                bArr4[0] = (byte) (bArr4[0] | 128);
                return bArr4;
            }
            byte[] a22 = a(str, bArr3);
            int length22 = a22.length + 24;
            bArr4 = new byte[length22];
            System.arraycopy(bArr2, 0, bArr4, 0, 24);
            System.arraycopy(a22, 0, bArr4, 24, a22.length);
            bArr4[0] = (byte) ((length22 >>> 8) & 255);
            bArr4[1] = (byte) (length22 & 255);
            bArr4[0] = (byte) (bArr4[0] | 128);
            return bArr4;
        } catch (Exception e) {
            e.printStackTrace();
            return bArr4;
        }
        str = b(j);
    }

    public static byte[] a(byte[] bArr, String str, String str2) {
        if (str == null) {
            return null;
        }
        byte[] c = c(str, "utf-8");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, new SecretKeySpec(c, "AES"), a(str2.getBytes("utf-8")));
        return cipher.doFinal(bArr);
    }

    public static String b() {
        return a;
    }

    private static String b(long j) {
        long j2;
        long j3;
        String valueOf = String.valueOf(j);
        int length = valueOf.length();
        if (length >= 2) {
            valueOf = valueOf.substring(length - 2, length);
        }
        switch (Integer.parseInt(valueOf) % 10) {
            case 1:
                j2 = 5 * j;
                j3 = 88;
                break;
            case 2:
                j2 = 23 * j;
                j3 = 15;
                break;
            case 3:
                j2 = 3 * j;
                j3 = 73;
                break;
            case 4:
                j2 = 13 * j;
                j3 = 96;
                break;
            case 5:
                j2 = 17 * j;
                j3 = 49;
                break;
            case 6:
                j2 = 7 * j;
                j3 = 68;
                break;
            case 7:
                j2 = 31 * j;
                j3 = 39;
                break;
            case 8:
                j2 = 29 * j;
                j3 = 41;
                break;
            case 9:
                j2 = 37 * j;
                j3 = 91;
                break;
            default:
                j2 = 8 * j;
                j3 = 74;
                break;
        }
        long j4 = j2 + (j % j3);
        String a2 = cn.jiguang.g.a.a("JCKP" + String.valueOf(j4));
        a = a2;
        return a2;
    }

    public static String b(String str, String str2) {
        try {
            return a(str, "DFA84B10B7ACDD25");
        } catch (Exception unused) {
            return str2;
        }
    }

    public static byte[] b(String str, byte[] bArr) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(c(str, "utf-8"), "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
        cipher.init(2, secretKeySpec);
        return cipher.doFinal(bArr);
    }

    public static int c() {
        return Math.abs(new SecureRandom().nextInt()) & ViewCompat.MEASURED_SIZE_MASK;
    }

    private static byte[] c(String str, String str2) {
        byte[] bArr = new byte[str.length()];
        byte[] bytes = str.substring(0, str.length() / 2).getBytes(str2);
        byte[] bytes2 = str.substring(str.length() / 2).getBytes(str2);
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
        return bArr;
    }
}
