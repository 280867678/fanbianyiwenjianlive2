package p067e.p170j.p171a.p172a;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p173h0.AnalyticsCollector;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p176k0.FrameworkMediaCrypto;
import p067e.p170j.p171a.p172a.p214t0.TrackSelector;
import p067e.p170j.p171a.p172a.p217v0.BandwidthMeter;
import p067e.p170j.p171a.p172a.p217v0.DefaultBandwidthMeter;

/* renamed from: e.j.a.a.k */
/* loaded from: classes.dex */
public final class ExoPlayerFactory {
    @Nullable

    /* renamed from: a */
    public static BandwidthMeter f13687a;

    /* renamed from: a */
    public static SimpleExoPlayer m8492a(Context context, RenderersFactory d0Var, TrackSelector hVar, LoadControl pVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, Looper looper) {
        return m8491a(context, d0Var, hVar, pVar, jVar, new AnalyticsCollector.C4355a(), looper);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m8491a(Context context, RenderersFactory d0Var, TrackSelector hVar, LoadControl pVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, AnalyticsCollector.C4355a aVar, Looper looper) {
        return m8490a(context, d0Var, hVar, pVar, jVar, m8493a(), aVar, looper);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m8490a(Context context, RenderersFactory d0Var, TrackSelector hVar, LoadControl pVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, BandwidthMeter eVar, AnalyticsCollector.C4355a aVar, Looper looper) {
        return new SimpleExoPlayer(context, d0Var, hVar, pVar, jVar, eVar, aVar, looper);
    }

    /* renamed from: a */
    public static synchronized BandwidthMeter m8493a() {
        BandwidthMeter eVar;
        synchronized (ExoPlayerFactory.class) {
            if (f13687a == null) {
                f13687a = new DefaultBandwidthMeter.C4628b().m6438a();
            }
            eVar = f13687a;
        }
        return eVar;
    }
}
