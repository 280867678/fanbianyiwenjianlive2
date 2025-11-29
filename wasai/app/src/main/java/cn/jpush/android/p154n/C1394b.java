package cn.jpush.android.p154n;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1320a;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.n.b */
/* loaded from: classes.dex */
public class C1394b {

    /* renamed from: a */
    private static C1394b f6847a;

    /* renamed from: b */
    private static Object f6848b;

    private C1394b() {
    }

    /* renamed from: a */
    public static C1394b m18284a() {
        if (f6847a == null) {
            synchronized (C1394b.class) {
                if (f6847a == null) {
                    f6847a = new C1394b();
                }
            }
        }
        return f6847a;
    }

    /* renamed from: a */
    private static Object m18283a(Context context) {
        if (Build.VERSION.SDK_INT >= 11 && f6848b == null && context != null) {
            synchronized (C1394b.class) {
                if (f6848b == null) {
                    boolean z = Looper.myLooper() == null;
                    if (z) {
                        Looper.prepare();
                    }
                    f6848b = C1393a.m18287a(context);
                    if (z && Looper.myLooper() != null) {
                        Looper.myLooper().quit();
                    }
                }
            }
        }
        return f6848b;
    }

    /* renamed from: b */
    private boolean m18281b() {
        if (Build.VERSION.SDK_INT < 11) {
            return false;
        }
        try {
            String upperCase = Build.MODEL.toUpperCase();
            if (!upperCase.startsWith("GIONEE") && !upperCase.startsWith("LG")) {
                return true;
            }
            Logger.m18398d("CpManager", "give up because " + Build.MODEL);
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: a */
    public void m18282a(Context context, JSONObject jSONObject) {
        try {
            if (m18281b()) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                JSONArray optJSONArray = jSONObject2.optJSONArray("app");
                String string = jSONObject2.getString("board");
                if (TextUtils.isEmpty(string)) {
                    Logger.m18388w("CpManager", "content is empty");
                    return;
                }
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    boolean z = false;
                    int i = 0;
                    while (true) {
                        if (i >= optJSONArray.length()) {
                            break;
                        } else if (C1320a.m18646d(context, optJSONArray.getString(i))) {
                            z = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (!z) {
                        Logger.m18398d("CpManager", "no target app");
                        return;
                    }
                }
                Object a = m18283a(context);
                if (a != null) {
                    C1393a.m18286a(a, C1393a.m18285a(string));
                    Logger.m18398d("CpManager", "cp=" + string);
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("CpManager", "deal 57 e:" + th);
        }
    }
}
