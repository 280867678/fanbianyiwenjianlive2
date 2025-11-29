package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dz */
/* loaded from: classes.dex */
public final class RunnableC3955dz implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ int f22825a;

    /* renamed from: b */
    private final /* synthetic */ String f22826b;

    /* renamed from: c */
    private final /* synthetic */ Object f22827c;

    /* renamed from: d */
    private final /* synthetic */ Object f22828d;

    /* renamed from: e */
    private final /* synthetic */ Object f22829e;

    /* renamed from: f */
    private final /* synthetic */ C3952dw f22830f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3955dz(C3952dw dwVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f22830f = dwVar;
        this.f22825a = i;
        this.f22826b = str;
        this.f22827c = obj;
        this.f22828d = obj2;
        this.f22829e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        long j;
        char c2;
        long j2;
        C3967ek c3 = this.f22830f.f23060x.m18911c();
        if (c3.m18801z()) {
            c = this.f22830f.f22809a;
            if (c == 0) {
                if (this.f22830f.mo18278A_().m18411c()) {
                    C3952dw dwVar = this.f22830f;
                    dwVar.mo18247z_();
                    dwVar.f22809a = 'C';
                } else {
                    C3952dw dwVar2 = this.f22830f;
                    dwVar2.mo18247z_();
                    dwVar2.f22809a = 'c';
                }
            }
            j = this.f22830f.f22810b;
            if (j < 0) {
                C3952dw dwVar3 = this.f22830f;
                dwVar3.f22810b = dwVar3.mo18278A_().m18414b();
            }
            char charAt = "01VDIWEA?".charAt(this.f22825a);
            c2 = this.f22830f.f22809a;
            j2 = this.f22830f.f22810b;
            String a = C3952dw.m19026a(true, this.f22826b, this.f22827c, this.f22828d, this.f22829e);
            StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 24);
            sb.append("2");
            sb.append(charAt);
            sb.append(c2);
            sb.append(j2);
            sb.append(":");
            sb.append(a);
            String sb2 = sb.toString();
            if (sb2.length() > 1024) {
                sb2 = this.f22826b.substring(0, 1024);
            }
            c3.f22855b.m18976a(sb2, 1L);
            return;
        }
        this.f22830f.m19033a(6, "Persisted config not initialized. Not logging error/warn");
    }
}
