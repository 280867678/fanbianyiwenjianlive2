package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class z3 implements Runnable {
    private final /* synthetic */ int o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ Object q0;
    private final /* synthetic */ Object r0;
    private final /* synthetic */ Object s0;
    private final /* synthetic */ w3 t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z3(w3 w3Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.t0 = w3Var;
        this.o0 = i;
        this.p0 = str;
        this.q0 = obj;
        this.r0 = obj2;
        this.s0 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c2;
        long j;
        char c3;
        long j2;
        k4 o = this.t0.f6673a.o();
        if (o.t()) {
            c2 = this.t0.f6666c;
            if (c2 == 0) {
                if (this.t0.m().o()) {
                    w3 w3Var = this.t0;
                    w3Var.q();
                    w3Var.f6666c = 'C';
                } else {
                    w3 w3Var2 = this.t0;
                    w3Var2.q();
                    w3Var2.f6666c = 'c';
                }
            }
            j = this.t0.f6667d;
            if (j < 0) {
                w3 w3Var3 = this.t0;
                w3Var3.f6667d = w3Var3.m().n();
            }
            char charAt = "01VDIWEA?".charAt(this.o0);
            c3 = this.t0.f6666c;
            j2 = this.t0.f6667d;
            String a2 = w3.a(true, this.p0, this.q0, this.r0, this.s0);
            StringBuilder sb = new StringBuilder(String.valueOf(a2).length() + 24);
            sb.append("2");
            sb.append(charAt);
            sb.append(c3);
            sb.append(j2);
            sb.append(":");
            sb.append(a2);
            String sb2 = sb.toString();
            if (sb2.length() > 1024) {
                sb2 = this.p0.substring(0, 1024);
            }
            o.f6534d.a(sb2, 1L);
            return;
        }
        this.t0.a(6, "Persisted config not initialized. Not logging error/warn");
    }
}
