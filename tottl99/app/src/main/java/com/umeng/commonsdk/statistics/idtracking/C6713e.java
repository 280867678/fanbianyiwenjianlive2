package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6468ay;
import com.umeng.analytics.pro.C6477be;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.proto.C6737a;
import com.umeng.commonsdk.statistics.proto.C6744b;
import com.umeng.commonsdk.statistics.proto.C6751c;
import com.umeng.commonsdk.utils.C6774b;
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
public class C6713e {

    /* renamed from: a */
    public static final long f25185a = 86400000;

    /* renamed from: b */
    public static C6713e f25186b = null;

    /* renamed from: c */
    private static final String f25187c = "umeng_it.cache";

    /* renamed from: j */
    private static Object f25188j = new Object();

    /* renamed from: d */
    private File f25189d;

    /* renamed from: f */
    private long f25191f;

    /* renamed from: i */
    private C6714a f25194i;

    /* renamed from: e */
    private C6751c f25190e = null;

    /* renamed from: h */
    private Set<AbstractC6709a> f25193h = new HashSet();

    /* renamed from: g */
    private long f25192g = 86400000;

    /* renamed from: com.umeng.commonsdk.statistics.idtracking.e$a */
    /* loaded from: classes.dex */
    public static class C6714a {

        /* renamed from: a */
        private Context f25195a;

        /* renamed from: b */
        private Set<String> f25196b = new HashSet();

        public C6714a(Context context) {
            this.f25195a = context;
        }

        /* renamed from: a */
        public synchronized void mo24066a() {
            if (!this.f25196b.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (String str : this.f25196b) {
                    sb.append(str);
                    sb.append(',');
                }
                sb.deleteCharAt(sb.length() - 1);
                PreferenceWrapper.getDefault(this.f25195a).edit().putString("invld_id", sb.toString()).commit();
            }
        }

        /* renamed from: a */
        public synchronized boolean mo24067a(String str) {
            return !this.f25196b.contains(str);
        }

