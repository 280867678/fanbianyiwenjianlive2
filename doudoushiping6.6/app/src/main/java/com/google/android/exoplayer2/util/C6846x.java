package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6849v;

/* renamed from: com.google.android.exoplayer2.util.x */
/* loaded from: classes4.dex */
public final class C6846x implements AbstractC6827m {

    /* renamed from: a */
    private final AbstractC6817c f22660a;

    /* renamed from: b */
    private boolean f22661b;

    /* renamed from: c */
    private long f22662c;

    /* renamed from: d */
    private long f22663d;

    /* renamed from: e */
    private C6849v f22664e = C6849v.f22666a;

    public C6846x(AbstractC6817c cVar) {
        this.f22660a = cVar;
    }

    /* renamed from: a */
    public void m47547a() {
        if (!this.f22661b) {
            this.f22663d = this.f22660a.mo47541a();
            this.f22661b = true;
        }
    }

    /* renamed from: b */
    public void m47544b() {
        if (this.f22661b) {
            m47546a(mo47543d());
            this.f22661b = false;
        }
    }

    /* renamed from: a */
    public void m47546a(long j) {
        this.f22662c = j;
        if (this.f22661b) {
            this.f22663d = this.f22660a.mo47541a();
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: d */
    public long mo47543d() {
        long j;
        long j2 = this.f22662c;
        if (!this.f22661b) {
            return j2;
        }
        long a = this.f22660a.mo47541a() - this.f22663d;
        if (this.f22664e.f22667b == 1.0f) {
            j = C6011c.m50781b(a);
        } else {
            j = this.f22664e.m47526a(a);
        }
        return j2 + j;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: a */
    public C6849v mo47545a(C6849v vVar) {
        if (this.f22661b) {
            m47546a(mo47543d());
        }
        this.f22664e = vVar;
        return vVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: e */
    public C6849v mo47542e() {
        return this.f22664e;
    }
}
