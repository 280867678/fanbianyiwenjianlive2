package cd;

import android.support.annotation.RestrictTo;
import java.util.concurrent.Executor;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̙ */
/* loaded from: classes6.dex */
public class C1111 extends AbstractC1113 {

    /* renamed from: ̙̙ */
    private static volatile C1111 f3445;
    @AbstractC22905

    /* renamed from: ̙̖ */
    private AbstractC1113 f3446 = new C1114();
    @AbstractC22905

    /* renamed from: ̙̗ */
    private AbstractC1113 f3447 = this.f3446;
    @AbstractC22905

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    private static final Executor f69556 = new ExecutorC1110();
    @AbstractC22905

    /* renamed from: ̖̙ */
    private static final Executor f3444 = new ExecutorC1109();

    private C1111() {
    }

    @AbstractC22905
    /* renamed from: ̗ */
    public static C1111 m68798() {
        if (f3445 != null) {
            return f3445;
        }
        synchronized (C1111.class) {
            if (f3445 == null) {
                f3445 = new C1111();
            }
        }
        return f3445;
    }

    /* renamed from: ̗ */
    public void m68797(@AbstractC22926 AbstractC1113 r1) {
        if (r1 == null) {
            r1 = this.f3446;
        }
        this.f3447 = r1;
    }

    @Override // cd.AbstractC1113
    /* renamed from: ̗ */
    public void mo68659(Runnable runnable) {
        this.f3447.mo68659(runnable);
    }

    @Override // cd.AbstractC1113
    /* renamed from: ̖ */
    public void mo68660(Runnable runnable) {
        this.f3447.mo68660(runnable);
    }

    @AbstractC22905
    /* renamed from: ̖ */
    public static Executor m68799() {
        return f69556;
    }

    @AbstractC22905
    /* renamed from: ̗̙ */
    public static Executor m68796() {
        return f3444;
    }

    @Override // cd.AbstractC1113
    /* renamed from: ̗̗ */
    public boolean mo68658() {
        return this.f3447.mo68658();
    }
}
