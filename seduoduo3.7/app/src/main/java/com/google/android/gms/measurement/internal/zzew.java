package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzew implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f21348a;

    /* renamed from: b */
    public final /* synthetic */ String f21349b;

    /* renamed from: c */
    public final /* synthetic */ Object f21350c;

    /* renamed from: d */
    public final /* synthetic */ Object f21351d;

    /* renamed from: e */
    public final /* synthetic */ Object f21352e;

    /* renamed from: f */
    public final /* synthetic */ zzex f21353f;

    public zzew(zzex zzexVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f21353f = zzexVar;
        this.f21348a = i;
        this.f21349b = str;
        this.f21350c = obj;
        this.f21351d = obj2;
        this.f21352e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        long j;
        char c2;
        long j2;
        zzfj o = this.f21353f.f21601a.m22379o();
        if (!o.m22333r()) {
            this.f21353f.m22586a(6, "Persisted config not initialized. Not logging error/warn");
            return;
        }
        c = this.f21353f.f21354c;
        if (c == 0) {
            if (this.f21353f.m22337l().m21908n()) {
                this.f21353f.f21354c = 'C';
            } else {
                this.f21353f.f21354c = 'c';
            }
        }
        j = this.f21353f.f21355d;
        if (j < 0) {
            this.f21353f.f21355d = 31049L;
        }
        char charAt = "01VDIWEA?".charAt(this.f21348a);
        c2 = this.f21353f.f21354c;
        j2 = this.f21353f.f21355d;
        String a = zzex.m22579a(true, this.f21349b, this.f21350c, this.f21351d, this.f21352e);
        StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 24);
        sb.append("2");
        sb.append(charAt);
        sb.append(c2);
        sb.append(j2);
        sb.append(":");
        sb.append(a);
        String sb2 = sb.toString();
        if (sb2.length() > 1024) {
            sb2 = this.f21349b.substring(0, 1024);
        }
        o.f21432e.m22463a(sb2, 1L);
    }
}
