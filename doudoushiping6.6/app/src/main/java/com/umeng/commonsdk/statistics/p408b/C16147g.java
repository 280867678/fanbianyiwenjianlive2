package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.proguard.C16050au;
import com.umeng.commonsdk.proguard.C16057ba;
import com.umeng.commonsdk.statistics.C16111a;
import com.umeng.commonsdk.statistics.C16184g;
import com.umeng.commonsdk.statistics.p407a.C16114c;
import com.umeng.commonsdk.statistics.p407a.C16115d;
import com.umeng.commonsdk.statistics.p409c.C16165a;
import com.umeng.commonsdk.statistics.proto.C16191a;
import com.umeng.commonsdk.statistics.proto.C16205c;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.umeng.commonsdk.statistics.b.g */
/* loaded from: classes3.dex */
public class C16147g {

    /* renamed from: a */
    public static final long f50240a = 86400000;

    /* renamed from: b */
    public static C16147g f50241b;

    /* renamed from: j */
    private static Object f50242j = new Object();

    /* renamed from: d */
    private File f50244d;

    /* renamed from: f */
    private long f50246f;

    /* renamed from: i */
    private C16148a f50249i;

    /* renamed from: c */
    private final String f50243c = "umeng_it.cache";

    /* renamed from: e */
    private C16205c f50245e = null;

    /* renamed from: h */
    private Set<AbstractC16143c> f50248h = new HashSet();

    /* renamed from: g */
    private long f50247g = 86400000;

    /* renamed from: c */
    public String m23821c() {
        return null;
    }

    C16147g(Context context) {
        this.f50249i = null;
        this.f50244d = new File(context.getFilesDir(), "umeng_it.cache");
        this.f50249i = new C16148a(context);
        this.f50249i.m23813b();
    }

    /* renamed from: a */
    public static synchronized C16147g m23825a(Context context) {
        C16147g gVar;
        synchronized (C16147g.class) {
            if (f50241b == null) {
                f50241b = new C16147g(context);
                f50241b.m23824a(new C16149h(context));
                f50241b.m23824a(new C16144d(context));
                f50241b.m23824a(new C16161t(context));
                f50241b.m23824a(new C16146f(context));
                f50241b.m23824a(new C16145e(context));
                f50241b.m23824a(new C16150i(context));
                f50241b.m23824a(new C16153l());
                f50241b.m23824a(new C16162u(context));
                C16160s sVar = new C16160s(context);
                if (!TextUtils.isEmpty(sVar.mo23798f())) {
                    f50241b.m23824a(sVar);
                }
                C16152k kVar = new C16152k(context);
                if (kVar.m23809g()) {
                    f50241b.m23824a(kVar);
                    f50241b.m23824a(new C16151j(context));
                    kVar.m23807i();
                }
                if (C16184g.f50387b != 1) {
                    f50241b.m23824a(new C16159r(context));
                    f50241b.m23824a(new C16156o(context));
                    f50241b.m23824a(new C16158q(context));
                    f50241b.m23824a(new C16157p(context));
                    f50241b.m23824a(new C16155n(context));
                    f50241b.m23824a(new C16154m(context));
                }
                f50241b.m23819e();
            }
            gVar = f50241b;
        }
        return gVar;
    }

    /* renamed from: a */
    private boolean m23824a(AbstractC16143c cVar) {
        if (this.f50249i.m23814a(cVar.m23832b())) {
            return this.f50248h.add(cVar);
        }
        if (!C16111a.f50125f) {
            return false;
        }
        C16115d.m23955d("invalid domain: " + cVar.m23832b());
        return false;
    }

    /* renamed from: a */
    public void m23826a(long j) {
        this.f50247g = j;
    }

