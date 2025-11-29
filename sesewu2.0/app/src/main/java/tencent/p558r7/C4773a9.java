package tencent.p558r7;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p186f7.AbstractC1896t;
import tencent.p248h7.C2236a;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.a9 */
/* loaded from: classes.dex */
public final class C4773a9 extends AbstractC4781b4 {

    /* renamed from: d */
    public AbstractC4960q3 f18670d;

    /* renamed from: e */
    public volatile Boolean f18671e;

    /* renamed from: f */
    public final AbstractC4932o f18672f;

    /* renamed from: g */
    public final C4978r9 f18673g;

    /* renamed from: i */
    public final AbstractC4932o f18675i;

    /* renamed from: h */
    public final List f18674h = new ArrayList();

    /* renamed from: c */
    public final ServiceConnectionC5073z8 f18669c = new ServiceConnectionC5073z8(this);

    public C4773a9(C4866i5 i5Var) {
        super(i5Var);
        this.f18673g = new C4978r9(i5Var.f18962n);
        this.f18672f = new C4881j8(this, i5Var);
        this.f18675i = new C4905l8(this, i5Var);
    }

    /* renamed from: w */
    public static void m4342w(C4773a9 a9Var, ComponentName componentName) {
        a9Var.mo4266h();
        if (a9Var.f18670d != null) {
            a9Var.f18670d = null;
            a9Var.f18755a.mo4174d().f19586n.m3908b("Disconnected from device MeasurementService", componentName);
            a9Var.mo4266h();
            a9Var.m4341x();
        }
    }

