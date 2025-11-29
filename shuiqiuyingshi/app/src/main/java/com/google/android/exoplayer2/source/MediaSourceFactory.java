package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import java.util.List;

/* loaded from: classes7.dex */
public interface MediaSourceFactory {
    @Deprecated
    /* renamed from: createMediaSource */
    MediaSource mo377createMediaSource(Uri uri);

    /* renamed from: createMediaSource */
    MediaSource mo378createMediaSource(MediaItem mediaItem);

    int[] getSupportedTypes();

    @Deprecated
    /* renamed from: setDrmHttpDataSourceFactory */
    MediaSourceFactory mo379setDrmHttpDataSourceFactory(HttpDataSource.Factory factory);

    @Deprecated
    /* renamed from: setDrmSessionManager */
    MediaSourceFactory mo380setDrmSessionManager(DrmSessionManager drmSessionManager);

    /* renamed from: setDrmSessionManagerProvider */
    MediaSourceFactory mo381setDrmSessionManagerProvider(DrmSessionManagerProvider drmSessionManagerProvider);

    @Deprecated
    /* renamed from: setDrmUserAgent */
    MediaSourceFactory mo382setDrmUserAgent(String str);

    /* renamed from: setLoadErrorHandlingPolicy */
    MediaSourceFactory mo383setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy loadErrorHandlingPolicy);

    @Deprecated
    /* renamed from: setStreamKeys */
    MediaSourceFactory mo384setStreamKeys(List<StreamKey> list);

    /* renamed from: com.google.android.exoplayer2.source.MediaSourceFactory$-CC  reason: invalid class name */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class CC {
        @Deprecated
        public static MediaSourceFactory $default$setStreamKeys(MediaSourceFactory mediaSourceFactory, List list) {
            return mediaSourceFactory;
        }
    }
}
