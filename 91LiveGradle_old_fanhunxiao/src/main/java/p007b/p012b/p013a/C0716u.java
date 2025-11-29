package p007b.p012b.p013a;

import com.koushikdutta.async.AsyncServer;
import p007b.p012b.p013a.AbstractC0713s;
import p007b.p012b.p013a.p014a.AbstractC0606c;
import p007b.p012b.p013a.p022f.AbstractC0699a;

/* renamed from: b.b.a.u */
public class C0716u extends AbstractC0711q implements AbstractC0710p, AbstractC0606c, AbstractC0699a, AbstractC0713s {

    /* renamed from: d */
    public AbstractC0710p f345d;

    /* renamed from: e */
    public AbstractC0713s.AbstractC0714a f346e;

    /* renamed from: f */
    public int f347f;

    /* renamed from: g */
    public boolean f348g;

    /* renamed from: a */
    public void mo11474a(AbstractC0710p pVar) {
        AbstractC0710p pVar2 = this.f345d;
        if (pVar2 != null) {
            pVar2.mo11373a((AbstractC0606c) null);
        }
        this.f345d = pVar;
        this.f345d.mo11373a(this);
        this.f345d.mo11408a(new C0715t(this));
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0606c
    /* renamed from: a */
    public void mo11251a(AbstractC0710p pVar, C0707n nVar) {
        if (this.f348g) {
            nVar.mo11462l();
            return;
        }
        if (nVar != null) {
            this.f347f += nVar.mo11463m();
        }
        C0601K.m93a(this, nVar);
        if (nVar != null) {
            this.f347f -= nVar.mo11463m();
        }
        AbstractC0713s.AbstractC0714a aVar = this.f346e;
        if (aVar != null && nVar != null) {
            aVar.mo11473a(this.f347f);
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: c */
    public AsyncServer mo11393c() {
        return this.f345d.mo11393c();
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    public void close() {
        this.f348g = true;
        AbstractC0710p pVar = this.f345d;
        if (pVar != null) {
            pVar.close();
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: e */
    public String mo11417e() {
        AbstractC0710p pVar = this.f345d;
        if (pVar == null) {
            return null;
        }
        return pVar.mo11417e();
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: f */
    public boolean mo11376f() {
        return this.f345d.mo11376f();
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    public void pause() {
        this.f345d.pause();
    }
}
