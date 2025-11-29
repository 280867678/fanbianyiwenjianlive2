package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class C2Mp3TimestampTracker {

    /* renamed from: a */
    public long f16082a;

    /* renamed from: b */
    public long f16083b;

    /* renamed from: c */
    public boolean f16084c;

    /* renamed from: a */
    public void m28663a() {
        this.f16082a = 0L;
        this.f16083b = 0L;
        this.f16084c = false;
    }

    /* renamed from: a */
    public long m28661a(Format format, DecoderInputBuffer decoderInputBuffer) {
        if (this.f16084c) {
            return decoderInputBuffer.f14853e;
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f14851c;
        Assertions.m25717a(byteBuffer);
        ByteBuffer byteBuffer2 = byteBuffer;
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i = (i << 8) | (byteBuffer2.get(i2) & 255);
        }
        int d = MpegAudioUtil.m29673d(i);
        if (d == -1) {
            this.f16084c = true;
            Log.m25592d("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
            return decoderInputBuffer.f14853e;
        } else if (this.f16082a == 0) {
            this.f16083b = decoderInputBuffer.f14853e;
            this.f16082a = d - 529;
            return this.f16083b;
        } else {
            long a = m28662a(format);
            this.f16082a += d;
            return this.f16083b + a;
        }
    }

    /* renamed from: a */
    public final long m28662a(Format format) {
        return (this.f16082a * 1000000) / format.f13946z;
    }
}
