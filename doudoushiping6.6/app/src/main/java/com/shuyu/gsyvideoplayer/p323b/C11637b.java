package com.shuyu.gsyvideoplayer.p323b;

import android.content.Context;
import android.net.Uri;
import com.shuyu.gsyvideoplayer.p323b.AbstractC11638c;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;
import tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b.b */
/* loaded from: classes4.dex */
public class C11637b implements AbstractC11638c {

    /* renamed from: a */
    protected ExoSourceManager f39747a;

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: a */
    public void mo33122a(AbstractC11638c.AbstractC11639a aVar) {
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: a */
    public void mo33124a(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        if (iMediaPlayer instanceof IjkExo2MediaPlayer) {
            IjkExo2MediaPlayer ijkExo2MediaPlayer = (IjkExo2MediaPlayer) iMediaPlayer;
            this.f39747a = ijkExo2MediaPlayer.getExoHelper();
            ijkExo2MediaPlayer.setCache(true);
            ijkExo2MediaPlayer.setCacheDir(file);
            ijkExo2MediaPlayer.setDataSource(context, Uri.parse(str), map);
            return;
        }
        throw new UnsupportedOperationException("ExoPlayerCacheManager only support IjkExo2MediaPlayer");
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: a */
    public void mo33125a(Context context, File file, String str) {
        ExoSourceManager.clearCache(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: c */
    public void mo33116c() {
        this.f39747a = null;
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: d */
    public boolean mo33115d() {
        ExoSourceManager exoSourceManager = this.f39747a;
        return exoSourceManager != null && exoSourceManager.hadCached();
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: b */
    public boolean mo33117b(Context context, File file, String str) {
        return ExoSourceManager.cachePreView(context, file, str);
    }
}
