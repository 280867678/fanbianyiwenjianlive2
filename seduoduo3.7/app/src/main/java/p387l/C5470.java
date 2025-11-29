package p387l;

import android.content.Context;
import java.io.DataInput;
import java.io.File;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Iterator;

/* renamed from: l.ۢ۠۬  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C5470 {

    /* renamed from: ۠ۤۛ  reason: not valid java name and contains not printable characters */
    public static boolean f44746 = true;

    /* renamed from: ۖۛ۫  reason: not valid java name and contains not printable characters */
    public static Object m42846(Object obj) {
        return ((Iterator) obj).next();
    }

    /* renamed from: ۗۙۘ  reason: not valid java name and contains not printable characters */
    public static File[] m42847(Object obj) {
        return ((File) obj).listFiles();
    }

    /* renamed from: ۙۥ۫  reason: not valid java name and contains not printable characters */
    public static int m42848(Object obj) {
        return ((InputStream) obj).available();
    }

    /* renamed from: ۙۦۖ  reason: not valid java name and contains not printable characters */
    public static boolean m42849(Object obj, Object obj2) {
        return ((String) obj).endsWith((String) obj2);
    }

    /* renamed from: ۚۦۚ  reason: not valid java name and contains not printable characters */
    public static void m42850(Object obj, Object obj2) {
        ((PrintStream) obj).println((String) obj2);
    }

    /* renamed from: ۛ۫ۖ  reason: not valid java name and contains not printable characters */
    public static String m42851(Object obj) {
        short[] sArr = (short[]) obj;
        int length = sArr.length;
        char[] cArr = new char[length];
        do {
            length--;
            cArr[length] = (char) (sArr[length] ^ (-98));
        } while (length != 0);
        return new String(cArr);
    }

    /* renamed from: ۜۗۜ  reason: not valid java name and contains not printable characters */
    public static String m42852(Object obj) {
        return obj.toString();
    }

    /* renamed from: ۠ۗۜ  reason: not valid java name and contains not printable characters */
    public static AbstractC5474 m42853(File file, String str) {
        return new C5480(new C5479(file, str));
    }

    /* renamed from: ۠ۤۛ  reason: not valid java name and contains not printable characters */
    public static boolean m42854() {
        return false;
    }

    /* renamed from: ۠ۧۥ  reason: not valid java name and contains not printable characters */
    public static StringBuilder m42855(Object obj, long j) {
        return ((StringBuilder) obj).append(j);
    }

    /* renamed from: ۠۬ۘ  reason: not valid java name and contains not printable characters */
    public static Object m42856(Object obj, Object obj2) {
        return ((Field) obj).get(obj2);
    }

    /* renamed from: ۤۘۙ  reason: not valid java name and contains not printable characters */
    public static Class m42857(Object obj, boolean z, Object obj2) {
        return Class.forName((String) obj, z, (ClassLoader) obj2);
    }

    /* renamed from: ۤۘ۬  reason: not valid java name and contains not printable characters */
    public static String m42858(Object obj) {
        return ((Context) obj).getPackageName();
    }

    /* renamed from: ۤ۠ۜ  reason: not valid java name and contains not printable characters */
    public static void m42859(Object obj, boolean z) {
        ((AccessibleObject) obj).setAccessible(z);
    }

    /* renamed from: ۥ۠ۗ  reason: contains not printable characters */
    public static String m42860(int i) {
        return Integer.toHexString(i);
    }

    /* renamed from: ۧۡۦ  reason: not valid java name and contains not printable characters */
    public static void m42861(Object obj, Object obj2) {
        ((DataInput) obj).readFully((byte[]) obj2);
    }

    /* renamed from: ۬ۡۧ  reason: not valid java name and contains not printable characters */
    public static boolean m42862(Object obj) {
        return ((File) obj).isDirectory();
    }
}
