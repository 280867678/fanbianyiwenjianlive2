package e.j.a.a.t0;

import android.support.annotation.Nullable;
import java.util.Arrays;

/* compiled from: TrackSelectionArray.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final int f10612a;

    /* renamed from: b  reason: collision with root package name */
    public final f[] f10613b;

    /* renamed from: c  reason: collision with root package name */
    public int f10614c;

    public g(f... fVarArr) {
        this.f10613b = fVarArr;
        this.f10612a = fVarArr.length;
    }

    @Nullable
    public f a(int i2) {
        return this.f10613b[i2];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f10613b, ((g) obj).f10613b);
    }

    public int hashCode() {
        if (this.f10614c == 0) {
            this.f10614c = 527 + Arrays.hashCode(this.f10613b);
        }
        return this.f10614c;
    }

    public f[] a() {
        return (f[]) this.f10613b.clone();
    }
}
