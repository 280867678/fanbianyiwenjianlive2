package p485tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import com.shuyu.gsyvideoplayer.p358l.AbstractC6206b;
import java.io.File;
import java.util.Map;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager */
/* loaded from: classes2.dex */
public class ExoPlayerCacheManager implements AbstractC6206b {
    protected ExoSourceManager mExoSourceManager;

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public boolean cachePreview(Context context, File file, String str) {
        return ExoSourceManager.cachePreView(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public void clearCache(Context context, File file, String str) {
        ExoSourceManager.clearCache(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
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

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public boolean hadCached() {
        ExoSourceManager exoSourceManager = this.mExoSourceManager;
        return exoSourceManager != null && exoSourceManager.hadCached();
    }

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public void release() {
        this.mExoSourceManager = null;
    }

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public void setCacheAvailableListener(AbstractC6206b.AbstractC6207a abstractC6207a) {
    }
}
