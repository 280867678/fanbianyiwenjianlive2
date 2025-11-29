package e.j.a.a.r0.i0;

import com.google.android.exoplayer2.Format;
import e.j.a.a.v0.j;
import e.j.a.a.w0.e;

/* compiled from: MediaChunk.java */
/* loaded from: classes.dex */
public abstract class l extends d {

    /* renamed from: i  reason: collision with root package name */
    public final long f9962i;

    public l(j jVar, e.j.a.a.v0.l lVar, Format format, int i2, Object obj, long j, long j2, long j3) {
        super(jVar, lVar, 1, format, i2, obj, j, j2);
        e.a(format);
        this.f9962i = j3;
    }

    public long g() {
        long j = this.f9962i;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }

    public abstract boolean h();
}
