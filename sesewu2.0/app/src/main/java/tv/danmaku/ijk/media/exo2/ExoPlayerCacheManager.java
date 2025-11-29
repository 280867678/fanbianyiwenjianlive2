package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.Map;
import tencent.p732wq.ICacheManager;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: classes.dex */
public class ExoPlayerCacheManager implements ICacheManager {
    public ExoSourceManager mExoSourceManager;

    @Override // tencent.p732wq.ICacheManager
    public boolean cachePreview(Context context, File file, String str) {
        return ExoSourceManager.cachePreView(context, file, str);
    }

    @Override // tencent.p732wq.ICacheManager
    public void clearCache(Context context, File file, String str) {
        ExoSourceManager.clearCache(context, file, str);
    }

    @Override // tencent.p732wq.ICacheManager
    public void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        if (iMediaPlayer instanceof IjkExo2MediaPlayer) {
            IjkExo2MediaPlayer ijkExo2MediaPlayer = (IjkExo2MediaPlayer) iMediaPlayer;
            this.mExoSourceManager = ijkExo2MediaPlayer.getExoHelper();
            ijkExo2MediaPlayer.setCache(true);
            ijkExo2MediaPlayer.setCacheDir(file);
            ijkExo2MediaPlayer.setDataSource(context, Uri.parse(str), map);
            return;
        }
        throw new UnsupportedOperationException("ExoPlayerCacheManager only support IjkExo2MediaPlayer");
    }

    @Override // tencent.p732wq.ICacheManager
    public boolean hadCached() {
        ExoSourceManager exoSourceManager = this.mExoSourceManager;
        return exoSourceManager != null && exoSourceManager.hadCached();
    }

    @Override // tencent.p732wq.ICacheManager
    public void release() {
        this.mExoSourceManager = null;
    }

    @Override // tencent.p732wq.ICacheManager
    public void setCacheAvailableListener(ICacheManager.AbstractC6303a aVar) {
    }
}
