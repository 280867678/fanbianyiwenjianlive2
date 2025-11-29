import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.ArrayMap;
import android.util.Log;
import com.android.app.Application;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: ۠ۛۧ  reason: contains not printable characters */
/* loaded from: classes.dex */
public final class C0355 {

    /* renamed from: ۙ۠۟  reason: not valid java name and contains not printable characters */
    public static int f84 = 54;

    /* renamed from: ۡۙۛ  reason: not valid java name and contains not printable characters */
    public static int f85 = 8758;

    /* renamed from: ۖ۫ۤ  reason: not valid java name and contains not printable characters */
    public static ApplicationInfo m6065(Object obj) {
        return ((Context) obj).getApplicationInfo();
    }

    /* renamed from: ۗ۟ۨ  reason: not valid java name and contains not printable characters */
    public static boolean m6066(Object obj) {
        return ((Iterator) obj).hasNext();
    }

    /* renamed from: ۗ۫ۛ  reason: not valid java name and contains not printable characters */
    public static boolean m6067(Object obj, Object obj2) {
        return ((ArrayList) obj).add(obj2);
    }

    /* renamed from: ۘۙۘ  reason: not valid java name and contains not printable characters */
    public static int m6068(Object obj) {
        return obj.hashCode();
    }

    /* renamed from: ۘۜۛ  reason: not valid java name and contains not printable characters */
    public static String m6071(Object obj, Object obj2, Object obj3) {
        return ((String) obj).replace((CharSequence) obj2, (CharSequence) obj3);
    }

    /* renamed from: ۘۤ۫  reason: not valid java name and contains not printable characters */
    public static int m6072(Object obj) {
        return ((Integer) obj).intValue();
    }

