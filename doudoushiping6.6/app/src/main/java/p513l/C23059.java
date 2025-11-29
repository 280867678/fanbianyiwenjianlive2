package p513l;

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
public class C23059 {

    /* renamed from: ۠ۤۛ  reason: not valid java name and contains not printable characters */
    public static boolean f69846 = true;

    /* renamed from: ۖۛ۫  reason: not valid java name and contains not printable characters */
    public static Object m73651(Object obj) {
        return ((Iterator) obj).next();
    }

    /* renamed from: ۗۙۘ  reason: not valid java name and contains not printable characters */
    public static File[] m73652(Object obj) {
        return ((File) obj).listFiles();
    }

    /* renamed from: ۙۥ۫  reason: not valid java name and contains not printable characters */
    public static int m73653(Object obj) {
        return ((InputStream) obj).available();
    }

    /* renamed from: ۙۦۖ  reason: not valid java name and contains not printable characters */
    public static boolean m73654(Object obj, Object obj2) {
        return ((String) obj).endsWith((String) obj2);
    }

    /* renamed from: ۚۦۚ  reason: not valid java name and contains not printable characters */
    public static void m73655(Object obj, Object obj2) {
        ((PrintStream) obj).println((String) obj2);
    }

    /* renamed from: ۛ۫ۖ  reason: not valid java name and contains not printable characters */
    public static String m73656(Object obj) {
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
    public static String m73657(Object obj) {
        return obj.toString();
    }

    /* renamed from: ۠ۗۜ  reason: not valid java name and contains not printable characters */
    public static AbstractC23063 m73658(File file, String str) {
        return new C23069(new C23068(file, str));
    }

    /* renamed from: ۠ۤۛ  reason: not valid java name and contains not printable characters */
    public static boolean m73659() {
        return false;
    }

    /* renamed from: ۠ۧۥ  reason: not valid java name and contains not printable characters */
    public static StringBuilder m73660(Object obj, long j) {
        return ((StringBuilder) obj).append(j);
    }

    /* renamed from: ۠۬ۘ  reason: not valid java name and contains not printable characters */
    public static Object m73661(Object obj, Object obj2) {
        return ((Field) obj).get(obj2);
    }

    /* renamed from: ۤۘۙ  reason: not valid java name and contains not printable characters */
    public static Class m73662(Object obj, boolean z, Object obj2) {
        return Class.forName((String) obj, z, (ClassLoader) obj2);
    }

    /* renamed from: ۤۘ۬  reason: not valid java name and contains not printable characters */
    public static String m73663(Object obj) {
        return ((Context) obj).getPackageName();
    }

    /* renamed from: ۤ۠ۜ  reason: not valid java name and contains not printable characters */
    public static void m73664(Object obj, boolean z) {
        ((AccessibleObject) obj).setAccessible(z);
    }

    /* renamed from: ۥ۠ۗ  reason: contains not printable characters */
    public static String m73665(int i) {
        return Integer.toHexString(i);
    }

    /* renamed from: ۧۡۦ  reason: not valid java name and contains not printable characters */
    public static void m73666(Object obj, Object obj2) {
        ((DataInput) obj).readFully((byte[]) obj2);
    }

    /* renamed from: ۬ۡۧ  reason: not valid java name and contains not printable characters */
    public static boolean m73667(Object obj) {
        return ((File) obj).isDirectory();
    }
}
