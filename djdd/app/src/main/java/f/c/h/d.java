package f.c.h;

import f.b.c.e;
import f.c.d.i;
import java.io.IOException;
import mtopsdk.network.domain.h;

/* compiled from: NetworkCallbackAdapter.java */
/* loaded from: classes.dex */
final class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ boolean f11609a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ h f11610b;

    /* renamed from: c  reason: collision with root package name */
    private /* synthetic */ Object f11611c;

    /* renamed from: d  reason: collision with root package name */
    private /* synthetic */ c f11612d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar, boolean z, h hVar, Object obj) {
        this.f11612d = cVar;
        this.f11609a = z;
        this.f11610b = hVar;
        this.f11611c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f11609a) {
                c cVar = this.f11612d;
                h hVar = this.f11610b;
                Object obj = this.f11611c;
                if (cVar.f11606a != null) {
                    f.c.c.h hVar2 = new f.c.c.h(hVar.f12958b, hVar.f12960d);
                    hVar2.f11492c = cVar.f11607b.h;
                    cVar.f11606a.onHeader(hVar2, obj);
                }
            }
            this.f11612d.f11607b.g.G = this.f11612d.f11607b.g.b();
            this.f11612d.f11607b.g.J = System.currentTimeMillis();
            this.f11612d.f11607b.g.O = this.f11610b.f12962f;
            i iVar = new i(this.f11612d.f11607b.b.a(), this.f11612d.f11607b.b.e(), null, null);
            iVar.a(this.f11610b.f12958b);
            iVar.a(this.f11610b.f12960d);
            iVar.a(this.f11612d.f11607b.g);
            if (this.f11610b.f12961e != null) {
                try {
                    iVar.a(this.f11610b.f12961e.d());
                } catch (IOException e2) {
                    e.a("mtopsdk.NetworkCallbackAdapter", this.f11612d.f11607b.h, "call getBytes of response.body() error.", e2);
                }
            }
            this.f11612d.f11607b.c = iVar;
            this.f11612d.f11608c.b(null, this.f11612d.f11607b);
        } catch (Throwable th) {
            e.a("mtopsdk.NetworkCallbackAdapter", this.f11612d.f11607b.h, "onFinish failed.", th);
        }
    }
}
