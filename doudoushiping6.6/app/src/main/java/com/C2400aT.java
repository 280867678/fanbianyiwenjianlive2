package com;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import arm.af;
import arm.e7;
import arm.f9;
import arm.if;
import arm.jf;
import arm.nf;
import arm.o6;
import arm.q6;
import arm.u8;
import arm.ve;
import arm.we;
import arm.xe;
import arm.ye;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: ۢۖۖۖۢۢۢۢۢۢۢۢۖۖۖۖۖۖۖۖۢۢۢۖۖۖۢۖۖۖ */
/* renamed from: com.aT */
/* loaded from: classes6.dex */
public final class C2400aT<R> implements we, if, af {

    /* renamed from: D */
    public static final boolean f4501D = Log.isLoggable("Request", 2);

    /* renamed from: A */
    public int f4502A;

    /* renamed from: B */
    public boolean f4503B;

    /* renamed from: C */
    public RuntimeException f4504C;

    /* renamed from: a */
    public final String f4505a;

    /* renamed from: b */
    public final AbstractC3955cV f4506b;

    /* renamed from: c */
    public final Object f4507c;

    /* renamed from: d */
    public final ye<R> f4508d;

    /* renamed from: e */
    public final AbstractC11442rV f4509e;

    /* renamed from: f */
    public final Context f4510f;

    /* renamed from: g */
    public final C7986kI f4511g;

    /* renamed from: h */
    public final Object f4512h;

    /* renamed from: i */
    public final Class<R> f4513i;

    /* renamed from: j */
    public final ve<?> f4514j;

    /* renamed from: k */
    public final int f4515k;

    /* renamed from: l */
    public final int f4516l;

    /* renamed from: m */
    public final EnumC8499mm f4517m;

    /* renamed from: n */
    public final jf<R> f4518n;

    /* renamed from: o */
    public final List<ye<R>> f4519o;

    /* renamed from: p */
    public final nf<? super R> f4520p;

    /* renamed from: q */
    public final Executor f4521q;

    /* renamed from: r */
    public f9<R> f4522r;

    /* renamed from: s */
    public C11361pu f4523s;

    /* renamed from: t */
    public long f4524t;

    /* renamed from: u */
    public volatile C11364px f4525u;

    /* renamed from: v */
    public EnumC2397aQ f4526v;

    /* renamed from: w */
    public Drawable f4527w;

    /* renamed from: x */
    public Drawable f4528x;

    /* renamed from: y */
    public Drawable f4529y;

    /* renamed from: z */
    public int f4530z;

    public C2400aT(Context context, o6 o6Var, Object obj, Object obj2, Class<R> cls, ve<?> veVar, int i, int i2, q6 q6Var, jf<R> jfVar, ye<R> yeVar, List<ye<R>> list, xe xeVar, u8 u8Var, nf<? super R> nfVar, Executor executor) {
        this.f4505a = f4501D ? String.valueOf(super.hashCode()) : null;
        this.f4506b = new C3956cW();
        this.f4507c = obj;
        this.f4510f = context;
        this.f4511g = o6Var;
        this.f4512h = obj2;
        this.f4513i = cls;
        this.f4514j = veVar;
        this.f4515k = i;
        this.f4516l = i2;
        this.f4517m = q6Var;
        this.f4518n = jfVar;
        this.f4508d = yeVar;
        this.f4519o = list;
        this.f4509e = xeVar;
        this.f4525u = u8Var;
        this.f4520p = nfVar;
        this.f4521q = executor;
        this.f4526v = EnumC2397aQ.PENDING;
        if (this.f4504C == null && o6Var.f26087h) {
            this.f4504C = new RuntimeException("Glide request origin trace");
        }
    }

    /* renamed from: a */
    public final Drawable m67793a(int i) {
        Resources.Theme theme = this.f4514j.f38320u;
        if (theme == null) {
            theme = this.f4510f.getTheme();
        }
        C7986kI kIVar = this.f4511g;
        return C11370qC.m33718a(kIVar, kIVar, i, theme);
    }

    /* renamed from: a */
    public boolean m67794a() {
        boolean z;
        synchronized (this.f4507c) {
            z = this.f4526v == EnumC2397aQ.COMPLETE;
        }
        return z;
    }

