package com.niming.weipa.p271c;

import android.content.Context;
import android.net.Uri;
import com.shuyu.gsyvideoplayer.p292b.ICacheManager;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.niming.weipa.c.d */
/* loaded from: classes2.dex */
public class MyExoPlayerCacheManager implements ICacheManager {

    /* renamed from: a */
    protected MyExoSourceManager f26953a;

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: a */
    public void mo373a(ICacheManager.AbstractC5638a aVar) {
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: a */
    public void mo374a(Context context, IMediaPlayer dVar, String str, Map<String, String> map, File file) {
        if (dVar instanceof MyIjkExo2MediaPlayer) {
            MyIjkExo2MediaPlayer fVar = (MyIjkExo2MediaPlayer) dVar;
            this.f26953a = fVar.m9041v();
            fVar.m9047h(true);
            fVar.m9050a(file);
            fVar.mo150a(context, Uri.parse(str), map);
            return;
        }
        throw new UnsupportedOperationException("ExoPlayerCacheManager only support MyIjkExo2MediaPlayer");
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: a */
    public void mo375a(Context context, File file, String str) {
        MyExoSourceManager.m9066a(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: a */
    public void mo376a() {
        this.f26953a = null;
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: b */
    public boolean mo372b() {
        MyExoSourceManager eVar = this.f26953a;
        return eVar != null && eVar.m9054d();
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: b */
    public boolean mo371b(Context context, File file, String str) {
        return MyExoSourceManager.m9057b(context, file, str);
    }
}
