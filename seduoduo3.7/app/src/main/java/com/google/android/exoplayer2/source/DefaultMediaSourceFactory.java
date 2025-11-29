package com.google.android.exoplayer2.source;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.p338ui.AdViewProvider;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.source.SingleSampleMediaSource;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class DefaultMediaSourceFactory implements MediaSourceFactory {

    /* renamed from: a */
    public final DataSource.Factory f16573a;

    /* renamed from: b */
    public final SparseArray<MediaSourceFactory> f16574b;

    /* renamed from: c */
    public final int[] f16575c;
    @Nullable

    /* renamed from: d */
    public AdsLoaderProvider f16576d;
    @Nullable

    /* renamed from: e */
    public AdViewProvider f16577e;
    @Nullable

    /* renamed from: f */
    public LoadErrorHandlingPolicy f16578f;

    /* renamed from: g */
    public long f16579g;

    /* renamed from: h */
    public long f16580h;

    /* renamed from: i */
    public long f16581i;

    /* renamed from: j */
    public float f16582j;

    /* renamed from: k */
    public float f16583k;

    /* loaded from: classes.dex */
    public interface AdsLoaderProvider {
        @Nullable
        /* renamed from: a */
        AdsLoader m28212a(MediaItem.AdsConfiguration adsConfiguration);
    }

    public DefaultMediaSourceFactory(Context context) {
        this(new DefaultDataSourceFactory(context));
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceFactory
    /* renamed from: a */
    public int[] mo12157a() {
        int[] iArr = this.f16575c;
        return Arrays.copyOf(iArr, iArr.length);
    }

    /* renamed from: b */
    public final MediaSource m28213b(MediaItem mediaItem, MediaSource mediaSource) {
        Assertions.m25717a(mediaItem.f13987c);
        MediaItem.AdsConfiguration adsConfiguration = mediaItem.f13987c.f14045d;
        if (adsConfiguration == null) {
            return mediaSource;
        }
        AdsLoaderProvider adsLoaderProvider = this.f16576d;
        AdViewProvider adViewProvider = this.f16577e;
        if (adsLoaderProvider == null || adViewProvider == null) {
            Log.m25592d("DefaultMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return mediaSource;
        }
        AdsLoader a = adsLoaderProvider.m28212a(adsConfiguration);
        if (a == null) {
            Log.m25592d("DefaultMediaSourceFactory", "Playing media without ads, as no AdsLoader was provided.");
            return mediaSource;
        }
        DataSpec dataSpec = new DataSpec(adsConfiguration.f13991a);
        Object obj = adsConfiguration.f13992b;
        return new AdsMediaSource(mediaSource, dataSpec, obj != null ? obj : ImmutableList.m18424a(mediaItem.f13986b, mediaItem.f13987c.f14042a, adsConfiguration.f13991a), this, a, adViewProvider);
    }

    public DefaultMediaSourceFactory(Context context, ExtractorsFactory extractorsFactory) {
        this(new DefaultDataSourceFactory(context), extractorsFactory);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceFactory
    /* renamed from: a */
    public MediaSource mo12155a(MediaItem mediaItem) {
        Assertions.m25717a(mediaItem.f13987c);
        MediaItem.PlaybackProperties playbackProperties = mediaItem.f13987c;
        int b = Util.m25299b(playbackProperties.f14042a, playbackProperties.f14043b);
        MediaSourceFactory mediaSourceFactory = this.f16574b.get(b);
        StringBuilder sb = new StringBuilder(68);
        sb.append("No suitable media source factory found for content type: ");
        sb.append(b);
        Assertions.m25716a(mediaSourceFactory, sb.toString());
        if ((mediaItem.f13988d.f14037c == -9223372036854775807L && this.f16579g != -9223372036854775807L) || ((mediaItem.f13988d.f14040f == -3.4028235E38f && this.f16582j != -3.4028235E38f) || ((mediaItem.f13988d.f14041g == -3.4028235E38f && this.f16583k != -3.4028235E38f) || ((mediaItem.f13988d.f14038d == -9223372036854775807L && this.f16580h != -9223372036854775807L) || (mediaItem.f13988d.f14039e == -9223372036854775807L && this.f16581i != -9223372036854775807L))))) {
            MediaItem.Builder a = mediaItem.m30459a();
            long j = mediaItem.f13988d.f14037c;
            if (j == -9223372036854775807L) {
                j = this.f16579g;
            }
            MediaItem.Builder c = a.m30440c(j);
            float f = mediaItem.f13988d.f14040f;
            if (f == -3.4028235E38f) {
                f = this.f16582j;
            }
            MediaItem.Builder b2 = c.m30446b(f);
            float f2 = mediaItem.f13988d.f14041g;
            if (f2 == -3.4028235E38f) {
                f2 = this.f16583k;
            }
            MediaItem.Builder a2 = b2.m30456a(f2);
            long j2 = mediaItem.f13988d.f14038d;
            if (j2 == -9223372036854775807L) {
                j2 = this.f16580h;
            }
            MediaItem.Builder b3 = a2.m30445b(j2);
            long j3 = mediaItem.f13988d.f14039e;
            if (j3 == -9223372036854775807L) {
                j3 = this.f16581i;
            }
            mediaItem = b3.m30455a(j3).m30457a();
        }
        MediaSource a3 = mediaSourceFactory.mo12155a(mediaItem);
        MediaItem.PlaybackProperties playbackProperties2 = mediaItem.f13987c;
        Util.m25335a(playbackProperties2);
        List<MediaItem.Subtitle> list = playbackProperties2.f14048g;
        if (!list.isEmpty()) {
            MediaSource[] mediaSourceArr = new MediaSource[list.size() + 1];
            int i = 0;
            mediaSourceArr[0] = a3;
            SingleSampleMediaSource.Factory a4 = new SingleSampleMediaSource.Factory(this.f16573a).m27976a(this.f16578f);
            while (i < list.size()) {
                int i2 = i + 1;
                mediaSourceArr[i2] = a4.m27977a(list.get(i), -9223372036854775807L);
                i = i2;
            }
            a3 = new MergingMediaSource(mediaSourceArr);
        }
        return m28213b(mediaItem, m28215a(mediaItem, a3));
    }

    public DefaultMediaSourceFactory(DataSource.Factory factory) {
        this(factory, new DefaultExtractorsFactory());
    }

    public DefaultMediaSourceFactory(DataSource.Factory factory, ExtractorsFactory extractorsFactory) {
        this.f16573a = factory;
        this.f16574b = m28214a(factory, extractorsFactory);
        this.f16575c = new int[this.f16574b.size()];
        for (int i = 0; i < this.f16574b.size(); i++) {
            this.f16575c[i] = this.f16574b.keyAt(i);
        }
        this.f16579g = -9223372036854775807L;
        this.f16580h = -9223372036854775807L;
        this.f16581i = -9223372036854775807L;
        this.f16582j = -3.4028235E38f;
        this.f16583k = -3.4028235E38f;
    }

    /* renamed from: a */
    public static MediaSource m28215a(MediaItem mediaItem, MediaSource mediaSource) {
        MediaItem.ClippingProperties clippingProperties = mediaItem.f13990f;
        if (clippingProperties.f14022b == 0 && clippingProperties.f14023c == Long.MIN_VALUE && !clippingProperties.f14025e) {
            return mediaSource;
        }
        long a = C2980C.m30775a(mediaItem.f13990f.f14022b);
        long a2 = C2980C.m30775a(mediaItem.f13990f.f14023c);
        MediaItem.ClippingProperties clippingProperties2 = mediaItem.f13990f;
        return new ClippingMediaSource(mediaSource, a, a2, !clippingProperties2.f14026f, clippingProperties2.f14024d, clippingProperties2.f14025e);
    }

    /* renamed from: a */
    public static SparseArray<MediaSourceFactory> m28214a(DataSource.Factory factory, ExtractorsFactory extractorsFactory) {
        SparseArray<MediaSourceFactory> sparseArray = new SparseArray<>();
        try {
            sparseArray.put(0, (MediaSourceFactory) Class.forName("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(MediaSourceFactory.class).getConstructor(DataSource.Factory.class).newInstance(factory));
        } catch (Exception unused) {
        }
        try {
            sparseArray.put(1, (MediaSourceFactory) Class.forName("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(MediaSourceFactory.class).getConstructor(DataSource.Factory.class).newInstance(factory));
        } catch (Exception unused2) {
        }
        try {
            sparseArray.put(2, (MediaSourceFactory) Class.forName("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(MediaSourceFactory.class).getConstructor(DataSource.Factory.class).newInstance(factory));
        } catch (Exception unused3) {
        }
        try {
            sparseArray.put(3, (MediaSourceFactory) Class.forName("com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(MediaSourceFactory.class).getConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (Exception unused4) {
        }
        sparseArray.put(4, new ProgressiveMediaSource.Factory(factory, extractorsFactory));
        return sparseArray;
    }
}
