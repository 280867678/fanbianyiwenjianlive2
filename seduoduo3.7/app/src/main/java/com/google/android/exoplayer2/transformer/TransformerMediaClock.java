package com.google.android.exoplayer2.transformer;

import android.util.SparseLongArray;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class TransformerMediaClock implements MediaClock {

    /* renamed from: a */
    public final SparseLongArray f18663a = new SparseLongArray();

    /* renamed from: b */
    public long f18664b;

    /* renamed from: a */
    public void m26426a(int i, long j) {
        long j2 = this.f18663a.get(i, -9223372036854775807L);
        int i2 = (j2 > (-9223372036854775807L) ? 1 : (j2 == (-9223372036854775807L) ? 0 : -1));
        if (i2 == 0 || j > j2) {
            this.f18663a.put(i, j);
            if (i2 == 0 || j2 == this.f18664b) {
                this.f18664b = Util.m25343a(this.f18663a);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public void mo25422a(PlaybackParameters playbackParameters) {
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: k */
    public long mo25419k() {
        return this.f18664b;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo25424a() {
        return PlaybackParameters.f14189a;
    }
}
