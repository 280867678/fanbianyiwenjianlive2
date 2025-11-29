package p067e.p170j.p171a.p172a;

import android.support.annotation.Nullable;

/* renamed from: e.j.a.a.c0 */
/* loaded from: classes.dex */
public final class RendererConfiguration {

    /* renamed from: b */
    public static final RendererConfiguration f13358b = new RendererConfiguration(0);

    /* renamed from: a */
    public final int f13359a;

    public RendererConfiguration(int i) {
        this.f13359a = i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && RendererConfiguration.class == obj.getClass() && this.f13359a == ((RendererConfiguration) obj).f13359a;
    }

    public int hashCode() {
        return this.f13359a;
    }
}
