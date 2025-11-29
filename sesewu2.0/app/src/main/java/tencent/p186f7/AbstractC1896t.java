package tencent.p186f7;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.t */
/* loaded from: classes.dex */
public abstract class AbstractC1896t<TListener> {

    /* renamed from: a */
    public TListener f9025a;

    /* renamed from: b */
    public boolean f9026b = false;

    /* renamed from: c */
    public final /* synthetic */ AbstractC1864b f9027c;

    public AbstractC1896t(AbstractC1864b bVar, TListener tlistener) {
        this.f9027c = bVar;
        this.f9025a = tlistener;
    }

    /* renamed from: a */
    public abstract void mo8660a(TListener tlistener);

    /* renamed from: b */
    public abstract void mo8659b();

    /* renamed from: c */
    public final void m8658c() {
        synchronized (this) {
            this.f9025a = null;
        }
        synchronized (this.f9027c.f8955k) {
            this.f9027c.f8955k.remove(this);
        }
    }
}
