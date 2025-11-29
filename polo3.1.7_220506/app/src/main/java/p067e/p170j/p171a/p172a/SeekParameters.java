package p067e.p170j.p171a.p172a;

import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.e0 */
/* loaded from: classes.dex */
public final class SeekParameters {

    /* renamed from: c */
    public static final SeekParameters f13365c = new SeekParameters(0, 0);

    /* renamed from: d */
    public static final SeekParameters f13366d = f13365c;

    /* renamed from: a */
    public final long f13367a;

    /* renamed from: b */
    public final long f13368b;

    static {
        new SeekParameters(RecyclerView.FOREVER_NS, RecyclerView.FOREVER_NS);
        new SeekParameters(RecyclerView.FOREVER_NS, 0L);
        new SeekParameters(0L, RecyclerView.FOREVER_NS);
    }

    public SeekParameters(long j, long j2) {
        boolean z = true;
        Assertions.m6343a(j >= 0);
        Assertions.m6343a(j2 < 0 ? false : z);
        this.f13367a = j;
        this.f13368b = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekParameters.class != obj.getClass()) {
            return false;
        }
        SeekParameters e0Var = (SeekParameters) obj;
        return this.f13367a == e0Var.f13367a && this.f13368b == e0Var.f13368b;
    }

    public int hashCode() {
        return (((int) this.f13367a) * 31) + ((int) this.f13368b);
    }
}
