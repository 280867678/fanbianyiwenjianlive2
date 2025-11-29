package com.stub;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import com.qihoo.util.C0123;
import dalvik.system.DexFile;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Enumeration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class StubApp extends Application {

    /* renamed from: ᵢˑ  reason: contains not printable characters */
    private static Context f12;

    /* renamed from: ᵢˋ  reason: contains not printable characters */
    private static Application f9 = null;
    public static String strEntryApplication = m5147("럾ᕫ쿷ﾍ럢ᕗ쿶ﾑ럚ᕵ쿳ﾓ럲ᕦ쿢ﾋ럲ᕪ쿭").intern();

    /* renamed from: ᵢˎ  reason: contains not printable characters */
    private static Application f10 = null;

    /* renamed from: ᵢˏ  reason: contains not printable characters */
    private static String f11 = m5147("럷ᕬ쿡ﾕ럲ᕤ쿤ﾊ").intern();
    private static boolean loadFromLib = false;
    private static boolean needX86Bridge = true;

    /* renamed from: ᵢי  reason: contains not printable characters */
    private static String f13 = null;

    /* renamed from: ᵢـ  reason: contains not printable characters */
    private static String f14 = null;

    /* renamed from: ᵢٴ  reason: contains not printable characters */
    private static String f15 = null;

    /* renamed from: ᵢᐧ  reason: contains not printable characters */
    private static String f16 = null;

    /* renamed from: ᵢᴵ  reason: contains not printable characters */
    private static String f17 = null;

    /* renamed from: ᵢᵎ  reason: contains not printable characters */
    private static Map<Integer, String> f18 = new ConcurrentHashMap();

    public static native void interface11(int i2);

    public static native Enumeration<String> interface12(DexFile dexFile);

    public static native long interface13(int i2, long j2, long j3, long j4, int i3, int i4, long j5);

    public static native String interface14(int i2);

    public static native AssetFileDescriptor interface17(AssetManager assetManager, String str);

    public static native InputStream interface18(Class cls, String str);

    public static native InputStream interface19(ClassLoader classLoader, String str);

    public static native void interface20();

    public static native void interface21(Application application);

    public static native void interface22(int i2, String[] strArr, int[] iArr);

    public static native void interface5(Application application);

    public static native String interface6(String str);

    public static native boolean interface7(Application application, Context context);

    public static native boolean interface8(Application application, Context context);

    public static native Location mark(LocationManager locationManager, String str);

    public static native void mark();

    public static native void mark(Location location);

    public static native synchronized void n0100();

    public static native synchronized boolean n0101();

    public static native synchronized void n01010(boolean z);

    public static native synchronized boolean n01011(int i2);

    public static native synchronized void n010110(int i2, int i3);

    public static native synchronized void n01011310(int i2, int i3, Object obj, int i4);

    public static native synchronized Object n01011313(int i2, int i3, Object obj, boolean z);

    public static native synchronized Object n01013(int i2);

    public static native synchronized Object n0101313333(int i2, Object obj, boolean z, Object obj2, Object obj3, Object obj4);

    public static native synchronized long n0102();

    public static native synchronized Object n0103();

    public static native synchronized void n01030(Object obj);

    public static native synchronized boolean n01031(Object obj);

    public static native synchronized void n010310(Object obj, int i2);

    public static native synchronized void n0103210(Object obj, long j2, boolean z);

    public static native synchronized Object n010323(Object obj, long j2);

    public static native synchronized Object n01033(Object obj);

    public static native synchronized void n010330(Object obj, Object obj2);

    public static native synchronized boolean n010331(Object obj, Object obj2);

    public static native synchronized void n01033110(Object obj, Object obj2, boolean z, boolean z2);

    public static native synchronized void n010331110(Object obj, Object obj2, boolean z, boolean z2, boolean z3);

    public static native synchronized void n0103311110(Object obj, Object obj2, boolean z, boolean z2, boolean z3, boolean z4);

    public static native synchronized void n01033130(Object obj, Object obj2, boolean z, Object obj3);

    public static native synchronized Object n010333(Object obj, Object obj2);

    public static native synchronized void n0103330(Object obj, Object obj2, Object obj3);

    public static native synchronized Object n01033333(Object obj, Object obj2, Object obj3, Object obj4);

    public static native synchronized Object n01033333133(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z, Object obj6);

    public static native synchronized void n0103333330(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6);

    public static native void n0110();

    public static native int n0111();

    public static native void n01110(int i2);

    public static native int n01111(int i2);

    public static native void n011110(int i2, int i3);

    public static native boolean n011111(int i2, int i3);

    public static native void n0111110(boolean z, boolean z2, boolean z3);

    public static native boolean n0111111(int i2, int i3, int i4);

    public static native float n01111111(float f2, float f3, float f4, float f5);

    public static native int n011111111(int i2, int i3, int i4, int i5, int i6);

    public static native Object n011111113(boolean z, int i2, int i3, byte b2, byte b3);

    public static native int n0111111131(int i2, int i3, int i4, int i5, int i6, Object obj);

    public static native Object n01111113(int i2, int i3, int i4, boolean z);

    public static native int n011111131(int i2, int i3, int i4, int i5, Object obj);

    public static native Object n011111133(int i2, int i3, int i4, int i5, Object obj);

    public static native Object n0111113(int i2, int i3, int i4);

    public static native void n011111310(int i2, int i3, int i4, Object obj, int i5);

    public static native Object n011113(int i2, boolean z);

    public static native void n0111130(int i2, int i3, Object obj);

    public static native int n0111131(int i2, int i3, Object obj);

    public static native Object n01111313(int i2, int i3, Object obj, boolean z);

    public static native Object n0111133(int i2, int i3, Object obj);

    public static native boolean n01111331(int i2, int i3, Object obj, Object obj2);

    public static native Object n01111333(boolean z, int i2, Object obj, Object obj2);

    public static native void n011113331120(int i2, int i3, Object obj, Object obj2, Object obj3, int i4, int i5, long j2);

    public static native long n01112(int i2);

    public static native void n011120(int i2, long j2);

    public static native int n011121(int i2, long j2);

    public static native long n011121212(int i2, long j2, boolean z, long j3, boolean z2);

    public static native Object n011123(int i2, long j2);

    public static native Object n01113(int i2);

    public static native void n011130(boolean z, Object obj);

    public static native boolean n011131(int i2, Object obj);

    public static native void n0111310(int i2, Object obj, int i3);

    public static native void n01113110(int i2, Object obj, int i3, boolean z);

    public static native void n0111311330(int i2, Object obj, int i3, int i4, Object obj2, Object obj3);

    public static native void n011131330(int i2, Object obj, boolean z, Object obj2, Object obj3);

    public static native Object n011133(int i2, Object obj);

    public static native void n0111330(int i2, Object obj, Object obj2);

    public static native boolean n0111331(int i2, Object obj, Object obj2);

    public static native void n011133133310(int i2, Object obj, Object obj2, int i3, Object obj3, Object obj4, Object obj5, int i4);

    public static native Object n0111333(int i2, Object obj, Object obj2);

    public static native void n01113330(int i2, Object obj, Object obj2, Object obj3);

    public static native void n011133330(int i2, Object obj, Object obj2, Object obj3, Object obj4);

    public static native Object n011133333(int i2, Object obj, Object obj2, Object obj3, Object obj4);

    public static native long n0112();

    public static native void n01120(long j2);

    public static native boolean n01121(long j2);

    public static native void n011210(long j2, int i2);

    public static native boolean n011211(long j2, int i2);

    public static native void n0112110(long j2, int i2, int i3);

    public static native long n0112112(long j2, int i2, boolean z);

    public static native long n011212(long j2, int i2);

    public static native void n0112130(long j2, int i2, Object obj);

    public static native long n01122(long j2);

    public static native void n011220(double d2, double d3);

    public static native boolean n011221(long j2, long j3);

    public static native long n011222(long j2, long j3);

    public static native void n0112220(long j2, long j3, long j4);

    public static native Object n0112233(long j2, long j3, Object obj);

    public static native Object n01123(long j2);

    public static native void n01123131130(long j2, Object obj, int i2, Object obj2, int i3, int i4, Object obj3);

    public static native long n011232(long j2, Object obj);

    public static native Object n011233(long j2, Object obj);

    public static native void n0112330(long j2, Object obj, Object obj2);

    public static native int n0112331(long j2, Object obj, Object obj2);

    public static native Object n0112333(long j2, Object obj, Object obj2);

    public static native Object n01123333(long j2, Object obj, Object obj2, Object obj3);

    public static native Object n0113();

    public static native void n01130(Object obj);

    public static native int n01131(Object obj);

    public static native void n011310(Object obj, int i2);

    public static native boolean n011311(Object obj, boolean z);

    public static native void n0113110(Object obj, byte b2, int i2);

    public static native int n0113111(Object obj, int i2, boolean z);

    public static native void n01131110(Object obj, int i2, int i3, int i4);

    public static native int n01131111(Object obj, int i2, int i3, char c2);

    public static native void n011311110(Object obj, float f2, float f3, float f4, float f5);

    public static native void n0113111130(Object obj, int i2, int i3, int i4, int i5, Object obj2);

    public static native void n0113111230(Object obj, int i2, int i3, int i4, long j2, Object obj2);

    public static native Object n01131113(Object obj, int i2, int i3, int i4);

    public static native void n011311130(Object obj, int i2, int i3, int i4, Object obj2);

    public static native long n0113112(Object obj, int i2, int i3);

    public static native Object n01131123(Object obj, int i2, int i3, long j2);

    public static native void n011311230(Object obj, int i2, int i3, long j2, Object obj2);

    public static native Object n0113113(Object obj, int i2, int i3);

    public static native void n01131130(Object obj, int i2, int i3, Object obj2);

    public static native boolean n01131131(Object obj, int i2, int i3, Object obj2);

    public static native boolean n011311311(Object obj, int i2, int i3, Object obj2, int i4);

    public static native Object n0113113111133(Object obj, int i2, int i3, Object obj2, boolean z, boolean z2, boolean z3, boolean z4, Object obj3);

    public static native void n011311313330(Object obj, int i2, int i3, Object obj2, int i4, Object obj3, Object obj4, Object obj5);

    public static native Object n01131133(Object obj, int i2, boolean z, Object obj2);

    public static native void n011311330(Object obj, int i2, int i3, Object obj2, Object obj3);

    public static native Object n011311333(Object obj, int i2, int i3, Object obj2, Object obj3);

    public static native void n0113120(Object obj, int i2, long j2);

    public static native Object n01131223(Object obj, int i2, long j2, long j3);

    public static native Object n011313(Object obj, int i2);

    public static native void n0113130(Object obj, int i2, Object obj2);

    public static native boolean n0113131(Object obj, int i2, Object obj2);

    public static native void n01131310(Object obj, int i2, Object obj2, boolean z);

    public static native boolean n011313111(Object obj, int i2, Object obj2, int i3, int i4);

    public static native void n01131311330(Object obj, int i2, Object obj2, int i3, int i4, Object obj3, Object obj4);

    public static native Object n01131313(Object obj, int i2, Object obj2, boolean z);

    public static native Object n011313133(Object obj, boolean z, Object obj2, boolean z2, Object obj3);

    public static native Object n0113132333(Object obj, int i2, Object obj2, long j2, Object obj3, Object obj4);

    public static native Object n0113133(Object obj, int i2, Object obj2);

    public static native void n01131330(Object obj, int i2, Object obj2, Object obj3);

    public static native boolean n01131331(Object obj, int i2, Object obj2, Object obj3);

    public static native void n01131331330(Object obj, int i2, Object obj2, Object obj3, int i3, Object obj4, Object obj5);

    public static native void n011313313330(Object obj, int i2, Object obj2, Object obj3, int i3, Object obj4, Object obj5, Object obj6);

    public static native Object n01131333(Object obj, boolean z, Object obj2, Object obj3);

    public static native void n011313330(Object obj, int i2, Object obj2, Object obj3, Object obj4);

    public static native boolean n011313331(Object obj, int i2, Object obj2, Object obj3, Object obj4);

    public static native void n0113133330(Object obj, int i2, Object obj2, Object obj3, Object obj4, Object obj5);

    public static native void n01131333330(Object obj, int i2, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6);

    public static native Object n011313333333333(Object obj, boolean z, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10);

    public static native long n01132(Object obj);

    public static native void n011320(Object obj, long j2);

    public static native boolean n011321(Object obj, long j2);

    public static native void n0113210(Object obj, long j2, int i2);

    public static native Object n0113211133(Object obj, long j2, int i2, int i3, int i4, Object obj2);

    public static native Object n0113213(Object obj, long j2, int i2);

    public static native Object n011321313333(Object obj, long j2, int i2, Object obj2, boolean z, Object obj3, Object obj4, Object obj5);

    public static native long n011322(Object obj, long j2);

    public static native void n0113220(Object obj, double d2, double d3);

    public static native boolean n0113221(Object obj, long j2, long j3);

    public static native void n01132221130(Object obj, long j2, long j3, long j4, int i2, int i3, Object obj2);

    public static native Object n011323(Object obj, long j2);

    public static native void n0113230(Object obj, long j2, Object obj2);

    public static native int n0113231(Object obj, long j2, Object obj2);

    public static native void n01132310(Object obj, long j2, Object obj2, boolean z);

    public static native Object n0113233(Object obj, long j2, Object obj2);

    public static native Object n01133(Object obj);

    public static native void n011330(Object obj, Object obj2);

    public static native boolean n011331(Object obj, Object obj2);

    public static native void n0113310(Object obj, Object obj2, boolean z);

    public static native boolean n0113311(Object obj, Object obj2, int i2);

    public static native void n01133110(Object obj, Object obj2, boolean z, int i2);

    public static native boolean n01133111(Object obj, Object obj2, int i2, boolean z);

    public static native void n011331110(Object obj, Object obj2, int i2, int i3, boolean z);

    public static native Object n0113311113(Object obj, Object obj2, boolean z, boolean z2, boolean z3, boolean z4);

    public static native Object n01133111133(Object obj, Object obj2, boolean z, boolean z2, boolean z3, boolean z4, Object obj3);

    public static native Object n011331113(Object obj, Object obj2, boolean z, int i2, int i3);

    public static native Object n011331123(Object obj, Object obj2, int i2, int i3, long j2);

    public static native Object n01133113(Object obj, Object obj2, boolean z, int i2);

    public static native void n01133113111130(Object obj, Object obj2, int i2, int i3, Object obj3, boolean z, boolean z2, boolean z3, boolean z4, Object obj4);

    public static native void n0113311313330(Object obj, Object obj2, int i2, int i3, Object obj3, int i4, Object obj4, Object obj5, Object obj6);

    public static native Object n011331133(Object obj, Object obj2, int i2, int i3, Object obj3);

    public static native void n01133120(Object obj, Object obj2, int i2, long j2);

    public static native Object n0113313(Object obj, Object obj2, boolean z);

    public static native void n01133130(Object obj, Object obj2, boolean z, Object obj3);

    public static native Object n01133133(Object obj, Object obj2, int i2, Object obj3);

    public static native void n011331330(Object obj, Object obj2, boolean z, Object obj3, Object obj4);

    public static native void n0113313310(Object obj, Object obj2, boolean z, Object obj3, Object obj4, boolean z2);

    public static native Object n011331333(Object obj, Object obj2, boolean z, Object obj3, Object obj4);

    public static native void n0113313330(Object obj, Object obj2, int i2, Object obj3, Object obj4, Object obj5);

    public static native Object n0113313333(Object obj, Object obj2, int i2, Object obj3, Object obj4, Object obj5);

    public static native void n01133133330(Object obj, Object obj2, int i2, Object obj3, Object obj4, Object obj5, Object obj6);

    public static native Object n01133133333(Object obj, Object obj2, boolean z, Object obj3, Object obj4, Object obj5, Object obj6);

    public static native void n011331333330(Object obj, Object obj2, int i2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7);

    public static native long n011332(Object obj, Object obj2);

    public static native void n0113320(Object obj, Object obj2, long j2);

    public static native boolean n0113321(Object obj, Object obj2, long j2);

    public static native void n0113321120(Object obj, Object obj2, long j2, boolean z, boolean z2, long j3);

    public static native void n011332120(Object obj, Object obj2, long j2, boolean z, long j3);

    public static native long n0113322(Object obj, Object obj2, long j2);

    public static native void n01133220(Object obj, Object obj2, long j2, long j3);

    public static native Object n01133223(Object obj, Object obj2, long j2, long j3);

    public static native Object n0113323(Object obj, Object obj2, long j2);

    public static native boolean n01133231(Object obj, Object obj2, long j2, Object obj3);

    public static native void n011332310(Object obj, Object obj2, long j2, Object obj3, boolean z);

    public static native void n011332330(Object obj, Object obj2, long j2, Object obj3, Object obj4);

    public static native Object n011332333(Object obj, Object obj2, long j2, Object obj3, Object obj4);

    public static native Object n011333(Object obj, Object obj2);

    public static native void n0113330(Object obj, Object obj2, Object obj3);

    public static native boolean n0113331(Object obj, Object obj2, Object obj3);

    public static native void n01133310(Object obj, Object obj2, Object obj3, int i2);

    public static native Object n011333113(Object obj, Object obj2, Object obj3, int i2, int i3);

    public static native void n0113331130(Object obj, Object obj2, Object obj3, int i2, int i3, Object obj4);

    public static native Object n0113331233(Object obj, Object obj2, Object obj3, int i2, long j2, Object obj4);

    public static native Object n01133313(Object obj, Object obj2, Object obj3, int i2);

    public static native void n011333130(Object obj, Object obj2, Object obj3, int i2, Object obj4);

    public static native void n0113331330(Object obj, Object obj2, Object obj3, int i2, Object obj4, Object obj5);

    public static native Object n0113331333(Object obj, Object obj2, Object obj3, boolean z, Object obj4, Object obj5);

    public static native void n01133313330(Object obj, Object obj2, Object obj3, boolean z, Object obj4, Object obj5, Object obj6);

    public static native long n0113331333112(Object obj, Object obj2, Object obj3, int i2, Object obj4, Object obj5, Object obj6, int i3, int i4);

    public static native void n01133320(Object obj, Object obj2, Object obj3, long j2);

    public static native boolean n01133321(Object obj, Object obj2, Object obj3, long j2);

    public static native void n011333210(Object obj, Object obj2, Object obj3, long j2, int i2);

    public static native boolean n011333221(Object obj, Object obj2, Object obj3, long j2, long j3);

    public static native Object n01133323(Object obj, Object obj2, Object obj3, long j2);

    public static native void n011333230(Object obj, Object obj2, Object obj3, long j2, Object obj4);

    public static native boolean n011333231(Object obj, Object obj2, Object obj3, long j2, Object obj4);

    public static native void n0113332330(Object obj, Object obj2, Object obj3, long j2, Object obj4, Object obj5);

    public static native Object n0113333(Object obj, Object obj2, Object obj3);

    public static native void n01133330(Object obj, Object obj2, Object obj3, Object obj4);

    public static native boolean n01133331(Object obj, Object obj2, Object obj3, Object obj4);

    public static native void n011333310(Object obj, Object obj2, Object obj3, Object obj4, int i2);

    public static native Object n011333313(Object obj, Object obj2, Object obj3, Object obj4, int i2);

    public static native void n0113333130(Object obj, Object obj2, Object obj3, Object obj4, int i2, Object obj5);

    public static native void n01133331330(Object obj, Object obj2, Object obj3, Object obj4, int i2, Object obj5, Object obj6);

    public static native long n01133332(Object obj, Object obj2, Object obj3, Object obj4);

    public static native Object n01133333(Object obj, Object obj2, Object obj3, Object obj4);

    public static native void n011333330(Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static native int n011333331(Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static native void n011333331111130(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2, int i3, int i4, int i5, int i6, Object obj6);

    public static native Object n011333331133333333(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2, int i3, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12);

    public static native Object n0113333313(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z);

    public static native Object n011333333(Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public static native void n0113333330(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6);

    /* renamed from: ًًًٌٍٍَََََُُُّّّْْْْٜٕٟٟٟٟ٘ٛٚٝٝٓٚٝٔ٘ٗٓٔ  reason: not valid java name and contains not printable characters */
    private static int m5146(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 640663300;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٌٍٍٍَََُُُُِّّْْٜٖٖٜٟٕٟٕٝٛٚٓٓٗٚٙٝٓٙٔٚ  reason: not valid java name and contains not printable characters */
    private static String m5147(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47003));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5381));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53123));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public native synchronized void n1100();

    public native synchronized boolean n1101();

    public native synchronized void n11010(boolean z);

    public native synchronized int n11011(int i2);

    public native synchronized void n110110(int i2, boolean z);

    public native synchronized boolean n110111(int i2, int i3);

    public native synchronized void n1101110(boolean z, boolean z2, boolean z3);

    public native synchronized boolean n1101111(int i2, int i3, int i4);

    public native synchronized void n11011110(int i2, int i3, float f2, float f3);

    public native synchronized void n11011130(boolean z, int i2, int i3, Object obj);

    public native synchronized Object n110113(int i2, int i3);

    public native synchronized void n1101130(int i2, int i3, Object obj);

    public native synchronized boolean n1101131(int i2, int i3, Object obj);

    public native synchronized void n11011310(boolean z, int i2, Object obj, int i3);

    public native synchronized Object n1101133(int i2, int i3, Object obj);

    public native synchronized void n110113310(int i2, int i3, Object obj, Object obj2, boolean z);

    public native synchronized Object n11011333(int i2, int i3, Object obj, Object obj2);

    public native synchronized long n11012(int i2);

    public native synchronized void n110120(int i2, long j2);

    public native synchronized Object n11013(int i2);

    public native synchronized void n110130(boolean z, Object obj);

    public native synchronized boolean n110131(int i2, Object obj);

    public native synchronized boolean n1101321(int i2, Object obj, long j2);

    public native synchronized Object n110133(int i2, Object obj);

    public native synchronized void n1101330(int i2, Object obj, Object obj2);

    public native synchronized boolean n1101331(int i2, Object obj, Object obj2);

    public native synchronized Object n11013333(int i2, Object obj, Object obj2, Object obj3);

    public native synchronized Object n11013333333333(boolean z, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9);

    public native synchronized long n1102();

    public native synchronized void n11020(long j2);

    public native synchronized boolean n11021(long j2);

    public native synchronized void n110210(long j2, boolean z);

    public native synchronized long n11022(long j2);

    public native synchronized void n110220(long j2, long j3);

    public native synchronized Object n11023(long j2);

    public native synchronized Object n1103();

    public native synchronized void n11030(Object obj);

    public native synchronized boolean n11031(Object obj);

    public native synchronized void n110310(Object obj, int i2);

    public native synchronized boolean n110311(Object obj, int i2);

    public native synchronized void n1103110(Object obj, int i2, int i3);

    public native synchronized int n1103111(Object obj, int i2, int i3);

    public native synchronized boolean n11031131(Object obj, float f2, float f3, Object obj2);

    public native synchronized boolean n110311311(Object obj, int i2, int i3, Object obj2, boolean z);

    public native synchronized boolean n1103113131(Object obj, int i2, int i3, Object obj2, boolean z, Object obj3);

    public native synchronized void n1103120(Object obj, int i2, long j2);

    public native synchronized Object n110313(Object obj, boolean z);

    public native synchronized void n1103130(Object obj, boolean z, Object obj2);

    public native synchronized long n11032(Object obj);

    public native synchronized void n110320(Object obj, long j2);

    public native synchronized boolean n110321(Object obj, long j2);

    public native synchronized int n1103211(Object obj, long j2, int i2);

    public native synchronized Object n110323(Object obj, long j2);

    public native synchronized Object n11033(Object obj);

    public native synchronized void n110330(Object obj, Object obj2);

    public native synchronized boolean n110331(Object obj, Object obj2);

    public native synchronized void n1103310(Object obj, Object obj2, boolean z);

    public native synchronized void n110331110(Object obj, Object obj2, float f2, float f3, boolean z);

    public native synchronized void n11033120(Object obj, Object obj2, int i2, long j2);

    public native synchronized void n1103320(Object obj, Object obj2, long j2);

    public native synchronized Object n11033213(Object obj, Object obj2, double d2, boolean z);

    public native synchronized long n1103322(Object obj, Object obj2, long j2);

    public native synchronized void n11033220(Object obj, Object obj2, long j2, long j3);

    public native synchronized Object n110333(Object obj, Object obj2);

    public native synchronized void n1103330(Object obj, Object obj2, Object obj3);

    public native synchronized boolean n1103331(Object obj, Object obj2, Object obj3);

    public native synchronized boolean n11033311(Object obj, Object obj2, Object obj3, boolean z);

    public native synchronized long n1103332(Object obj, Object obj2, Object obj3);

    public native synchronized Object n1103333(Object obj, Object obj2, Object obj3);

    public native synchronized void n11033330(Object obj, Object obj2, Object obj3, Object obj4);

    public native synchronized int n11033331(Object obj, Object obj2, Object obj3, Object obj4);

    public native synchronized boolean n110333311(Object obj, Object obj2, Object obj3, Object obj4, boolean z);

    public native synchronized Object n11033333(Object obj, Object obj2, Object obj3, Object obj4);

    public native void n1110();

    public native boolean n1111();

    public native void n11110(int i2);

    public native int n11111(int i2);

    public native void n111110(int i2, boolean z);

    public native int n111111(int i2, int i3);

    public native void n1111110(boolean z, boolean z2, boolean z3);

    public native float n1111111(float f2, int i2, boolean z);

    public native void n11111110(int i2, int i3, int i4, int i5);

    public native float n11111111(float f2, float f3, float f4, float f5);

    public native void n111111110(boolean z, int i2, int i3, int i4, int i5);

    public native float n111111111111(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f19);

    public native void n11111111111111130(boolean z, boolean z2, int i2, int i3, boolean z3, boolean z4, boolean z5, int i4, int i5, boolean z6, boolean z7, boolean z8, Object obj);

    public native Object n1111111113(int i2, int i3, int i4, int i5, boolean z, boolean z2);

    public native Object n111111113(int i2, float f2, float f3, float f4, float f5);

    public native void n11111111330(int i2, int i3, int i4, int i5, boolean z, Object obj, Object obj2);

    public native void n1111111220(float f2, float f3, float f4, float f5, long j2, long j3);

    public native Object n11111113(int i2, int i3, int i4, int i5);

    public native void n111111130(int i2, int i3, int i4, int i5, Object obj);

    public native void n11111120(int i2, int i3, int i4, long j2);

    public native void n111111230(int i2, int i3, int i4, long j2, Object obj);

    public native Object n1111113(int i2, float f2, int i3);

    public native void n11111130(boolean z, int i2, int i3, Object obj);

    public native void n111111330(int i2, int i3, int i4, Object obj, Object obj2);

    public native Object n111111333(int i2, int i3, boolean z, Object obj, Object obj2);

    public native long n111112(int i2, int i3);

    public native void n1111120(int i2, int i3, long j2);

    public native void n111112110(int i2, float f2, long j2, int i3, float f3);

    public native void n11111220(boolean z, boolean z2, long j2, long j3);

    public native void n1111122333313111330(int i2, int i3, long j2, long j3, Object obj, Object obj2, Object obj3, Object obj4, int i4, Object obj5, int i5, int i6, int i7, Object obj6, Object obj7);

    public native void n11111223333131113330(int i2, int i3, long j2, long j3, Object obj, Object obj2, Object obj3, Object obj4, int i4, Object obj5, int i5, int i6, int i7, Object obj6, Object obj7, Object obj8);

    public native void n11111230(int i2, int i3, long j2, Object obj);

    public native Object n111113(int i2, int i3);

    public native void n1111130(int i2, int i3, Object obj);

    public native boolean n1111131(int i2, int i3, Object obj);

    public native void n11111310(int i2, int i3, Object obj, int i4);

    public native void n111113110(int i2, int i3, Object obj, int i4, boolean z);

    public native void n111113120(int i2, int i3, Object obj, int i4, long j2);

    public native void n11111313330(int i2, int i3, Object obj, int i4, Object obj2, Object obj3, Object obj4);

    public native void n11111320(int i2, boolean z, Object obj, long j2);

    public native Object n1111133(int i2, int i3, Object obj);

    public native void n11111330(int i2, int i3, Object obj, Object obj2);

    public native boolean n11111331(int i2, int i3, Object obj, Object obj2);

    public native void n111113310(int i2, int i3, Object obj, Object obj2, boolean z);

    public native boolean n1111133111(int i2, int i3, Object obj, Object obj2, boolean z, boolean z2);

    public native Object n11111333(int i2, int i3, Object obj, Object obj2);

    public native void n111113330(int i2, int i3, Object obj, Object obj2, Object obj3);

    public native void n11111333311130(int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4, int i4, int i5, boolean z, Object obj5);

    public native long n11112(int i2);

    public native void n111120(int i2, long j2);

    public native void n11112110(int i2, long j2, boolean z, boolean z2);

    public native long n111122(byte b2, long j2);

    public native long n1111222(byte b2, long j2, long j3);

    public native void n11112230(int i2, long j2, long j3, Object obj);

    public native Object n111123(int i2, long j2);

    public native void n1111230(int i2, long j2, Object obj);

    public native Object n11112333(int i2, long j2, Object obj, Object obj2);

    public native Object n11113(int i2);

    public native void n111130(int i2, Object obj);

    public native int n111131(int i2, Object obj);

    public native void n1111310(int i2, Object obj, boolean z);

    public native int n1111311(int i2, Object obj, int i3);

    public native void n11113110(int i2, Object obj, int i3, boolean z);

    public native boolean n11113111(int i2, Object obj, int i3, boolean z);

    public native Object n11113113(int i2, Object obj, float f2, float f3);

    public native void n111131130(int i2, Object obj, boolean z, boolean z2, Object obj2);

    public native void n1111311330(int i2, Object obj, int i3, int i4, Object obj2, Object obj3);

    public native void n11113120(int i2, Object obj, int i3, long j2);

    public native void n111131230(int i2, Object obj, boolean z, long j2, Object obj2);

    public native Object n1111313(int i2, Object obj, boolean z);

    public native void n11113130(int i2, Object obj, int i3, Object obj2);

    public native void n1111320(int i2, Object obj, long j2);

    public native void n11113230(boolean z, Object obj, long j2, Object obj2);

    public native Object n111133(int i2, Object obj);

    public native void n1111330(int i2, Object obj, Object obj2);

    public native boolean n1111331(boolean z, Object obj, Object obj2);

    public native void n11113310(int i2, Object obj, Object obj2, boolean z);

    public native boolean n11113311(int i2, Object obj, Object obj2, int i3);

    public native Object n11113311133(boolean z, Object obj, Object obj2, int i2, int i3, boolean z2, Object obj3);

    public native void n111133120(int i2, Object obj, Object obj2, boolean z, long j2);

    public native boolean n1111331331(boolean z, Object obj, Object obj2, float f2, Object obj3, Object obj4);

    public native void n11113313330(int i2, Object obj, Object obj2, boolean z, Object obj3, Object obj4, Object obj5);

    public native void n111133133310(int i2, Object obj, Object obj2, int i3, Object obj3, Object obj4, Object obj5, int i4);

    public native Object n1111333(int i2, Object obj, Object obj2);

    public native void n11113330(int i2, Object obj, Object obj2, Object obj3);

    public native boolean n11113331(int i2, Object obj, Object obj2, Object obj3);

    public native boolean n111133311(int i2, Object obj, Object obj2, Object obj3, boolean z);

    public native void n1111333120(int i2, Object obj, Object obj2, Object obj3, boolean z, long j2);

    public native Object n11113333(byte b2, Object obj, Object obj2, Object obj3);

    public native void n111133330(int i2, Object obj, Object obj2, Object obj3, Object obj4);

    public native void n1111333310(int i2, Object obj, Object obj2, Object obj3, Object obj4, boolean z);

    public native void n11113333210(int i2, Object obj, Object obj2, Object obj3, Object obj4, long j2, boolean z);

    public native void n1111333330(int i2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public native void n11113333330(int i2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6);

    public native void n1111333333330(boolean z, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8);

    public native long n1112();

    public native void n11120(long j2);

    public native boolean n11121(long j2);

    public native void n111210(long j2, boolean z);

    public native boolean n111211(long j2, boolean z);

    public native double n1112112(double d2, int i2, boolean z);

    public native Object n111213(long j2, int i2);

    public native long n11122(long j2);

    public native void n111220(long j2, long j3);

    public native boolean n111221(long j2, long j3);

    public native void n1112220(long j2, long j3, long j4);

    public native Object n111223(long j2, long j3);

    public native boolean n1112231(long j2, long j3, Object obj);

    public native void n11122310(long j2, long j3, Object obj, boolean z);

    public native Object n11123(long j2);

    public native void n111230(long j2, Object obj);

    public native boolean n111231(long j2, Object obj);

    public native void n1112310(long j2, Object obj, int i2);

    public native void n11123110(long j2, Object obj, int i2, int i3);

    public native boolean n11123111(long j2, Object obj, int i2, int i3);

    public native void n11123120(long j2, Object obj, int i2, long j3);

    public native void n1112320(long j2, Object obj, long j3);

    public native void n11123230(long j2, Object obj, long j3, Object obj2);

    public native Object n111233(long j2, Object obj);

    public native void n1112330(long j2, Object obj, Object obj2);

    public native void n11123310(long j2, Object obj, Object obj2, int i2);

    public native Object n1112333(long j2, Object obj, Object obj2);

    public native Object n1113();

    public native void n11130(Object obj);

    public native int n11131(Object obj);

    public native void n111310(Object obj, boolean z);

    public native boolean n111311(Object obj, boolean z);

    public native void n1113110(Object obj, int i2, int i3);

    public native int n1113111(Object obj, int i2, int i3);

    public native void n11131110(Object obj, int i2, int i3, int i4);

    public native boolean n11131111(Object obj, int i2, int i3, boolean z);

    public native void n111311110(Object obj, int i2, int i3, int i4, int i5);

    public native boolean n111311111(Object obj, boolean z, int i2, int i3, int i4);

    public native void n1113111110(Object obj, float f2, int i2, int i3, int i4, int i5);

    public native void n11131111110(Object obj, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5);

    public native void n1113111122110(Object obj, float f2, float f3, float f4, float f5, long j2, long j3, float f6, float f7);

    public native Object n111311113(Object obj, int i2, int i3, int i4, int i5);

    public native void n1113111130(Object obj, int i2, int i3, int i4, int i5, Object obj2);

    public native void n11131111330(Object obj, int i2, int i3, int i4, int i5, Object obj2, Object obj3);

    public native void n111311120(Object obj, int i2, int i3, int i4, long j2);

    public native void n111311130(Object obj, int i2, int i3, boolean z, Object obj2);

    public native void n1113111330(Object obj, int i2, int i3, int i4, Object obj2, Object obj3);

    public native void n111311133130(Object obj, int i2, int i3, int i4, Object obj2, Object obj3, int i5, Object obj4);

    public native void n11131120(Object obj, boolean z, boolean z2, long j2);

    public native void n11131122210(Object obj, int i2, int i3, long j2, long j3, long j4, int i4);

    public native Object n1113113(Object obj, int i2, int i3);

    public native void n11131130(Object obj, int i2, int i3, Object obj2);

    public native void n111311310(Object obj, boolean z, int i2, Object obj2, int i3);

    public native void n1113113130(Object obj, int i2, int i3, Object obj2, boolean z, Object obj3);

    public native boolean n1113113131(Object obj, int i2, int i3, Object obj2, boolean z, Object obj3);

    public native void n111311313330(Object obj, int i2, int i3, Object obj2, int i4, Object obj3, Object obj4, Object obj5);

    public native Object n11131133(Object obj, int i2, int i3, Object obj2);

    public native void n111311330(Object obj, int i2, int i3, Object obj2, Object obj3);

    public native Object n111311333(Object obj, int i2, int i3, Object obj2, Object obj3);

    public native void n1113113333110(Object obj, int i2, int i3, Object obj2, Object obj3, Object obj4, Object obj5, boolean z, boolean z2);

    public native void n1113113333111130(Object obj, int i2, int i3, Object obj2, Object obj3, Object obj4, Object obj5, boolean z, int i4, int i5, boolean z2, Object obj6);

    public native long n111312(Object obj, boolean z);

    public native void n1113120(Object obj, int i2, long j2);

    public native void n11131220(Object obj, int i2, long j2, long j3);

    public native void n111312230(Object obj, int i2, long j2, long j3, Object obj2);

    public native Object n111313(Object obj, boolean z);

    public native void n1113130(Object obj, int i2, Object obj2);

    public native boolean n1113131(Object obj, int i2, Object obj2);

    public native void n11131310(Object obj, int i2, Object obj2, int i3);

    public native void n111313110(Object obj, int i2, Object obj2, int i3, int i4);

    public native boolean n111313111(Object obj, int i2, Object obj2, int i3, int i4);

    public native Object n11131313(Object obj, int i2, Object obj2, int i3);

    public native void n1113131330(Object obj, boolean z, Object obj2, boolean z2, Object obj3, Object obj4);

    public native Object n1113133(Object obj, int i2, Object obj2);

    public native void n11131330(Object obj, int i2, Object obj2, Object obj3);

    public native boolean n11131331(Object obj, int i2, Object obj2, Object obj3);

    public native void n111313310(Object obj, int i2, Object obj2, Object obj3, int i3);

    public native Object n111313313(Object obj, boolean z, Object obj2, Object obj3, int i2);

    public native void n1113133130(Object obj, int i2, Object obj2, Object obj3, int i3, Object obj4);

    public native Object n11131333(Object obj, int i2, Object obj2, Object obj3);

    public native void n111313330(Object obj, int i2, Object obj2, Object obj3, Object obj4);

    public native void n1113133330(Object obj, int i2, Object obj2, Object obj3, Object obj4, Object obj5);

    public native void n11131333310(Object obj, boolean z, Object obj2, Object obj3, Object obj4, Object obj5, boolean z2);

    public native Object n1113133333(Object obj, int i2, Object obj2, Object obj3, Object obj4, Object obj5);

    public native void n1113133333333330(Object obj, int i2, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11);

    public native long n11132(Object obj);

    public native void n111320(Object obj, long j2);

    public native boolean n111321(Object obj, long j2);

    public native void n1113210(Object obj, long j2, int i2);

    public native int n1113211(Object obj, long j2, int i2);

    public native void n111321110(Object obj, long j2, boolean z, boolean z2, boolean z3);

    public native void n1113211110(Object obj, long j2, float f2, float f3, float f4, float f5);

    public native void n1113211111110(Object obj, long j2, float f2, float f3, float f4, float f5, float f6, float f7, boolean z);

    public native void n1113211320(Object obj, long j2, int i2, int i3, Object obj2, long j3);

    public native long n1113212(Object obj, long j2, int i2);

    public native Object n1113213(Object obj, long j2, boolean z);

    public native void n11132130(Object obj, long j2, int i2, Object obj2);

    public native void n111321330(Object obj, long j2, int i2, Object obj2, Object obj3);

    public native long n111322(Object obj, long j2);

    public native void n1113220(Object obj, long j2, long j3);

    public native boolean n1113221(Object obj, long j2, long j3);

    public native Object n1113223(Object obj, long j2, long j3);

    public native void n11132230(Object obj, long j2, long j3, Object obj2);

    public native Object n111323(Object obj, long j2);

    public native void n1113230(Object obj, long j2, Object obj2);

    public native boolean n1113231(Object obj, long j2, Object obj2);

    public native void n111323230(Object obj, long j2, Object obj2, long j3, Object obj3);

    public native Object n1113233(Object obj, long j2, Object obj2);

    public native void n11132330(Object obj, long j2, Object obj2, Object obj3);

    public native Object n11133(Object obj);

    public native void n111330(Object obj, Object obj2);

    public native boolean n111331(Object obj, Object obj2);

    public native void n1113310(Object obj, Object obj2, int i2);

    public native boolean n1113311(Object obj, Object obj2, int i2);

    public native void n11133110(Object obj, Object obj2, int i2, int i3);

    public native boolean n11133111(Object obj, Object obj2, float f2, float f3);

    public native void n111331110(Object obj, Object obj2, int i2, int i3, int i4);

    public native void n1113311130(Object obj, Object obj2, float f2, float f3, boolean z, Object obj3);

    public native boolean n111331121(Object obj, Object obj2, int i2, int i3, long j2);

    public native void n11133112220(Object obj, Object obj2, boolean z, int i2, long j2, long j3, long j4);

    public native void n1113311230(Object obj, Object obj2, int i2, int i3, long j2, Object obj3);

    public native Object n11133113(Object obj, Object obj2, int i2, boolean z);

    public native void n111331130(Object obj, Object obj2, boolean z, int i2, Object obj3);

    public native void n1113311310(Object obj, Object obj2, boolean z, boolean z2, Object obj3, boolean z3);

    public native void n11133113110(Object obj, Object obj2, boolean z, boolean z2, Object obj3, int i2, int i3);

    public native void n111331131330(Object obj, Object obj2, boolean z, boolean z2, Object obj3, boolean z3, Object obj4, Object obj5);

    public native Object n111331133(Object obj, Object obj2, int i2, int i3, Object obj3);

    public native void n1113311330(Object obj, Object obj2, int i2, int i3, Object obj3, Object obj4);

    public native boolean n1113311331(Object obj, Object obj2, float f2, float f3, Object obj3, Object obj4);

    public native Object n1113311333(Object obj, Object obj2, int i2, int i3, Object obj3, Object obj4);

    public native void n111331133330(Object obj, Object obj2, int i2, int i3, Object obj3, Object obj4, Object obj5, Object obj6);

    public native Object n111331133333(Object obj, Object obj2, int i2, int i3, Object obj3, Object obj4, Object obj5, Object obj6);

    public native void n11133120(Object obj, Object obj2, int i2, long j2);

    public native boolean n11133121(Object obj, Object obj2, int i2, long j2);

    public native Object n1113313(Object obj, Object obj2, boolean z);

    public native void n11133130(Object obj, Object obj2, int i2, Object obj3);

    public native boolean n11133131(Object obj, Object obj2, boolean z, Object obj3);

    public native void n111331310(Object obj, Object obj2, boolean z, Object obj3, boolean z2);

    public native Object n11133133(Object obj, Object obj2, boolean z, Object obj3);

    public native void n111331330(Object obj, Object obj2, boolean z, Object obj3, Object obj4);

    public native void n1113313310(Object obj, Object obj2, boolean z, Object obj3, Object obj4, boolean z2);

    public native Object n111331333(Object obj, Object obj2, boolean z, Object obj3, Object obj4);

    public native void n1113313330(Object obj, Object obj2, int i2, Object obj3, Object obj4, Object obj5);

    public native long n111332(Object obj, Object obj2);

    public native void n1113320(Object obj, Object obj2, long j2);

    public native void n11133210(Object obj, Object obj2, long j2, boolean z);

    public native void n111332130(Object obj, Object obj2, long j2, int i2, Object obj3);

    public native double n1113322(Object obj, Object obj2, double d2);

    public native void n11133220(Object obj, Object obj2, long j2, long j3);

    public native void n11133222230(Object obj, Object obj2, long j2, long j3, long j4, long j5, Object obj3);

    public native void n11133230(Object obj, Object obj2, long j2, Object obj3);

    public native boolean n11133231(Object obj, Object obj2, long j2, Object obj3);

    public native void n111332320(Object obj, Object obj2, long j2, Object obj3, long j3);

    public native void n111332330(Object obj, Object obj2, long j2, Object obj3, Object obj4);

    public native void n1113323311110(Object obj, Object obj2, long j2, Object obj3, Object obj4, boolean z, boolean z2, boolean z3, boolean z4);

    public native void n1113323330(Object obj, Object obj2, long j2, Object obj3, Object obj4, Object obj5);

    public native Object n11133233333333333113(Object obj, Object obj2, long j2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, boolean z, boolean z2);

    public native Object n111333(Object obj, Object obj2);

    public native void n1113330(Object obj, Object obj2, Object obj3);

    public native boolean n1113331(Object obj, Object obj2, Object obj3);

    public native void n11133310(Object obj, Object obj2, Object obj3, int i2);

    public native int n11133311(Object obj, Object obj2, Object obj3, boolean z);

    public native void n111333110(Object obj, Object obj2, Object obj3, boolean z, boolean z2);

    public native void n1113331113330(Object obj, Object obj2, Object obj3, int i2, int i3, int i4, Object obj4, Object obj5, Object obj6);

    public native Object n111333113(Object obj, Object obj2, Object obj3, int i2, boolean z);

    public native void n1113331130(Object obj, Object obj2, Object obj3, int i2, int i3, Object obj4);

    public native void n11133311310(Object obj, Object obj2, Object obj3, float f2, float f3, Object obj4, boolean z);

    public native void n111333113330(Object obj, Object obj2, Object obj3, int i2, int i3, Object obj4, Object obj5, Object obj6);

    public native Object n1113331133333113111133(Object obj, Object obj2, Object obj3, int i2, int i3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, boolean z, boolean z2, Object obj9, boolean z3, boolean z4, boolean z5, boolean z6, Object obj10);

    public native void n111333113333331130(Object obj, Object obj2, Object obj3, int i2, int i3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, boolean z, boolean z2, Object obj10);

    public native long n11133312(Object obj, Object obj2, Object obj3, boolean z);

    public native void n111333120(Object obj, Object obj2, Object obj3, int i2, long j2);

    public native void n1113331230(Object obj, Object obj2, Object obj3, int i2, long j2, Object obj4);

    public native Object n11133313(Object obj, Object obj2, Object obj3, boolean z);

    public native void n111333130(Object obj, Object obj2, Object obj3, boolean z, Object obj4);

    public native void n1113331310(Object obj, Object obj2, Object obj3, int i2, Object obj4, boolean z);

    public native void n11133313110(Object obj, Object obj2, Object obj3, int i2, Object obj4, int i3, boolean z);

    public native void n1113331330(Object obj, Object obj2, Object obj3, int i2, Object obj4, Object obj5);

    public native void n111333133310(Object obj, Object obj2, Object obj3, int i2, Object obj4, Object obj5, Object obj6, int i3);

    public native void n11133320(Object obj, Object obj2, Object obj3, long j2);

    public native void n111333210(Object obj, Object obj2, Object obj3, long j2, int i2);

    public native boolean n111333231(Object obj, Object obj2, Object obj3, long j2, Object obj4);

    public native Object n1113333(Object obj, Object obj2, Object obj3);

    public native void n11133330(Object obj, Object obj2, Object obj3, Object obj4);

    public native boolean n11133331(Object obj, Object obj2, Object obj3, Object obj4);

    public native void n111333310(Object obj, Object obj2, Object obj3, Object obj4, int i2);

    public native int n111333311(Object obj, Object obj2, Object obj3, Object obj4, boolean z);

    public native void n1113333110(Object obj, Object obj2, Object obj3, Object obj4, int i2, boolean z);

    public native Object n111333311113(Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, boolean z3, boolean z4);

    public native Object n1113333111133(Object obj, Object obj2, Object obj3, Object obj4, boolean z, int i2, int i3, boolean z2, Object obj5);

    public native void n11133331130(Object obj, Object obj2, Object obj3, Object obj4, int i2, int i3, Object obj5);

    public native Object n111333311333331113313(Object obj, Object obj2, Object obj3, Object obj4, int i2, int i3, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, boolean z, boolean z2, boolean z3, Object obj10, Object obj11, int i4);

    public native Object n11133331133333111333(Object obj, Object obj2, Object obj3, Object obj4, int i2, int i3, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, boolean z, boolean z2, boolean z3, Object obj10, Object obj11);

    public native Object n111333313(Object obj, Object obj2, Object obj3, Object obj4, int i2);

    public native void n1113333130(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5);

    public native void n11133331330(Object obj, Object obj2, Object obj3, Object obj4, int i2, Object obj5, Object obj6);

    public native void n111333313331110(Object obj, Object obj2, Object obj3, Object obj4, int i2, Object obj5, Object obj6, Object obj7, int i3, int i4, int i5);

    public native boolean n1113333231(Object obj, Object obj2, Object obj3, Object obj4, long j2, Object obj5);

    public native Object n11133333(Object obj, Object obj2, Object obj3, Object obj4);

    public native void n111333330(Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public native Object n111333331133(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2, int i3, Object obj6);

    public native void n111333331133333330(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2, int i3, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12);

    public native Object n1113333313(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z);

    public native Object n111333333(Object obj, Object obj2, Object obj3, Object obj4, Object obj5);

    public native void n1113333330(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6);

    public native void n11133333310(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i2);

    public native Object n111333333113(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i2, int i3);

    public native Object n1113333333(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6);

    public native void n11133333330(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7);

    public native void n111333333310(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i2);

    public native void n1113333333130(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i2, Object obj8);

    public native void n11133333331330(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i2, Object obj8, Object obj9);

    public native void n1113333333333330(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12);

    public native void n11133333333333310(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, boolean z);

    public static String getSoPath1() {
        return f14;
    }

    public static String getSoPath2() {
        return f15;
    }

    public static String getDir() {
        return f16;
    }

    public static Context getAppContext() {
        return f12;
    }

    public static Context getOrigApplicationContext(Context context) {
        if (context == f9) {
            return f10;
        }
        return context;
    }

    /* renamed from: ᵢˋ  reason: contains not printable characters */
    private static Application m5148(Context context) {
        ClassLoader classLoader;
        Class<?> loadClass;
        try {
            if (!(f10 != null || (classLoader = context.getClassLoader()) == null || (loadClass = classLoader.loadClass(strEntryApplication)) == null)) {
                f10 = (Application) loadClass.newInstance();
            }
        } catch (Exception e2) {
        }
        return f10;
    }

    @Override // android.app.Application
    public final void onCreate() {
        System.currentTimeMillis();
        super.onCreate();
        try {
            interface7(f10, f9.getBaseContext());
        } catch (Exception e2) {
        }
        if (f10 != null) {
            f10.onCreate();
        }
        interface21(f10);
    }

    @Override // android.content.ContextWrapper
    protected final void attachBaseContext(Context context) {
        boolean z;
        System.currentTimeMillis();
        super.attachBaseContext(context);
        C0123.m4637();
        f12 = context;
        if (f9 == null) {
            f9 = this;
        }
        if (f10 == null) {
            Boolean valueOf = Boolean.valueOf(C0123.m4634());
            Boolean bool = false;
            Boolean bool2 = false;
            if (Build.CPU_ABI.contains(m5147("랭ᔱ").intern()) || Build.CPU_ABI2.contains(m5147("랭ᔱ").intern())) {
                bool = true;
            }
            if (Build.CPU_ABI.contains(m5147("럶ᕬ쿳ﾌ").intern()) || Build.CPU_ABI2.contains(m5147("럶ᕬ쿳ﾌ").intern())) {
                bool2 = true;
            }
            if (valueOf.booleanValue() && needX86Bridge) {
                System.loadLibrary(m5147("럃ᔽ쾵ﾽ럩ᕬ쿧ﾘ럾").intern());
            }
            if (!loadFromLib) {
                String absolutePath = context.getFilesDir().getParentFile().getAbsolutePath();
                try {
                    absolutePath = context.getFilesDir().getParentFile().getCanonicalPath();
                } catch (Exception e2) {
                }
                String str = absolutePath + m5147("랴ᔫ쿩ﾖ럺ᕢ쿶").intern();
                f17 = m5149(str, bool.booleanValue(), bool2.booleanValue());
                f13 = m5149(str, false, false);
                f14 = str + File.separator + f13;
                f15 = str + File.separator + f17;
                f16 = str;
                if (bool2.booleanValue()) {
                    C0123.m4635(context, f11 + m5147("럄ᕨ쿪ﾏ럨ᔫ쿰ﾐ").intern(), str, f13);
                } else if (!valueOf.booleanValue() || needX86Bridge) {
                    C0123.m4635(context, f11 + m5147("략ᕶ쿬").intern(), str, f13);
                } else {
                    C0123.m4635(context, f11 + m5147("럄ᕽ쾻\uffc9략ᕶ쿬").intern(), str, f13);
                }
                if (!bool.booleanValue() || bool2.booleanValue()) {
                    System.load(str + m5147("랴").intern() + f13);
                } else {
                    if (!valueOf.booleanValue() || needX86Bridge) {
                        z = C0123.m4635(context, f11 + m5147("럄ᕤ쾵ￋ략ᕶ쿬").intern(), str, f17);
                    } else {
                        z = C0123.m4635(context, f11 + m5147("럄ᕽ쾵ￋ략ᕶ쿬").intern(), str, f17);
                    }
                    if (z) {
                        System.load(str + m5147("랴").intern() + f17);
                    } else {
                        System.load(str + m5147("랴").intern() + f13);
                    }
                }
            } else if (!valueOf.booleanValue() || needX86Bridge) {
                System.loadLibrary(m5147("럱ᕬ쿢ﾘ럮").intern());
            } else {
                System.loadLibrary(m5147("럱ᕬ쿢ﾘ럮ᕚ쿻ￇ랭").intern());
            }
        }
        interface5(f9);
        if (f10 == null) {
            f10 = m5148(context);
            if (f10 != null) {
                try {
                    Method declaredMethod = Application.class.getDeclaredMethod(m5147("럺ᕱ쿷ﾞ럸ᕭ").intern(), Context.class);
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(f10, context);
                    }
                    interface8(f10, context);
                } catch (Exception e3) {
                    throw new RuntimeException(m5147("럝ᕤ쿪ﾓ럾ᕡ쾣ﾋ럴ᔥ쿠ﾞ럷ᕩ쾣ﾞ럯ᕱ쿢ﾜ럳ᕇ쿢ﾌ럾ᕆ쿬ﾑ럯ᕠ쿻ﾋ략").intern(), e3);
                }
            } else {
                System.exit(1);
            }
        }
    }

    /* renamed from: ᵢˋ  reason: contains not printable characters */
    private static String m5149(String str, boolean z, boolean z2) {
        String str2 = f11;
        if (Build.VERSION.SDK_INT < 23) {
            str2 = str2 + str.hashCode();
        }
        if (!z || z2) {
            return str2 + m5147("략ᕶ쿬").intern();
        }
        return str2 + m5147("럄ᔳ쾷\uffd1럨ᕪ").intern();
    }

    public static String getString2(int i2) {
        String str = f18.get(Integer.valueOf(i2));
        if (str == null) {
            str = interface14(i2);
            f18.put(Integer.valueOf(i2), str);
        }
        if (str != null) {
            return str.intern();
        }
        return str;
    }

    public static String getString2(String str) {
        try {
            return getString2(Integer.parseInt(str));
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
