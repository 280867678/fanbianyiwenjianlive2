package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.d6 */
/* loaded from: classes.dex */
public abstract class AbstractC4807d6 extends C4795c6 {

    /* renamed from: b */
    public boolean f18787b;

    public AbstractC4807d6(C4866i5 i5Var) {
        super(i5Var);
        this.f18755a.f18946E++;
    }

    /* renamed from: i */
    public void mo4004i() {
    }

    /* renamed from: j */
    public abstract boolean mo3896j();

    /* renamed from: k */
    public final void m4276k() {
        if (!m4273n()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: l */
    public final void m4275l() {
        if (this.f18787b) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!mo3896j()) {
            this.f18755a.f18947F.incrementAndGet();
            this.f18787b = true;
        }
    }

    /* renamed from: m */
    public final void m4274m() {
        if (!this.f18787b) {
            mo4004i();
            this.f18755a.f18947F.incrementAndGet();
            this.f18787b = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    /* renamed from: n */
    public final boolean m4273n() {
        return this.f18787b;
    }
}
