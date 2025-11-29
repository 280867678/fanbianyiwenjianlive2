package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6495ay;
import com.umeng.analytics.pro.C6504be;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.proto.C6764a;
import com.umeng.commonsdk.statistics.proto.C6771b;
import com.umeng.commonsdk.statistics.proto.C6778c;
import com.umeng.commonsdk.utils.C6801b;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.e */
/* loaded from: classes.dex */
public class C6740e {

    /* renamed from: a */
    public static final long f28034a = 86400000;

    /* renamed from: b */
    public static C6740e f28035b = null;

    /* renamed from: c */
    private static final String f28036c = "umeng_it.cache";

    /* renamed from: j */
    private static Object f28037j = new Object();

    /* renamed from: d */
    private File f28038d;

    /* renamed from: f */
    private long f28040f;

    /* renamed from: i */
    private C6741a f28043i;

    /* renamed from: e */
    private C6778c f28039e = null;

    /* renamed from: h */
    private Set<AbstractC6736a> f28042h = new HashSet();

    /* renamed from: g */
    private long f28041g = 86400000;

    /* renamed from: com.umeng.commonsdk.statistics.idtracking.e$a */
    /* loaded from: classes.dex */
    public static class C6741a {

        /* renamed from: a */
        private Context f28044a;

        /* renamed from: b */
        private Set<String> f28045b = new HashSet();

        public C6741a(Context context) {
            this.f28044a = context;
        }

        /* renamed from: a */
        public synchronized void m3031a() {
            if (!this.f28045b.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (String str : this.f28045b) {
                    sb.append(str);
                    sb.append(',');
                }
                sb.deleteCharAt(sb.length() - 1);
                PreferenceWrapper.getDefault(this.f28044a).edit().putString("invld_id", sb.toString()).commit();
            }
        }

        /* renamed from: a */
        public synchronized boolean m3030a(String str) {
            return !this.f28045b.contains(str);
        }

