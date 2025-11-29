package tencent.p774y6;

import androidx.recyclerview.widget.RecyclerView;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.y6.l0 */
/* loaded from: classes.dex */
public final class TimestampAdjuster {

    /* renamed from: a */
    public boolean f26337a;

    /* renamed from: b */
    public long f26338b;

    /* renamed from: c */
    public long f26339c;

    /* renamed from: d */
    public long f26340d = -9223372036854775807L;

    public TimestampAdjuster(long j) {
        this.f26338b = j;
    }

    /* renamed from: a */
    public synchronized long m658a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f26340d != -9223372036854775807L) {
            this.f26340d = j;
        } else {
            long j2 = this.f26338b;
            if (j2 != RecyclerView.FOREVER_NS) {
                this.f26339c = j2 - j;
            }
            this.f26340d = j;
            notifyAll();
        }
        return j + this.f26339c;
    }

    /* renamed from: b */
    public synchronized long m657b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j2 = this.f26340d;
        if (j2 != -9223372036854775807L) {
            long j3 = (j2 * 90000) / 1000000;
            long j4 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + j3) / IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            long j5 = ((j4 - 1) * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) + j;
            j += j4 * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            if (Math.abs(j5 - j3) < Math.abs(j - j3)) {
                j = j5;
            }
        }
        return m658a((j * 1000000) / 90000);
    }

    /* renamed from: c */
    public synchronized long m656c() {
        return this.f26338b;
    }

    /* renamed from: d */
    public synchronized long m655d() {
        long j;
        j = -9223372036854775807L;
        if (this.f26338b == RecyclerView.FOREVER_NS) {
            j = 0;
        } else if (this.f26340d != -9223372036854775807L) {
            j = this.f26339c;
        }
        return j;
    }

    /* renamed from: e */
    public synchronized void m654e(long j) {
        this.f26338b = j;
        this.f26340d = -9223372036854775807L;
        this.f26337a = false;
    }
}
