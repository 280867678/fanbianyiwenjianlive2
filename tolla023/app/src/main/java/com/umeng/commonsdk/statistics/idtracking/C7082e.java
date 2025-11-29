package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6837ay;
import com.umeng.analytics.pro.C6846be;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.proto.C7106a;
import com.umeng.commonsdk.statistics.proto.C7113b;
import com.umeng.commonsdk.statistics.proto.C7120c;
import com.umeng.commonsdk.utils.C7143b;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.e */
/* loaded from: classes2.dex */
public class C7082e {

    /* renamed from: a */
    public static final long f28792a = 86400000;

    /* renamed from: b */
    public static C7082e f28793b = null;

    /* renamed from: c */
    private static final String f28794c = "umeng_it.cache";

    /* renamed from: j */
    private static Object f28795j = new Object();

    /* renamed from: d */
    private File f28796d;

    /* renamed from: f */
    private long f28798f;

    /* renamed from: i */
    private C7083a f28801i;

    /* renamed from: e */
    private C7120c f28797e = null;

    /* renamed from: h */
    private Set<AbstractC7078a> f28800h = new HashSet();

    /* renamed from: g */
    private long f28799g = 86400000;

    /* renamed from: com.umeng.commonsdk.statistics.idtracking.e$a */
    /* loaded from: classes2.dex */
    public static class C7083a {

        /* renamed from: a */
        private Context f28802a;

        /* renamed from: b */
        private Set<String> f28803b = new HashSet();

        public C7083a(Context context) {
            this.f28802a = context;
        }

        /* renamed from: a */
        public synchronized void m3160a() {
            if (!this.f28803b.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (String str : this.f28803b) {
                    sb.append(str);
                    sb.append(',');
                }
                sb.deleteCharAt(sb.length() - 1);
                PreferenceWrapper.getDefault(this.f28802a).edit().putString("invld_id", sb.toString()).commit();
            }
        }

        /* renamed from: a */
        public synchronized boolean m3159a(String str) {
            return !this.f28803b.contains(str);
        }

