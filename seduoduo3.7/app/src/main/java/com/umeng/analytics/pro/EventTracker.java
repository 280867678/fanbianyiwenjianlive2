package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.o */
/* loaded from: classes2.dex */
public class EventTracker {

    /* renamed from: a */
    public static Context f34235a;

    /* renamed from: b */
    public final int f34236b;

    /* renamed from: c */
    public final int f34237c;

    /* renamed from: d */
    public final int f34238d;

    /* renamed from: e */
    public final int f34239e;

    /* renamed from: f */
    public JSONObject f34240f;

    /* compiled from: EventTracker.java */
    /* renamed from: com.umeng.analytics.pro.o$a */
    /* loaded from: classes2.dex */
    private static class C4977a {

        /* renamed from: a */
        public static final EventTracker f34241a = new EventTracker();
    }

    /* renamed from: a */
    public final void m7234a(Context context) {
        try {
            String string = PreferenceWrapper.m6519a(context).getString("fs_lc_tl_uapp", null);
            if (!TextUtils.isEmpty(string)) {
                this.f34240f = new JSONObject(string);
            }
            m7235a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public final void m7231b(Context context) {
        try {
            if (this.f34240f != null) {
                PreferenceWrapper.m6519a(f34235a).edit().putString("fs_lc_tl_uapp", this.f34240f.toString()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    public EventTracker() {
        this.f34236b = 128;
        this.f34237c = 256;
        this.f34238d = 1024;
        this.f34239e = 10;
        this.f34240f = null;
        try {
            if (this.f34240f == null) {
                m7234a(f34235a);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final void m7235a() {
        try {
            String a = UMEnvelopeBuild.m7100a(f34235a, "track_list", "");
            if (!TextUtils.isEmpty(a)) {
                String[] split = a.split("!");
                JSONObject jSONObject = new JSONObject();
                int i = 0;
                if (this.f34240f != null) {
                    for (String str : split) {
                        String a2 = HelperUtils.m6638a(str, 128);
                        if (this.f34240f.has(a2)) {
                            jSONObject.put(a2, this.f34240f.get(a2));
                        }
                    }
                }
                this.f34240f = new JSONObject();
                if (split.length >= 10) {
                    while (i < 10) {
                        m7233a(split[i], jSONObject);
                        i++;
                    }
                } else {
                    while (i < split.length) {
                        m7233a(split[i], jSONObject);
                        i++;
                    }
                }
                m7231b(f34235a);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final void m7233a(String str, JSONObject jSONObject) throws JSONException {
        String a = HelperUtils.m6638a(str, 128);
        if (jSONObject.has(a)) {
            m7232a(a, ((Boolean) jSONObject.get(a)).booleanValue());
        } else {
            m7232a(a, false);
        }
    }

    /* renamed from: a */
    public final void m7232a(String str, boolean z) {
        try {
            if (!"$st_fl".equals(str) && !"du".equals(str) && !VUserManagerService.ATTR_ID.equals(str) && !"ts".equals(str) && !this.f34240f.has(str)) {
                this.f34240f.put(str, z);
            }
        } catch (Exception unused) {
        }
    }
}
