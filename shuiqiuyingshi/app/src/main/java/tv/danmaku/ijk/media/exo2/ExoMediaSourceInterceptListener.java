package tv.danmaku.ijk.media.exo2;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.File;

/* loaded from: classes5.dex */
public interface ExoMediaSourceInterceptListener {
    HttpDataSource.BaseFactory getHttpDataSourceFactory(String str, TransferListener transferListener, int i, int i2, boolean z);

    MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file);
}
