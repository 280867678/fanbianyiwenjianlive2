package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.UdpDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.Map;
import p013c.p017b.p018a.p019a.p054o.DataSource;

/* loaded from: classes.dex */
public final class UdpDataSourceRtpDataChannel implements RtpDataChannel {

    /* renamed from: a */
    public final UdpDataSource f17868a;
    @Nullable

    /* renamed from: b */
    public UdpDataSourceRtpDataChannel f17869b;

    public UdpDataSourceRtpDataChannel(long j) {
        this.f17868a = new UdpDataSource(GSYVideoView.CHANGE_DELAY_TIME, Ints.m17129a(j));
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public /* synthetic */ Map<String, List<String>> mo12515a() {
        return DataSource.m35929a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo25724a(TransferListener transferListener) {
        this.f17868a.mo25724a(transferListener);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* renamed from: b */
    public String mo27073b() {
        int c = mo27072c();
        Assertions.m25710b(c != -1);
        return Util.m25329a("RTP/AVP;unicast;client_port=%d-%d", Integer.valueOf(c), Integer.valueOf(c + 1));
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* renamed from: c */
    public int mo27072c() {
        int c = this.f17868a.m25901c();
        if (c == -1) {
            return -1;
        }
        return c;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.f17868a.close();
        UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel = this.f17869b;
        if (udpDataSourceRtpDataChannel != null) {
            udpDataSourceRtpDataChannel.close();
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    @Nullable
    /* renamed from: d */
    public RtspMessageChannel.InterleavedBinaryDataListener mo27071d() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f17868a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.f17868a.read(bArr, i, i2);
        } catch (UdpDataSource.UdpDataSourceException e) {
            if (e.getCause() instanceof SocketTimeoutException) {
                return -1;
            }
            throw e;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        return this.f17868a.mo12514a(dataSpec);
    }

    /* renamed from: a */
    public void m27074a(UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel) {
        Assertions.m25714a(this != udpDataSourceRtpDataChannel);
        this.f17869b = udpDataSourceRtpDataChannel;
    }
}
