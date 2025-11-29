package p035l;

import android.content.Context;
import java.io.DataInput;
import java.io.File;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Iterator;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.ۢ۠۬  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3049 {

    /* renamed from: ۠ۤۛ  reason: not valid java name and contains not printable characters */
    public static boolean f2224 = true;

    /* renamed from: ۖۛ۫  reason: not valid java name and contains not printable characters */
    public static Object m1151(Object obj) {
        return ((Iterator) obj).next();
    }

    /* renamed from: ۗۙۘ  reason: not valid java name and contains not printable characters */
    public static File[] m1152(Object obj) {
        return ((File) obj).listFiles();
    }

    /* renamed from: ۙۥ۫  reason: not valid java name and contains not printable characters */
    public static int m1153(Object obj) {
        return ((InputStream) obj).available();
    }

    /* renamed from: ۙۦۖ  reason: not valid java name and contains not printable characters */
    public static boolean m1154(Object obj, Object obj2) {
        return ((String) obj).endsWith((String) obj2);
    }

    /* renamed from: ۚۦۚ  reason: not valid java name and contains not printable characters */
    public static void m1155(Object obj, Object obj2) {
        ((PrintStream) obj).println((String) obj2);
    }

    /* renamed from: ۛ۫ۖ  reason: not valid java name and contains not printable characters */
    public static String m1156(Object obj) {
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
    public static String m1157(Object obj) {
        return obj.toString();
    }

    /* renamed from: ۠ۗۜ  reason: not valid java name and contains not printable characters */
    public static AbstractC3053 m1158(File file, String str) {
        return new C3059(new C3058(file, str));
    }

    /* renamed from: ۠ۤۛ  reason: not valid java name and contains not printable characters */
    public static boolean m1159() {
        return false;
    }

    /* renamed from: ۠ۧۥ  reason: not valid java name and contains not printable characters */
    public static StringBuilder m1160(Object obj, long j) {
        return ((StringBuilder) obj).append(j);
    }

    /* renamed from: ۠۬ۘ  reason: not valid java name and contains not printable characters */
    public static Object m1161(Object obj, Object obj2) {
        return ((Field) obj).get(obj2);
    }

    /* renamed from: ۤۘۙ  reason: not valid java name and contains not printable characters */
    public static Class m1162(Object obj, boolean z, Object obj2) {
        return Class.forName((String) obj, z, (ClassLoader) obj2);
    }

    /* renamed from: ۤۘ۬  reason: not valid java name and contains not printable characters */
    public static String m1163(Object obj) {
        return ((Context) obj).getPackageName();
    }

    /* renamed from: ۤ۠ۜ  reason: not valid java name and contains not printable characters */
    public static void m1164(Object obj, boolean z) {
        ((AccessibleObject) obj).setAccessible(z);
    }

    /* renamed from: ۥ۠ۗ  reason: contains not printable characters */
    public static String m1165(int i) {
        return Integer.toHexString(i);
    }

    /* renamed from: ۧۡۦ  reason: not valid java name and contains not printable characters */
    public static void m1166(Object obj, Object obj2) {
        ((DataInput) obj).readFully((byte[]) obj2);
    }

    /* renamed from: ۬ۡۧ  reason: not valid java name and contains not printable characters */
    public static boolean m1167(Object obj) {
        return ((File) obj).isDirectory();
    }
}
