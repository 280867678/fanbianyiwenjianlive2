package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import com.shuyu.gsyvideoplayer.p321b.ICacheManager;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: tv.danmaku.ijk.media.exo2.d */
/* loaded from: classes2.dex */
public class ExoPlayerCacheManager implements ICacheManager {

    /* renamed from: a */
    protected ExoSourceManager f37670a;

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo373a(ICacheManager.AbstractC6710a aVar) {
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo374a(Context context, IMediaPlayer dVar, String str, Map<String, String> map, File file) {
        if (dVar instanceof IjkExo2MediaPlayer) {
            IjkExo2MediaPlayer fVar = (IjkExo2MediaPlayer) dVar;
            this.f37670a = fVar.m296v();
            fVar.m302h(true);
            fVar.m326a(file);
            fVar.mo150a(context, Uri.parse(str), map);
            return;
        }
        throw new UnsupportedOperationException("ExoPlayerCacheManager only support IjkExo2MediaPlayer");
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo375a(Context context, File file, String str) {
        ExoSourceManager.m368a(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo376a() {
        this.f37670a = null;
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: b */
    public boolean mo372b() {
        ExoSourceManager eVar = this.f37670a;
        return eVar != null && eVar.m356d();
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: b */
    public boolean mo371b(Context context, File file, String str) {
        return ExoSourceManager.m359b(context, file, str);
    }
}