        /* renamed from: b */
        public synchronized void m3158b() {
            String[] split;
            String string = PreferenceWrapper.getDefault(this.f28802a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (split = string.split(",")) != null) {
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f28803b.add(str);
                    }
                }
            }
        }

        /* renamed from: b */
        public synchronized void m3157b(String str) {
            this.f28803b.add(str);
        }

        /* renamed from: c */
        public void m3156c(String str) {
            this.f28803b.remove(str);
        }
    }

    C7082e(Context context) {
        this.f28801i = null;
        this.f28796d = new File(context.getFilesDir(), f28794c);
        C7083a c7083a = new C7083a(context);
        this.f28801i = c7083a;
        c7083a.m3158b();
    }

    /* renamed from: a */
    public static synchronized C7082e m3172a(Context context) {
        C7082e c7082e;
        synchronized (C7082e.class) {
            if (f28793b == null) {
                C7082e c7082e2 = new C7082e(context);
                f28793b = c7082e2;
                c7082e2.m3171a(new C7084f(context));
                f28793b.m3171a(new C7079b(context));
                f28793b.m3171a(new C7088j(context));
                f28793b.m3171a(new C7081d(context));
                f28793b.m3171a(new C7080c(context));
                f28793b.m3171a(new C7085g(context));
                f28793b.m3171a(new C7087i());
                if (FieldManager.allow(C7143b.f28953G)) {
                    f28793b.m3171a(new C7086h(context));
                }
                f28793b.m3164f();
            }
            c7082e = f28793b;
        }
        return c7082e;
    }

    /* renamed from: a */
    public static synchronized void m3174a() {
        synchronized (C7082e.class) {
            C7082e c7082e = f28793b;
            if (c7082e != null) {
                c7082e.m3165e();
                f28793b = null;
            }
        }
    }

    /* renamed from: a */
    private void m3170a(C7120c c7120c) {
        Map<String, C7113b> map;
        if (c7120c == null || (map = c7120c.f28888a) == null) {
            return;
        }
        if (map.containsKey("mac") && !FieldManager.allow(C7143b.f28997h)) {
            c7120c.f28888a.remove("mac");
        }
        if (c7120c.f28888a.containsKey("imei") && !FieldManager.allow(C7143b.f28996g)) {
            c7120c.f28888a.remove("imei");
        }
        if (c7120c.f28888a.containsKey("android_id") && !FieldManager.allow(C7143b.f28998i)) {
            c7120c.f28888a.remove("android_id");
        }
        if (c7120c.f28888a.containsKey("serial") && !FieldManager.allow(C7143b.f28999j)) {
            c7120c.f28888a.remove("serial");
        }
        if (c7120c.f28888a.containsKey("idfa") && !FieldManager.allow(C7143b.f29012w)) {
            c7120c.f28888a.remove("idfa");
        }
        if (!c7120c.f28888a.containsKey("oaid") || FieldManager.allow(C7143b.f28953G)) {
            return;
        }
        c7120c.f28888a.remove("oaid");
    }

    /* renamed from: a */
    private boolean m3171a(AbstractC7078a abstractC7078a) {
        if (this.f28801i.m3159a(abstractC7078a.m3179b())) {
            return this.f28800h.add(abstractC7078a);
        }
        if (!AnalyticsConstants.UM_DEBUG) {
            return false;
        }
        MLog.m3275w("invalid domain: " + abstractC7078a.m3179b());
        return false;
    }

    /* renamed from: b */
    private void m3168b(C7120c c7120c) {
        byte[] m3962a;
        synchronized (f28795j) {
            if (c7120c != null) {
                try {
                    synchronized (this) {
                        m3170a(c7120c);
                        m3962a = new C6846be().m3962a(c7120c);
                    }
                    if (m3962a != null) {
                        HelperUtils.writeFile(this.f28796d, m3962a);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: h */
    private synchronized void m3162h() {
        C7120c c7120c = new C7120c();
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (AbstractC7078a abstractC7078a : this.f28800h) {
            if (abstractC7078a.m3178c()) {
                if (abstractC7078a.m3177d() != null) {
                    hashMap.put(abstractC7078a.m3179b(), abstractC7078a.m3177d());
                }
                if (abstractC7078a.m3176e() != null && !abstractC7078a.m3176e().isEmpty()) {
                    arrayList.addAll(abstractC7078a.m3176e());
                }
            }
        }
        c7120c.m3047a(arrayList);
        c7120c.m3046a(hashMap);
        synchronized (this) {
            this.f28797e = c7120c;
        }
    }

    /* renamed from: i */
    private C7120c m3161i() {
        Throwable th;
        FileInputStream fileInputStream;
        synchronized (f28795j) {
            if (!this.f28796d.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(this.f28796d);
                try {
                    try {
                        byte[] readStreamToByteArray = HelperUtils.readStreamToByteArray(fileInputStream);
                        C7120c c7120c = new C7120c();
                        new C6837ay().m3980a(c7120c, readStreamToByteArray);
                        HelperUtils.safeClose(fileInputStream);
                        return c7120c;
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        HelperUtils.safeClose(fileInputStream);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    HelperUtils.safeClose(fileInputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
                HelperUtils.safeClose(fileInputStream);
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m3173a(long j) {
        this.f28799g = j;
    }

    /* renamed from: b */
    public synchronized void m3169b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f28798f >= this.f28799g) {
            boolean z = false;
            for (AbstractC7078a abstractC7078a : this.f28800h) {
                if (abstractC7078a.m3178c() && abstractC7078a.m3184a()) {
                    z = true;
                    if (!abstractC7078a.m3178c()) {
                        this.f28801i.m3157b(abstractC7078a.m3179b());
                    }
                }
            }
            if (z) {
                m3162h();
                this.f28801i.m3160a();
                m3163g();
            }
            this.f28798f = currentTimeMillis;
        }
    }

    /* renamed from: c */
    public synchronized C7120c m3167c() {
        return this.f28797e;
    }

    /* renamed from: d */
    public String m3166d() {
        return null;
    }

    /* renamed from: e */
    public synchronized void m3165e() {
        if (f28793b == null) {
            return;
        }
        boolean z = false;
        for (AbstractC7078a abstractC7078a : this.f28800h) {
            if (abstractC7078a.m3178c() && abstractC7078a.m3176e() != null && !abstractC7078a.m3176e().isEmpty()) {
                abstractC7078a.m3180a((List<C7106a>) null);
                z = true;
            }
        }
        if (z) {
            this.f28797e.m3043b(false);
            m3163g();
        }
    }

    /* renamed from: f */
    public synchronized void m3164f() {
        C7120c m3161i = m3161i();
        if (m3161i == null) {
            return;
        }
        m3170a(m3161i);
        ArrayList<AbstractC7078a> arrayList = new ArrayList(this.f28800h.size());
        synchronized (this) {
            this.f28797e = m3161i;
            for (AbstractC7078a abstractC7078a : this.f28800h) {
                abstractC7078a.m3182a(this.f28797e);
                if (!abstractC7078a.m3178c()) {
                    arrayList.add(abstractC7078a);
                }
            }
            for (AbstractC7078a abstractC7078a2 : arrayList) {
                this.f28800h.remove(abstractC7078a2);
            }
            m3162h();
        }
    }

    /* renamed from: g */
    public synchronized void m3163g() {
        C7120c c7120c = this.f28797e;
        if (c7120c != null) {
            m3168b(c7120c);
        }
    }
}
