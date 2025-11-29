package tencent.p620t7;

import java.util.Objects;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.i */
/* loaded from: classes.dex */
public class C5416i<TResult> {

    /* renamed from: a */
    public final C5410d0<TResult> f20533a = new C5410d0<>();

    /* renamed from: a */
    public boolean m3368a(Exception exc) {
        C5410d0<TResult> d0Var = this.f20533a;
        Objects.requireNonNull(d0Var);
        C5817h0.m2430p(exc, "Exception must not be null");
        synchronized (d0Var.f20525a) {
            if (d0Var.f20527c) {
                return false;
            }
            d0Var.f20527c = true;
            d0Var.f20530f = exc;
            d0Var.f20526b.m3386b(d0Var);
            return true;
        }
    }

    /* renamed from: b */
    public boolean m3367b(TResult tresult) {
        C5410d0<TResult> d0Var = this.f20533a;
        synchronized (d0Var.f20525a) {
            if (d0Var.f20527c) {
                return false;
            }
            d0Var.f20527c = true;
            d0Var.f20529e = tresult;
            d0Var.f20526b.m3386b(d0Var);
            return true;
        }
    }
}
