package p067e.slzhibo.library.utils;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import com.slzhibo.library.analytics.util.SensorsDataUtils;
import java.util.HashMap;
import java.util.Map;
import p067e.blankj.utilcode.util.DeviceUtils;
import p067e.blankj.utilcode.util.SPUtils;
import p067e.slzhibo.library.analytics.util.DateFormatUtils;

/* compiled from: SASystemUtils.java */
/* renamed from: e.t.a.i.w */
/* loaded from: classes2.dex */
public class C6057w {
    /* renamed from: a */
    public static String m1116a() {
        return "3.6.0";
    }

    /* renamed from: a */
    public static String m1115a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Map<String, Object> m1113b(Context context) {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put("platformType", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        hashMap.put("os", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        String str = Build.VERSION.RELEASE;
        if (str == null) {
            str = NetInfoModule.CONNECTION_TYPE_UNKNOWN;
        }
        hashMap.put("osVersion", str);
        hashMap.put("mf", SensorsDataUtils.m18425b());
        if (TextUtils.isEmpty(Build.MODEL)) {
            hashMap.put("model", NetInfoModule.CONNECTION_TYPE_UNKNOWN);
        } else {
            hashMap.put("model", Build.MODEL.trim());
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            int rotation = defaultDisplay.getRotation();
            Point point = new Point();
            if (Build.VERSION.SDK_INT >= 17) {
                defaultDisplay.getRealSize(point);
                i2 = point.x;
                i = point.y;
            } else if (Build.VERSION.SDK_INT >= 13) {
                defaultDisplay.getSize(point);
                i2 = point.x;
                i = point.y;
            } else {
                int width = defaultDisplay.getWidth();
                i = defaultDisplay.getHeight();
                i2 = width;
            }
            hashMap.put("screenWidth", Integer.valueOf(SensorsDataUtils.m18424b(rotation, i2, i)));
            hashMap.put("screenHeight", Integer.valueOf(SensorsDataUtils.m18435a(rotation, i2, i)));
        } catch (Exception unused) {
            if (context.getResources() != null) {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                hashMap.put("screenWidth", Integer.valueOf(displayMetrics.widthPixels));
                hashMap.put("screenHeight", Integer.valueOf(displayMetrics.heightPixels));
            }
        }
        String c = SensorsDataUtils.m18421c(context);
        if (!TextUtils.isEmpty(c)) {
            hashMap.put("carrier", c);
        }
        hashMap.put("did", DeviceUtils.m10353a());
        return hashMap;
    }

    /* renamed from: b */
    public static int m1114b() {
        long b = SPUtils.m10252a().m10242b("isFirstDay");
        if (b < 0) {
            SPUtils.m10252a().m10240b("isFirstDay", System.currentTimeMillis());
            return 1;
        } else if (TextUtils.equals(DateFormatUtils.m4452a(b, "yyyy-MM-dd"), DateFormatUtils.m4452a(System.currentTimeMillis(), "yyyy-MM-dd"))) {
            return 0;
        } else {
            SPUtils.m10252a().m10240b("isFirstDay", System.currentTimeMillis());
            return 1;
        }
    }
}
