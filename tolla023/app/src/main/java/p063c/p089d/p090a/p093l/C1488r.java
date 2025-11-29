package p063c.p089d.p090a.p093l;

import com.p385uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: c.d.a.l.r */
/* loaded from: classes.dex */
public class C1488r {

    /* renamed from: a */
    private static final String[] f6878a = {"0", SdkVersion.MINI_VERSION, "2", "3", "4", "5", "6", "7", "8", "9", C6817am.f26938av, "b", C6817am.f26896aF, "d", "e", "f"};

    /* renamed from: b */
    private static MessageDigest f6879b;

    static {
        f6879b = null;
        try {
            f6879b = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            C1474g.m21706c("", "MD5 messagedigest初始化失败: " + e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r3 = r3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m21654a(byte b) {
        int i;
        if (b < 0) {
            i = b + LogType.UNEXP;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArr = f6878a;
        sb.append(strArr[i / 16]);
        sb.append(strArr[i % 16]);
        return sb.toString();
    }

    /* renamed from: b */
    public static String m21653b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(m21654a(b));
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m21652c(byte[] bArr) {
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
    public static String m21651d(String str) {
        try {
            return m21653b(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return str;
        }
    }

    /* renamed from: e */
    public static String m21650e(File file) {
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
                    return m21652c(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
