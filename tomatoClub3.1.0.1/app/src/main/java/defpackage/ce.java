package defpackage;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.e;
import com.google.android.exoplayer2.upstream.g;
import com.google.android.exoplayer2.util.a;

/* compiled from: MediaChunk.java */
/* renamed from: ce  reason: default package */
/* loaded from: classes.dex */
public abstract class ce extends ud {
    public final long i;

    public ce(e eVar, g gVar, Format format, int i, Object obj, long j, long j2, long j3) {
        super(eVar, gVar, 1, format, i, obj, j, j2);
        a.a(format);
        this.i = j3;
    }

    public long e() {
        long j = this.i;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }

    public abstract boolean f();
}