    @Override // tencent.p558r7.AbstractC4781b4
    /* renamed from: k */
    public final boolean mo3936k() {
        return false;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0274 A[Catch: all -> 0x02d7, TRY_ENTER, TryCatch #34 {all -> 0x02d7, blocks: (B:34:0x00dd, B:36:0x00e3, B:38:0x00f0, B:40:0x00f6, B:44:0x010c, B:46:0x0111, B:52:0x012b, B:53:0x0130, B:54:0x0133, B:57:0x0139, B:59:0x014d, B:62:0x0160, B:64:0x0166, B:65:0x016a, B:66:0x016d, B:68:0x0170, B:70:0x0184, B:73:0x0197, B:75:0x019d, B:76:0x01a1, B:77:0x01a4, B:80:0x01a8, B:81:0x01b6, B:90:0x01da, B:92:0x01e6, B:94:0x01f6, B:95:0x0203, B:135:0x0274, B:137:0x027a, B:138:0x027d, B:145:0x029d, B:152:0x02b2), top: B:217:0x00dd }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0308 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02ca A[SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4353l(tencent.p558r7.AbstractC4960q3 r28, tencent.p217g7.AbstractC2140a r29, tencent.p558r7.C4991sa r30) {
        /*
            Method dump skipped, instructions count: 893
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4773a9.m4353l(tencent.r7.q3, tencent.g7.a, tencent.r7.sa):void");
    }

    /* renamed from: m */
    public final void m4352m(C4788c cVar) {
        boolean z;
        mo4266h();
        m4334i();
        C4866i5 i5Var = this.f18755a;
        C4776b bVar = i5Var.f18954f;
        C4996t3 r = i5Var.m4160r();
        byte[] b0 = r.f18755a.m4178A().m4011b0(cVar);
        if (b0.length > 131072) {
            r.f18755a.mo4174d().f19579g.m3909a("Conditional user property too long for local database. Sending directly to service");
            z = false;
        } else {
            z = r.m3932o(2, b0);
        }
        C4788c cVar2 = new C4788c(cVar);
        m4345t(new RunnableC4953p8(this, m4348q(true), z, cVar2, cVar));
    }

    /* renamed from: n */
    public final boolean m4351n() {
        mo4266h();
        m4334i();
        return this.f18670d != null;
    }

    /* renamed from: o */
    public final boolean m4350o() {
        mo4266h();
        m4334i();
        return !m4349p() || this.f18755a.m4178A().m3999m0() >= ((Integer) C4924n3.f19175i0.m4056a(null)).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x011e  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m4349p() {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4773a9.m4349p():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ef  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x015c -> B:43:0x0169). Please submit an issue!!! */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p558r7.C4991sa m4348q(boolean r38) {
        /*
            Method dump skipped, instructions count: 776
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4773a9.m4348q(boolean):tencent.r7.sa");
    }

    /* renamed from: r */
    public final void m4347r() {
        mo4266h();
        this.f18755a.mo4174d().f19586n.m3908b("Processing queued up service tasks", Integer.valueOf(this.f18674h.size()));
        for (Runnable runnable : this.f18674h) {
            try {
                runnable.run();
            } catch (RuntimeException e) {
                this.f18755a.mo4174d().f19578f.m3908b("Task exception while flushing queue", e);
            }
        }
        this.f18674h.clear();
        this.f18675i.m4043a();
    }

    /* renamed from: s */
    public final void m4346s() {
        mo4266h();
        C4978r9 r9Var = this.f18673g;
        Objects.requireNonNull((C2384c) r9Var.f19372a);
        r9Var.f19373b = SystemClock.elapsedRealtime();
        AbstractC4932o oVar = this.f18672f;
        C4836g gVar = this.f18755a.f18955g;
        oVar.m4042c(((Long) C4924n3.f19138J.m4056a(null)).longValue());
    }

    /* renamed from: t */
    public final void m4345t(Runnable runnable) {
        mo4266h();
        if (m4351n()) {
            runnable.run();
            return;
        }
        int size = this.f18674h.size();
        C4866i5 i5Var = this.f18755a;
        C4836g gVar = i5Var.f18955g;
        if (size >= 1000) {
            i5Var.mo4174d().f19578f.m3909a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.f18674h.add(runnable);
        this.f18675i.m4042c(60000L);
        m4341x();
    }

    /* renamed from: u */
    public final boolean m4344u() {
        C4776b bVar = this.f18755a.f18954f;
        return true;
    }

    /* renamed from: v */
    public final Boolean m4343v() {
        return this.f18671e;
    }

    /* renamed from: x */
    public final void m4341x() {
        mo4266h();
        m4334i();
        if (!m4351n()) {
            if (m4349p()) {
                ServiceConnectionC5073z8 z8Var = this.f18669c;
                z8Var.f19602c.mo4266h();
                Context context = z8Var.f19602c.f18755a.f18949a;
                synchronized (z8Var) {
                    if (z8Var.f19600a) {
                        z8Var.f19602c.f18755a.mo4174d().f19586n.m3909a("Connection attempt already in progress");
                    } else if (z8Var.f19601b == null || (!z8Var.f19601b.m8680d() && !z8Var.f19601b.m8681c())) {
                        z8Var.f19601b = new C5020v3(context, Looper.getMainLooper(), z8Var, z8Var);
                        z8Var.f19602c.f18755a.mo4174d().f19586n.m3909a("Connecting to remote service");
                        z8Var.f19600a = true;
                        Objects.requireNonNull(z8Var.f19601b, "null reference");
                        z8Var.f19601b.m8683a();
                    } else {
                        z8Var.f19602c.f18755a.mo4174d().f19586n.m3909a("Already awaiting connection attempt");
                    }
                }
            } else if (!this.f18755a.f18955g.m4256A()) {
                C4866i5 i5Var = this.f18755a;
                C4776b bVar = i5Var.f18954f;
                List<ResolveInfo> queryIntentServices = i5Var.f18949a.getPackageManager().queryIntentServices(new Intent().setClassName(this.f18755a.f18949a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
                if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                    this.f18755a.mo4174d().f19578f.m3909a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
                    return;
                }
                Intent intent = new Intent("com.google.android.gms.measurement.START");
                C4866i5 i5Var2 = this.f18755a;
                Context context2 = i5Var2.f18949a;
                C4776b bVar2 = i5Var2.f18954f;
                intent.setComponent(new ComponentName(context2, "com.google.android.gms.measurement.AppMeasurementService"));
                ServiceConnectionC5073z8 z8Var2 = this.f18669c;
                z8Var2.f19602c.mo4266h();
                Context context3 = z8Var2.f19602c.f18755a.f18949a;
                C2236a b = C2236a.m8323b();
                synchronized (z8Var2) {
                    if (z8Var2.f19600a) {
                        z8Var2.f19602c.f18755a.mo4174d().f19586n.m3909a("Connection attempt already in progress");
                        return;
                    }
                    z8Var2.f19602c.f18755a.mo4174d().f19586n.m3909a("Using local app measurement service");
                    z8Var2.f19600a = true;
                    b.m8324a(context3, intent, z8Var2.f19602c.f18669c, 129);
                }
            }
        }
    }

    /* renamed from: y */
    public final void m4340y() {
        mo4266h();
        m4334i();
        ServiceConnectionC5073z8 z8Var = this.f18669c;
        if (z8Var.f19601b != null && (z8Var.f19601b.m8681c() || z8Var.f19601b.m8680d())) {
            C5020v3 v3Var = z8Var.f19601b;
            v3Var.f8964t.incrementAndGet();
            synchronized (v3Var.f8955k) {
                int size = v3Var.f8955k.size();
                for (int i = 0; i < size; i++) {
                    AbstractC1896t<?> tVar = v3Var.f8955k.get(i);
                    synchronized (tVar) {
                        tVar.f9025a = null;
                    }
                }
                v3Var.f8955k.clear();
            }
            synchronized (v3Var.f8951g) {
                v3Var.f8952h = null;
            }
            v3Var.m8675i(1, null);
        }
        z8Var.f19601b = null;
        try {
            C2236a.m8323b().m8322c(this.f18755a.f18949a, this.f18669c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f18670d = null;
    }

    /* renamed from: z */
    public final void m4339z(AtomicReference atomicReference) {
        mo4266h();
        m4334i();
        m4345t(new RunnableC4821e8(this, atomicReference, m4348q(false)));
    }
}