    /* renamed from: a */
    public boolean m67788a(AbstractC2398aR aRVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        ve<?> veVar;
        EnumC8499mm mmVar;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        ve<?> veVar2;
        EnumC8499mm mmVar2;
        int size2;
        if (!(aRVar instanceof C2400aT)) {
            return false;
        }
        synchronized (this.f4507c) {
            i = this.f4515k;
            i2 = this.f4516l;
            obj = this.f4512h;
            cls = this.f4513i;
            veVar = this.f4514j;
            mmVar = this.f4517m;
            size = this.f4519o != null ? this.f4519o.size() : 0;
        }
        C2400aT aTVar = (C2400aT) aRVar;
        synchronized (aTVar.f4507c) {
            i3 = aTVar.f4515k;
            i4 = aTVar.f4516l;
            obj2 = aTVar.f4512h;
            cls2 = aTVar.f4513i;
            veVar2 = aTVar.f4514j;
            mmVar2 = aTVar.f4517m;
            size2 = aTVar.f4519o != null ? aTVar.f4519o.size() : 0;
        }
        return i == i3 && i2 == i4 && C12065tH.m31485a(obj, obj2) && cls.equals(cls2) && veVar.equals(veVar2) && mmVar == mmVar2 && size == size2;
    }

    /* renamed from: b */
    public boolean m67787b() {
        boolean z;
        synchronized (this.f4507c) {
            z = this.f4526v == EnumC2397aQ.CLEARED;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0088 A[Catch: all -> 0x00a4, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0015, B:8:0x001f, B:9:0x0027, B:13:0x0030, B:14:0x003a, B:16:0x003c, B:18:0x0042, B:20:0x0048, B:21:0x004f, B:23:0x0051, B:25:0x005f, B:26:0x0067, B:27:0x006c, B:29:0x0072, B:31:0x0078, B:33:0x007c, B:39:0x0088, B:40:0x0091, B:42:0x0095, B:43:0x009a, B:45:0x009c, B:46:0x00a3), top: B:50:0x0003 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m67786c() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f4507c
            monitor-enter(r0)
            r4.m67785d()     // Catch: java.lang.Throwable -> La4
            com.cV r1 = r4.f4506b     // Catch: java.lang.Throwable -> La4
            r1.mo57204a()     // Catch: java.lang.Throwable -> La4
            long r1 = com.C11371qD.m33717a()     // Catch: java.lang.Throwable -> La4
            r4.f4524t = r1     // Catch: java.lang.Throwable -> La4
            java.lang.Object r1 = r4.f4512h     // Catch: java.lang.Throwable -> La4
            if (r1 != 0) goto L3c
            int r1 = r4.f4515k     // Catch: java.lang.Throwable -> La4
            int r2 = r4.f4516l     // Catch: java.lang.Throwable -> La4
            boolean r1 = com.C12065tH.m31489a(r1, r2)     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto L27
            int r1 = r4.f4515k     // Catch: java.lang.Throwable -> La4
            r4.f4530z = r1     // Catch: java.lang.Throwable -> La4
            int r1 = r4.f4516l     // Catch: java.lang.Throwable -> La4
            r4.f4502A = r1     // Catch: java.lang.Throwable -> La4
        L27:
            android.graphics.drawable.Drawable r1 = r4.m67784e()     // Catch: java.lang.Throwable -> La4
            if (r1 != 0) goto L2f
            r1 = 5
            goto L30
        L2f:
            r1 = 3
        L30:
            com.A r2 = new com.A     // Catch: java.lang.Throwable -> La4
            java.lang.String r3 = "Received null model"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> La4
            r4.m67791a(r2, r1)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La4
            return
        L3c:
            com.aQ r1 = r4.f4526v     // Catch: java.lang.Throwable -> La4
            com.aQ r2 = com.EnumC2397aQ.RUNNING     // Catch: java.lang.Throwable -> La4
            if (r1 == r2) goto L9c
            com.aQ r1 = r4.f4526v     // Catch: java.lang.Throwable -> La4
            com.aQ r2 = com.EnumC2397aQ.COMPLETE     // Catch: java.lang.Throwable -> La4
            if (r1 != r2) goto L51
            arm.f9<R> r1 = r4.f4522r     // Catch: java.lang.Throwable -> La4
            com.do r2 = com.EnumC4534do.MEMORY_CACHE     // Catch: java.lang.Throwable -> La4
            r4.m67790a(r1, r2)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La4
            return
        L51:
            com.aQ r1 = com.EnumC2397aQ.WAITING_FOR_SIZE     // Catch: java.lang.Throwable -> La4
            r4.f4526v = r1     // Catch: java.lang.Throwable -> La4
            int r1 = r4.f4515k     // Catch: java.lang.Throwable -> La4
            int r2 = r4.f4516l     // Catch: java.lang.Throwable -> La4
            boolean r1 = com.C12065tH.m31489a(r1, r2)     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto L67
            int r1 = r4.f4515k     // Catch: java.lang.Throwable -> La4
            int r2 = r4.f4516l     // Catch: java.lang.Throwable -> La4
            r4.m67792a(r1, r2)     // Catch: java.lang.Throwable -> La4
            goto L6c
        L67:
            arm.jf<R> r1 = r4.f4518n     // Catch: java.lang.Throwable -> La4
            r1.m60335b(r4)     // Catch: java.lang.Throwable -> La4
        L6c:
            com.aQ r1 = r4.f4526v     // Catch: java.lang.Throwable -> La4
            com.aQ r2 = com.EnumC2397aQ.RUNNING     // Catch: java.lang.Throwable -> La4
            if (r1 == r2) goto L78
            com.aQ r1 = r4.f4526v     // Catch: java.lang.Throwable -> La4
            com.aQ r2 = com.EnumC2397aQ.WAITING_FOR_SIZE     // Catch: java.lang.Throwable -> La4
            if (r1 != r2) goto L91
        L78:
            com.rV r1 = r4.f4509e     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto L85
            boolean r1 = r1.m33546c(r4)     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto L83
            goto L85
        L83:
            r1 = 0
            goto L86
        L85:
            r1 = 1
        L86:
            if (r1 == 0) goto L91
            arm.jf<R> r1 = r4.f4518n     // Catch: java.lang.Throwable -> La4
            android.graphics.drawable.Drawable r2 = r4.m67783f()     // Catch: java.lang.Throwable -> La4
            r1.m60336b(r2)     // Catch: java.lang.Throwable -> La4
        L91:
            boolean r1 = com.C2400aT.f4501D     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto L9a
            long r1 = r4.f4524t     // Catch: java.lang.Throwable -> La4
            com.C11371qD.m33716a(r1)     // Catch: java.lang.Throwable -> La4
        L9a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La4
            return
        L9c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> La4
            java.lang.String r2 = "Cannot restart a running request"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> La4
            throw r1     // Catch: java.lang.Throwable -> La4
        La4:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La4
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C2400aT.m67786c():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0043 A[Catch: all -> 0x0059, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0011, B:8:0x0013, B:10:0x0025, B:11:0x002a, B:13:0x002e, B:14:0x0033, B:16:0x0037, B:22:0x0043, B:23:0x004c, B:24:0x0050), top: B:31:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void clear() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f4507c
            monitor-enter(r0)
            r4.m67785d()     // Catch: java.lang.Throwable -> L59
            com.cV r1 = r4.f4506b     // Catch: java.lang.Throwable -> L59
            r1.mo57204a()     // Catch: java.lang.Throwable -> L59
            com.aQ r1 = r4.f4526v     // Catch: java.lang.Throwable -> L59
            com.aQ r2 = com.EnumC2397aQ.CLEARED     // Catch: java.lang.Throwable -> L59
            if (r1 != r2) goto L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            return
        L13:
            r4.m67785d()     // Catch: java.lang.Throwable -> L59
            com.cV r1 = r4.f4506b     // Catch: java.lang.Throwable -> L59
            r1.mo57204a()     // Catch: java.lang.Throwable -> L59
            arm.jf<R> r1 = r4.f4518n     // Catch: java.lang.Throwable -> L59
            r1.m60338a(r4)     // Catch: java.lang.Throwable -> L59
            com.pu r1 = r4.f4523s     // Catch: java.lang.Throwable -> L59
            r2 = 0
            if (r1 == 0) goto L2a
            r1.m33749a()     // Catch: java.lang.Throwable -> L59
            r4.f4523s = r2     // Catch: java.lang.Throwable -> L59
        L2a:
            arm.f9<R> r1 = r4.f4522r     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L33
            arm.f9<R> r1 = r4.f4522r     // Catch: java.lang.Throwable -> L59
            r4.f4522r = r2     // Catch: java.lang.Throwable -> L59
            r2 = r1
        L33:
            com.rV r1 = r4.f4509e     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L40
            boolean r1 = r1.m33545d(r4)     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L3e
            goto L40
        L3e:
            r1 = 0
            goto L41
        L40:
            r1 = 1
        L41:
            if (r1 == 0) goto L4c
            arm.jf<R> r1 = r4.f4518n     // Catch: java.lang.Throwable -> L59
            android.graphics.drawable.Drawable r3 = r4.m67783f()     // Catch: java.lang.Throwable -> L59
            r1.m60340a(r3)     // Catch: java.lang.Throwable -> L59
        L4c:
            com.aQ r1 = com.EnumC2397aQ.CLEARED     // Catch: java.lang.Throwable -> L59
            r4.f4526v = r1     // Catch: java.lang.Throwable -> L59
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            if (r2 == 0) goto L58
            com.px r0 = r4.f4525u
            r0.m33748a(r2)
        L58:
            return
        L59:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C2400aT.clear():void");
    }

    /* renamed from: d */
    public final void m67785d() {
        if (this.f4503B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    /* renamed from: e */
    public final Drawable m67784e() {
        int i;
        if (this.f4529y == null) {
            ve<?> veVar = this.f4514j;
            Drawable drawable = veVar.f38314o;
            this.f4529y = drawable;
            if (drawable == null && (i = veVar.f38315p) > 0) {
                this.f4529y = m67793a(i);
            }
        }
        return this.f4529y;
    }

    /* renamed from: f */
    public final Drawable m67783f() {
        int i;
        if (this.f4528x == null) {
            ve<?> veVar = this.f4514j;
            Drawable drawable = veVar.f38306g;
            this.f4528x = drawable;
            if (drawable == null && (i = veVar.f38307h) > 0) {
                this.f4528x = m67793a(i);
            }
        }
        return this.f4528x;
    }

    /* renamed from: g */
    public final boolean m67782g() {
        AbstractC11442rV rVVar = this.f4509e;
        return rVVar == null || !rVVar.m33550a().m33548b();
    }

    /* renamed from: h */
    public final void m67781h() {
        int i;
        AbstractC11442rV rVVar = this.f4509e;
        if (rVVar == null || rVVar.m33546c(this)) {
            Drawable drawable = null;
            if (this.f4512h == null) {
                drawable = m67784e();
            }
            if (drawable == null) {
                if (this.f4527w == null) {
                    ve<?> veVar = this.f4514j;
                    Drawable drawable2 = veVar.f38304e;
                    this.f4527w = drawable2;
                    if (drawable2 == null && (i = veVar.f38305f) > 0) {
                        this.f4527w = m67793a(i);
                    }
                }
                drawable = this.f4527w;
            }
            if (drawable == null) {
                drawable = m67783f();
            }
            this.f4518n.m60333c(drawable);
        }
    }

    public boolean isRunning() {
        boolean z;
        synchronized (this.f4507c) {
            if (!(this.f4526v == EnumC2397aQ.RUNNING || this.f4526v == EnumC2397aQ.WAITING_FOR_SIZE)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    public void pause() {
        synchronized (this.f4507c) {
            if (isRunning()) {
                clear();
            }
        }
    }

    /* renamed from: a */
    public final void m67791a(C2013A a, int i) {
        boolean z;
        this.f4506b.mo57204a();
        synchronized (this.f4507c) {
            a.setOrigin(this.f4504C);
            int i2 = this.f4511g.f26088i;
            if (i2 <= i) {
                String str = "Load failed for " + this.f4512h + " with size [" + this.f4530z + "x" + this.f4502A + "]";
                if (i2 <= 4) {
                    a.logRootCauses("Glide");
                }
            }
            this.f4523s = null;
            this.f4526v = EnumC2397aQ.FAILED;
            boolean z2 = true;
            this.f4503B = true;
            if (this.f4519o != null) {
                Iterator<ye<R>> it2 = this.f4519o.iterator();
                z = false;
                while (it2.hasNext()) {
                    z |= it2.next().m33438a(a, this.f4512h, this.f4518n, m67782g());
                }
            } else {
                z = false;
            }
            if (this.f4508d == null || !this.f4508d.m33438a(a, this.f4512h, this.f4518n, m67782g())) {
                z2 = false;
            }
            if (!z && !z2) {
                m67781h();
            }
            this.f4503B = false;
            AbstractC11442rV rVVar = this.f4509e;
            if (rVVar != null) {
                rVVar.m33547b(this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m67790a(f9<?> f9Var, e7 e7Var) {
        Throwable th;
        this.f4506b.mo57204a();
        f9<?> f9Var2 = null;
        try {
            synchronized (this.f4507c) {
                try {
                    this.f4523s = null;
                    if (f9Var == null) {
                        m67791a(new C2013A("Expected to receive a Resource<R> with an object of " + this.f4513i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object d = f9Var.mo67801d();
                    try {
                        if (d != null && this.f4513i.isAssignableFrom(d.getClass())) {
                            AbstractC11442rV rVVar = this.f4509e;
                            if (!(rVVar == null || rVVar.m33549a(this))) {
                                this.f4522r = null;
                                this.f4526v = EnumC2397aQ.COMPLETE;
                                this.f4525u.m33748a(f9Var);
                                return;
                            }
                            m67789a(f9Var, d, e7Var);
                            return;
                        }
                        this.f4522r = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.f4513i);
                        sb.append(" but instead got ");
                        sb.append(d != null ? d.getClass() : "");
                        sb.append("{");
                        sb.append(d);
                        sb.append("} inside Resource{");
                        sb.append(f9Var);
                        sb.append("}.");
                        sb.append(d != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        m67791a(new C2013A(sb.toString()), 5);
                        this.f4525u.m33748a(f9Var);
                    } catch (Throwable th2) {
                        th = th2;
                        f9Var2 = f9Var;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (f9Var2 != null) {
                this.f4525u.m33748a(f9Var2);
            }
            throw th4;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public final void m67789a(f9<R> f9Var, R r, e7 e7Var) {
        boolean z;
        boolean g = m67782g();
        this.f4526v = EnumC2397aQ.COMPLETE;
        this.f4522r = f9Var;
        if (this.f4511g.f26088i <= 3) {
            StringBuilder a = C7565hQ.m44562a("Finished loading ");
            a.append(r.getClass().getSimpleName());
            a.append(" from ");
            a.append(e7Var);
            a.append(" for ");
            a.append(this.f4512h);
            a.append(" with size [");
            a.append(this.f4530z);
            a.append("x");
            a.append(this.f4502A);
            a.append("] in ");
            a.append(C11371qD.m33716a(this.f4524t));
            a.append(" ms");
            a.toString();
        }
        boolean z2 = true;
        this.f4503B = true;
        try {
            if (this.f4519o != null) {
                Iterator<ye<R>> it2 = this.f4519o.iterator();
                z = false;
                while (it2.hasNext()) {
                    z |= it2.next().m33437a(r, this.f4512h, this.f4518n, e7Var, g);
                }
            } else {
                z = false;
            }
            if (this.f4508d == null || !this.f4508d.m33437a(r, this.f4512h, this.f4518n, e7Var, g)) {
                z2 = false;
            }
            if (!z2 && !z) {
                if (this.f4520p != null) {
                    this.f4518n.m60337a(r, C7655iU.f25477a);
                } else {
                    throw null;
                }
            }
            this.f4503B = false;
            AbstractC11442rV rVVar = this.f4509e;
            if (rVVar != null) {
                rVVar.m33544e(this);
            }
        } catch (Throwable th) {
            this.f4503B = false;
            throw th;
        }
    }

    /* renamed from: a */
    public void m67792a(int i, int i2) {
        Object obj;
        Throwable th;
        int i3 = i;
        this.f4506b.mo57204a();
        Object obj2 = this.f4507c;
        synchronized (obj2) {
            try {
                if (f4501D) {
                    C11371qD.m33716a(this.f4524t);
                }
                if (this.f4526v == EnumC2397aQ.WAITING_FOR_SIZE) {
                    this.f4526v = EnumC2397aQ.RUNNING;
                    float f = this.f4514j.f38301b;
                    if (i3 != Integer.MIN_VALUE) {
                        i3 = Math.round(i3 * f);
                    }
                    this.f4530z = i3;
                    this.f4502A = i2 == Integer.MIN_VALUE ? i2 : Math.round(f * i2);
                    if (f4501D) {
                        C11371qD.m33716a(this.f4524t);
                    }
                    obj = obj2;
                    try {
                        try {
                            this.f4523s = this.f4525u.m33746a(this.f4511g, this.f4512h, this.f4514j.f38311l, this.f4530z, this.f4502A, this.f4514j.f38318s, this.f4513i, this.f4517m, this.f4514j.f38302c, this.f4514j.f38317r, this.f4514j.f38312m, this.f4514j.f38324y, this.f4514j.f38316q, this.f4514j.f38308i, this.f4514j.f38322w, this.f4514j.f38325z, this.f4514j.f38323x, this, this.f4521q);
                            if (this.f4526v != EnumC2397aQ.RUNNING) {
                                this.f4523s = null;
                            }
                            if (f4501D) {
                                C11371qD.m33716a(this.f4524t);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            while (true) {
                                try {
                                    break;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                obj = obj2;
            }
        }
    }
}
