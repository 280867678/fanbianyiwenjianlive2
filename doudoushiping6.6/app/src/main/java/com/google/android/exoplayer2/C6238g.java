package com.google.android.exoplayer2;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.AbstractC6817c;
import com.google.android.exoplayer2.util.AbstractC6827m;
import com.google.android.exoplayer2.util.C6846x;

/* renamed from: com.google.android.exoplayer2.g */
/* loaded from: classes4.dex */
final class C6238g implements AbstractC6827m {

    /* renamed from: a */
    private final C6846x f19323a;

    /* renamed from: b */
    private final AbstractC6239a f19324b;
    @AbstractC0209ag

    /* renamed from: c */
    private AbstractC6884z f19325c;
    @AbstractC0209ag

    /* renamed from: d */
    private AbstractC6827m f19326d;

    /* renamed from: com.google.android.exoplayer2.g$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6239a {
        /* renamed from: a */
        void mo50079a(C6849v vVar);
    }

    public C6238g(AbstractC6239a aVar, AbstractC6817c cVar) {
        this.f19324b = aVar;
        this.f19323a = new C6846x(cVar);
    }

    /* renamed from: a */
    public void m50141a() {
        this.f19323a.m47547a();
    }

    /* renamed from: b */
    public void m50138b() {
        this.f19323a.m47544b();
    }

    /* renamed from: a */
    public void m50140a(long j) {
        this.f19323a.m47546a(j);
    }

    /* renamed from: a */
    public void m50139a(AbstractC6884z zVar) throws ExoPlaybackException {
        AbstractC6827m mVar;
        AbstractC6827m c = zVar.mo47351c();
        if (c != null && c != (mVar = this.f19326d)) {
            if (mVar == null) {
                this.f19326d = c;
                this.f19325c = zVar;
                this.f19326d.mo47545a(this.f19323a.mo47542e());
                m50135f();
                return;
            }
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    /* renamed from: b */
    public void m50137b(AbstractC6884z zVar) {
        if (zVar == this.f19325c) {
            this.f19326d = null;
            this.f19325c = null;
        }
    }

    /* renamed from: c */
    public long m50136c() {
        if (!m50134g()) {
            return this.f19323a.mo47543d();
        }
        m50135f();
        return this.f19326d.mo47543d();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: d */
    public long mo47543d() {
        if (m50134g()) {
            return this.f19326d.mo47543d();
        }
        return this.f19323a.mo47543d();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: a */
    public C6849v mo47545a(C6849v vVar) {
        AbstractC6827m mVar = this.f19326d;
        if (mVar != null) {
            vVar = mVar.mo47545a(vVar);
        }
        this.f19323a.mo47545a(vVar);
        this.f19324b.mo50079a(vVar);
        return vVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: e */
    public C6849v mo47542e() {
        AbstractC6827m mVar = this.f19326d;
        return mVar != null ? mVar.mo47542e() : this.f19323a.mo47542e();
    }

    /* renamed from: f */
    private void m50135f() {
        this.f19323a.m47546a(this.f19326d.mo47543d());
        C6849v e = this.f19326d.mo47542e();
        if (!e.equals(this.f19323a.mo47542e())) {
            this.f19323a.mo47545a(e);
            this.f19324b.mo50079a(e);
        }
    }

    /* renamed from: g */
    private boolean m50134g() {
        AbstractC6884z zVar = this.f19325c;
        return zVar != null && !zVar.mo47342o() && (this.f19325c.mo47343n() || !this.f19325c.mo47349g());
    }
}
