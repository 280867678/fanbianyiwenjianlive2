package p067e.p170j.p171a.p172a.p214t0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import p067e.p170j.p171a.p172a.RendererCapabilities;
import p067e.p170j.p171a.p172a.p217v0.BandwidthMeter;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.t0.h */
/* loaded from: classes.dex */
public abstract class TrackSelector {
    @Nullable

    /* renamed from: a */
    public BandwidthMeter f16107a;

    /* compiled from: TrackSelector.java */
    /* renamed from: e.j.a.a.t0.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC4606a {
    }

    /* renamed from: a */
    public abstract TrackSelectorResult mo6631a(RendererCapabilities[] b0VarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException;

    /* renamed from: a */
    public final void m6633a(AbstractC4606a aVar, BandwidthMeter eVar) {
        this.f16107a = eVar;
    }

    /* renamed from: a */
    public abstract void mo6632a(Object obj);

    /* renamed from: a */
    public final BandwidthMeter m6634a() {
        BandwidthMeter eVar = this.f16107a;
        Assertions.m6345a(eVar);
        return eVar;
    }
}
