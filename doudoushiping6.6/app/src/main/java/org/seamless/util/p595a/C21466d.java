package org.seamless.util.p595a;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

/* renamed from: org.seamless.util.a.d */
/* loaded from: classes.dex */
public class C21466d {

    /* renamed from: a */
    private static final String f66337a = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";

    /* renamed from: b */
    private static final String f66338b = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    /* renamed from: a */
    private static final int m1333a(byte b) {
        return b & 255;
    }

    /* renamed from: a */
    private static final String m1332a(long j, int i) {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            i--;
            if (i < 0) {
                return stringBuffer.toString();
            }
            stringBuffer.append(f66338b.charAt((int) (63 & j)));
            j >>>= 6;
        }
    }

    /* renamed from: a */
    private static final void m1328a(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = 0;
        }
    }

    /* renamed from: a */
    public static final String m1331a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        Random random = new Random();
        while (stringBuffer.length() < 8) {
            int nextFloat = (int) (random.nextFloat() * 62);
            stringBuffer.append(f66337a.substring(nextFloat, nextFloat + 1));
        }
        return m1329a(str, stringBuffer.toString(), "$1$");
    }

    /* renamed from: a */
    public static final String m1330a(String str, String str2) {
        return m1329a(str, str2, "$1$");
    }

    /* renamed from: a */
    public static final String m1329a(String str, String str2, String str3) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("md5");
            MessageDigest messageDigest2 = MessageDigest.getInstance("md5");
            if (str2.startsWith(str3)) {
                str2 = str2.substring(str3.length());
            }
            if (str2.indexOf(36) != -1) {
                str2 = str2.substring(0, str2.indexOf(36));
            }
            if (str2.length() > 8) {
                str2 = str2.substring(0, 8);
            }
            messageDigest.update(str.getBytes());
            messageDigest.update(str3.getBytes());
            messageDigest.update(str2.getBytes());
            messageDigest2.update(str.getBytes());
            messageDigest2.update(str2.getBytes());
            messageDigest2.update(str.getBytes());
            byte[] digest = messageDigest2.digest();
            int length = str.length();
            while (true) {
                int i = 16;
                if (length <= 0) {
                    break;
                }
                if (length <= 16) {
                    i = length;
                }
                messageDigest.update(digest, 0, i);
                length -= 16;
            }
            m1328a(digest);
            for (int length2 = str.length(); length2 != 0; length2 >>>= 1) {
                if ((length2 & 1) != 0) {
                    messageDigest.update(digest, 0, 1);
                } else {
                    messageDigest.update(str.getBytes(), 0, 1);
                }
            }
            byte[] digest2 = messageDigest.digest();
            for (int i2 = 0; i2 < 1000; i2++) {
                try {
                    MessageDigest messageDigest3 = MessageDigest.getInstance("md5");
                    int i3 = i2 & 1;
                    if (i3 != 0) {
                        messageDigest3.update(str.getBytes());
                    } else {
                        messageDigest3.update(digest2, 0, 16);
                    }
                    if (i2 % 3 != 0) {
                        messageDigest3.update(str2.getBytes());
                    }
                    if (i2 % 7 != 0) {
                        messageDigest3.update(str.getBytes());
                    }
                    if (i3 != 0) {
                        messageDigest3.update(digest2, 0, 16);
                    } else {
                        messageDigest3.update(str.getBytes());
                    }
                    digest2 = messageDigest3.digest();
                } catch (NoSuchAlgorithmException unused) {
                    return null;
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str3);
            stringBuffer.append(str2);
            stringBuffer.append("$");
            stringBuffer.append(m1332a((m1333a(digest2[0]) << 16) | (m1333a(digest2[6]) << 8) | m1333a(digest2[12]), 4));
            stringBuffer.append(m1332a((m1333a(digest2[1]) << 16) | (m1333a(digest2[7]) << 8) | m1333a(digest2[13]), 4));
            stringBuffer.append(m1332a((m1333a(digest2[2]) << 16) | (m1333a(digest2[8]) << 8) | m1333a(digest2[14]), 4));
            stringBuffer.append(m1332a((m1333a(digest2[3]) << 16) | (m1333a(digest2[9]) << 8) | m1333a(digest2[15]), 4));
            stringBuffer.append(m1332a((m1333a(digest2[4]) << 16) | (m1333a(digest2[10]) << 8) | m1333a(digest2[5]), 4));
            stringBuffer.append(m1332a(m1333a(digest2[11]), 2));
            m1328a(digest2);
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e) {
            System.err.println(e);
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m1326b(String str, String str2) {
        return m1327a(str.toCharArray(), str2);
    }

    /* renamed from: a */
    public static boolean m1327a(char[] cArr, String str) {
        String[] split = str.split("\\$");
        if (split.length != 4) {
            return false;
        }
        char[] charArray = str.toCharArray();
        String str2 = new String(cArr);
        String str3 = split[2];
        char[] charArray2 = m1329a(str2, str3, "$" + split[1] + "$").toCharArray();
        if (charArray == null || charArray2 == null) {
            return charArray == charArray2;
        }
        if (charArray.length != charArray2.length) {
            return false;
        }
        boolean z = true;
        for (int i = 0; i < charArray.length && z; i++) {
            z = charArray[i] == charArray2[i];
        }
        return z;
    }
}
