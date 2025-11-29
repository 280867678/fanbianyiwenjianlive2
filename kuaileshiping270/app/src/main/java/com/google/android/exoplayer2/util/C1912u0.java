package com.google.android.exoplayer2.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: com.google.android.exoplayer2.util.u0 */
/* loaded from: classes3.dex */
public class C1912u0 {

    /* renamed from: com.google.android.exoplayer2.util.u0$OooO00o */
    /* loaded from: classes3.dex */
    public static class OooO00o {
        public static final char[] OooO00o = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();

        public static int OooO00o(char c) {
            int i;
            if (c >= 'A' && c <= 'Z') {
                return c - 'A';
            }
            if (c >= 'a' && c <= 'z') {
                i = c - 'a';
            } else if (c >= '0' && c <= '9') {
                i = (c - '0') + 26;
            } else if (c == '+') {
                return 62;
            } else {
                if (c == '/') {
                    return 63;
                }
                if (c == '=') {
                    return 0;
                }
                throw new RuntimeException("unexpected code: " + c);
            }
            return i + 26;
        }

        public static void OooO0O0(String str, OutputStream outputStream) throws IOException {
            int length = str.length();
            int i = 0;
            while (true) {
                if (i < length && str.charAt(i) <= ' ') {
                    i++;
                } else if (i != length) {
                    int i2 = i + 2;
                    int i3 = i + 3;
                    int OooO00o2 = (OooO00o(str.charAt(i)) << 18) + (OooO00o(str.charAt(i + 1)) << 12) + (OooO00o(str.charAt(i2)) << 6) + OooO00o(str.charAt(i3));
                    outputStream.write((OooO00o2 >> 16) & 255);
                    if (str.charAt(i2) != '=') {
                        outputStream.write((OooO00o2 >> 8) & 255);
                        if (str.charAt(i3) != '=') {
                            outputStream.write(OooO00o2 & 255);
                            i += 4;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        public static byte[] OooO0OO(String str) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                OooO0O0(str, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    PrintStream printStream = System.err;
                    printStream.println("Error while decoding BASE64: " + e.toString());
                }
                return byteArray;
            } catch (IOException unused) {
                throw new RuntimeException();
            }
        }

        public static String OooO0Oo(byte[] bArr) {
            int length = bArr.length;
            StringBuilder sb = new StringBuilder((bArr.length * 3) / 2);
            int i = length - 3;
            int i2 = 0;
            int i3 = 0;
            while (i2 <= i) {
                int i4 = ((bArr[i2] & 255) << 16) | ((bArr[i2 + 1] & 255) << 8) | (bArr[i2 + 2] & 255);
                char[] cArr = OooO00o;
                sb.append(cArr[(i4 >> 18) & 63]);
                sb.append(cArr[(i4 >> 12) & 63]);
                sb.append(cArr[(i4 >> 6) & 63]);
                sb.append(cArr[i4 & 63]);
                i2 += 3;
                i3++;
                if (i3 >= 14) {
                    sb.append(" ");
                }
            }
            if (i2 == length - 2) {
                int i5 = ((bArr[i2] & 255) << 16) | ((bArr[i2 + 1] & 255) << 8);
                char[] cArr2 = OooO00o;
                sb.append(cArr2[(i5 >> 18) & 63]);
                sb.append(cArr2[(i5 >> 12) & 63]);
                sb.append(cArr2[(i5 >> 6) & 63]);
                sb.append(FlacStreamMetadata.SEPARATOR);
            } else if (i2 == length - 1) {
                int i6 = (bArr[i2] & 255) << 16;
                char[] cArr3 = OooO00o;
                sb.append(cArr3[(i6 >> 18) & 63]);
                sb.append(cArr3[(i6 >> 12) & 63]);
                sb.append("==");
            }
            return sb.toString();
        }
    }

    public static String OooO00o(String str, String str2, String str3) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("desede").generateSecret(new DESedeKeySpec(str2.getBytes()));
        Cipher cipher = Cipher.getInstance("desede/CBC/PKCS5Padding");
        cipher.init(2, generateSecret, new IvParameterSpec(str3.getBytes()));
        return new String(cipher.doFinal(OooO00o.OooO0OO(str)));
    }

    public static String OooO0O0(String str) {
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(2, C1343e1.OooO00o("MIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQCr8gY0JkWAhb9yGk40EMArbU906QnQiQvTP+lQiwvnLuIavW0im8dsg/crnydb2grds0L0/GK3n75mA6OH/jTwz3+tqku3QJHqfuR1vTAkjJXTQjwtUBTcTbp9Iv2FGTZXIcmJiXY+2x9uXjhLr1qCXeewVj6tf/vuLHkOz0rUEbeRLrlmYTIuyXkbCGrrUcHQ7Qllu1Es6Ya6V0gb1XVfASIztFte8CXijq1N+gGIYE3+5qEmb4vvZvzrtLUsDY0MHz220Gdb7SH3iRYSRGZE+OeMBiNlfuJwY6Fcksisr25wPt51hhhDA1j/pVTkxuSwzy0F7B2nL8VWGW0gZTxvAgMBAAECggEAb9Edfa5hxlm0DUTUFIHMJrGYWWPu8QEegotuc+VooTfY7CDBpx79CjGrfF+sncvnAxO/eEfk/prQm9DD+P00emHGGy7CvHIuMfvBIFwewbX2/QJ21dTdLAMUQqqNiY/Cydj8EgglsGyZPRHitD1ds6fTstXzPqsbL2EWfK4LcGrgOTXr/316DDC98dAqOp0QZK8e0lJx0VQnQcq44D5g6iDCr0B7PZW339O5rmZJxcirAACARCouPRug71fXTjkbyngj42f+GWZRIBarYcglqrfuwrOGHq/virx3yqhpAyLQ5OZMLbMEZncfHHBDvYv4poWz0pcEXxJDHzYxoJ8doQKBgQDUrkCRrmUGRO1BHc6WYiGkeBtgnaA9xhB46GsjCsy7XWnXwb2a3ClWjuMtF425MO+Fu/Aa37jjnnV3DQyERCFUNMrqrsBeBDPqBgMs597J5YbGqf0g4lbzynCJ9E7usrV2cTOviopt5HF5DfxsrPiGNSCsBlKMlIsAHmmRnxlY/wKBgQDO97mC1ohGW2gGKoo0rLQwrZUlCKiFXlGKAMlzt/cNy/oezmyWtChzw2WrdczKlzSEq4fioy2ZlgPx/BXQzFZicjZ8ov6T9QlpNUMSQTszZPTU42QYvezg/a778ym68tLPkRoJkv7fW5NJ9YUU/j7cj58vSZLPMx/GTtKpSkIskQKBgAlrupJ5biIr9XJ39om0yRa290d9U/bIijxA11YTCWSXS7Px8gslC3O5GpkJvQ5h+4op/AXEuTTj9QIUAuTs+6j2ObLRkNXZS89m+scHclfxIdo093B4di+QXRHPT5vFMMKRWx/AfEdH4jrhgrfxpYSUX+Ee2pM9lTapIjYAHShTAoGAfgCNPV2Uq5jclNxzNaxrKzOSmHBUAJYyeB0QiFXYn9quFPFBZOKbuhacoC1gl3pEq/yuBsmnaljNYBZDxdGRSfAUwf6NlNBagWW+xq9V9m0hLTae6v096KApVxRsNHe+5kWFn4yRhLQA0Mcb1XMQHEGH/UcCjQin8JhuYkhmTzECgYAa6+ahfTg0HwSRpfkQjBv1V43CuDnOTZZTIK40sc80MzonRiYkgyN9jojsk1u7nGv5WVv1RXWDAp/L88uRku5+ubycwv0DTR9V6QV52FU51nl+BudnvkuwMD0EBJqZ2fyZhjDZAggPcZxZLzKwV59qrphnloM/evGVsep2TXP62A=="));
            return new String(cipher.doFinal(C2021x0.OooO00o(str)));
        } catch (Exception unused) {
            return "";
        }
    }

