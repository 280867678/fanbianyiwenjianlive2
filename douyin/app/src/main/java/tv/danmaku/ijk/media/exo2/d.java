package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import com.shuyu.gsyvideoplayer.f.b;
import java.io.File;
import java.util.Map;

/* compiled from: ExoPlayerCacheManager.java */
/* loaded from: classes2.dex */
public class d implements b {
    protected e o0;

    @Override // com.shuyu.gsyvideoplayer.f.b
    public void a(Context context, tv.danmaku.ijk.media.player.d dVar, String str, Map<String, String> map, File file) {
        if (dVar instanceof f) {
            f fVar = (f) dVar;
            this.o0 = fVar.q();
            fVar.g(true);
            fVar.a(file);
            fVar.a(context, Uri.parse(str), map);
            return;
        }
        throw new UnsupportedOperationException("ExoPlayerCacheManager only support IjkExo2MediaPlayer");
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public void a(b.a aVar) {
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public boolean b(Context context, File file, String str) {
        return e.a(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public void release() {
        this.o0 = null;
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public void a(Context context, File file, String str) {
        e.b(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public boolean a() {
        e eVar = this.o0;
        return eVar != null && eVar.a();
    }
}
