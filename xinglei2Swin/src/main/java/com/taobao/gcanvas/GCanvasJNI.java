package com.taobao.gcanvas;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build.VERSION;
import com.taobao.gcanvas.util.GLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GCanvasJNI {
    public static boolean GCanvaslibEnable;
    static Map<String, Integer> contextTypeMap = new HashMap();
    static Map<String, Double> devicePixelRatioMap = new HashMap();
    static Map<String, Boolean> qualityMap = new HashMap();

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

    public static void load() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "CANVAS";
        r1 = GCanvaslibEnable;
        if (r1 != 0) goto L_0x001f;
    L_0x0006:
        r1 = "freetype2";	 Catch:{ UnsatisfiedLinkError -> 0x001a, Exception -> 0x0014 }
        java.lang.System.loadLibrary(r1);	 Catch:{ UnsatisfiedLinkError -> 0x001a, Exception -> 0x0014 }
        r1 = "gcanvas";	 Catch:{ UnsatisfiedLinkError -> 0x001a, Exception -> 0x0014 }
        java.lang.System.loadLibrary(r1);	 Catch:{ UnsatisfiedLinkError -> 0x001a, Exception -> 0x0014 }
        r1 = 1;	 Catch:{ UnsatisfiedLinkError -> 0x001a, Exception -> 0x0014 }
        GCanvaslibEnable = r1;	 Catch:{ UnsatisfiedLinkError -> 0x001a, Exception -> 0x0014 }
        goto L_0x001f;
    L_0x0014:
        r1 = "fail to load gcanvas.";
        com.taobao.gcanvas.util.GLog.e(r0, r1);
        goto L_0x001f;
    L_0x001a:
        r1 = "gcanvas is not found.";
        com.taobao.gcanvas.util.GLog.e(r0, r1);
    L_0x001f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.gcanvas.GCanvasJNI.load():void");
    }

    static {
        load();
    }

    public static void setWrapperDevicePixelRatio(String str, double d) {
        setDevicePixelRatio(str, d);
        devicePixelRatioMap.put(str, Double.valueOf(d));
    }

    public static void setWrapperContextType(String str, int i) {
        setContextType(str, i);
        contextTypeMap.put(str, Integer.valueOf(i));
    }

    public static void setWrapperHiQuality(String str, boolean z) {
        setHiQuality(str, z);
        qualityMap.put(str, Boolean.valueOf(z));
    }

    public static void refreshArguments(String str) {
        Integer num = (Integer) contextTypeMap.get(str);
        if (num != null) {
            setContextType(str, num.intValue());
        }
        Double d = (Double) devicePixelRatioMap.get(str);
        if (d != null) {
            setDevicePixelRatio(str, d.doubleValue());
        }
        Boolean bool = (Boolean) qualityMap.get(str);
        if (bool != null) {
            setHiQuality(str, bool.booleanValue());
        }
    }

    public static void registerWXCallNativeFunc(Context context) {
        if (VERSION.SDK_INT >= 24) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(context.getApplicationInfo().nativeLibraryDir);
            stringBuilder.append("/libweexcore.so");
            context = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append("start to load gcanvas library,path=");
            stringBuilder.append(context);
            GLog.i(stringBuilder.toString());
        } else {
            context = null;
        }
        registerCallback(context, VERSION.SDK_INT);
    }

    public static void setFontFamilies() {
        GFontConfigParser gFontConfigParser = new GFontConfigParser();
        setFallbackFont(gFontConfigParser.getFallbackFont(), gFontConfigParser.getSystemFontLocation());
        HashMap fontFamilies = gFontConfigParser.getFontFamilies();
        String str = GLog.TAG;
        if (fontFamilies != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("setFontFamilies() fontFamilies.size() ");
            stringBuilder.append(fontFamilies.size());
            GLog.d(str, stringBuilder.toString());
        } else {
            GLog.d(str, "setFontFamilies() error! fontFamilies is empty");
        }
        if (fontFamilies != null) {
            for (List list : fontFamilies.keySet()) {
                int size = list.size();
                String[] strArr = new String[size];
                for (int i = 0; i < size; i++) {
                    strArr[i] = (String) list.get(i);
                }
                List list2 = (List) fontFamilies.get(list2);
                size = list2.size();
                String[] strArr2 = new String[size];
                for (int i2 = 0; i2 < size; i2++) {
                    strArr2[i2] = (String) list2.get(i2);
                }
                addFontFamily(strArr, strArr2);
            }
        }
        List fallbackFontsList = gFontConfigParser.getFallbackFontsList();
        if (fallbackFontsList != null) {
            int size2 = fallbackFontsList.size();
            String[] strArr3 = new String[size2];
            for (int i3 = 0; i3 < size2; i3++) {
                strArr3[i3] = (String) fallbackFontsList.get(i3);
            }
            addFallbackFontFamily(strArr3);
        }
    }
}
