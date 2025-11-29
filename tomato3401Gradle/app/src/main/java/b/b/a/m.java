package b.b.a;

import b.b.a.a.a;
import b.b.a.a.f;
import com.koushikdutta.async.AsyncServer;

/* loaded from: classes2.dex */
public class m implements r {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ boolean f124a = !m.class.desiredAssertionStatus();

    /* renamed from: b  reason: collision with root package name */
    public r f125b;
    public boolean c;
    public f e;
    public boolean g;
    public final n d = new n();
    public int f = Integer.MAX_VALUE;

    public m(r rVar) {
        a(rVar);
    }

    @Override // b.b.a.r
    public void a(f fVar) {
        this.e = fVar;
    }

    @Override // b.b.a.r
    public void a(n nVar) {
        if (c().b() != Thread.currentThread()) {
            synchronized (this.d) {
                if (this.d.m() < this.f) {
                    b(nVar);
                    nVar.a(this.d);
                    c().a(new Runnable() { // from class: b.b.a.-$$Lambda$9A73H9AVLH-2AdUoh5swBQYiLK0
                        @Override // java.lang.Runnable
                        public final void run() {
                            m.this.e();
                        }
                    });
                    return;
                }
                return;
            }
        }
        b(nVar);
        if (!d()) {
            this.f125b.a(nVar);
        }
        synchronized (this.d) {
            nVar.a(this.d);
        }
    }

    public void a(r rVar) {
        this.f125b = rVar;
        this.f125b.a(new f() { // from class: b.b.a.-$$Lambda$bE-yDDXRctpYloPdpnAILUi1WAM
            @Override // b.b.a.a.f
            public final void a() {
                m.this.e();
            }
        });
    }

    public void b(int i) {
        if (f124a || i >= 0) {
            this.f = i;
            return;
        }
        throw new AssertionError();
    }

    @Override // b.b.a.r
    public void b(a aVar) {
        this.f125b.b(aVar);
    }

    public void b(n nVar) {
    }

    @Override // b.b.a.r
    public AsyncServer c() {
        return this.f125b.c();
    }

    public boolean d() {
        return this.d.h() || this.c;
    }

    public final void e() {
        boolean i;
        f fVar;
        if (!this.c) {
            synchronized (this.d) {
                this.f125b.a(this.d);
                i = this.d.i();
            }
            if (i && this.g) {
                this.f125b.end();
            }
            if (i && (fVar = this.e) != null) {
                fVar.a();
            }
        }
    }

    @Override // b.b.a.r
    public void end() {
        if (c().b() != Thread.currentThread()) {
            c().a(new Runnable() { // from class: b.b.a.-$$Lambda$CizVcAZazvfnK7zlFi6QVbPncdA
                @Override // java.lang.Runnable
                public final void run() {
                    m.this.end();
                }
            });
            return;
        }
        synchronized (this.d) {
            if (this.d.h()) {
                this.g = true;
            } else {
                this.f125b.end();
            }
        }
    }

    @Override // b.b.a.r
    public f h() {
        return this.e;
    }
}
