package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.e8 */
/* loaded from: classes.dex */
public class C3735e8 {

    /* renamed from: a */
    public volatile AbstractC4005w8 f15628a;

    /* renamed from: b */
    public volatile AbstractC4018x6 f15629b;

    static {
        C3764g7.m6183a();
    }

    /* renamed from: a */
    public final int m6273a() {
        if (this.f15629b != null) {
            return ((C3988v6) this.f15629b).zza.length;
        }
        if (this.f15628a != null) {
            return this.f15628a.mo5602e();
        }
        return 0;
    }

    /* renamed from: b */
    public final AbstractC4018x6 m6272b() {
        if (this.f15629b != null) {
            return this.f15629b;
        }
        synchronized (this) {
            if (this.f15629b != null) {
                return this.f15629b;
            }
            if (this.f15628a == null) {
                this.f15629b = AbstractC4018x6.f16140a;
            } else {
                this.f15629b = this.f15628a.mo5603d();
            }
            return this.f15629b;
        }
    }

    /* renamed from: c */
    public final void m6271c(AbstractC4005w8 w8Var) {
        if (this.f15628a == null) {
            synchronized (this) {
                if (this.f15628a == null) {
                    try {
                        this.f15628a = w8Var;
                        this.f15629b = AbstractC4018x6.f16140a;
                    } catch (C3705c8 unused) {
                        this.f15628a = w8Var;
                        this.f15629b = AbstractC4018x6.f16140a;
                    }
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3735e8)) {
            return false;
        }
        C3735e8 e8Var = (C3735e8) obj;
        AbstractC4005w8 w8Var = this.f15628a;
        AbstractC4005w8 w8Var2 = e8Var.f15628a;
        if (w8Var == null && w8Var2 == null) {
            return m6272b().equals(e8Var.m6272b());
        }
        if (w8Var != null && w8Var2 != null) {
            return w8Var.equals(w8Var2);
        }
        if (w8Var != null) {
            e8Var.m6271c(w8Var.mo5554a());
            return w8Var.equals(e8Var.f15628a);
        }
        m6271c(w8Var2.mo5554a());
        return this.f15628a.equals(w8Var2);
    }

    public int hashCode() {
        return 1;
    }
}
