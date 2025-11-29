package p067e.p119e.p120a.p121a.p123d.p124c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import p067e.p119e.p120a.p121a.p122c.C4263a;
import p067e.p119e.p120a.p121a.p122c.C4264b;
import p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4281c;
import p067e.p119e.p120a.p121a.p123d.p124c.C4269a;
import p067e.p119e.p120a.p121a.p123d.p124c.C4269a.AbstractC4273d;
import p067e.p119e.p120a.p121a.p123d.p124c.C4285g;
import p067e.p119e.p120a.p121a.p126e.C4298a;
import p067e.p119e.p120a.p121a.p128f.AbstractC4300a;
import p067e.p119e.p120a.p121a.p128f.C4301b;

/* renamed from: e.e.a.a.d.c.c */
/* loaded from: classes.dex */
public abstract class AbstractC4281c<O extends C4269a.AbstractC4273d, R extends AbstractC4281c> {

    /* renamed from: a */
    public Context f13108a;

    /* renamed from: b */
    public C4269a<O> f13109b;

    /* renamed from: c */
    public O f13110c;

    /* renamed from: d */
    public C4291j f13111d;

    /* renamed from: e */
    public C4298a f13112e;

    public AbstractC4281c(Context context, C4269a<O> aVar, O o, C4298a aVar2) {
        C4264b.m9332a(context, "Null context is not permitted.");
        C4264b.m9332a(aVar, "Api must not be null.");
        this.f13108a = context.getApplicationContext();
        C4263a.m9338a(this.f13108a);
        this.f13109b = aVar;
        this.f13110c = o;
        this.f13112e = aVar2;
        this.f13111d = C4291j.m9286a(this.f13108a);
        this.f13111d.m9281a(this, this.f13112e);
    }

    /* renamed from: a */
    public C4269a<O> m9298a() {
        return this.f13109b;
    }

    /* renamed from: b */
    public boolean m9294b() {
        return C4291j.m9284a(this);
    }

    /* renamed from: a */
    public R m9296a(AbstractC4284f fVar) {
        m9295a(fVar, new Handler(Looper.getMainLooper()));
        return this;
    }

    /* renamed from: a */
    public R m9295a(AbstractC4284f fVar, Handler handler) {
        this.f13111d.m9283a(this, fVar, handler);
        return this;
    }

    /* renamed from: a */
    public <TResult> AbstractC4300a<TResult> m9297a(Looper looper, C4285g.AbstractC4287b<TResult> bVar, C4285g.AbstractC4286a<TResult> aVar) {
        C4263a.m9337a("color doRegisterListener");
        C4301b bVar2 = new C4301b();
        C4291j.m9282a(this, new C4285g(looper, bVar2, bVar, aVar));
        return bVar2;
    }
}
