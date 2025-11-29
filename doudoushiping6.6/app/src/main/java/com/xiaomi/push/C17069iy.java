package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.iy */
/* loaded from: classes3.dex */
public class C17069iy {

    /* renamed from: a */
    private static volatile C17069iy f54401a;

    /* renamed from: b */
    private Context f54402b;

    /* renamed from: c */
    private Handler f54403c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    private Map<String, Map<String, String>> f54404d = new HashMap();

    private C17069iy(Context context) {
        this.f54402b = context;
    }

    /* renamed from: a */
    public static C17069iy m19659a(Context context) {
        if (f54401a == null) {
            synchronized (C17069iy.class) {
                if (f54401a == null) {
                    f54401a = new C17069iy(context);
                }
            }
        }
        return f54401a;
    }

    /* renamed from: a */
    private synchronized String m19657a(String str, String str2) {
        if (this.f54404d != null && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Map<String, String> map = this.f54404d.get(str);
                    if (map == null) {
                        return "";
                    }
                    return map.get(str2);
                } catch (Throwable unused) {
                    return "";
                }
            }
        }
        return "";
    }

    /* renamed from: c */
    private synchronized void m19654c(String str, String str2, String str3) {
        if (this.f54404d == null) {
            this.f54404d = new HashMap();
        }
        Map<String, String> map = this.f54404d.get(str);
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(str2, str3);
        this.f54404d.put(str, map);
    }

    /* renamed from: a */
    public synchronized void m19656a(String str, String str2, String str3) {
        m19654c(str, str2, str3);
        this.f54403c.post(new RunnableC17070iz(this, str, str2, str3));
    }

    /* renamed from: b */
    public synchronized String m19655b(String str, String str2, String str3) {
        String a = m19657a(str, str2);
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        return this.f54402b.getSharedPreferences(str, 4).getString(str2, str3);
    }
}
