package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC4476c0;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.C4490f0;
import java.io.FileNotFoundException;
import java.io.IOException;
import p063c.p118i.p119a.p120a.C1834h1;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.upstream.y */
/* loaded from: classes.dex */
public class C4572y implements AbstractC4487e0 {

    /* renamed from: a */
    private final int f17631a;

    public C4572y() {
        this(-1);
    }

    public C4572y(int i) {
        this.f17631a = i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4487e0
    /* renamed from: a */
    public long mo15717a(AbstractC4487e0.C4488a c4488a) {
        IOException iOException = c4488a.f17345c;
        if ((iOException instanceof C1834h1) || (iOException instanceof FileNotFoundException) || (iOException instanceof AbstractC4476c0.C4478b) || (iOException instanceof C4490f0.C4498h)) {
            return -9223372036854775807L;
        }
        return Math.min((c4488a.f17346d - 1) * IjkMediaCodecInfo.RANK_MAX, 5000);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4487e0
    /* renamed from: b */
    public /* synthetic */ void mo15718b(long j) {
        C4485d0.m19444a(this, j);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4487e0
    /* renamed from: c */
    public long mo15719c(AbstractC4487e0.C4488a c4488a) {
        IOException iOException = c4488a.f17345c;
        if (iOException instanceof AbstractC4476c0.C4482f) {
            int i = ((AbstractC4476c0.C4482f) iOException).f17334c;
            return (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) ? 60000L : -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4487e0
    /* renamed from: d */
    public int mo15720d(int i) {
        int i2 = this.f17631a;
        return i2 == -1 ? i == 7 ? 6 : 3 : i2;
    }
}