        /* renamed from: b */
        public synchronized void mo24068b() {
            String[] split;
            String string = PreferenceWrapper.getDefault(this.f25195a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (split = string.split(",")) != null) {
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f25196b.add(str);
                    }
                }
            }
        }

        /* renamed from: b */
        public synchronized void mo24069b(String str) {
            this.f25196b.add(str);
        }

        /* renamed from: c */
        public void mo24070c(String str) {
            this.f25196b.remove(str);
        }
    }

    C6713e(Context context) {
        this.f25194i = null;
        this.f25189d = new File(context.getFilesDir(), f25187c);
        C6714a c6714a = new C6714a(context);
        this.f25194i = c6714a;
        c6714a.mo24068b();
    }

    /* renamed from: a */
    public static synchronized C6713e m29225a(Context context) {
        C6713e c6713e;
        synchronized (C6713e.class) {
            if (f25186b == null) {
                C6713e c6713e2 = new C6713e(context);
                f25186b = c6713e2;
                c6713e2.m29228a(new C6715f(context));
                f25186b.m29228a(new C6710b(context));
                f25186b.m29228a(new C6719j(context));
                f25186b.m29228a(new C6712d(context));
                f25186b.m29228a(new C6711c(context));
                f25186b.m29228a(new C6716g(context));
                f25186b.m29228a(new C6718i());
                if (FieldManager.allow(C6774b.f25346G)) {
                    f25186b.m29228a(new C6717h(context));
                }
                f25186b.mo24064f();
            }
            c6713e = f25186b;
        }
        return c6713e;
    }

    /* renamed from: a */
    public static synchronized void m29226a() {
        synchronized (C6713e.class) {
            C6713e c6713e = f25186b;
            if (c6713e != null) {
                c6713e.mo24063e();
                f25186b = null;
            }
        }
    }

    /* renamed from: a */
    private void m29227a(C6751c c6751c) {
        Map<String, C6744b> map;
        if (c6751c == null || (map = c6751c.f25281a) == null) {
            return;
        }
        if (map.containsKey("mac") && !FieldManager.allow(C6774b.f25390h)) {
            c6751c.f25281a.remove("mac");
        }
        if (c6751c.f25281a.containsKey("imei") && !FieldManager.allow(C6774b.f25389g)) {
            c6751c.f25281a.remove("imei");
        }
        if (c6751c.f25281a.containsKey("android_id") && !FieldManager.allow(C6774b.f25391i)) {
            c6751c.f25281a.remove("android_id");
        }
        if (c6751c.f25281a.containsKey("serial") && !FieldManager.allow(C6774b.f25392j)) {
            c6751c.f25281a.remove("serial");
        }
        if (c6751c.f25281a.containsKey("idfa") && !FieldManager.allow(C6774b.f25405w)) {
            c6751c.f25281a.remove("idfa");
        }
        if (!c6751c.f25281a.containsKey("oaid") || FieldManager.allow(C6774b.f25346G)) {
            return;
        }
        c6751c.f25281a.remove("oaid");
    }

    /* renamed from: a */
    private boolean m29228a(AbstractC6709a abstractC6709a) {
        if (this.f25194i.mo24067a(abstractC6709a.mo24054b())) {
            return this.f25193h.add(abstractC6709a);
        }
        if (!AnalyticsConstants.UM_DEBUG) {
            return false;
        }
        MLog.m29120w("invalid domain: " + abstractC6709a.mo24054b());
        return false;
    }

    /* renamed from: b */
    private void m29229b(C6751c c6751c) {
        byte[] mo23648a;
        synchronized (f25188j) {
            if (c6751c != null) {
                try {
                    synchronized (this) {
                        m29227a(c6751c);
                        mo23648a = new C6477be().mo23648a(c6751c);
                    }
                    if (mo23648a != null) {
                        HelperUtils.writeFile(this.f25189d, mo23648a);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: h */
    private synchronized void m29230h() {
        C6751c c6751c = new C6751c();
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (AbstractC6709a abstractC6709a : this.f25193h) {
            if (abstractC6709a.mo24055c()) {
                if (abstractC6709a.mo24056d() != null) {
                    hashMap.put(abstractC6709a.mo24054b(), abstractC6709a.mo24056d());
                }
                if (abstractC6709a.mo24057e() != null && !abstractC6709a.mo24057e().isEmpty()) {
                    arrayList.addAll(abstractC6709a.mo24057e());
                }
            }
        }
        c6751c.mo24192a(arrayList);
        c6751c.mo24193a(hashMap);
        synchronized (this) {
            this.f25190e = c6751c;
        }
    }

    /* renamed from: i */
    private C6751c m29231i() {
        Throwable th;
        FileInputStream fileInputStream;
        synchronized (f25188j) {
            if (!this.f25189d.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(this.f25189d);
                try {
                    try {
                        byte[] readStreamToByteArray = HelperUtils.readStreamToByteArray(fileInputStream);
                        C6751c c6751c = new C6751c();
                        new C6468ay().mo23629a(c6751c, readStreamToByteArray);
                        HelperUtils.safeClose(fileInputStream);
                        return c6751c;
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
    public void mo24059a(long j) {
        this.f25192g = j;
    }

    /* renamed from: b */
    public synchronized void mo24060b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f25191f >= this.f25192g) {
            boolean z = false;
            for (AbstractC6709a abstractC6709a : this.f25193h) {
                if (abstractC6709a.mo24055c() && abstractC6709a.mo24053a()) {
                    z = true;
                    if (!abstractC6709a.mo24055c()) {
                        this.f25194i.mo24069b(abstractC6709a.mo24054b());
                    }
                }
            }
            if (z) {
                m29230h();
                this.f25194i.mo24066a();
                mo24065g();
            }
            this.f25191f = currentTimeMillis;
        }
    }

    /* renamed from: c */
    public synchronized C6751c mo24061c() {
        return this.f25190e;
    }

    /* renamed from: d */
    public String mo24062d() {
        return null;
    }

    /* renamed from: e */
    public synchronized void mo24063e() {
        if (f25186b == null) {
            return;
        }
        boolean z = false;
        for (AbstractC6709a abstractC6709a : this.f25193h) {
            if (abstractC6709a.mo24055c() && abstractC6709a.mo24057e() != null && !abstractC6709a.mo24057e().isEmpty()) {
                abstractC6709a.mo24052a((List<C6737a>) null);
                z = true;
            }
        }
        if (z) {
            this.f25190e.mo24198b(false);
            mo24065g();
        }
    }

    /* renamed from: f */
    public synchronized void mo24064f() {
        C6751c m29231i = m29231i();
        if (m29231i == null) {
            return;
        }
        m29227a(m29231i);
        ArrayList<AbstractC6709a> arrayList = new ArrayList(this.f25193h.size());
        synchronized (this) {
            this.f25190e = m29231i;
            for (AbstractC6709a abstractC6709a : this.f25193h) {
                abstractC6709a.mo24051a(this.f25190e);
                if (!abstractC6709a.mo24055c()) {
                    arrayList.add(abstractC6709a);
                }
            }
            for (AbstractC6709a abstractC6709a2 : arrayList) {
                this.f25193h.remove(abstractC6709a2);
            }
            m29230h();
        }
    }

    /* renamed from: g */
    public synchronized void mo24065g() {
        C6751c c6751c = this.f25190e;
        if (c6751c != null) {
            m29229b(c6751c);
        }
    }
}
