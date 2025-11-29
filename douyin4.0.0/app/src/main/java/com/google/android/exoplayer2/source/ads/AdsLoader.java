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
    public interface AbstractC2657a {
        /* renamed from: a */
        void mo24682a();

        /* renamed from: a */
        void mo24681a(AdPlaybackState adPlaybackState);

        /* renamed from: a */
        void mo24680a(AdsMediaSource.AdLoadException adLoadException, DataSpec dataSpec);

        /* renamed from: b */
        void mo24679b();
    }

    /* renamed from: a */
    void m24687a();

    /* renamed from: a */
    void m24686a(int i, int i2, IOException iOException);

    /* renamed from: a */
    void m24685a(ExoPlayer hVar, AbstractC2657a aVar, ViewGroup viewGroup);

    /* renamed from: a */
    void m24684a(int... iArr);

    /* renamed from: b */
    void m24683b();
}
