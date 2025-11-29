package tencent.p465o7;

import android.os.SystemClock;
import java.util.Objects;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.d2 */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC3714d2 implements Runnable {

    /* renamed from: a */
    public final long f15595a = System.currentTimeMillis();

    /* renamed from: b */
    public final long f15596b = SystemClock.elapsedRealtime();

    /* renamed from: c */
    public final boolean f15597c;

    /* renamed from: d */
    public final /* synthetic */ C3879o2 f15598d;

    public AbstractRunnableC3714d2(C3879o2 o2Var, boolean z) {
        this.f15598d = o2Var;
        Objects.requireNonNull((C2384c) o2Var.f15971b);
        Objects.requireNonNull((C2384c) o2Var.f15971b);
        this.f15597c = z;
    }

    /* renamed from: a */
    public abstract void mo5550a();

    /* renamed from: b */
    public void mo5584b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f15598d.f15976g) {
            mo5584b();
            return;
        }
        try {
            mo5550a();
        } catch (Exception e) {
            this.f15598d.m5821a(e, false, this.f15597c);
            mo5584b();
        }
    }
}
