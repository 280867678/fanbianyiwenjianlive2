package com.shuyu.gsyvideoplayer.p357l;

import android.content.Context;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.l.b */
/* loaded from: classes.dex */
public interface AbstractC6233b {

    /* renamed from: com.shuyu.gsyvideoplayer.l.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC6234a {
        /* renamed from: a */
        void mo5010a(File file, String str, int i);
    }

    boolean cachePreview(Context context, File file, String str);

    void clearCache(Context context, File file, String str);

    void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file);

    boolean hadCached();

    void release();

    void setCacheAvailableListener(AbstractC6234a abstractC6234a);
}
