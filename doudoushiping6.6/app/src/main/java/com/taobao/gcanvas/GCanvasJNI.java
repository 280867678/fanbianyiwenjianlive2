package com.taobao.gcanvas;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.taobao.gcanvas.p348b.C12118c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class GCanvasJNI {

    /* renamed from: a */
    public static boolean f41064a;

    /* renamed from: b */
    static Map<String, Integer> f41065b = new HashMap();

    /* renamed from: c */
    static Map<String, Double> f41066c = new HashMap();

    /* renamed from: d */
    static Map<String, Boolean> f41067d = new HashMap();

    public static native void addFallbackFontFamily(String[] strArr);

    public static native void addFontFamily(String[] strArr, String[] strArr2);

    public static native void bindTexture(String str, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6);

    public static native String getImageData(String str, int i, int i2, int i3, int i4);

    public static native int getNativeFps(String str);

    public static native boolean isFboSupport(String str);

    public static native boolean isNeonSupport();

    public static native void putImageData(String str, String str2, int i, float f, float f2, float f3, float f4, float f5, float f6);

    public static native void registerCallback(String str, int i);

    public static native void release();

    public static native void render(String str, String str2);

    public static native boolean sendEvent(String str);

    public static native void setBackgroundColor(String str, int i, int i2, int i3);

    public static native void setClearColor(String str, String str2);

    public static native void setConfig(String str, int i);

    public static native void setContextType(String str, int i);

    public static native void setDevicePixelRatio(String str, double d);

    public static native void setFallbackFont(String str, String str2);

    public static native void setHiQuality(String str, boolean z);

    public static native void setLogLevel(String str);

    public static native void setOrtho(String str, int i, int i2);

    public static native void setPreCompilePath(String str);

    public static native void setTyOffsetFlag(String str, boolean z);

    public static native void texSubImage2D(String str, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    /* renamed from: a */
    public static void m31371a() {
        if (!f41064a) {
            try {
                System.loadLibrary("freetype2");
                System.loadLibrary("gcanvas");
                f41064a = true;
            } catch (Exception unused) {
                C12118c.m31266d(C12118c.f41128a, "fail to load gcanvas.");
            } catch (UnsatisfiedLinkError unused2) {
                C12118c.m31266d(C12118c.f41128a, "gcanvas is not found.");
            }
        }
    }

    static {
        m31371a();
    }

    /* renamed from: a */
    public static void m31368a(String str, double d) {
        setDevicePixelRatio(str, d);
        f41066c.put(str, Double.valueOf(d));
    }

    /* renamed from: a */
    public static void m31367a(String str, int i) {
        setContextType(str, i);
        f41065b.put(str, Integer.valueOf(i));
    }

    /* renamed from: a */
    public static void m31366a(String str, boolean z) {
        setHiQuality(str, z);
        f41067d.put(str, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static void m31369a(String str) {
        Integer num = f41065b.get(str);
        if (num != null) {
            setContextType(str, num.intValue());
        }
        Double d = f41066c.get(str);
        if (d != null) {
            setDevicePixelRatio(str, d.doubleValue());
        }
        Boolean bool = f41067d.get(str);
        if (bool != null) {
            setHiQuality(str, bool.booleanValue());
        }
    }

    /* renamed from: a */
    public static void m31370a(Context context) {
        String str;
        if (Build.VERSION.SDK_INT >= 24) {
            str = context.getApplicationInfo().nativeLibraryDir + "/libweexcore.so";
            C12118c.m31273b("start to load gcanvas library,path=" + str);
        } else {
            str = null;
        }
        registerCallback(str, Build.VERSION.SDK_INT);
    }

    /* renamed from: b */
    public static void m31365b() {
        C12135c cVar = new C12135c();
        setFallbackFont(cVar.m31193c(), cVar.m31192d());
        HashMap<List<String>, List<String>> a = cVar.m31197a();
        if (a != null) {
            C12118c.m31269c(C12118c.f41128a, "setFontFamilies() fontFamilies.size() " + a.size());
        } else {
            C12118c.m31269c(C12118c.f41128a, "setFontFamilies() error! fontFamilies is empty");
        }
        if (a != null) {
            for (List<String> list : a.keySet()) {
                int size = list.size();
                String[] strArr = new String[size];
                for (int i = 0; i < size; i++) {
                    strArr[i] = list.get(i);
                }
                List<String> list2 = a.get(list);
                int size2 = list2.size();
                String[] strArr2 = new String[size2];
                for (int i2 = 0; i2 < size2; i2++) {
                    strArr2[i2] = list2.get(i2);
                }
                addFontFamily(strArr, strArr2);
            }
        }
        List<String> b = cVar.m31195b();
        if (b != null) {
            int size3 = b.size();
            String[] strArr3 = new String[size3];
            for (int i3 = 0; i3 < size3; i3++) {
                strArr3[i3] = b.get(i3);
            }
            addFallbackFontFamily(strArr3);
        }
    }
}
