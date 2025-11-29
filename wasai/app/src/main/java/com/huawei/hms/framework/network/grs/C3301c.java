package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.local.C3317b;
import com.huawei.hms.framework.network.grs.p322a.C3280a;
import com.huawei.hms.framework.network.grs.p322a.C3282c;
import com.huawei.hms.framework.network.grs.p323b.C3298h;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.huawei.hms.framework.network.grs.c */
/* loaded from: classes.dex */
public class C3301c {

    /* renamed from: a */
    private static final String f15739a = "c";

    /* renamed from: b */
    private static ExecutorService f15740b = ExecutorsUtils.newCachedThreadPool("GRS_GrsClient-Init");

    /* renamed from: c */
    private GrsBaseInfo f15741c;

    /* renamed from: d */
    private boolean f15742d;

    /* renamed from: e */
    private final Object f15743e;

    /* renamed from: f */
    private Context f15744f;

    /* renamed from: g */
    private C3298h f15745g;

    /* renamed from: h */
    private C3280a f15746h;

    /* renamed from: i */
    private C3282c f15747i;

    /* renamed from: j */
    private C3277a f15748j;

    /* renamed from: k */
    private Future<Boolean> f15749k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3301c(Context context, GrsBaseInfo grsBaseInfo) {
        this.f15742d = false;
        this.f15743e = new Object();
        this.f15744f = context.getApplicationContext();
        this.f15745g = new C3298h();
        this.f15747i = new C3282c(this.f15744f);
        this.f15746h = new C3280a(this.f15747i, this.f15745g);
        m8841a(grsBaseInfo);
        this.f15748j = new C3277a(this.f15741c, this.f15746h, this.f15745g);
        if (!this.f15742d) {
            synchronized (this.f15743e) {
                if (!this.f15742d) {
                    final GrsBaseInfo grsBaseInfo2 = this.f15741c;
                    final Context context2 = this.f15744f;
                    this.f15749k = f15740b.submit(new Callable<Boolean>() { // from class: com.huawei.hms.framework.network.grs.c.1
                        /* renamed from: a */
                        public Boolean call() {
                            new C3317b(context2).m8788a(grsBaseInfo2);
                            C3301c cVar = C3301c.this;
                            cVar.m8832a(cVar.f15747i.m8921c());
                            C3301c.this.f15746h.m8936a(grsBaseInfo2, context2);
                            return Boolean.valueOf(C3301c.this.f15742d = true);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3301c(GrsBaseInfo grsBaseInfo) {
        this.f15742d = false;
        this.f15743e = new Object();
        m8841a(grsBaseInfo);
    }

    /* renamed from: a */
    private void m8841a(GrsBaseInfo grsBaseInfo) {
        try {
            this.f15741c = grsBaseInfo.clone();
        } catch (CloneNotSupportedException e) {
            Logger.m8951w(f15739a, "GrsClient catch CloneNotSupportedException", e);
            this.f15741c = grsBaseInfo.copy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8832a(Map<String, ?> map) {
        if (map == null || map.isEmpty()) {
            Logger.m8954v(f15739a, "sp's content is empty.");
            return;
        }
        for (String str : map.keySet()) {
            if (str.endsWith("time")) {
                String a = this.f15747i.m8924a(str, "");
                long j = 0;
                if (!TextUtils.isEmpty(a) && a.matches("\\d+")) {
                    try {
                        j = Long.parseLong(a);
                    } catch (NumberFormatException e) {
                        Logger.m8951w(f15739a, "convert expire time from String to Long catch NumberFormatException.", e);
                    }
                }
                if (!m8842a(j)) {
                    Logger.m8956i(f15739a, "init interface auto clear some invalid sp's data.");
                    this.f15747i.m8925a(str.substring(0, str.length() - 4));
                    this.f15747i.m8925a(str);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m8842a(long j) {
        return System.currentTimeMillis() - j <= 604800000;
    }

    /* renamed from: c */
    private boolean m8829c() {
        try {
            if (this.f15749k != null) {
                return this.f15749k.get(10L, TimeUnit.SECONDS).booleanValue();
            }
            return false;
        } catch (InterruptedException e) {
            Logger.m8951w(f15739a, "init compute task interrupted.", e);
            return false;
        } catch (CancellationException unused) {
            Logger.m8956i(f15739a, "init compute task canceled.");
            return false;
        } catch (ExecutionException e2) {
            Logger.m8951w(f15739a, "init compute task failed.", e2);
            return false;
        } catch (TimeoutException unused2) {
            Logger.m8952w(f15739a, "init compute task timed out");
            return false;
        } catch (Exception e3) {
            Logger.m8951w(f15739a, "init compute task occur unknown Exception", e3);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m8834a(String str, String str2) {
        if (this.f15741c == null || str == null || str2 == null) {
            Logger.m8952w(f15739a, "invalid para!");
            return null;
        } else if (m8829c()) {
            return this.f15748j.m8942a(str, str2, this.f15744f);
        } else {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Map<String, String> m8836a(String str) {
        if (this.f15741c != null && str != null) {
            return m8829c() ? this.f15748j.m8946a(str, this.f15744f) : new HashMap();
        }
        Logger.m8952w(f15739a, "invalid para!");
        return new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m8835a(String str, IQueryUrlsCallBack iQueryUrlsCallBack) {
        if (iQueryUrlsCallBack == null) {
            Logger.m8952w(f15739a, "IQueryUrlsCallBack is must not null for process continue.");
        } else if (this.f15741c == null || str == null) {
            iQueryUrlsCallBack.onCallBackFail(-6);
        } else if (m8829c()) {
            this.f15748j.m8945a(str, iQueryUrlsCallBack, this.f15744f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m8833a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack) {
        if (iQueryUrlCallBack == null) {
            Logger.m8952w(f15739a, "IQueryUrlCallBack is must not null for process continue.");
        } else if (this.f15741c == null || str == null || str2 == null) {
            iQueryUrlCallBack.onCallBackFail(-6);
        } else if (m8829c()) {
            this.f15748j.m8941a(str, str2, iQueryUrlCallBack, this.f15744f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m8843a() {
        GrsBaseInfo grsBaseInfo;
        Context context;
        if (!m8829c() || (grsBaseInfo = this.f15741c) == null || (context = this.f15744f) == null) {
            return false;
        }
        this.f15746h.m8930b(grsBaseInfo, context);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m8837a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !(obj instanceof C3301c)) {
            return false;
        }
        return this.f15741c.compare(((C3301c) obj).f15741c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m8831b() {
        if (m8829c()) {
            String grsParasKey = this.f15741c.getGrsParasKey(false, true, this.f15744f);
            this.f15747i.m8925a(grsParasKey);
            C3282c cVar = this.f15747i;
            cVar.m8925a(grsParasKey + "time");
            this.f15745g.m8846a(grsParasKey);
        }
    }
}
