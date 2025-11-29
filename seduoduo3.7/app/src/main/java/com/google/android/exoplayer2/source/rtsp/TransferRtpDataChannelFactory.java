package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.RtpDataChannel;

/* loaded from: classes.dex */
public final class TransferRtpDataChannelFactory implements RtpDataChannel.Factory {

    /* renamed from: a */
    public final long f17867a;

    public TransferRtpDataChannelFactory(long j) {
        this.f17867a = j;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    @Nullable
    /* renamed from: a */
    public /* synthetic */ RtpDataChannel.Factory mo27070a() {
        return p013c.p017b.p018a.p019a.p040j.p046e.RtpDataChannel.m35950a(this);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    /* renamed from: a */
    public RtpDataChannel mo27069a(int i) {
        TransferRtpDataChannel transferRtpDataChannel = new TransferRtpDataChannel(this.f17867a);
        transferRtpDataChannel.mo12514a(RtpUtils.m27282a(i * 2));
        return transferRtpDataChannel;
    }
}
