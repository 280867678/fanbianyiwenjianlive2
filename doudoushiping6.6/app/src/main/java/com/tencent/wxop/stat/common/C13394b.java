package com.tencent.wxop.stat.common;

import android.content.Context;
import com.tencent.wxop.stat.C13360a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.common.b */
/* loaded from: classes5.dex */
public class C13394b {

    /* renamed from: a */
    static C13396d f46854a;

    /* renamed from: d */
    private static StatLogger f46855d = C13404l.m26245b();

    /* renamed from: e */
    private static JSONObject f46856e = new JSONObject();

    /* renamed from: b */
    Integer f46857b;

    /* renamed from: c */
    String f46858c;

    public C13394b(Context context) {
        this.f46857b = null;
        this.f46858c = null;
        try {
            m26277a(context);
            this.f46857b = C13404l.m26227k(context.getApplicationContext());
            this.f46858c = C13360a.m26352a(context).m26349b();
        } catch (Throwable th) {
            f46855d.m26286e(th);
        }
    }

    /* renamed from: a */
    static synchronized C13396d m26277a(Context context) {
        C13396d dVar;
        synchronized (C13394b.class) {
            if (f46854a == null) {
                f46854a = new C13396d(context.getApplicationContext());
            }
            dVar = f46854a;
        }
        return dVar;
    }

    /* renamed from: a */
    public static void m26276a(Context context, Map<String, String> map) {
        if (map != null) {
            for (Map.Entry entry : new HashMap(map).entrySet()) {
                f46856e.put((String) entry.getKey(), entry.getValue());
            }
        }
    }

    /* renamed from: a */
    public void m26275a(JSONObject jSONObject, Thread thread) {
        String str;
        String str2;
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (f46854a != null) {
                f46854a.m26274a(jSONObject2, thread);
            }
            C13410r.m26195a(jSONObject2, "cn", this.f46858c);
            if (this.f46857b != null) {
                jSONObject2.put("tn", this.f46857b);
            }
            if (thread == null) {
                str = "ev";
                str2 = jSONObject2;
            } else {
                str = "errkv";
                str2 = jSONObject2.toString();
            }
            jSONObject.put(str, str2);
            if (f46856e != null && f46856e.length() > 0) {
                jSONObject.put("eva", f46856e);
            }
        } catch (Throwable th) {
            f46855d.m26286e(th);
        }
    }
}
