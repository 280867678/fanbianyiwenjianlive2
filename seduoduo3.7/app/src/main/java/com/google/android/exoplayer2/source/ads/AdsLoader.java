package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.p338ui.AdViewProvider;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* loaded from: classes.dex */
public interface AdsLoader {

    /* loaded from: classes.dex */
    public interface EventListener {
    }

    /* renamed from: a */
    void m27949a(AdsMediaSource adsMediaSource, int i, int i2);

    /* renamed from: a */
    void m27948a(AdsMediaSource adsMediaSource, int i, int i2, IOException iOException);

    /* renamed from: a */
    void m27947a(AdsMediaSource adsMediaSource, EventListener eventListener);

    /* renamed from: a */
    void m27946a(AdsMediaSource adsMediaSource, DataSpec dataSpec, Object obj, AdViewProvider adViewProvider, EventListener eventListener);

    /* renamed from: a */
    void m27945a(int... iArr);
}
