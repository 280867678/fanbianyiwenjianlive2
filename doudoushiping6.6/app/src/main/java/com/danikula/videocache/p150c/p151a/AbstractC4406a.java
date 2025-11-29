package com.danikula.videocache.p150c.p151a;

import android.text.TextUtils;
import java.io.File;
import p026c.p027a.C1002b;

/* renamed from: com.danikula.videocache.c.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC4406a implements AbstractC4410c {

    /* renamed from: a */
    protected long f12883a = C4415h.f12899f;

    /* renamed from: b */
    protected long f12884b = C4415h.f12899f;

    /* renamed from: c */
    protected long f12885c = this.f12883a + this.f12884b;

    /* renamed from: d */
    protected C4424p f12886d;

    /* renamed from: e */
    protected C4425q f12887e;

    /* renamed from: f */
    protected String f12888f;

    /* renamed from: a */
    protected abstract void mo55861a();

    public AbstractC4406a(C4424p pVar, C4425q qVar) {
        this.f12886d = pVar;
        this.f12887e = qVar;
        mo55861a();
        m55915b();
        C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
        a.mo70352c("playCache:" + this.f12883a + " localCache:" + this.f12884b + " runPlayCache:" + this.f12885c, new Object[0]);
    }

    /* renamed from: b */
    protected void m55915b() {
        this.f12885c = this.f12883a + this.f12884b;
    }

    @Override // com.danikula.videocache.p150c.p151a.AbstractC4410c
    /* renamed from: c */
    public void mo55901c() {
        C4424p pVar = this.f12886d;
        if (pVar != null) {
            if (this.f12884b == 0) {
                pVar.m55857b();
                return;
            }
            long c = pVar.m55855c() - this.f12884b;
            C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
            a.mo70352c("doPrepared remainCacheSize:" + c, new Object[0]);
            if (c > 0) {
                this.f12886d.m55859a(c);
            }
        }
    }

    @Override // com.danikula.videocache.p150c.p151a.AbstractC4410c
    /* renamed from: a */
    public void mo55902a(String str) {
        if (this.f12886d != null && this.f12887e != null && !TextUtils.isEmpty(str) && str.trim().toLowerCase().endsWith("ts")) {
            C1002b.m70391a("TTT").mo70352c("runningCacheTs", new Object[0]);
            m55914b(str);
            m55913d();
        }
    }

    /* renamed from: b */
    private void m55914b(String str) {
        this.f12886d.m55856b(this.f12887e.m55848a(new File(str)));
    }

    /* renamed from: d */
    private void m55913d() {
        long c = this.f12886d.m55855c();
        C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
        a.mo70352c("checkCacheTs remain size:" + c, new Object[0]);
        if (c > this.f12885c) {
            m55912e();
        }
    }

    /* renamed from: e */
    private void m55912e() {
        C4425q last = this.f12886d.m55852e().getLast();
        if (last.m55845b()) {
            C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
            a.mo70352c("play video before size:" + last.m55833i(), new Object[0]);
            this.f12886d.m55854c(last.m55850a());
            C1002b.AbstractC1005b a2 = C1002b.m70391a("TTT");
            a2.mo70352c("play video after size:" + last.m55833i() + " videoCacheStorage size:" + this.f12886d.m55855c(), new Object[0]);
            m55913d();
            return;
        }
        this.f12886d.m55852e().removeLast();
        C4407b.m55906b(last.m55838e().getAbsolutePath());
        m55912e();
    }
}
