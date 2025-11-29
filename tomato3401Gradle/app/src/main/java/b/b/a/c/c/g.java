package b.b.a.c.c;

import b.b.a.K;
import b.b.a.c.a.a;
import b.b.a.c.b;
import b.b.a.c.c.q;
import b.b.a.l;
import com.tencent.smtt.sdk.TbsListener;
import com.tomatolive.library.utils.ConstantUtils;
import java.net.URLDecoder;
import java.util.regex.Matcher;

/* loaded from: classes2.dex */
public class g extends q.a {
    public final /* synthetic */ l C;
    public final /* synthetic */ h D;
    public q.a r = this;
    public s s;
    public String t;
    public String u;
    public boolean v;
    public boolean w;
    public o x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, l lVar) {
        super(hVar.f101a);
        this.D = hVar;
        this.C = lVar;
        new b(this);
        new c(this);
    }

    @Override // b.b.a.c.c.m
    public a a(b bVar) {
        String[] split = l().split(ConstantUtils.PLACEHOLDER_STR_ONE);
        this.t = split[1];
        this.u = URLDecoder.decode(this.t.split("\\?")[0]);
        this.n = split[0];
        q.d a2 = this.D.f101a.a(this.n, this.u);
        if (a2 == null) {
            return null;
        }
        Matcher matcher = a2.c;
        this.s = a2.d;
        a aVar = a2.e;
        if (aVar == null) {
            return null;
        }
        return aVar.a(bVar);
    }

    @Override // b.b.a.c.c.m, b.b.a.a.a
    public void a(Exception exc) {
        this.w = true;
        super.a(exc);
        this.j.a(new f(this));
        if (exc != null) {
            this.j.close();
            return;
        }
        o();
        if (k().h() && !this.z) {
            p();
        }
    }

    @Override // b.b.a.c.c.m
    public a b(b bVar) {
        return this.D.f101a.a(bVar);
    }

    @Override // b.b.a.c.c.j
    public String getPath() {
        return this.u;
    }

    @Override // b.b.a.c.c.m
    public void m() {
        b i = i();
        if (this.y || !"100-continue".equals(i.b("Expect"))) {
            this.x = new e(this, this.C, this);
            this.z = this.D.f101a.b(this, this.x);
            if (!this.z) {
                if (this.s == null) {
                    this.x.a(TbsListener.ErrorCode.INFO_DISABLE_X5);
                    this.x.end();
                } else if (!k().h() || this.w) {
                    p();
                }
            }
        } else {
            pause();
            K.a(this.j, "HTTP/1.1 100 Continue\r\n\r\n".getBytes(), new d(this));
        }
    }

    public final void o() {
        if (this.w && this.v && !this.D.f101a.a((n) this.x)) {
            if (this.D.f101a.a(this.r, this.x)) {
                this.D.a(this.C);
            } else {
                this.C.close();
            }
        }
    }

    public void p() {
        this.D.f101a.a(this.s, this, this.x);
    }
}