    public static String OooO0OO(String str, String str2, String str3) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("desede").generateSecret(new DESedeKeySpec(str2.getBytes()));
        Cipher cipher = Cipher.getInstance("desede/CBC/PKCS5Padding");
        cipher.init(1, generateSecret, new IvParameterSpec(str3.getBytes()));
        return OooO00o.OooO0Oo(cipher.doFinal(str.getBytes()));
    }

    public static String OooO0Oo(String str) {
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, C1343e1.OooO0O0("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0PWXCb0IDEQcA+wHBJn3HQlUOO3E2cpgnuy8VWwxgF0COZomCrFu7GiNVG1TG0AumphKJBCUmKL2xp6RSQH5Pa8A6MAMlg170Q+rV+NQN4Z38+uNIiqtMsmDu0qdO5QnKb0kgaxj6ZlG7dsALQ+n825xLfjZqZf1x9loCNmh2ZyLLdKLUuzEeIUaatjtm1ck4hVzD+esckKRyHWWszr2Ucc1wXEVfZyQwtc0eVUMSbUp1vBkWl5p95Ob6Yr41+y3vEj5d+Ph1LBb9QkVlwCAxVpTPdlDDRZ7ufIMn4Xg5FVkrACsIwCTx7zayCxYhfoj2MWTFnJYVyfYeGPGYk3W1wIDAQAB"));
            return C2021x0.OooO0OO(cipher.doFinal(str.getBytes()));
        } catch (Exception unused) {
            return "";
        }
    }
}
