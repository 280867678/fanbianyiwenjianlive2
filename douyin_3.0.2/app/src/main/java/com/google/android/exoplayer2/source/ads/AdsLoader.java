package com.google.android.exoplayer2.source.ads;

import android.view.ViewGroup;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.ads.a */
/* loaded from: classes.dex */
public interface AdsLoader {

    /* compiled from: AdsLoader.java */
    /* renamed from: com.google.android.exoplayer2.source.ads.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2295a {
        /* renamed from: a */
        void mo22097a();

        /* renamed from: a */
        void mo22096a(AdPlaybackState adPlaybackState);

        /* renamed from: a */
        void mo22095a(AdsMediaSource.AdLoadException adLoadException, DataSpec dataSpec);

        /* renamed from: b */
        void mo22094b();
    }

    /* renamed from: a */
    void m22102a();

    /* renamed from: a */
    void m22101a(int i, int i2, IOException iOException);

    /* renamed from: a */
    void m22100a(ExoPlayer hVar, AbstractC2295a aVar, ViewGroup viewGroup);

    /* renamed from: a */
    void m22099a(int... iArr);

    /* renamed from: b */
    void m22098b();
}
