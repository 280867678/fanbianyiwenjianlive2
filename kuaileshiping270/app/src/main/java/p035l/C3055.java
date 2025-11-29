package p035l;

import android.content.Context;
import cc.binmt.signature.Hook;
import java.io.File;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.Calendar;
import java.util.Iterator;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.ۦۛ۟  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3055 {

    /* renamed from: ۗۢۤ  reason: not valid java name and contains not printable characters */
    public static boolean f2277 = true;

    /* renamed from: ۖۙۡ  reason: not valid java name and contains not printable characters */
    public static byte[] m1240() {
        return Hook.getData();
    }

    /* renamed from: ۗۢۡ  reason: not valid java name and contains not printable characters */
    public static boolean m1241(Object obj, Object obj2) {
        return ((String) obj).matches((String) obj2);
    }

    /* renamed from: ۗۢۤ  reason: not valid java name and contains not printable characters */
    public static boolean m1242() {
        return false;
    }

    /* renamed from: ۘۤۗ  reason: not valid java name and contains not printable characters */
    public static String m1243(Object obj) {
        return ((Context) obj).getPackageResourcePath();
    }

    /* renamed from: ۙۗۜ  reason: not valid java name and contains not printable characters */
    public static Certificate m1244(Object obj, Object obj2) {
        return ((CertificateFactory) obj).generateCertificate((InputStream) obj2);
    }

    /* renamed from: ۚۗۙ  reason: not valid java name and contains not printable characters */
    public static void m1245(Object obj) {
        ((Throwable) obj).printStackTrace();
    }

    /* renamed from: ۚۘۨ  reason: not valid java name and contains not printable characters */
    public static boolean m1246(Object obj) {
        return ((File) obj).delete();
    }

    /* renamed from: ۚ۠ۥ  reason: not valid java name and contains not printable characters */
    public static boolean m1247(Object obj) {
        return ((Iterator) obj).hasNext();
    }

    /* renamed from: ۛۤۦ  reason: not valid java name and contains not printable characters */
    public static void m1248(Object obj) {
        System.loadLibrary((String) obj);
    }

    /* renamed from: ۡ۫ۘ  reason: not valid java name and contains not printable characters */
    public static int m1249(byte[] bArr, int i) {
        return bArr[i] & 255;
    }

    /* renamed from: ۤۖۘ  reason: not valid java name and contains not printable characters */
    public static String m1250(Object obj) {
        short[] sArr = (short[]) obj;
        int length = sArr.length;
        char[] cArr = new char[length];
        do {
            int i = length - 1;
            cArr[i] = (char) (sArr[i] ^ (-28));
            if (i == 0) {
                break;
            }
            int i2 = i - 1;
            cArr[i2] = (char) (sArr[i2] ^ (-20));
            if (i2 == 0) {
                break;
            }
            length = i2 - 1;
            cArr[length] = (char) (sArr[length] ^ 102);
        } while (length != 0);
        return new String(cArr);
    }

    /* renamed from: ۥ۟ۡ  reason: contains not printable characters */
    public static File m1251(Object obj) {
        return ((Context) obj).getCacheDir();
    }

    /* renamed from: ۥۥۖ  reason: contains not printable characters */
    public static long m1252(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(1);
        if (i < 1980) {
            return 2162688L;
        }
        return (calendar.get(13) >> 1) | ((i - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5);
    }

    /* renamed from: ۧۛ۫  reason: not valid java name and contains not printable characters */
    public static int m1253(byte[] bArr, int i) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    /* renamed from: ۨ۟ۙ  reason: not valid java name and contains not printable characters */
    public static int m1254(byte[] bArr, int i) {
        return ((((bArr[i + 3] & 255) << 8) | (bArr[i + 2] & 255)) << 16) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8);
    }

    /* renamed from: ۬ۦۤ  reason: not valid java name and contains not printable characters */
    public static void m1255(Object obj, Object obj2) {
        Hook.hookOpen((String) obj, (String) obj2);
    }

    /* renamed from: ۬۫ۗ  reason: not valid java name and contains not printable characters */
    public static long m1256(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((int) ((j >> 25) & 127)) + 1980);
        calendar.set(2, ((int) ((j >> 21) & 15)) - 1);
        calendar.set(5, ((int) (j >> 16)) & 31);
        calendar.set(11, ((int) (j >> 11)) & 31);
        calendar.set(12, ((int) (j >> 5)) & 63);
        calendar.set(13, ((int) (j << 1)) & 62);
        return calendar.getTime().getTime();
    }
}
