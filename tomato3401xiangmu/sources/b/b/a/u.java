package b.b.a;

import b.b.a.a.c;
import b.b.a.f.a;
import b.b.a.s;
import com.koushikdutta.async.AsyncServer;

/* loaded from: classes2.dex */
public class u extends q implements p, c, a, s {
    public p d;
    public s.a e;
    public int f;
    public boolean g;

    public void a(p pVar) {
        p pVar2 = this.d;
        if (pVar2 != null) {
            pVar2.a((c) null);
        }
        this.d = pVar;
        this.d.a(this);
        this.d.a(new t(this));
    }

    public void a(p pVar, n nVar) {
        if (this.g) {
            nVar.l();
            return;
        }
        if (nVar != null) {
            this.f += nVar.m();
        }
        K.a(this, nVar);
        if (nVar != null) {
            this.f -= nVar.m();
        }
        s.a aVar = this.e;
        if (aVar != null && nVar != null) {
            aVar.a(this.f);
        }
    }

    @Override // b.b.a.p, b.b.a.r
    public AsyncServer c() {
        return this.d.c();
    }

    @Override // b.b.a.p
    public void close() {
        this.g = true;
        p pVar = this.d;
        if (pVar != null) {
            pVar.close();
        }
    }

    @Override // b.b.a.p
    public String e() {
        p pVar = this.d;
        if (pVar == null) {
            return null;
        }
        return pVar.e();
    }

    @Override // b.b.a.p
    public boolean f() {
        return this.d.f();
    }

    @Override // b.b.a.p
    public void pause() {
        this.d.pause();
    }
}
