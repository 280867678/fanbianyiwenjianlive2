package tencent.p620t7;

import java.util.concurrent.ExecutionException;
import javax.annotation.concurrent.GuardedBy;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.m */
/* loaded from: classes.dex */
public final class C5420m implements AbstractC5419l {

    /* renamed from: a */
    public final Object f20537a = new Object();

    /* renamed from: b */
    public final int f20538b;

    /* renamed from: c */
    public final C5410d0<Void> f20539c;
    @GuardedBy("mLock")

    /* renamed from: d */
    public int f20540d;
    @GuardedBy("mLock")

    /* renamed from: e */
    public int f20541e;
    @GuardedBy("mLock")

    /* renamed from: f */
    public int f20542f;
    @GuardedBy("mLock")

    /* renamed from: g */
    public Exception f20543g;
    @GuardedBy("mLock")

    /* renamed from: h */
    public boolean f20544h;

    public C5420m(int i, C5410d0<Void> d0Var) {
        this.f20538b = i;
        this.f20539c = d0Var;
    }

    @Override // tencent.p620t7.AbstractC5407c
    /* renamed from: a */
    public final void mo3365a() {
        synchronized (this.f20537a) {
            this.f20542f++;
            this.f20544h = true;
            m3366b();
        }
    }

    @GuardedBy("mLock")
    /* renamed from: b */
    public final void m3366b() {
        if (this.f20540d + this.f20541e + this.f20542f != this.f20538b) {
            return;
        }
        if (this.f20543g != null) {
            C5410d0<Void> d0Var = this.f20539c;
            int i = this.f20541e;
            int i2 = this.f20538b;
            StringBuilder sb = new StringBuilder(54);
            sb.append(i);
            sb.append(" out of ");
            sb.append(i2);
            sb.append(" underlying tasks failed");
            d0Var.m3385m(new ExecutionException(sb.toString(), this.f20543g));
        } else if (this.f20544h) {
            this.f20539c.m3383o();
        } else {
            this.f20539c.m3384n(null);
        }
    }

    @Override // tencent.p620t7.AbstractC5409d
    /* renamed from: c */
    public final void mo3364c(Exception exc) {
        synchronized (this.f20537a) {
            this.f20541e++;
            this.f20543g = exc;
            m3366b();
        }
    }

    @Override // tencent.p620t7.AbstractC5411e
    /* renamed from: d */
    public final void mo3363d(Object obj) {
        synchronized (this.f20537a) {
            this.f20540d++;
            m3366b();
        }
    }
}
