package e.j.a.a;

import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import e.j.a.a.w0.e;

/* compiled from: SeekParameters.java */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: c  reason: collision with root package name */
    public static final e0 f8883c = new e0(0, 0);

    /* renamed from: d  reason: collision with root package name */
    public static final e0 f8884d = f8883c;

    /* renamed from: a  reason: collision with root package name */
    public final long f8885a;

    /* renamed from: b  reason: collision with root package name */
    public final long f8886b;

    static {
        new e0(RecyclerView.FOREVER_NS, RecyclerView.FOREVER_NS);
        new e0(RecyclerView.FOREVER_NS, 0L);
        new e0(0L, RecyclerView.FOREVER_NS);
    }

    public e0(long j, long j2) {
        boolean z = true;
        e.a(j >= 0);
        e.a(j2 < 0 ? false : z);
        this.f8885a = j;
        this.f8886b = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f8885a == e0Var.f8885a && this.f8886b == e0Var.f8886b;
    }

    public int hashCode() {
        return (((int) this.f8885a) * 31) + ((int) this.f8886b);
    }
}
