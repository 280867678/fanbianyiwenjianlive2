package tencent.p740x3;

import android.os.Bundle;
import java.util.HashMap;
import tencent.p740x3.C6535p;

/* renamed from: tencent.x3.m7 */
/* loaded from: classes.dex */
public final class C6499m7 extends C6423g7<C6519n7> {

    /* renamed from: j */
    public ComponentCallbacks2C6551q f24423j;

    /* renamed from: k */
    public C6519n7 f24424k;

    /* renamed from: l */
    public AbstractC6480k7<C6535p> f24425l;

    /* renamed from: tencent.x3.m7$a */
    /* loaded from: classes.dex */
    public class C6500a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6480k7 f24426a;

        /* renamed from: b */
        public final /* synthetic */ C6519n7 f24427b;

        public C6500a(C6499m7 m7Var, AbstractC6480k7 k7Var, C6519n7 n7Var) {
            this.f24426a = k7Var;
            this.f24427b = n7Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            this.f24426a.mo1472a(this.f24427b);
        }
    }

    /* renamed from: tencent.x3.m7$b */
    /* loaded from: classes.dex */
    public class C6501b implements AbstractC6480k7<C6535p> {
        public C6501b() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final /* synthetic */ void mo1472a(C6535p pVar) {
            Bundle bundle;
            C6535p pVar2 = pVar;
            int i = C6502c.f24429a[pVar2.f24500a.ordinal()];
            if (i == 1) {
                C6499m7.m1569k(C6499m7.this, true);
            } else if (i == 2) {
                C6499m7.m1569k(C6499m7.this, false);
            } else if (i == 3 && (bundle = pVar2.f24501b) != null && bundle.containsKey("trim_memory_level") && bundle.getInt("trim_memory_level") == 20) {
                C6499m7.m1569k(C6499m7.this, false);
            }
        }
    }

    /* renamed from: tencent.x3.m7$c */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C6502c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24429a;

        static {
            C6535p.EnumC6536a.values();
            int[] iArr = new int[10];
            f24429a = iArr;
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24429a[8] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24429a[9] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C6499m7(ComponentCallbacks2C6551q qVar) {
        super("AppStateChangeProvider");
        this.f24424k = null;
        C6501b bVar = new C6501b();
        this.f24425l = bVar;
        this.f24423j = qVar;
        EnumC6489l7 l7Var = EnumC6489l7.UNKNOWN;
        this.f24424k = new C6519n7(l7Var, l7Var);
        qVar.mo1506j(bVar);
    }

    /* renamed from: k */
    public static /* synthetic */ void m1569k(C6499m7 m7Var, boolean z) {
        EnumC6489l7 l7Var = z ? EnumC6489l7.FOREGROUND : EnumC6489l7.BACKGROUND;
        EnumC6489l7 l7Var2 = m7Var.f24424k.f24475b;
        if (l7Var2 != l7Var) {
            m7Var.f24424k = new C6519n7(l7Var2, l7Var);
            m7Var.m1570a();
        }
    }

    /* renamed from: a */
    public final void m1570a() {
        String str = "AppStateChangeRule: prev " + this.f24424k.f24474a + " stateData.currentState:" + this.f24424k.f24475b;
        HashMap hashMap = new HashMap();
        hashMap.put("previous_state", this.f24424k.f24474a.name());
        hashMap.put("current_state", this.f24424k.f24475b.name());
        C6537p0.m1545a();
        C6519n7 n7Var = this.f24424k;
        mo1542e(new C6452i7(this, new C6519n7(n7Var.f24474a, n7Var.f24475b)));
    }

    @Override // tencent.p740x3.C6423g7
    /* renamed from: j */
    public final void mo1506j(AbstractC6480k7<C6519n7> k7Var) {
        super.mo1506j(k7Var);
        mo1542e(new C6500a(this, k7Var, this.f24424k));
    }
}
