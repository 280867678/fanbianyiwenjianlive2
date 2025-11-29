package p063c.p089d.p090a.p093l;

import com.p381uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: c.d.a.l.q */
/* loaded from: classes.dex */
public class C1454q {

    /* renamed from: a */
    private static final String[] f6865a = {"0", SdkVersion.MINI_VERSION, "2", "3", "4", "5", "6", "7", "8", "9", C6448am.f24019av, "b", C6448am.f23977aF, "d", "e", "f"};

    /* renamed from: b */
    private static MessageDigest f6866b;

    static {
        f6866b = null;
        try {
            f6866b = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            C1441g.m7355c("", "MD5 messagedigest初始化失败: " + e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r3 = r3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m7405a(byte b) {
        int i;
        if (b < 0) {
            i = b + LogType.UNEXP;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArr = f6865a;
        sb.append(strArr[i / 16]);
        sb.append(strArr[i % 16]);
        return sb.toString();
    }

    /* renamed from: b */
    public static String m7406b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(m7405a(b));
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m7407c(byte[] bArr) {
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
    public static String m7408d(String str) {
        try {
            return m7406b(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return str;
        }
    }

    /* renamed from: e */
    public static String m7409e(File file) {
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
                    return m7407c(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
