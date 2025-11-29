package tencent.p461o3;

import java.io.File;
import java.util.Map;
import tencent.p700vp.SSLIgnoreExoHttpDataSourceFactory;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.TransferListener;
import tencent.p804z5.AbstractC7134d0;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* renamed from: tencent.o3.a */
/* loaded from: classes.dex */
public class AbstractMovieApplication implements ExoMediaSourceInterceptListener {
    @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
    public AbstractC6127k.AbstractC6128a getHttpDataSourceFactory(String str, TransferListener d0Var, int i, int i2, Map<String, String> map, boolean z) {
        SSLIgnoreExoHttpDataSourceFactory eVar = new SSLIgnoreExoHttpDataSourceFactory(str, d0Var, i, i2, z);
        eVar.f23546a.m1858a(map);
        return eVar;
    }

    @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
    public AbstractC7134d0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
        return null;
    }
}
