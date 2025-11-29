package p067e.p170j.p171a.p172a.p214t0;

import android.support.annotation.Nullable;
import java.util.Arrays;

/* renamed from: e.j.a.a.t0.g */
/* loaded from: classes.dex */
public final class TrackSelectionArray {

    /* renamed from: a */
    public final int f16104a;

    /* renamed from: b */
    public final AbstractC4604f[] f16105b;

    /* renamed from: c */
    public int f16106c;

    public TrackSelectionArray(AbstractC4604f... fVarArr) {
        this.f16105b = fVarArr;
        this.f16104a = fVarArr.length;
    }

    @Nullable
    /* renamed from: a */
    public AbstractC4604f m6635a(int i) {
        return this.f16105b[i];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackSelectionArray.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f16105b, ((TrackSelectionArray) obj).f16105b);
    }

    public int hashCode() {
        if (this.f16106c == 0) {
            this.f16106c = 527 + Arrays.hashCode(this.f16105b);
        }
        return this.f16106c;
    }

    /* renamed from: a */
    public AbstractC4604f[] m6636a() {
        return (AbstractC4604f[]) this.f16105b.clone();
    }
}
