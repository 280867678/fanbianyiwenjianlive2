package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import java.io.IOException;
import java.util.Objects;
import tencent.p216g6.C2107g;
import tencent.p216g6.RtpDataChannel;
import tencent.p216g6.RtspClient;
import tencent.p216g6.RtspMediaPeriod;
import tencent.p679v4.ExoPlayerLibraryInfo;
import tencent.p679v4.MediaItem;
import tencent.p679v4.Timeline;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.BaseMediaSource;
import tencent.p804z5.ForwardingTimeline;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.MediaSourceFactory;
import tencent.p804z5.SinglePeriodTimeline;

/* loaded from: classes.dex */
public final class RtspMediaSource extends BaseMediaSource {

    /* renamed from: g */
    public final MediaItem f1540g;

    /* renamed from: h */
    public final RtpDataChannel.AbstractC2112a f1541h;

    /* renamed from: i */
    public final String f1542i;

    /* renamed from: j */
    public final Uri f1543j;

    /* renamed from: l */
    public boolean f1545l;

    /* renamed from: m */
    public boolean f1546m;

    /* renamed from: k */
    public long f1544k = -9223372036854775807L;

    /* renamed from: n */
    public boolean f1547n = true;

    /* loaded from: classes.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public long f1548a = 8000;

        /* renamed from: b */
        public String f1549b = "ExoPlayerLib/2.14.2";
    }

    /* renamed from: com.google.android.exoplayer2.source.rtsp.RtspMediaSource$a */
    /* loaded from: classes.dex */
    public class C0301a extends ForwardingTimeline {
        public C0301a(Timeline z1Var) {
            super(z1Var);
        }

        @Override // tencent.p804z5.ForwardingTimeline, tencent.p679v4.Timeline
        /* renamed from: g */
        public Timeline.C5790b mo195g(int i, Timeline.C5790b bVar, boolean z) {
            super.mo195g(i, bVar, z);
            bVar.f22267f = true;
            return bVar;
        }

        @Override // tencent.p804z5.ForwardingTimeline, tencent.p679v4.Timeline
        /* renamed from: o */
        public Timeline.C5791c mo192o(int i, Timeline.C5791c cVar, long j) {
            super.mo192o(i, cVar, j);
            cVar.f22284l = true;
            return cVar;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.rtsp.RtspMediaSource$b */
    /* loaded from: classes.dex */
    public static final class C0302b extends IOException {
        public C0302b(String str) {
            super(str);
        }

        public C0302b(Throwable th) {
            super(th);
        }

        public C0302b(String str, Throwable th) {
            super(str, th);
        }
    }

    static {
        ExoPlayerLibraryInfo.m2647a("goog.exo.rtsp");
    }

    public RtspMediaSource(MediaItem d1Var, RtpDataChannel.AbstractC2112a aVar, String str, C0301a aVar2) {
        this.f1540g = d1Var;
        this.f1541h = aVar;
        this.f1542i = str;
        MediaItem.C5725g gVar = d1Var.f21719b;
        Objects.requireNonNull(gVar);
        this.f1543j = gVar.f21771a;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: a */
    public MediaItem mo202a() {
        return this.f1540g;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: d */
    public void mo201d() {
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: f */
    public void mo200f(MediaPeriod b0Var) {
        RtspMediaPeriod sVar = (RtspMediaPeriod) b0Var;
        for (int i = 0; i < sVar.f9797e.size(); i++) {
            RtspMediaPeriod.C2129e eVar = sVar.f9797e.get(i);
            if (!eVar.f9820e) {
                eVar.f9817b.m1848g(null);
                eVar.f9818c.m305D();
                eVar.f9820e = true;
            }
        }
        RtspClient qVar = sVar.f9796d;
        int i2 = C6958m0.f26345a;
        if (qVar != null) {
            try {
                qVar.close();
            } catch (IOException unused) {
            }
        }
        sVar.f9808p = true;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: o */
    public MediaPeriod mo199o(AbstractC7134d0.C7135a aVar, DefaultAllocator nVar, long j) {
        return new RtspMediaPeriod(nVar, this.f1541h, this.f1543j, new C2107g(this), this.f1542i);
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: w */
    public void mo198w(TransferListener d0Var) {
        m12011z();
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: y */
    public void mo197y() {
    }

    /* renamed from: z */
    public final void m12011z() {
        Timeline o0Var = new SinglePeriodTimeline(this.f1544k, this.f1545l, false, this.f1546m, null, this.f1540g);
        if (this.f1547n) {
            o0Var = new C0301a(o0Var);
        }
        m264x(o0Var);
    }
}
