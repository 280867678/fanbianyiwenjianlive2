package tencent.p740x3;

import java.util.Timer;
import java.util.TimerTask;

/* renamed from: tencent.x3.q1 */
/* loaded from: classes.dex */
public final class C6553q1 {

    /* renamed from: a */
    public Timer f24550a;

    /* renamed from: b */
    public C6554a f24551b;

    /* renamed from: c */
    public C6568r1 f24552c;

    /* renamed from: tencent.x3.q1$a */
    /* loaded from: classes.dex */
    public class C6554a extends TimerTask {
    }

    public C6553q1(C6568r1 r1Var) {
        this.f24552c = r1Var;
    }

    /* renamed from: a */
    public final synchronized void m1530a() {
        Timer timer = this.f24550a;
        if (timer != null) {
            timer.cancel();
            this.f24550a = null;
        }
        this.f24551b = null;
    }
}
