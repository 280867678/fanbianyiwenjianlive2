package defpackage;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.e;
import com.google.android.exoplayer2.upstream.g;
import com.google.android.exoplayer2.util.a;

/* compiled from: Chunk.java */
/* renamed from: ud  reason: default package */
/* loaded from: classes.dex */
public abstract class ud implements Loader.c {
    public final g a;
    public final int b;
    public final Format c;
    public final int d;
    @Nullable
    public final Object e;
    public final long f;
    public final long g;
    protected final e h;

    public ud(e eVar, g gVar, int i, Format format, int i2, @Nullable Object obj, long j, long j2) {
        a.a(eVar);
        this.h = eVar;
        a.a(gVar);
        this.a = gVar;
        this.b = i;
        this.c = format;
        this.d = i2;
        this.e = obj;
        this.f = j;
        this.g = j2;
    }

    public abstract long c();

    public final long d() {
        return this.g - this.f;
    }
}
