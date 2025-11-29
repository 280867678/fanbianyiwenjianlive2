package com.google.android.exoplayer2.source.ads;

import android.view.ViewGroup;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* compiled from: AdsLoader.java */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: AdsLoader.java */
    /* renamed from: com.google.android.exoplayer2.source.ads.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0195a {
        void a();

        void a(AdPlaybackState adPlaybackState);

        void a(AdsMediaSource.AdLoadException adLoadException, DataSpec dataSpec);

        void b();
    }

    void a();

    void a(int i, int i2, IOException iOException);

    void a(g gVar, AbstractC0195a aVar, ViewGroup viewGroup);

    void a(int... iArr);

    void release();
}
