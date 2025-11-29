package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.source.rtsp.RtpDataChannel;
import com.google.android.exoplayer2.source.rtsp.RtpDataLoadable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public final class RtpDataLoadable implements Loader.Loadable {

    /* renamed from: a */
    public final int f17662a;

    /* renamed from: b */
    public final RtspMediaTrack f17663b;

    /* renamed from: c */
    public final EventListener f17664c;

    /* renamed from: d */
    public final ExtractorOutput f17665d;

    /* renamed from: f */
    public final RtpDataChannel.Factory f17667f;

    /* renamed from: g */
    public RtpExtractor f17668g;

    /* renamed from: h */
    public volatile boolean f17669h;

    /* renamed from: j */
    public volatile long f17671j;

    /* renamed from: e */
    public final Handler f17666e = Util.m25365a();

    /* renamed from: i */
    public volatile long f17670i = -9223372036854775807L;

    /* loaded from: classes.dex */
    public interface EventListener {
        /* renamed from: a */
        void mo27321a(String str, RtpDataChannel rtpDataChannel);
    }

    public RtpDataLoadable(int i, RtspMediaTrack rtspMediaTrack, EventListener eventListener, ExtractorOutput extractorOutput, RtpDataChannel.Factory factory) {
        this.f17662a = i;
        this.f17663b = rtspMediaTrack;
        this.f17664c = eventListener;
        this.f17665d = extractorOutput;
        this.f17667f = factory;
    }

    /* renamed from: a */
    public void m27325a(long j) {
        if (j != -9223372036854775807L) {
            RtpExtractor rtpExtractor = this.f17668g;
            Assertions.m25717a(rtpExtractor);
            if (!rtpExtractor.m27320a()) {
                this.f17668g.m27312b(j);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: b */
    public void mo25425b() {
        this.f17669h = true;
    }

    /* renamed from: c */
    public void m27322c() {
        RtpExtractor rtpExtractor = this.f17668g;
        Assertions.m25717a(rtpExtractor);
        rtpExtractor.m27313b();
    }

    /* renamed from: a */
    public void m27326a(int i) {
        RtpExtractor rtpExtractor = this.f17668g;
        Assertions.m25717a(rtpExtractor);
        if (!rtpExtractor.m27320a()) {
            this.f17668g.m27319a(i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: a */
    public void mo25426a() throws IOException {
        final RtpDataChannel rtpDataChannel = null;
        try {
            rtpDataChannel = this.f17667f.mo27069a(this.f17662a);
            final String b = rtpDataChannel.mo27073b();
            this.f17666e.post(new Runnable() { // from class: c.b.a.a.j.e.a
                @Override // java.lang.Runnable
                public final void run() {
                    RtpDataLoadable.this.m27323a(b, rtpDataChannel);
                }
            });
            Assertions.m25717a(rtpDataChannel);
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(rtpDataChannel, 0L, -1L);
            this.f17668g = new RtpExtractor(this.f17663b.f17784a, this.f17662a);
            this.f17668g.mo27314a(this.f17665d);
            while (!this.f17669h) {
                if (this.f17670i != -9223372036854775807L) {
                    this.f17668g.mo27317a(this.f17671j, this.f17670i);
                    this.f17670i = -9223372036854775807L;
                }
                if (this.f17668g.mo27315a(defaultExtractorInput, new PositionHolder()) == -1) {
                    break;
                }
            }
        } finally {
            Util.m25341a((DataSource) rtpDataChannel);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m27323a(String str, RtpDataChannel rtpDataChannel) {
        this.f17664c.mo27321a(str, rtpDataChannel);
    }

    /* renamed from: a */
    public void m27324a(long j, long j2) {
        this.f17670i = j;
        this.f17671j = j2;
    }
}
