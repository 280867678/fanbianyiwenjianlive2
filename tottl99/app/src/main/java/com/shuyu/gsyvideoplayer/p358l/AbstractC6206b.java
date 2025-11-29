package com.shuyu.gsyvideoplayer.p358l;

import android.content.Context;
import java.io.File;
import java.util.Map;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.l.b */
/* loaded from: classes.dex */
public interface AbstractC6206b {

    /* renamed from: com.shuyu.gsyvideoplayer.l.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC6207a {
        /* renamed from: a */
        void mo22462a(File file, String str, int i);
    }

    boolean cachePreview(Context context, File file, String str);

    void clearCache(Context context, File file, String str);

    void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file);

    boolean hadCached();

    void release();

    void setCacheAvailableListener(AbstractC6207a abstractC6207a);
}
