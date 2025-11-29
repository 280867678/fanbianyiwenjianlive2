package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.v9 */
/* loaded from: classes.dex */
public abstract class AbstractC5026v9 extends C5014u9 {

    /* renamed from: c */
    public boolean f19489c;

    public AbstractC5026v9(C4859ha haVar) {
        super(haVar);
        this.f19470b.f18920q++;
    }

    /* renamed from: i */
    public final void m3916i() {
        if (!this.f19489c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: j */
    public final void m3915j() {
        if (!this.f19489c) {
            mo3914k();
            this.f19470b.f18921r++;
            this.f19489c = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    /* renamed from: k */
    public abstract boolean mo3914k();
}
