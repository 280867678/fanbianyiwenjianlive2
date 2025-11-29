package tencent.p105cm;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import tencent.p583s1.outline;

/* renamed from: tencent.cm.c */
/* loaded from: classes.dex */
public class TianMeiFake_StringTools {

    /* renamed from: a */
    public static String[] f6990a = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F"};

    /* renamed from: a */
    public static String m9339a(String str) {
        try {
            return m9338b(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return str;
        }
    }

    /* renamed from: b */
    public static String m9338b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i : bArr) {
            if (i < 0) {
                i += 256;
            }
            stringBuffer.append(f6990a[i / 16] + f6990a[i % 16]);
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m9337c(Integer num) {
        Random random = new Random();
        String str = "";
        for (int i = 0; i < num.intValue(); i++) {
            boolean nextBoolean = random.nextBoolean();
            StringBuilder T = outline.m3646T(str);
            if (nextBoolean) {
                T.append((char) (random.nextInt(26) + 65));
            } else {
                T.append(String.valueOf(random.nextInt(10)));
            }
            str = T.toString();
        }
        return str;
    }
}
