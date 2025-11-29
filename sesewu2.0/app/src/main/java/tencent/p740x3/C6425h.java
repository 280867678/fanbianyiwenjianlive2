package tencent.p740x3;

import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: tencent.x3.h */
/* loaded from: classes.dex */
public final class C6425h extends C6423g7<C6481l> {

    /* renamed from: j */
    public C6481l f24250j;

    /* renamed from: k */
    public C6499m7 f24251k;

    /* renamed from: o */
    public AtomicBoolean f24255o = new AtomicBoolean(false);

    /* renamed from: p */
    public AbstractC6480k7<C6519n7> f24256p = new C6430d();

    /* renamed from: l */
    public C6454j f24252l = new C6454j();

    /* renamed from: m */
    public C6414g f24253m = new C6414g();

    /* renamed from: n */
    public C6402f f24254n = new C6402f();

    /* renamed from: tencent.x3.h$a */
    /* loaded from: classes.dex */
    public class C6426a extends AbstractRunnableC6484l2 {
        public C6426a() {
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6425h.this.f24252l.m1591a();
        }
    }

    /* renamed from: tencent.x3.h$b */
    /* loaded from: classes.dex */
    public class C6427b extends AbstractRunnableC6484l2 {
        public C6427b() {
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6537p0.m1545a();
            Collections.emptyMap();
            C6425h.this.m1598k();
        }
    }

    /* renamed from: tencent.x3.h$c */
    /* loaded from: classes.dex */
    public class C6428c extends AbstractRunnableC6484l2 {

        /* renamed from: tencent.x3.h$c$a */
        /* loaded from: classes.dex */
        public class C6429a extends AbstractRunnableC6484l2 {

            /* renamed from: a */
            public final /* synthetic */ boolean f24260a;

            /* renamed from: b */
            public final /* synthetic */ String f24261b;

            public C6429a(boolean z, String str) {
                this.f24260a = z;
                this.f24261b = str;
            }

            @Override // tencent.p740x3.AbstractRunnableC6484l2
            /* renamed from: a */
            public final void mo1479a() {
                C6425h.this.f24254n.m1607a();
                boolean z = this.f24260a;
                C6402f fVar = C6425h.this.f24254n;
                if (z != fVar.f24225j || !this.f24261b.equals(fVar.f24224i)) {
                    C6537p0.m1545a();
                    Collections.emptyMap();
                    C6425h.this.m1598k();
                }
            }
        }

        public C6428c() {
        }

        /* JADX WARN: Can't wrap try/catch for region: R(16:2|(7:94|3|(1:5)(1:6)|7|(1:9)|10|(1:12))|86|15|(5:17|(3:22|24|(5:27|(1:41)(7:92|31|88|32|(2:34|40)|39|40)|42|(3:44|(1:46)|47)|48)(10:26|(1:51)|90|54|(3:56|(3:58|(1:60)(2:61|(1:63)(1:64))|65)(1:66)|67)|(1:69)|72|(1:79)(1:78)|(1:82)|(2:84|85)(1:96)))|23|24|(0)(0))|49|(0)|90|54|(0)|(0)|72|(1:74)|79|(1:82)|(0)(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x01bb, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x01bc, code lost:
            r0.getLocalizedMessage();
            tencent.p740x3.C6537p0.m1545a();
            tencent.p740x3.C6537p0.m1544b("Error fetching Install Id", "Exception happened during fetching Install Id", r0);
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00be A[Catch: Exception -> 0x0150, TryCatch #1 {Exception -> 0x0150, blocks: (B:15:0x0085, B:17:0x0091, B:19:0x009f, B:22:0x00ae, B:24:0x00b6, B:27:0x00be, B:29:0x00c8, B:40:0x00ec, B:42:0x00f6, B:44:0x00fc, B:46:0x0106, B:47:0x013b, B:48:0x013e, B:49:0x0140, B:51:0x0144, B:38:0x00e8), top: B:86:0x0085 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00fc A[Catch: Exception -> 0x0150, TryCatch #1 {Exception -> 0x0150, blocks: (B:15:0x0085, B:17:0x0091, B:19:0x009f, B:22:0x00ae, B:24:0x00b6, B:27:0x00be, B:29:0x00c8, B:40:0x00ec, B:42:0x00f6, B:44:0x00fc, B:46:0x0106, B:47:0x013b, B:48:0x013e, B:49:0x0140, B:51:0x0144, B:38:0x00e8), top: B:86:0x0085 }] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0144 A[Catch: Exception -> 0x0150, TRY_LEAVE, TryCatch #1 {Exception -> 0x0150, blocks: (B:15:0x0085, B:17:0x0091, B:19:0x009f, B:22:0x00ae, B:24:0x00b6, B:27:0x00be, B:29:0x00c8, B:40:0x00ec, B:42:0x00f6, B:44:0x00fc, B:46:0x0106, B:47:0x013b, B:48:0x013e, B:49:0x0140, B:51:0x0144, B:38:0x00e8), top: B:86:0x0085 }] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0167 A[Catch: Exception -> 0x01bb, TryCatch #3 {Exception -> 0x01bb, blocks: (B:54:0x015e, B:56:0x0167, B:58:0x0173, B:61:0x0188, B:63:0x0197, B:64:0x019d, B:65:0x01a1, B:67:0x01a7, B:69:0x01ab), top: B:90:0x015e }] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01ab A[Catch: Exception -> 0x01bb, TRY_LEAVE, TryCatch #3 {Exception -> 0x01bb, blocks: (B:54:0x015e, B:56:0x0167, B:58:0x0173, B:61:0x0188, B:63:0x0197, B:64:0x019d, B:65:0x01a1, B:67:0x01a7, B:69:0x01ab), top: B:90:0x015e }] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01dc  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01eb A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:84:0x01f0  */
        /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void mo1479a() {
            /*
                Method dump skipped, instructions count: 522
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.C6425h.C6428c.mo1479a():void");
        }
    }

    /* renamed from: tencent.x3.h$d */
    /* loaded from: classes.dex */
    public class C6430d implements AbstractC6480k7<C6519n7> {
        public C6430d() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final void mo1472a(C6519n7 n7Var) {
            C6519n7 n7Var2 = n7Var;
            C6425h.this.m1598k();
            HashMap hashMap = new HashMap();
            hashMap.put("previous_state", n7Var2.f24474a.name());
            hashMap.put("current_state", n7Var2.f24475b.name());
            C6537p0.m1545a();
        }
    }

    public C6425h(C6499m7 m7Var) {
        super("IdProvider");
        this.f24250j = null;
        this.f24251k = m7Var;
        this.f24250j = new C6481l();
        this.f24251k.mo1506j(this.f24256p);
    }

    @Override // tencent.p740x3.C6423g7
    /* renamed from: j */
    public final void mo1506j(AbstractC6480k7<C6481l> k7Var) {
        super.mo1506j(k7Var);
    }

    /* renamed from: k */
    public final void m1598k() {
        mo1542e(new C6428c());
    }

    /* renamed from: l */
    public final void m1597l() {
        mo1542e(new C6426a());
        mo1542e(new C6427b());
    }
}
