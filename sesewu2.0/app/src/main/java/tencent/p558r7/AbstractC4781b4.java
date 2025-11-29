package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.b4 */
/* loaded from: classes.dex */
public abstract class AbstractC4781b4 extends C4804d3 {

    /* renamed from: b */
    public boolean f18687b;

    public AbstractC4781b4(C4866i5 i5Var) {
        super(i5Var);
        this.f18755a.f18946E++;
    }

    /* renamed from: i */
    public final void m4334i() {
        if (!this.f18687b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: j */
    public final void m4333j() {
        if (this.f18687b) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!mo3936k()) {
            this.f18755a.f18947F.incrementAndGet();
            this.f18687b = true;
        }
    }

    /* renamed from: k */
    public abstract boolean mo3936k();
}