        /* renamed from: b */
        public synchronized void m3029b() {
            String[] split;
            String string = PreferenceWrapper.getDefault(this.f28044a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (split = string.split(",")) != null) {
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f28045b.add(str);
                    }
                }
            }
        }

        /* renamed from: b */
        public synchronized void m3028b(String str) {
            this.f28045b.add(str);
        }

        /* renamed from: c */
        public void m3027c(String str) {
            this.f28045b.remove(str);
        }
    }

    C6740e(Context context) {
        this.f28043i = null;
        this.f28038d = new File(context.getFilesDir(), f28036c);
        C6741a c6741a = new C6741a(context);
        this.f28043i = c6741a;
        c6741a.m3029b();
    }

    /* renamed from: a */
    public static synchronized C6740e m3043a(Context context) {
        C6740e c6740e;
        synchronized (C6740e.class) {
            if (f28035b == null) {
                C6740e c6740e2 = new C6740e(context);
                f28035b = c6740e2;
                c6740e2.m3042a(new C6742f(context));
                f28035b.m3042a(new C6737b(context));
                f28035b.m3042a(new C6746j(context));
                f28035b.m3042a(new C6739d(context));
                f28035b.m3042a(new C6738c(context));
                f28035b.m3042a(new C6743g(context));
                f28035b.m3042a(new C6745i());
                if (FieldManager.allow(C6801b.f28195G)) {
                    f28035b.m3042a(new C6744h(context));
                }
                f28035b.m3035f();
            }
            c6740e = f28035b;
        }
        return c6740e;
    }

    /* renamed from: a */
    public static synchronized void m3045a() {
        synchronized (C6740e.class) {
            C6740e c6740e = f28035b;
            if (c6740e != null) {
                c6740e.m3036e();
                f28035b = null;
            }
        }
    }

    /* renamed from: a */
    private void m3041a(C6778c c6778c) {
        Map<String, C6771b> map;
        if (c6778c == null || (map = c6778c.f28130a) == null) {
            return;
        }
        if (map.containsKey("mac") && !FieldManager.allow(C6801b.f28239h)) {
            c6778c.f28130a.remove("mac");
        }
        if (c6778c.f28130a.containsKey("imei") && !FieldManager.allow(C6801b.f28238g)) {
            c6778c.f28130a.remove("imei");
        }
        if (c6778c.f28130a.containsKey("android_id") && !FieldManager.allow(C6801b.f28240i)) {
            c6778c.f28130a.remove("android_id");
        }
        if (c6778c.f28130a.containsKey("serial") && !FieldManager.allow(C6801b.f28241j)) {
            c6778c.f28130a.remove("serial");
        }
        if (c6778c.f28130a.containsKey("idfa") && !FieldManager.allow(C6801b.f28254w)) {
            c6778c.f28130a.remove("idfa");
        }
        if (!c6778c.f28130a.containsKey("oaid") || FieldManager.allow(C6801b.f28195G)) {
            return;
        }
        c6778c.f28130a.remove("oaid");
    }

    /* renamed from: a */
    private boolean m3042a(AbstractC6736a abstractC6736a) {
        if (this.f28043i.m3030a(abstractC6736a.m3050b())) {
            return this.f28042h.add(abstractC6736a);
        }
        if (!AnalyticsConstants.UM_DEBUG) {
            return false;
        }
        MLog.m3146w("invalid domain: " + abstractC6736a.m3050b());
        return false;
    }

    /* renamed from: b */
    private void m3039b(C6778c c6778c) {
        byte[] m3833a;
        synchronized (f28037j) {
            if (c6778c != null) {
                try {
                    synchronized (this) {
                        m3041a(c6778c);
                        m3833a = new C6504be().m3833a(c6778c);
                    }
                    if (m3833a != null) {
                        HelperUtils.writeFile(this.f28038d, m3833a);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: h */
    private synchronized void m3033h() {
        C6778c c6778c = new C6778c();
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (AbstractC6736a abstractC6736a : this.f28042h) {
            if (abstractC6736a.m3049c()) {
                if (abstractC6736a.m3048d() != null) {
                    hashMap.put(abstractC6736a.m3050b(), abstractC6736a.m3048d());
                }
                if (abstractC6736a.m3047e() != null && !abstractC6736a.m3047e().isEmpty()) {
                    arrayList.addAll(abstractC6736a.m3047e());
                }
            }
        }
        c6778c.m2918a(arrayList);
        c6778c.m2917a(hashMap);
        synchronized (this) {
            this.f28039e = c6778c;
        }
    }

    /* renamed from: i */
    private C6778c m3032i() {
        Throwable th;
        FileInputStream fileInputStream;
        synchronized (f28037j) {
            if (!this.f28038d.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(this.f28038d);
                try {
                    try {
                        byte[] readStreamToByteArray = HelperUtils.readStreamToByteArray(fileInputStream);
                        C6778c c6778c = new C6778c();
                        new C6495ay().m3851a(c6778c, readStreamToByteArray);
                        HelperUtils.safeClose(fileInputStream);
                        return c6778c;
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
    public void m3044a(long j) {
        this.f28041g = j;
    }

    /* renamed from: b */
    public synchronized void m3040b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f28040f >= this.f28041g) {
            boolean z = false;
            for (AbstractC6736a abstractC6736a : this.f28042h) {
                if (abstractC6736a.m3049c() && abstractC6736a.m3055a()) {
                    z = true;
                    if (!abstractC6736a.m3049c()) {
                        this.f28043i.m3028b(abstractC6736a.m3050b());
                    }
                }
            }
            if (z) {
                m3033h();
                this.f28043i.m3031a();
                m3034g();
            }
            this.f28040f = currentTimeMillis;
        }
    }

    /* renamed from: c */
    public synchronized C6778c m3038c() {
        return this.f28039e;
    }

    /* renamed from: d */
    public String m3037d() {
        return null;
    }

    /* renamed from: e */
    public synchronized void m3036e() {
        if (f28035b == null) {
            return;
        }
        boolean z = false;
        for (AbstractC6736a abstractC6736a : this.f28042h) {
            if (abstractC6736a.m3049c() && abstractC6736a.m3047e() != null && !abstractC6736a.m3047e().isEmpty()) {
                abstractC6736a.m3051a((List<C6764a>) null);
                z = true;
            }
        }
        if (z) {
            this.f28039e.m2914b(false);
            m3034g();
        }
    }

    /* renamed from: f */
    public synchronized void m3035f() {
        C6778c m3032i = m3032i();
        if (m3032i == null) {
            return;
        }
        m3041a(m3032i);
        ArrayList<AbstractC6736a> arrayList = new ArrayList(this.f28042h.size());
        synchronized (this) {
            this.f28039e = m3032i;
            for (AbstractC6736a abstractC6736a : this.f28042h) {
                abstractC6736a.m3053a(this.f28039e);
                if (!abstractC6736a.m3049c()) {
                    arrayList.add(abstractC6736a);
                }
            }
            for (AbstractC6736a abstractC6736a2 : arrayList) {
                this.f28042h.remove(abstractC6736a2);
            }
            m3033h();
        }
    }

    /* renamed from: g */
    public synchronized void m3034g() {
        C6778c c6778c = this.f28039e;
        if (c6778c != null) {
            m3039b(c6778c);
        }
    }
}
