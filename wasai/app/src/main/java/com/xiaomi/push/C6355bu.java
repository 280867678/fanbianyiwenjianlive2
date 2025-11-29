package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6369cg;
import com.xiaomi.push.service.C6665aq;
import com.xiaomi.push.service.C6699bm;

/* renamed from: com.xiaomi.push.bu */
/* loaded from: classes2.dex */
public class C6355bu {

    /* renamed from: a */
    private static volatile C6355bu f24113a;

    /* renamed from: a */
    private Context f24114a;

    /* renamed from: a */
    private AbstractC6377cj f24116a;

    /* renamed from: a */
    private AbstractC6378ck f24117a;

    /* renamed from: e */
    private String f24124e;

    /* renamed from: f */
    private String f24125f;

    /* renamed from: a */
    private final String f24118a = "push_stat_sp";

    /* renamed from: b */
    private final String f24120b = "upload_time";

    /* renamed from: c */
    private final String f24122c = "delete_time";

    /* renamed from: d */
    private final String f24123d = "check_time";

    /* renamed from: a */
    private C6302ai.AbstractRunnableC6303a f24115a = new C6356bv(this);

    /* renamed from: b */
    private C6302ai.AbstractRunnableC6303a f24119b = new C6357bw(this);

    /* renamed from: c */
    private C6302ai.AbstractRunnableC6303a f24121c = new C6358bx(this);

    private C6355bu(Context context) {
        this.f24114a = context;
    }

    /* renamed from: a */
    public static C6355bu m2489a(Context context) {
        if (f24113a == null) {
            synchronized (C6355bu.class) {
                if (f24113a == null) {
                    f24113a = new C6355bu(context);
                }
            }
        }
        return f24113a;
    }

    /* renamed from: a */
    private boolean m2490a() {
        return C6665aq.m676a(this.f24114a).m677a(EnumC6549hk.StatDataSwitch.m1596a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m2479b(String str) {
        SharedPreferences.Editor edit = this.f24114a.getSharedPreferences("push_stat_sp", 0).edit();
        edit.putLong(str, System.currentTimeMillis());
        C6620r.m912a(edit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m2478c() {
        return this.f24114a.getDatabasePath(C6359by.f24131a).getAbsolutePath();
    }

    /* renamed from: a */
    public String m2491a() {
        return this.f24124e;
    }

    /* renamed from: a */
    public void m2484a(C6369cg.AbstractRunnableC6370a aVar) {
        C6369cg.m2420a(this.f24114a).m2419a(aVar);
    }

    /* renamed from: a */
    public void m2483a(C6548hj hjVar) {
        if (m2490a() && C6699bm.m566a(hjVar.m1607e())) {
            m2484a(C6366cd.m2424a(this.f24114a, m2478c(), hjVar));
        }
    }

    /* renamed from: a */
    public void m2482a(String str) {
        if (m2490a() && !TextUtils.isEmpty(str)) {
            m2483a(C6379cl.m2396a(this.f24114a, str));
        }
    }

    /* renamed from: a */
    public void m2481a(String str, String str2, Boolean bool) {
        if (this.f24116a == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.f24116a.m2400a(this.f24114a, str2, str);
        } else {
            this.f24116a.m2399b(this.f24114a, str2, str);
        }
    }

    /* renamed from: b */
    public String m2480b() {
        return this.f24125f;
    }
}
