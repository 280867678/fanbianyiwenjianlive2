package tencent.p650u6;

import java.util.Arrays;

/* renamed from: tencent.u6.k */
/* loaded from: classes.dex */
public final class TrackSelectionArray {

    /* renamed from: a */
    public final int f21189a;

    /* renamed from: b */
    public final TrackSelection[] f21190b;

    /* renamed from: c */
    public int f21191c;

    public TrackSelectionArray(TrackSelection... jVarArr) {
        this.f21190b = jVarArr;
        this.f21189a = jVarArr.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackSelectionArray.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f21190b, ((TrackSelectionArray) obj).f21190b);
    }

    public int hashCode() {
        if (this.f21191c == 0) {
            this.f21191c = 527 + Arrays.hashCode(this.f21190b);
        }
        return this.f21191c;
    }
}
