import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.ArrayMap;
import android.util.Log;
import com.android.app.Application;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.annotation.StringFogIgnore;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: N+N++NN+N+N++N */
@StringFogIgnore
/* renamed from: 　ۦ۬۬  reason: contains not printable characters */
/* loaded from: classes.dex */
public class C0356 {

    /* renamed from: ۙۘۢ  reason: not valid java name and contains not printable characters */
    public static int f86 = -12;

    /* renamed from: ۟ۗۦ  reason: not valid java name and contains not printable characters */
    public static int f87;

    /* renamed from: ۖۤۨ  reason: not valid java name and contains not printable characters */
    public static boolean m6111(Object obj, Object obj2) {
        return ((ArrayList) obj).remove(obj2);
    }

    /* renamed from: ۖۥ۫  reason: not valid java name and contains not printable characters */
    public static ApplicationInfo m6112(Object obj) {
        return ((Context) obj).getApplicationInfo();
    }

    /* renamed from: ۖۨۚ  reason: not valid java name and contains not printable characters */
    public static Object m6113(Object obj) {
        return ((WeakReference) obj).get();
    }

    /* renamed from: ۗۗۥ  reason: not valid java name and contains not printable characters */
    public static String m6114(Object obj) {
        return Log.getStackTraceString((Throwable) obj);
    }

    /* renamed from: ۗۙۗ  reason: not valid java name and contains not printable characters */
    public static int m6115(Object obj) {
        return obj.hashCode();
    }

    /* renamed from: ۗۚۤ  reason: not valid java name and contains not printable characters */
    public static Collection m6116(Object obj) {
        return ((ArrayMap) obj).values();
    }

    /* renamed from: ۗۡ۫  reason: not valid java name and contains not printable characters */
    public static String m6117(Object obj) {
        return ((File) obj).getAbsolutePath();
    }

    /* renamed from: ۘۗ۟  reason: not valid java name and contains not printable characters */
    public static int m6118(Object obj, Object obj2) {
        return Log.i((String) obj, (String) obj2);
    }

    /* renamed from: ۘۡۦ  reason: not valid java name and contains not printable characters */
    public static String m6119(Object obj) {
        return m6152(obj);
    }

    /* renamed from: ۘۤۢ  reason: not valid java name and contains not printable characters */
    public static String m6120(Object obj) {
        return ((Method) obj).getName();
    }

    /* renamed from: ۘۦۚ  reason: not valid java name and contains not printable characters */
    public static Thread m6121() {
        return Thread.currentThread();
    }

    /* renamed from: ۙۖ۟  reason: not valid java name and contains not printable characters */
    public static Object m6122(Object obj, Object obj2) {
        return ((Field) obj).get(obj2);
    }

    /* renamed from: ۙۘ۟  reason: not valid java name and contains not printable characters */
    public static int m6123(Object obj) {
        return ((String) obj).length();
    }

    /* renamed from: ۚ۟ۡ  reason: not valid java name and contains not printable characters */
    public static int m6124(Object obj, Object obj2) {
        return Log.e((String) obj, (String) obj2);
    }

    /* renamed from: ۛۘۙ  reason: not valid java name and contains not printable characters */
    public static String m6125(Object obj) {
        return ((Context) obj).getPackageName();
    }

    /* renamed from: ۜۚۨ  reason: not valid java name and contains not printable characters */
    public static Object m6126(Object obj, Object obj2) {
        return ((Map) obj).get(obj2);
    }

    /* renamed from: ۜۨۨ  reason: not valid java name and contains not printable characters */
    public static StringBuilder m6127(Object obj, Object obj2) {
        return ((StringBuilder) obj).append((String) obj2);
    }

    /* renamed from: ۜ۬۬  reason: not valid java name and contains not printable characters */
    public static boolean m6128(Object obj, Object obj2) {
        return ((ArrayList) obj).add(obj2);
    }

    /* renamed from: ۟ۦۤ  reason: not valid java name and contains not printable characters */
    public static Object m6129(Object obj) {
        return ((Iterator) obj).next();
    }

    /* renamed from: ۡۡۛ  reason: not valid java name and contains not printable characters */
    public static Iterator m6130(Object obj) {
        return ((Collection) obj).iterator();
    }

