package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dz */
/* loaded from: classes.dex */
public final class RunnableC3592dz implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ int f20799a;

    /* renamed from: b */
    private final /* synthetic */ String f20800b;

    /* renamed from: c */
    private final /* synthetic */ Object f20801c;

    /* renamed from: d */
    private final /* synthetic */ Object f20802d;

    /* renamed from: e */
    private final /* synthetic */ Object f20803e;

    /* renamed from: f */
    private final /* synthetic */ C3589dw f20804f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3592dz(C3589dw dwVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f20804f = dwVar;
        this.f20799a = i;
        this.f20800b = str;
        this.f20801c = obj;
        this.f20802d = obj2;
        this.f20803e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        long j;
        char c2;
        long j2;
        C3604ek c3 = this.f20804f.f21034x.m16326c();
        if (c3.m16216z()) {
            c = this.f20804f.f20783a;
            if (c == 0) {
                if (this.f20804f.mo15692B_().m15826c()) {
                    C3589dw dwVar = this.f20804f;
                    dwVar.mo15693A_();
                    dwVar.f20783a = 'C';
                } else {
                    C3589dw dwVar2 = this.f20804f;
                    dwVar2.mo15693A_();
                    dwVar2.f20783a = 'c';
                }
            }
            j = this.f20804f.f20784b;
            if (j < 0) {
                C3589dw dwVar3 = this.f20804f;
                dwVar3.f20784b = dwVar3.mo15692B_().m15829b();
            }
            char charAt = "01VDIWEA?".charAt(this.f20799a);
            c2 = this.f20804f.f20783a;
            j2 = this.f20804f.f20784b;
            String a = C3589dw.m16441a(true, this.f20800b, this.f20801c, this.f20802d, this.f20803e);
            StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 24);
            sb.append("2");
            sb.append(charAt);
            sb.append(c2);
            sb.append(j2);
            sb.append(":");
            sb.append(a);
            String sb2 = sb.toString();
            if (sb2.length() > 1024) {
                sb2 = this.f20800b.substring(0, 1024);
            }
            c3.f20829b.m16391a(sb2, 1L);
            return;
        }
        this.f20804f.m16448a(6, "Persisted config not initialized. Not logging error/warn");
    }
}
