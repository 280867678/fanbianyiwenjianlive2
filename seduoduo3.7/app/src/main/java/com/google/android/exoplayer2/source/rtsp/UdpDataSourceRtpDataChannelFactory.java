package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.source.rtsp.RtpDataChannel;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public final class UdpDataSourceRtpDataChannelFactory implements RtpDataChannel.Factory {

    /* renamed from: a */
    public final long f17870a;

    public UdpDataSourceRtpDataChannelFactory(long j) {
        this.f17870a = j;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    /* renamed from: a */
    public RtpDataChannel mo27069a(int i) throws IOException {
        UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel = new UdpDataSourceRtpDataChannel(this.f17870a);
        UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel2 = new UdpDataSourceRtpDataChannel(this.f17870a);
        boolean z = false;
        try {
            udpDataSourceRtpDataChannel.mo12514a(RtpUtils.m27282a(0));
            int c = udpDataSourceRtpDataChannel.mo27072c();
            if (c % 2 == 0) {
                z = true;
            }
            udpDataSourceRtpDataChannel2.mo12514a(RtpUtils.m27282a(z ? c + 1 : c - 1));
            if (z) {
                udpDataSourceRtpDataChannel.m27074a(udpDataSourceRtpDataChannel2);
                return udpDataSourceRtpDataChannel;
            }
            udpDataSourceRtpDataChannel2.m27074a(udpDataSourceRtpDataChannel);
            return udpDataSourceRtpDataChannel2;
        } catch (IOException e) {
            Util.m25341a((DataSource) udpDataSourceRtpDataChannel);
            Util.m25341a((DataSource) udpDataSourceRtpDataChannel2);
            throw e;
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    /* renamed from: a */
    public RtpDataChannel.Factory mo27070a() {
        return new TransferRtpDataChannelFactory(this.f17870a);
    }
}
