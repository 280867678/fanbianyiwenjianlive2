package p067e.p291s.p292a.p294e;

import android.content.Context;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: e.s.a.e.b */
/* loaded from: classes.dex */
public interface ICacheManager {

    /* compiled from: ICacheManager.java */
    /* renamed from: e.s.a.e.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC4777a {
        /* renamed from: a */
        void mo4682a(File file, String str, int i);
    }

    boolean cachePreview(Context context, File file, String str);

    void clearCache(Context context, File file, String str);

    void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file);

    boolean hadCached();

    void release();

    void setCacheAvailableListener(AbstractC4777a aVar);
}
