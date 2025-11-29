package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.metadata.emsg.b;
import com.google.android.exoplayer2.source.dash.k.e;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.util.b0;
import java.io.IOException;

/* compiled from: EventSampleStream.java */
/* loaded from: classes.dex */
final class h implements x {
    private final Format o0;
    private long[] q0;
    private boolean r0;
    private e s0;
    private boolean t0;
    private int u0;
    private final b p0 = new b();
    private long v0 = C.f4435b;

    public h(e eVar, Format format, boolean z) {
        this.o0 = format;
        this.s0 = eVar;
        this.q0 = eVar.f5166b;
        a(eVar, z);
    }

    @Override // com.google.android.exoplayer2.source.x
    public void a() throws IOException {
    }

    public void a(e eVar, boolean z) {
        int i = this.u0;
        long j = i == 0 ? -9223372036854775807L : this.q0[i - 1];
        this.r0 = z;
        this.s0 = eVar;
        this.q0 = eVar.f5166b;
        long j2 = this.v0;
        if (j2 != C.f4435b) {
            a(j2);
        } else if (j != C.f4435b) {
            this.u0 = b0.a(this.q0, j, false, false);
        }
    }

    public String b() {
        return this.s0.a();
    }

    @Override // com.google.android.exoplayer2.source.x
    public int d(long j) {
        int max = Math.max(this.u0, b0.a(this.q0, j, true, false));
        int i = max - this.u0;
        this.u0 = max;
        return i;
    }

    @Override // com.google.android.exoplayer2.source.x
    public boolean isReady() {
        return true;
    }

    public void a(long j) {
        boolean z = false;
        this.u0 = b0.a(this.q0, j, true, false);
        if (this.r0 && this.u0 == this.q0.length) {
            z = true;
        }
        if (!z) {
            j = C.f4435b;
        }
        this.v0 = j;
    }

    @Override // com.google.android.exoplayer2.source.x
    public int a(l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (z || !this.t0) {
            lVar.f4947a = this.o0;
            this.t0 = true;
            return -5;
        }
        int i = this.u0;
        if (i != this.q0.length) {
            this.u0 = i + 1;
            b bVar = this.p0;
            e eVar = this.s0;
            byte[] a2 = bVar.a(eVar.f5165a[i], eVar.e);
            if (a2 == null) {
                return -3;
            }
            decoderInputBuffer.f(a2.length);
            decoderInputBuffer.e(1);
            decoderInputBuffer.q0.put(a2);
            decoderInputBuffer.r0 = this.q0[i];
            return -4;
        } else if (this.r0) {
            return -3;
        } else {
            decoderInputBuffer.e(4);
            return -4;
        }
    }
}
