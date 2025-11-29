package tencent.p740x3;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import tencent.p676v1.C5708a;
import tencent.p709w3.AbstractC6048c;

/* renamed from: tencent.x3.j0 */
/* loaded from: classes.dex */
public final class C6456j0 extends C6423g7<C6445i0> {

    /* renamed from: m */
    public long f24334m;

    /* renamed from: n */
    public long f24335n;

    /* renamed from: p */
    public C6499m7 f24337p;

    /* renamed from: j */
    public AtomicLong f24331j = new AtomicLong(0);

    /* renamed from: k */
    public AtomicLong f24332k = new AtomicLong(0);

    /* renamed from: l */
    public AtomicBoolean f24333l = new AtomicBoolean(true);

    /* renamed from: q */
    public AbstractC6480k7<C6519n7> f24338q = new C6457a();

    /* renamed from: o */
    public List<AbstractC6048c> f24336o = new ArrayList();

    /* renamed from: tencent.x3.j0$a */
    /* loaded from: classes.dex */
    public class C6457a implements AbstractC6480k7<C6519n7> {
        public C6457a() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final void mo1472a(C6519n7 n7Var) {
            EnumC6524o0 o0Var = EnumC6524o0.FOREGROUND;
            int i = C6460d.f24342a[n7Var.f24475b.ordinal()];
            if (i == 1) {
                C6456j0 j0Var = C6456j0.this;
                j0Var.mo1542e(new C6482l0(j0Var, o0Var, false));
            } else if (i == 2) {
                C6456j0 j0Var2 = C6456j0.this;
                j0Var2.mo1542e(new C6491m0(j0Var2, o0Var, false));
            }
        }
    }

    /* renamed from: tencent.x3.j0$b */
    /* loaded from: classes.dex */
    public class C6458b extends AbstractRunnableC6484l2 {
        public C6458b() {
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6456j0.this.f24335n = C5708a.m2867u("initial_run_time", Long.MIN_VALUE);
        }
    }

    /* renamed from: tencent.x3.j0$c */
    /* loaded from: classes.dex */
    public class C6459c extends AbstractRunnableC6484l2 {
        public C6459c() {
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6456j0.this.f24335n = Long.MIN_VALUE;
        }
    }

    /* renamed from: tencent.x3.j0$d */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C6460d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24342a;

        static {
            EnumC6489l7.values();
            int[] iArr = new int[3];
            f24342a = iArr;
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24342a[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C6456j0(C6499m7 m7Var) {
        super("ReportingProvider");
        this.f24337p = m7Var;
        m7Var.mo1506j(this.f24338q);
        mo1542e(new C6458b());
    }

    /* renamed from: k */
    public static void m1586k(C6456j0 j0Var, EnumC6524o0 o0Var, EnumC6504n0 n0Var, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (j0Var.f24335n == Long.MIN_VALUE) {
            j0Var.f24335n = currentTimeMillis;
            C5708a.m2885l("initial_run_time", currentTimeMillis);
        }
        j0Var.mo1542e(new C6452i7(j0Var, new C6445i0(o0Var, currentTimeMillis, j0Var.f24335n, o0Var.equals(EnumC6524o0.FOREGROUND) ? j0Var.f24334m : 60000L, n0Var, z)));
    }
}