    /* renamed from: a */
    public synchronized void m23827a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f50246f >= this.f50247g) {
            boolean z = false;
            for (AbstractC16143c cVar : this.f50248h) {
                if (cVar.m23831c() && cVar.m23837a()) {
                    z = true;
                    if (!cVar.m23831c()) {
                        this.f50249i.m23812b(cVar.m23832b());
                    }
                }
            }
            if (z) {
                m23817g();
                this.f50249i.m23815a();
                m23818f();
            }
            this.f50246f = currentTimeMillis;
        }
    }

    /* renamed from: b */
    public synchronized C16205c m23822b() {
        return this.f50245e;
    }

    /* renamed from: g */
    private synchronized void m23817g() {
        C16205c cVar = new C16205c();
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (AbstractC16143c cVar2 : this.f50248h) {
            if (cVar2.m23831c()) {
                if (cVar2.m23830d() != null) {
                    hashMap.put(cVar2.m23832b(), cVar2.m23830d());
                }
                if (cVar2.m23829e() != null && !cVar2.m23829e().isEmpty()) {
                    arrayList.addAll(cVar2.m23829e());
                }
            }
        }
        cVar.m23636a(arrayList);
        cVar.m23635a(hashMap);
        synchronized (this) {
            this.f50245e = cVar;
        }
    }

    /* renamed from: d */
    public synchronized void m23820d() {
        boolean z = false;
        for (AbstractC16143c cVar : this.f50248h) {
            if (cVar.m23831c() && cVar.m23829e() != null && !cVar.m23829e().isEmpty()) {
                cVar.m23833a((List<C16191a>) null);
                z = true;
            }
        }
        if (z) {
            this.f50245e.m23632b(false);
            m23818f();
        }
    }

    /* renamed from: e */
    public synchronized void m23819e() {
        C16205c h = m23816h();
        if (h != null) {
            ArrayList<AbstractC16143c> arrayList = new ArrayList(this.f50248h.size());
            synchronized (this) {
                this.f50245e = h;
                for (AbstractC16143c cVar : this.f50248h) {
                    cVar.m23835a(this.f50245e);
                    if (!cVar.m23831c()) {
                        arrayList.add(cVar);
                    }
                }
                for (AbstractC16143c cVar2 : arrayList) {
                    this.f50248h.remove(cVar2);
                }
                m23817g();
            }
        }
    }

    /* renamed from: f */
    public synchronized void m23818f() {
        if (this.f50245e != null) {
            m23823a(this.f50245e);
        }
    }

    /* renamed from: h */
    private C16205c m23816h() {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        synchronized (f50242j) {
            if (!this.f50244d.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(this.f50244d);
                try {
                    try {
                        byte[] b = C16114c.m23977b(fileInputStream);
                        C16205c cVar = new C16205c();
                        new C16050au().m24357a(cVar, b);
                        C16114c.m23975c(fileInputStream);
                        return cVar;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        C16114c.m23975c(fileInputStream);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C16114c.m23975c(fileInputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
                C16114c.m23975c(fileInputStream);
                throw th;
            }
        }
    }

    /* renamed from: a */
    private void m23823a(C16205c cVar) {
        byte[] a;
        synchronized (f50242j) {
            if (cVar != null) {
                try {
                    synchronized (this) {
                        a = new C16057ba().m24342a(cVar);
                    }
                    if (a != null) {
                        C16114c.m23983a(this.f50244d, a);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.b.g$a */
    /* loaded from: classes3.dex */
    public static class C16148a {

        /* renamed from: a */
        private Context f50250a;

        /* renamed from: b */
        private Set<String> f50251b = new HashSet();

        public C16148a(Context context) {
            this.f50250a = context;
        }

        /* renamed from: a */
        public synchronized boolean m23814a(String str) {
            return !this.f50251b.contains(str);
        }

        /* renamed from: b */
        public synchronized void m23812b(String str) {
            this.f50251b.add(str);
        }

        /* renamed from: c */
        public void m23811c(String str) {
            this.f50251b.remove(str);
        }

        /* renamed from: a */
        public synchronized void m23815a() {
            if (!this.f50251b.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (String str : this.f50251b) {
                    sb.append(str);
                    sb.append(',');
                }
                sb.deleteCharAt(sb.length() - 1);
                C16165a.m23797a(this.f50250a).edit().putString("invld_id", sb.toString()).commit();
            }
        }

        /* renamed from: b */
        public synchronized void m23813b() {
            String[] split;
            String string = C16165a.m23797a(this.f50250a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (split = string.split(C16737c.f52602r)) != null) {
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f50251b.add(str);
                    }
                }
            }
        }
    }
}
