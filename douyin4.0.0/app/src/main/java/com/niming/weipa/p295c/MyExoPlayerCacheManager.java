package com.niming.weipa.p295c;

import android.content.Context;
import android.net.Uri;
import com.shuyu.gsyvideoplayer.p321b.ICacheManager;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.niming.weipa.c.d */
/* loaded from: classes2.dex */
public class MyExoPlayerCacheManager implements ICacheManager {

    /* renamed from: a */
    protected MyExoSourceManager f29209a;

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo373a(ICacheManager.AbstractC6710a aVar) {
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo374a(Context context, IMediaPlayer dVar, String str, Map<String, String> map, File file) {
        if (dVar instanceof MyIjkExo2MediaPlayer) {
            MyIjkExo2MediaPlayer fVar = (MyIjkExo2MediaPlayer) dVar;
            this.f29209a = fVar.m11338v();
            fVar.m11344h(true);
            fVar.m11347a(file);
            fVar.mo150a(context, Uri.parse(str), map);
            return;
        }
        throw new UnsupportedOperationException("ExoPlayerCacheManager only support MyIjkExo2MediaPlayer");
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo375a(Context context, File file, String str) {
        MyExoSourceManager.m11363a(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo376a() {
        this.f29209a = null;
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: b */
    public boolean mo372b() {
        MyExoSourceManager eVar = this.f29209a;
        return eVar != null && eVar.m11351d();
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: b */
    public boolean mo371b(Context context, File file, String str) {
        return MyExoSourceManager.m11354b(context, file, str);
    }
}
