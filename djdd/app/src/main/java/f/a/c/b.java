package f.a.c;

import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.b.e;
import f.c.c.e;
import f.c.c.g;
import f.c.d.i;

/* compiled from: FilterUtils.java */
/* loaded from: classes.dex */
final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ e f11430a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ i f11431b;

    /* renamed from: c  reason: collision with root package name */
    private /* synthetic */ g f11432c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(e eVar, i iVar, g gVar) {
        this.f11430a = eVar;
        this.f11431b = iVar;
        this.f11432c = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f11430a.g.V = com.taobao.tao.remotebusiness.b.a(this.f11431b.f(), "x-s-traceid");
            this.f11430a.g.W = com.taobao.tao.remotebusiness.b.a(this.f11431b.f(), "eagleeye-traceid");
            this.f11430a.g.t = this.f11431b.i();
            this.f11430a.g.u = this.f11431b.l();
            this.f11430a.g.w = this.f11431b.g();
            if (this.f11431b.s() && 3 == this.f11430a.g.p) {
                this.f11430a.g.t = 304;
            }
            boolean z = !(this.f11430a.k instanceof MtopBusiness);
            if (z) {
                this.f11430a.g.L = System.currentTimeMillis();
            }
            ((e.b) this.f11430a.e).onFinished(this.f11432c, this.f11430a.d.R);
            this.f11430a.g.k();
            if (z) {
                this.f11430a.g.M = System.currentTimeMillis();
                this.f11430a.g.a();
            }
        } catch (Exception unused) {
        }
    }
}
