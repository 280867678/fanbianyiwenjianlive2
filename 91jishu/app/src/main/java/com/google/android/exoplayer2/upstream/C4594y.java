package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.C4512f0;
import java.io.FileNotFoundException;
import java.io.IOException;
import p063c.p118i.p119a.p120a.C1852h1;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.upstream.y */
/* loaded from: classes.dex */
public class C4594y implements AbstractC4509e0 {

    /* renamed from: a */
    private final int f17644a;

    public C4594y() {
        this(-1);
    }

    public C4594y(int i) {
        this.f17644a = i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4509e0
    /* renamed from: a */
    public long mo10951a(AbstractC4509e0.C4510a c4510a) {
        IOException iOException = c4510a.f17358c;
        if ((iOException instanceof C1852h1) || (iOException instanceof FileNotFoundException) || (iOException instanceof AbstractC4498c0.C4500b) || (iOException instanceof C4512f0.C4520h)) {
            return -9223372036854775807L;
        }
        return Math.min((c4510a.f17359d - 1) * IjkMediaCodecInfo.RANK_MAX, 5000);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4509e0
    /* renamed from: b */
    public /* synthetic */ void mo10950b(long j) {
        C4507d0.m11235a(this, j);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4509e0
    /* renamed from: c */
    public long mo10949c(AbstractC4509e0.C4510a c4510a) {
        IOException iOException = c4510a.f17358c;
        if (iOException instanceof AbstractC4498c0.C4504f) {
            int i = ((AbstractC4498c0.C4504f) iOException).f17347c;
            return (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) ? 60000L : -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4509e0
    /* renamed from: d */
    public int mo10948d(int i) {
        int i2 = this.f17644a;
        return i2 == -1 ? i == 7 ? 6 : 3 : i2;
    }
}
