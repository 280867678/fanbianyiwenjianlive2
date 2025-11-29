package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.p */
/* loaded from: classes2.dex */
public class C6617p {

    /* renamed from: a */
    private static volatile C6617p f25742a;

    /* renamed from: a */
    private Context f25743a;

    /* renamed from: a */
    private Handler f25744a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    private Map<String, Map<String, String>> f25745a = new HashMap();

    private C6617p(Context context) {
        this.f25743a = context;
    }

    /* renamed from: a */
    public static C6617p m919a(Context context) {
        if (f25742a == null) {
            synchronized (C6617p.class) {
                if (f25742a == null) {
                    f25742a = new C6617p(context);
                }
            }
        }
        return f25742a;
    }

    /* renamed from: a */
    private synchronized String m917a(String str, String str2) {
        if (this.f25745a != null && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Map<String, String> map = this.f25745a.get(str);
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

    /* renamed from: b */
    private synchronized void m914b(String str, String str2, String str3) {
        if (this.f25745a == null) {
            this.f25745a = new HashMap();
        }
        Map<String, String> map = this.f25745a.get(str);
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(str2, str3);
        this.f25745a.put(str, map);
    }

    /* renamed from: a */
    public synchronized String m916a(String str, String str2, String str3) {
        String a = m917a(str, str2);
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        return this.f25743a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* renamed from: a */
    public synchronized void m915a(String str, String str2, String str3) {
        m914b(str, str2, str3);
        this.f25744a.post(new RunnableC6619q(this, str, str2, str3));
    }
}
