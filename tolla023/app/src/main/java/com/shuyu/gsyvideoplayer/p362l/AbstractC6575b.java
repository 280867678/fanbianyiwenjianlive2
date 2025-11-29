package com.shuyu.gsyvideoplayer.p362l;

import android.content.Context;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.l.b */
/* loaded from: classes.dex */
public interface AbstractC6575b {

    /* renamed from: com.shuyu.gsyvideoplayer.l.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC6576a {
        /* renamed from: a */
        void mo5137a(File file, String str, int i);
    }

    boolean cachePreview(Context context, File file, String str);

    void clearCache(Context context, File file, String str);

    void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file);

    boolean hadCached();

    void release();

    void setCacheAvailableListener(AbstractC6576a abstractC6576a);
}
