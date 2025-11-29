package okhttp3.i0.g;

import javax.annotation.Nullable;
import okhttp3.e0;
import okhttp3.x;
import okio.e;

/* compiled from: RealResponseBody.java */
/* loaded from: classes2.dex */
public final class h extends e0 {
    @Nullable
    private final String p0;
    private final long q0;
    private final e r0;

    public h(@Nullable String str, long j, e eVar) {
        this.p0 = str;
        this.q0 = j;
        this.r0 = eVar;
    }

    @Override // okhttp3.e0
    public long T() {
        return this.q0;
    }

    @Override // okhttp3.e0
    public x U() {
        String str = this.p0;
        if (str != null) {
            return x.b(str);
        }
        return null;
    }

    @Override // okhttp3.e0
    public e V() {
        return this.r0;
    }
}
