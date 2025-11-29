package tencent.p679v4;

/* renamed from: tencent.v4.u1 */
/* loaded from: classes.dex */
public final class RendererConfiguration {

    /* renamed from: b */
    public static final RendererConfiguration f22052b = new RendererConfiguration(false);

    /* renamed from: a */
    public final boolean f22053a;

    public RendererConfiguration(boolean z) {
        this.f22053a = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && RendererConfiguration.class == obj.getClass() && this.f22053a == ((RendererConfiguration) obj).f22053a;
    }

    public int hashCode() {
        return !this.f22053a ? 1 : 0;
    }
}
