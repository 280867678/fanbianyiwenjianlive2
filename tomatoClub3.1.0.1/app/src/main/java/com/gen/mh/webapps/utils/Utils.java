package com.gen.mh.webapps.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.Settings;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.util.Base64;
import android.util.DisplayMetrics;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public class Utils {
    public static final String IO_DEFAULT_V1 = "io.default";
    public static final String IO_DEFAULT_V2 = "io.base.v2";
    public static final String IO_DEFAULT_V3 = "io.base.v3";
    public static final String SDK_VERSION = "2.5.4";
    public static boolean USE_SERVE = true;
    static Map<String, String> cssColorMap = null;
    static final String cssJson = "{\n    \"aliceblue\": \"#f0f8ff\",\n    \"antiquewhite\": \"#faebd7\",\n    \"aqua\": \"#00ffff\",\n    \"aquamarine\": \"#7fffd4\",\n    \"azure\": \"#f0ffff\",\n    \"beige\": \"#f5f5dc\",\n    \"bisque\": \"#ffe4c4\",\n    \"black\": \"#000000\",\n    \"blanchedalmond\": \"#ffebcd\",\n    \"blue\": \"#0000ff\",\n    \"blueviolet\": \"#8a2be2\",\n    \"brown\": \"#a52a2a\",\n    \"burlywood\": \"#deb887\",\n    \"cadetblue\": \"#5f9ea0\",\n    \"chartreuse\": \"#7fff00\",\n    \"chocolate\": \"#d2691e\",\n    \"coral\": \"#ff7f50\",\n    \"cornflowerblue\": \"#6495ed\",\n    \"cornsilk\": \"#fff8dc\",\n    \"crimson\": \"#dc143c\",\n    \"cyan\": \"#00ffff\",\n    \"darkblue\": \"#00008b\",\n    \"darkcyan\": \"#008b8b\",\n    \"darkgoldenrod\": \"#b8860b\",\n    \"darkgray\": \"#a9a9a9\",\n    \"darkgreen\": \"#006400\",\n    \"darkgrey\": \"#a9a9a9\",\n    \"darkkhaki\": \"#bdb76b\",\n    \"darkmagenta\": \"#8b008b\",\n    \"darkolivegreen\": \"#556b2f\",\n    \"darkorange\": \"#ff8c00\",\n    \"darkorchid\": \"#9932cc\",\n    \"darkred\": \"#8b0000\",\n    \"darksalmon\": \"#e9967a\",\n    \"darkseagreen\": \"#8fbc8f\",\n    \"darkslateblue\": \"#483d8b\",\n    \"darkslategray\": \"#2f4f4f\",\n    \"darkslategrey\": \"#2f4f4f\",\n    \"darkturquoise\": \"#00ced1\",\n    \"darkviolet\": \"#9400d3\",\n    \"deeppink\": \"#ff1493\",\n    \"deepskyblue\": \"#00bfff\",\n    \"dimgray\": \"#696969\",\n    \"dimgrey\": \"#696969\",\n    \"dodgerblue\": \"#1e90ff\",\n    \"firebrick\": \"#b22222\",\n    \"floralwhite\": \"#fffaf0\",\n    \"forestgreen\": \"#228b22\",\n    \"fuchsia\": \"#ff00ff\",\n    \"gainsboro\": \"#dcdcdc\",\n    \"ghostwhite\": \"#f8f8ff\",\n    \"gold\": \"#ffd700\",\n    \"goldenrod\": \"#daa520\",\n    \"gray\": \"#808080\",\n    \"green\": \"#008000\",\n    \"greenyellow\": \"#adff2f\",\n    \"grey\": \"#808080\",\n    \"honeydew\": \"#f0fff0\",\n    \"hotpink\": \"#ff69b4\",\n    \"indianred\": \"#cd5c5c\",\n    \"indigo\": \"#4b0082\",\n    \"ivory\": \"#fffff0\",\n    \"khaki\": \"#f0e68c\",\n    \"lavender\": \"#e6e6fa\",\n    \"lavenderblush\": \"#fff0f5\",\n    \"lawngreen\": \"#7cfc00\",\n    \"lemonchiffon\": \"#fffacd\",\n    \"lightblue\": \"#add8e6\",\n    \"lightcoral\": \"#f08080\",\n    \"lightcyan\": \"#e0ffff\",\n    \"lightgoldenrodyellow\": \"#fafad2\",\n    \"lightgray\": \"#d3d3d3\",\n    \"lightgreen\": \"#90ee90\",\n    \"lightgrey\": \"#d3d3d3\",\n    \"lightpink\": \"#ffb6c1\",\n    \"lightsalmon\": \"#ffa07a\",\n    \"lightseagreen\": \"#20b2aa\",\n    \"lightskyblue\": \"#87cefa\",\n    \"lightslategray\": \"#778899\",\n    \"lightslategrey\": \"#778899\",\n    \"lightsteelblue\": \"#b0c4de\",\n    \"lightyellow\": \"#ffffe0\",\n    \"lime\": \"#00ff00\",\n    \"limegreen\": \"#32cd32\",\n    \"linen\": \"#faf0e6\",\n    \"magenta\": \"#ff00ff\",\n    \"maroon\": \"#800000\",\n    \"mediumaquamarine\": \"#66cdaa\",\n    \"mediumblue\": \"#0000cd\",\n    \"mediumorchid\": \"#ba55d3\",\n    \"mediumpurple\": \"#9370db\",\n    \"mediumseagreen\": \"#3cb371\",\n    \"mediumslateblue\": \"#7b68ee\",\n    \"mediumspringgreen\": \"#00fa9a\",\n    \"mediumturquoise\": \"#48d1cc\",\n    \"mediumvioletred\": \"#c71585\",\n    \"midnightblue\": \"#191970\",\n    \"mintcream\": \"#f5fffa\",\n    \"mistyrose\": \"#ffe4e1\",\n    \"moccasin\": \"#ffe4b5\",\n    \"navajowhite\": \"#ffdead\",\n    \"navy\": \"#000080\",\n    \"oldlace\": \"#fdf5e6\",\n    \"olive\": \"#808000\",\n    \"olivedrab\": \"#6b8e23\",\n    \"orange\": \"#ffa500\",\n    \"orangered\": \"#ff4500\",\n    \"orchid\": \"#da70d6\",\n    \"palegoldenrod\": \"#eee8aa\",\n    \"palegreen\": \"#98fb98\",\n    \"paleturquoise\": \"#afeeee\",\n    \"palevioletred\": \"#db7093\",\n    \"papayawhip\": \"#ffefd5\",\n    \"peachpuff\": \"#ffdab9\",\n    \"peru\": \"#cd853f\",\n    \"pink\": \"#ffc0cb\",\n    \"plum\": \"#dda0dd\",\n    \"powderblue\": \"#b0e0e6\",\n    \"purple\": \"#800080\",\n    \"rebeccapurple\": \"#663399\",\n    \"red\": \"#ff0000\",\n    \"rosybrown\": \"#bc8f8f\",\n    \"royalblue\": \"#4169e1\",\n    \"saddlebrown\": \"#8b4513\",\n    \"salmon\": \"#fa8072\",\n    \"sandybrown\": \"#f4a460\",\n    \"seagreen\": \"#2e8b57\",\n    \"seashell\": \"#fff5ee\",\n    \"sienna\": \"#a0522d\",\n    \"silver\": \"#c0c0c0\",\n    \"skyblue\": \"#87ceeb\",\n    \"slateblue\": \"#6a5acd\",\n    \"slategray\": \"#708090\",\n    \"slategrey\": \"#708090\",\n    \"snow\": \"#fffafa\",\n    \"springgreen\": \"#00ff7f\",\n    \"steelblue\": \"#4682b4\",\n    \"tan\": \"#d2b48c\",\n    \"teal\": \"#008080\",\n    \"thistle\": \"#d8bfd8\",\n    \"tomato\": \"#ff6347\",\n    \"turquoise\": \"#40e0d0\",\n    \"violet\": \"#ee82ee\",\n    \"wheat\": \"#f5deb3\",\n    \"white\": \"#ffffff\",\n    \"whitesmoke\": \"#f5f5f5\",\n    \"yellow\": \"#ffff00\",\n    \"yellowgreen\": \"#9acd32\"\n}";
    public static HashMap systemInfoMap = null;
    public static int versionCode = 254;

    static {
        System.loadLibrary("wapp");
    }

    private static boolean checkDeviceHasNavigationBar(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        boolean z = identifier > 0 ? resources.getBoolean(identifier) : false;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getMethod("get", String.class).invoke(cls, "qemu.hw.mainkeys");
            if ("1".equals(str)) {
                return false;
            }
            if ("0".equals(str)) {
                return true;
            }
            return z;
        } catch (Exception unused) {
            return z;
        }
    }

    public static int colorFromCSS(String str) {
        if (cssColorMap == null) {
            cssColorMap = (Map) new Gson().fromJson(cssJson, (Class<Object>) Map.class);
        }
        if (cssColorMap.containsKey(str)) {
            str = cssColorMap.get(str);
        }
        if (str.charAt(0) == '#') {
            str = str.substring(1, str.length());
        }
        if (str.length() == 6) {
            return Color.rgb(Integer.parseInt(str.substring(0, 2), 16), Integer.parseInt(str.substring(2, 4), 16), Integer.parseInt(str.substring(4, 6), 16));
        }
        if (str.length() == 8) {
            return Color.argb(Integer.parseInt(str.substring(0, 2), 16), Integer.parseInt(str.substring(2, 4), 16), Integer.parseInt(str.substring(4, 6), 16), Integer.parseInt(str.substring(6, 8), 16));
        }
        if (str.length() == 4) {
            int parseInt = Integer.parseInt(str.substring(0, 1), 16);
            int parseInt2 = Integer.parseInt(str.substring(1, 2), 16);
            int parseInt3 = Integer.parseInt(str.substring(2, 3), 16);
            int parseInt4 = Integer.parseInt(str.substring(3, 4), 16);
            return Color.argb((parseInt * 16) + parseInt, (parseInt2 * 16) + parseInt2, (parseInt3 * 16) + parseInt3, (parseInt4 * 16) + parseInt4);
        } else if (str.length() != 3) {
            return -1;
        } else {
            int parseInt5 = Integer.parseInt(str.substring(0, 1), 16);
            int parseInt6 = Integer.parseInt(str.substring(1, 2), 16);
            int parseInt7 = Integer.parseInt(str.substring(2, 3), 16);
            return Color.rgb((parseInt5 * 16) + parseInt5, (parseInt6 * 16) + parseInt6, (parseInt7 * 16) + parseInt7);
        }
    }

    private static Map createSafeArea(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        HashMap hashMap = new HashMap();
        hashMap.put("bottom", Integer.valueOf(getNavHeight(activity)));
        hashMap.put("height", Integer.valueOf(displayMetrics.heightPixels));
        hashMap.put("left", 0);
        hashMap.put("right", Integer.valueOf(displayMetrics.widthPixels));
        hashMap.put("top", Integer.valueOf(getStatusBarHeight(activity)));
        hashMap.put("width", Integer.valueOf(displayMetrics.widthPixels));
        Logger.e("createSafeArea", hashMap.toString());
        return hashMap;
    }

    public static float d2p(Context context, int i) {
        return i * context.getResources().getDisplayMetrics().density;
    }

    public static byte[] dataFrom(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Map)) {
            return obj.toString().getBytes();
        }
        Map map = (Map) obj;
        String str = (String) map.get(JThirdPlatFormInterface.KEY_DATA);
        return ((String) map.get("type")).equals("buffer") ? Base64.decode(str, 0) : str.getBytes();
    }

    public static String getDevicesId(Context context) {
        String readDeviceID = UdidUtils.readDeviceID(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("SP_devices", 0);
        String string = sharedPreferences.getString("sp_devices_id", readDeviceID);
        if (!(string == null || readDeviceID == null || string.equals(readDeviceID) || readDeviceID == null || string == 0)) {
            UdidUtils.saveDeviceID(string, context);
            readDeviceID = string;
        }
        if (readDeviceID != null) {
            readDeviceID = UdidUtils.getDeviceId(context);
        }
        sharedPreferences.edit().putString("sp_devices_id", readDeviceID).commit();
        return readDeviceID;
    }

    public static String getExtension(String str) {
        int lastIndexOf = str.lastIndexOf(47);
        if (lastIndexOf >= 0) {
            str = str.substring(lastIndexOf + 1);
        }
        int lastIndexOf2 = str.lastIndexOf(46);
        return lastIndexOf2 > 0 ? str.substring(lastIndexOf2 + 1) : "";
    }

    public static String getIoDefaultName() {
        int i = versionCode;
        return i >= 250 ? IO_DEFAULT_V2 : i >= 260 ? IO_DEFAULT_V3 : IO_DEFAULT_V1;
    }

    public static int getNavHeight(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier <= 0 || !isNavigationBarShowing(context)) {
            return 0;
        }
        return resources.getDimensionPixelSize(identifier);
    }

    public static int getStatusBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static boolean hasSuffix(String str, String str2) {
        return str.length() - str.lastIndexOf(str2) == str2.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
        if (r0.equalsIgnoreCase("OPPO") != false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isNavigationBarShowing(Context context) {
        if (checkDeviceHasNavigationBar(context) && Build.VERSION.SDK_INT >= 17) {
            String str = Build.BRAND;
            String str2 = "navigation_gesture_on";
            str2 = "navigationbar_is_min";
            if (!str.equalsIgnoreCase("HUAWEI")) {
                if (str.equalsIgnoreCase("XIAOMI")) {
                    str2 = "force_fsg_nav_bar";
                } else if (!str.equalsIgnoreCase("VIVO")) {
                }
                if (Settings.Global.getInt(context.getContentResolver(), str2, 0) != 0) {
                    return true;
                }
            }
            if (Settings.Global.getInt(context.getContentResolver(), str2, 0) != 0) {
            }
        }
        return false;
    }

    public static HashMap launchSettings(Activity activity, String str) {
        HashMap hashMap = systemInfoMap;
        if (hashMap != null) {
            return hashMap;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        float f = activity.getResources().getDisplayMetrics().density;
        hashMap3.put("brand", Build.BRAND);
        hashMap3.put("model", Build.MODEL);
        hashMap3.put("pixelRatio", Float.valueOf(f));
        hashMap3.put("screenWidth", Integer.valueOf(displayMetrics.widthPixels));
        hashMap3.put("screenHeight", Integer.valueOf(displayMetrics.heightPixels));
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        hashMap3.put("windowWidth", Integer.valueOf(rect.width()));
        hashMap3.put("windowHeight", Integer.valueOf(rect.height()));
        hashMap3.put("statusBarHeight", Float.valueOf(getStatusBarHeight(activity) / f));
        hashMap3.put("language", "中文".equals(Locale.getDefault().getDisplayLanguage()) ? "CN" : Locale.getDefault().getDisplayLanguage());
        hashMap3.put("version", Build.VERSION.RELEASE);
        String str2 = Build.VERSION.SDK_INT >= 23 ? Build.VERSION.BASE_OS : "android";
        if (str2 == null || "".equals(str2)) {
            str2 = "android";
        }
        hashMap3.put("system", str2);
        hashMap3.put("safeArea", 0);
        hashMap3.put("safeArea2", createSafeArea(activity));
        hashMap3.put(JThirdPlatFormInterface.KEY_PLATFORM, "devtools");
        hashMap3.put("fontSizeSetting", 14);
        hashMap3.put("SDKVersion", SDK_VERSION);
        hashMap3.put("benchmarkLevel", 1);
        hashMap3.put("udid", getDevicesId(activity));
        hashMap2.put("systemInfo", hashMap3);
        HashMap hashMap4 = new HashMap();
        hashMap4.put("path", str);
        hashMap4.put("scene", 1001);
        hashMap4.put("query", new HashMap());
        hashMap4.put("shareTicket", "");
        hashMap4.put("referrerInfo", new HashMap());
        hashMap2.put("launchOptions", hashMap4);
        systemInfoMap = hashMap2;
        return hashMap2;
    }

    public static native byte[] loadData(String str, String str2);

    public static void pipe(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read > 0) {
                    outputStream.write(bArr, 0, read);
                } else {
                    return;
                }
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T t(Object obj, Class<T> cls) {
        if (obj.getClass().isInstance(cls)) {
            return obj;
        }
        return null;
    }

    public static Drawable tintDrawable(Drawable drawable, ColorStateList colorStateList) {
        Drawable wrap = DrawableCompat.wrap(drawable.mutate());
        DrawableCompat.setTintList(wrap, colorStateList);
        return wrap;
    }
}
