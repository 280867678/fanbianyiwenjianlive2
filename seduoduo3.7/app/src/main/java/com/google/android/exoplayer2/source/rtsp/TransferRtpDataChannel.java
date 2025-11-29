package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import com.google.android.exoplayer2.upstream.BaseDataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class TransferRtpDataChannel extends BaseDataSource implements RtpDataChannel, RtspMessageChannel.InterleavedBinaryDataListener {

    /* renamed from: f */
    public final long f17864f;

    /* renamed from: e */
    public final LinkedBlockingQueue<byte[]> f17863e = new LinkedBlockingQueue<>();

    /* renamed from: g */
    public byte[] f17865g = new byte[0];

    /* renamed from: h */
    public int f17866h = -1;

    public TransferRtpDataChannel(long j) {
        super(true);
        this.f17864f = j;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) {
        this.f17866h = dataSpec.f19106a.getPort();
        return -1L;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* renamed from: b */
    public String mo27073b() {
        Assertions.m25710b(this.f17866h != -1);
        return Util.m25329a("RTP/AVP/TCP;unicast;interleaved=%d-%d", Integer.valueOf(this.f17866h), Integer.valueOf(this.f17866h + 1));
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* renamed from: c */
    public int mo27072c() {
        return this.f17866h;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* renamed from: d */
    public RtspMessageChannel.InterleavedBinaryDataListener mo27071d() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int min = Math.min(i2, this.f17865g.length);
        System.arraycopy(this.f17865g, 0, bArr, i, min);
        int i3 = min + 0;
        byte[] bArr2 = this.f17865g;
        this.f17865g = Arrays.copyOfRange(bArr2, min, bArr2.length);
        if (i3 == i2) {
            return i3;
        }
        try {
            byte[] poll = this.f17863e.poll(this.f17864f, TimeUnit.MILLISECONDS);
            if (poll == null) {
                return -1;
            }
            int min2 = Math.min(i2 - i3, poll.length);
            System.arraycopy(poll, 0, bArr, i + i3, min2);
            if (min2 < poll.length) {
                this.f17865g = Arrays.copyOfRange(poll, min2, poll.length);
            }
            return i3 + min2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.InterleavedBinaryDataListener
    /* renamed from: a */
    public void mo27075a(byte[] bArr) {
        this.f17863e.add(bArr);
    }
}