    /* renamed from: ۡۤ۫  reason: not valid java name and contains not printable characters */
    public static int m6131(Object obj) {
        return ((DataInputStream) obj).readInt();
    }

    /* renamed from: ۢۗۤ  reason: not valid java name and contains not printable characters */
    public static String m6132(Object obj) {
        return Application.m513(obj);
    }

    /* renamed from: ۢۚۜ  reason: not valid java name and contains not printable characters */
    public static Iterator m6133(Object obj) {
        return ((Set) obj).iterator();
    }

    /* renamed from: ۢۛۡ  reason: not valid java name and contains not printable characters */
    public static Class m6134(Object obj) {
        return obj.getClass();
    }

    /* renamed from: ۢ۠۬  reason: not valid java name and contains not printable characters */
    public static Set m6135(Object obj) {
        return ((Map) obj).keySet();
    }

    /* renamed from: ۢۢۤ  reason: not valid java name and contains not printable characters */
    public static boolean m6136(Object obj) {
        return ((File) obj).exists();
    }

    /* renamed from: ۢۥۛ  reason: not valid java name and contains not printable characters */
    public static int m6137(Object obj) {
        return ((Integer) obj).intValue();
    }

    /* renamed from: ۤۗۜ  reason: not valid java name and contains not printable characters */
    public static String m6138(Object obj) {
        return obj.toString();
    }

    /* renamed from: ۤۛۗ  reason: not valid java name and contains not printable characters */
    public static boolean m6139(Object obj) {
        return ((Iterator) obj).hasNext();
    }

    /* renamed from: ۥۜۥ  reason: contains not printable characters */
    public static PackageManager m6140(Object obj) {
        return ((Context) obj).getPackageManager();
    }

    /* renamed from: ۥۡۘ  reason: contains not printable characters */
    public static int m6141(Object obj) {
        return ((DataInputStream) obj).read();
    }

    /* renamed from: ۦۚۥ  reason: contains not printable characters */
    public static void m6142(Object obj) {
        ((android.app.Application) obj).onCreate();
    }

    /* renamed from: ۦ۟۟  reason: contains not printable characters */
    public static ClassLoader m6143(Object obj) {
        return ((Class) obj).getClassLoader();
    }

    /* renamed from: ۦ۟ۨ  reason: contains not printable characters */
    public static void m6144(Object obj) {
        ((FileInputStream) obj).close();
    }

    /* renamed from: ۦۥۤ  reason: contains not printable characters */
    public static void m6145(Object obj, Object obj2, Object obj3) {
        ((Field) obj).set(obj2, obj3);
    }

    /* renamed from: ۦ۬ۢ  reason: contains not printable characters */
    public static boolean m6146(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    /* renamed from: ۧۘۦ  reason: not valid java name and contains not printable characters */
    public static int m6147() {
        return -18;
    }

    /* renamed from: ۧ۬ۧ  reason: not valid java name and contains not printable characters */
    public static String m6148(short[] sArr, int i2, int i3, int i4) {
        char[] cArr = new char[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            cArr[i5] = (char) (sArr[i2 + i5] ^ i4);
        }
        return new String(cArr);
    }

    /* renamed from: ۨۧ۠  reason: not valid java name and contains not printable characters */
    public static String m6149(Object obj, Object obj2, Object obj3) {
        return ((String) obj).replace((CharSequence) obj2, (CharSequence) obj3);
    }

    /* renamed from: ۫ۘۖ  reason: not valid java name and contains not printable characters */
    public static int m6150() {
        return 0;
    }

    /* renamed from: ۫ۢ۠  reason: not valid java name and contains not printable characters */
    public static StringBuilder m6151(Object obj, Object obj2) {
        return ((StringBuilder) obj).append(obj2);
    }

    /* renamed from: ۬۠۟  reason: not valid java name and contains not printable characters */
    public static Class m6153(Object obj) {
        return Class.forName((String) obj);
    }

    /* renamed from: ۬۬ۛ  reason: not valid java name and contains not printable characters */
    public static Field m6154(Object obj, Object obj2) {
        return ((Class) obj).getDeclaredField((String) obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* renamed from: ۬  reason: not valid java name and contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m6152(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 191
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: C0356.m6152(java.lang.Object):java.lang.String");
    }
}
