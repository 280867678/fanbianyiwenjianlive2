package com.tencent.open.p413a;

import android.os.Environment;
import android.text.TextUtils;
import com.tencent.connect.common.Constants;
import com.tencent.open.p413a.C4189d;
import com.tencent.open.utils.C4234e;
import java.io.File;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.a.f */
/* loaded from: classes.dex */
public class C4195f {

    /* renamed from: a */
    public static C4195f f18897a = null;

    /* renamed from: c */
    protected static final C4187b f18898c = new C4187b(m5592c(), C4188c.f18891m, C4188c.f18885g, C4188c.f18886h, C4188c.f18881c, C4188c.f18887i, 10, C4188c.f18883e, C4188c.f18892n);

    /* renamed from: d */
    private static boolean f18899d = false;

    /* renamed from: b */
    protected C4186a f18900b = new C4186a(f18898c);

    /* renamed from: a */
    public static C4195f m5599a() {
        if (f18897a == null) {
            synchronized (C4195f.class) {
                if (f18897a == null) {
                    f18897a = new C4195f();
                    f18899d = true;
                }
            }
        }
        return f18897a;
    }

    private C4195f() {
    }

    /* renamed from: a */
    protected void m5598a(int i, String str, String str2, Throwable th) {
        C4186a aVar;
        if (f18899d) {
            String b = C4234e.m5501b();
            if (!TextUtils.isEmpty(b)) {
                String str3 = b + " SDK_VERSION:" + Constants.SDK_VERSION;
                if (this.f18900b != null) {
                    C4194e.f18896a.m5577b(32, Thread.currentThread(), System.currentTimeMillis(), "openSDK_LOG", str3, null);
                    this.f18900b.m5577b(32, Thread.currentThread(), System.currentTimeMillis(), "openSDK_LOG", str3, null);
                    f18899d = false;
                } else {
                    return;
                }
            }
        }
        C4194e.f18896a.m5577b(i, Thread.currentThread(), System.currentTimeMillis(), str, str2, th);
        if (C4189d.C4190a.m5610a(C4188c.f18880b, i) && (aVar = this.f18900b) != null) {
            aVar.m5577b(i, Thread.currentThread(), System.currentTimeMillis(), str, str2, th);
        }
    }

    /* renamed from: a */
    public static final void m5597a(String str, String str2) {
        m5599a().m5598a(1, str, str2, null);
    }

    /* renamed from: b */
    public static final void m5594b(String str, String str2) {
        m5599a().m5598a(2, str, str2, null);
    }

    /* renamed from: a */
    public static final void m5596a(String str, String str2, Throwable th) {
        m5599a().m5598a(2, str, str2, th);
    }

    /* renamed from: c */
    public static final void m5591c(String str, String str2) {
        m5599a().m5598a(4, str, str2, null);
    }

    /* renamed from: d */
    public static final void m5589d(String str, String str2) {
        m5599a().m5598a(8, str, str2, null);
    }

    /* renamed from: e */
    public static final void m5588e(String str, String str2) {
        m5599a().m5598a(16, str, str2, null);
    }

    /* renamed from: b */
    public static final void m5593b(String str, String str2, Throwable th) {
        m5599a().m5598a(16, str, str2, th);
    }

    /* renamed from: b */
    public static void m5595b() {
        synchronized (C4195f.class) {
            m5599a().m5590d();
            if (f18897a != null) {
                f18897a = null;
            }
        }
    }

    /* renamed from: c */
    protected static File m5592c() {
        String str = C4188c.f18882d;
        boolean z = false;
        try {
            C4189d.C4192c b = C4189d.C4191b.m5608b();
            if (b != null) {
                if (b.m5601c() > C4188c.f18884f) {
                    z = true;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (z) {
            return new File(Environment.getExternalStorageDirectory(), str);
        }
        return new File(C4234e.m5500c(), str);
    }

    /* renamed from: d */
    protected void m5590d() {
        C4186a aVar = this.f18900b;
        if (aVar != null) {
            aVar.a();
            this.f18900b.m5634b();
            this.f18900b = null;
        }
    }
}
