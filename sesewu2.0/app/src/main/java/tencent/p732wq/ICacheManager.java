package tencent.p732wq;

import android.content.Context;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: tencent.wq.a */
/* loaded from: classes.dex */
public interface ICacheManager {

    /* compiled from: ICacheManager.java */
    /* renamed from: tencent.wq.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC6303a {
    }

    boolean cachePreview(Context context, File file, String str);

    void clearCache(Context context, File file, String str);

    void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file);

    boolean hadCached();

    void release();

    void setCacheAvailableListener(AbstractC6303a aVar);
}