    /* renamed from: ۙۗۥ  reason: not valid java name and contains not printable characters */
    public static boolean m6073(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    /* renamed from: ۙۥۛ  reason: not valid java name and contains not printable characters */
    public static String m6074(Object obj) {
        return obj.toString();
    }

    /* renamed from: ۚۚ۬  reason: not valid java name and contains not printable characters */
    public static Object m6075(Object obj, Object obj2) {
        return ((Map) obj).get(obj2);
    }

    /* renamed from: ۚۨۦ  reason: not valid java name and contains not printable characters */
    public static ClassLoader m6076(Object obj) {
        return ((Class) obj).getClassLoader();
    }

    /* renamed from: ۚ۬ۚ  reason: not valid java name and contains not printable characters */
    public static boolean m6077() {
        return false;
    }

    /* renamed from: ۛۗ۟  reason: not valid java name and contains not printable characters */
    public static int m6078(Object obj) {
        return ((DataInputStream) obj).read();
    }

    /* renamed from: ۛۜۚ  reason: not valid java name and contains not printable characters */
    public static Iterator m6079(Object obj) {
        return ((Set) obj).iterator();
    }

    /* renamed from: ۜۜ۬  reason: not valid java name and contains not printable characters */
    public static String m6080(Object obj) {
        return C0356.m6152(obj);
    }

    /* renamed from: ۟ۛۚ  reason: not valid java name and contains not printable characters */
    public static Iterator m6081(Object obj) {
        return ((Collection) obj).iterator();
    }

    /* renamed from: ۟۠ۨ  reason: not valid java name and contains not printable characters */
    public static Class m6082(Object obj) {
        return obj.getClass();
    }

    /* renamed from: ۟ۤۘ  reason: not valid java name and contains not printable characters */
    public static int m6083(Object obj) {
        return ((String) obj).length();
    }

    /* renamed from: ۠ۖۙ  reason: not valid java name and contains not printable characters */
    public static String m6084(short[] sArr, int i2, int i3, int i4) {
        char[] cArr = new char[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            cArr[i5] = (char) (sArr[i2 + i5] ^ i4);
        }
        return new String(cArr);
    }

    /* renamed from: ۠ۗۜ  reason: not valid java name and contains not printable characters */
    public static Object m6085(Object obj) {
        return ((WeakReference) obj).get();
    }

    /* renamed from: ۠ۚۖ  reason: not valid java name and contains not printable characters */
    public static Object m6086(Object obj, Object obj2) {
        return ((Field) obj).get(obj2);
    }

    /* renamed from: ۠ۚ۠  reason: not valid java name and contains not printable characters */
    public static void m6087(Object obj) {
        ((FileInputStream) obj).close();
    }

    /* renamed from: ۡۡۙ  reason: not valid java name and contains not printable characters */
    public static PackageManager m6088(Object obj) {
        return ((Context) obj).getPackageManager();
    }

    /* renamed from: ۡ۬ۨ  reason: not valid java name and contains not printable characters */
    public static String m6089(Object obj) {
        return Log.getStackTraceString((Throwable) obj);
    }

    /* renamed from: ۢۖ۫  reason: not valid java name and contains not printable characters */
    public static String m6090(Object obj) {
        return Application.m513(obj);
    }

    /* renamed from: ۢۛۛ  reason: not valid java name and contains not printable characters */
    public static boolean m6091() {
        return true;
    }

    /* renamed from: ۢ۟۟  reason: not valid java name and contains not printable characters */
    public static Class m6092(Object obj) {
        return Class.forName((String) obj);
    }

    /* renamed from: ۢ۟۫  reason: not valid java name and contains not printable characters */
    public static Collection m6093(Object obj) {
        return ((ArrayMap) obj).values();
    }

    /* renamed from: ۢ۠ۜ  reason: not valid java name and contains not printable characters */
    public static boolean m6094(Object obj, Object obj2) {
        return ((ArrayList) obj).remove(obj2);
    }

    /* renamed from: ۢۢۙ  reason: not valid java name and contains not printable characters */
    public static String m6095(Object obj) {
        return ((File) obj).getAbsolutePath();
    }

    /* renamed from: ۤۙ۟  reason: not valid java name and contains not printable characters */
    public static int m6096(Object obj, Object obj2) {
        return Log.i((String) obj, (String) obj2);
    }

    /* renamed from: ۤۢۘ  reason: not valid java name and contains not printable characters */
    public static int m6097(Object obj) {
        return ((DataInputStream) obj).readInt();
    }

    /* renamed from: ۤۧ۫  reason: not valid java name and contains not printable characters */
    public static Object m6098(Object obj) {
        return ((Iterator) obj).next();
    }

    /* renamed from: ۥۖۢ  reason: contains not printable characters */
    public static int m6099(Object obj, Object obj2) {
        return Log.e((String) obj, (String) obj2);
    }

    /* renamed from: ۥۙۖ  reason: contains not printable characters */
    public static String m6100(Object obj) {
        return ((Context) obj).getPackageName();
    }

    /* renamed from: ۥۢۗ  reason: contains not printable characters */
    public static void m6101(Object obj) {
        ((android.app.Application) obj).onCreate();
    }

    /* renamed from: ۥۧۘ  reason: contains not printable characters */
    public static StringBuilder m6102(Object obj, Object obj2) {
        return ((StringBuilder) obj).append((String) obj2);
    }

    /* renamed from: ۦۡۥ  reason: contains not printable characters */
    public static boolean m6103(Object obj) {
        return ((File) obj).exists();
    }

    /* renamed from: ۦۤۗ  reason: contains not printable characters */
    public static void m6104(Object obj, Object obj2, Object obj3) {
        ((Field) obj).set(obj2, obj3);
    }

    /* renamed from: ۦۥۜ  reason: contains not printable characters */
    public static Thread m6105() {
        return Thread.currentThread();
    }

    /* renamed from: ۧۘۢ  reason: not valid java name and contains not printable characters */
    public static Set m6106(Object obj) {
        return ((Map) obj).keySet();
    }

    /* renamed from: ۧ۫ۖ  reason: not valid java name and contains not printable characters */
    public static Field m6107(Object obj, Object obj2) {
        return ((Class) obj).getDeclaredField((String) obj2);
    }

    /* renamed from: ۨ۬۫  reason: not valid java name and contains not printable characters */
    public static StringBuilder m6108(Object obj, Object obj2) {
        return ((StringBuilder) obj).append(obj2);
    }

    /* renamed from: ۬ۜۦ  reason: not valid java name and contains not printable characters */
    public static int m6109(Object obj) {
        return obj.hashCode();
    }

    /* renamed from: ۬ۧ۠  reason: not valid java name and contains not printable characters */
    public static String m6110(Object obj) {
        return ((Method) obj).getName();
    }

    /* renamed from: ۘۙۘ  reason: not valid java name and contains not printable characters */
    public static Class<?> m6069(String str) throws ClassNotFoundException {
        return Class.forName(str);
    }

    /* renamed from: ۘۙۘ  reason: not valid java name and contains not printable characters */
    public static String m6070(short[] sArr, int i2, int i3, int i4) {
        char[] cArr = new char[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            cArr[i5] = (char) (sArr[i2 + i5] ^ i4);
        }
        return new String(cArr);
    }
}
