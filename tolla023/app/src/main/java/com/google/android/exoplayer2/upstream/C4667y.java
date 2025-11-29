package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC4571c0;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.C4585f0;
import java.io.FileNotFoundException;
import java.io.IOException;
import p063c.p120j.p121a.p122a.C1876h1;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.upstream.y */
/* loaded from: classes.dex */
public class C4667y implements AbstractC4582e0 {

    /* renamed from: a */
    private final int f17817a;

    public C4667y() {
        this(-1);
    }

    public C4667y(int i) {
        this.f17817a = i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4582e0
    /* renamed from: a */
    public long mo11861a(AbstractC4582e0.C4583a c4583a) {
        IOException iOException = c4583a.f17531c;
        if ((iOException instanceof C1876h1) || (iOException instanceof FileNotFoundException) || (iOException instanceof AbstractC4571c0.C4573b) || (iOException instanceof C4585f0.C4593h)) {
            return -9223372036854775807L;
        }
        return Math.min((c4583a.f17532d - 1) * IjkMediaCodecInfo.RANK_MAX, 5000);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4582e0
    /* renamed from: b */
    public /* synthetic */ void mo11860b(long j) {
        C4580d0.m12145a(this, j);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4582e0
    /* renamed from: c */
    public long mo11859c(AbstractC4582e0.C4583a c4583a) {
        IOException iOException = c4583a.f17531c;
        if (iOException instanceof AbstractC4571c0.C4577f) {
            int i = ((AbstractC4571c0.C4577f) iOException).f17520c;
            return (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) ? 60000L : -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4582e0
    /* renamed from: d */
    public int mo11858d(int i) {
        int i2 = this.f17817a;
        return i2 == -1 ? i == 7 ? 6 : 3 : i2;
    }
}
