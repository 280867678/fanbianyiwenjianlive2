package p063c.p089d.p090a.p093l;

import com.p380uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: c.d.a.l.q */
/* loaded from: classes.dex */
public class C1472q {

    /* renamed from: a */
    private static final String[] f6871a = {"0", SdkVersion.MINI_VERSION, "2", "3", "4", "5", "6", "7", "8", "9", C6475am.f26180av, "b", C6475am.f26138aF, "d", "e", "f"};

    /* renamed from: b */
    private static MessageDigest f6872b;

    static {
        f6872b = null;
        try {
            f6872b = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            C1459g.m20685c("", "MD5 messagedigest初始化失败: " + e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r3 = r3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m20640a(byte b) {
        int i;
        if (b < 0) {
            i = b + LogType.UNEXP;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArr = f6871a;
        sb.append(strArr[i / 16]);
        sb.append(strArr[i % 16]);
        return sb.toString();
    }

    /* renamed from: b */
    public static String m20639b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(m20640a(b));
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m20638c(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* renamed from: d */
    public static String m20637d(String str) {
        try {
            return m20639b(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return str;
        }
    }

    /* renamed from: e */
    public static String m20636e(File file) {
        if (!file.isFile()) {
            return null;
        }
        byte[] bArr = new byte[1024];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int read = fileInputStream.read(bArr, 0, 1024);
                if (read == -1) {
                    fileInputStream.close();
                    return m20638c(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
