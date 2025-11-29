package cd;

import com.cloudinject.feature.ann.Dex2C;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̗̖̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22357 {

    /* renamed from: ̖̙̖̗̖̗̙  reason: not valid java name and contains not printable characters */
    protected static MessageDigest f67923;

    /* renamed from: ̙̖̖̗̙̗̙  reason: not valid java name and contains not printable characters */
    protected static char[] f67924 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    static {
        f67923 = null;
        try {
            f67923 = MessageDigest.getInstance(CryptoBox.decrypt("E30A7369F5C5E56B"));
        } catch (NoSuchAlgorithmException e) {
            System.err.println(C22357.class.getName() + CryptoBox.decrypt("AE86BAA1829D60CDF3BC75A83A3C794D098AC32A3BC0F29D8038252F52DC412366D0DA38EB1E93850B3FA26DA2FF871906E622A4CAEB6C60"));
            e.printStackTrace();
        }
    }

    /* renamed from: ̗̗ */
    public static String m69634(File file) throws IOException {
        f67923.update(new FileInputStream(file).getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length()));
        return m69638(f67923.digest());
    }

    /* renamed from: ̗̗̗̗  reason: not valid java name and contains not printable characters */
    public static String m72639(String str) {
        return m69635(str.getBytes());
    }

    /* renamed from: ̗̖ */
    public static String m69635(byte[] bArr) {
        f67923.update(bArr);
        return m69638(f67923.digest());
    }

    /* renamed from: ̖̙ */
    private static String m69638(byte[] bArr) {
        return m69636(bArr, 0, bArr.length);
    }

    /* renamed from: ̗ */
    private static String m69636(byte[] bArr, int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer(i2 * 2);
        int i3 = i2 + i;
        while (i < i3) {
            m69637(bArr[i], stringBuffer);
            i++;
        }
        return stringBuffer.toString();
    }

    /* renamed from: ̗ */
    private static void m69637(byte b, StringBuffer stringBuffer) {
        char[] cArr = f67924;
        char c = cArr[(b & 240) >> 4];
        char c2 = cArr[b & C16075n.f50006m];
        stringBuffer.append(c);
        stringBuffer.append(c2);
    }

    /* renamed from: ̙̙ */
    public static boolean m69633(String str, String str2) {
        return m72639(str).equals(str2);
    }
}
