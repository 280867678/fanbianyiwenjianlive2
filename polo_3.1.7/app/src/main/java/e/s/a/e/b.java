package e.s.a.e;

import android.content.Context;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: ICacheManager.java */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: ICacheManager.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(File file, String str, int i2);
    }

    boolean cachePreview(Context context, File file, String str);

    void clearCache(Context context, File file, String str);

    void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file);

    boolean hadCached();

    void release();

    void setCacheAvailableListener(a aVar);
}
