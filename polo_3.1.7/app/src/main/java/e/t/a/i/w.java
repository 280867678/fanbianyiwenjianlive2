package e.t.a.i;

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
import e.b.a.b.e;
import e.b.a.b.m;
import e.t.a.d.x.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SASystemUtils.java */
/* loaded from: classes2.dex */
public class w {
    public static String a() {
        return "3.6.0";
    }

    public static String a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Map<String, Object> b(Context context) {
        int i2;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put("platformType", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        hashMap.put("os", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        String str = Build.VERSION.RELEASE;
        if (str == null) {
            str = NetInfoModule.CONNECTION_TYPE_UNKNOWN;
        }
        hashMap.put("osVersion", str);
        hashMap.put("mf", SensorsDataUtils.b());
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
                i3 = point.x;
                i2 = point.y;
            } else if (Build.VERSION.SDK_INT >= 13) {
                defaultDisplay.getSize(point);
                i3 = point.x;
                i2 = point.y;
            } else {
                int width = defaultDisplay.getWidth();
                i2 = defaultDisplay.getHeight();
                i3 = width;
            }
            hashMap.put("screenWidth", Integer.valueOf(SensorsDataUtils.b(rotation, i3, i2)));
            hashMap.put("screenHeight", Integer.valueOf(SensorsDataUtils.a(rotation, i3, i2)));
        } catch (Exception unused) {
            if (context.getResources() != null) {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                hashMap.put("screenWidth", Integer.valueOf(displayMetrics.widthPixels));
                hashMap.put("screenHeight", Integer.valueOf(displayMetrics.heightPixels));
            }
        }
        String c2 = SensorsDataUtils.c(context);
        if (!TextUtils.isEmpty(c2)) {
            hashMap.put("carrier", c2);
        }
        hashMap.put("did", e.a());
        return hashMap;
    }

    public static int b() {
        long b2 = m.a().b("isFirstDay");
        if (b2 < 0) {
            m.a().b("isFirstDay", System.currentTimeMillis());
            return 1;
        } else if (TextUtils.equals(a.a(b2, "yyyy-MM-dd"), a.a(System.currentTimeMillis(), "yyyy-MM-dd"))) {
            return 0;
        } else {
            m.a().b("isFirstDay", System.currentTimeMillis());
            return 1;
        }
    }
}
