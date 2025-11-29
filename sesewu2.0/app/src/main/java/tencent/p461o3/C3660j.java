package tencent.p461o3;

import android.net.Uri;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import java.io.File;
import java.util.Map;
import tencent.p679v4.MediaItem;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p712w6.TransferListener;
import tencent.p730wo.YaBoYuLeConfig;
import tencent.p743x6.AbstractC6734c;
import tencent.p743x6.CacheDataSource;
import tencent.p804z5.AbstractC7134d0;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;

/* compiled from: AbstractMovieApplication.java */
/* renamed from: tencent.o3.j */
/* loaded from: classes.dex */
public class C3660j implements ExoMediaSourceInterceptListener {
    @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
    public AbstractC6127k.AbstractC6128a getHttpDataSourceFactory(String str, TransferListener d0Var, int i, int i2, Map<String, String> map, boolean z) {
        return null;
    }

    @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
    public AbstractC7134d0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
        DefaultHttpDataSource.Factory factory = new DefaultHttpDataSource.Factory();
        factory.setDefaultRequestProperties((Map<String, String>) YaBoYuLeConfig.f23888b);
        AbstractC6734c cacheSingleInstance = ExoSourceManager.getCacheSingleInstance(AbstractApplicationC3661k.f15444c, file);
        CacheDataSource.C6740c cVar = new CacheDataSource.C6740c();
        cVar.f25255a = cacheSingleInstance;
        cVar.f25256b = new DefaultDataSourceFactory(AbstractApplicationC3661k.f15444c, factory);
        cVar.f25259e = 2;
        cVar.f25258d = factory;
        HlsMediaSource.Factory factory2 = new HlsMediaSource.Factory(cVar);
        Uri parse = Uri.parse(str);
        MediaItem.C5721c cVar2 = new MediaItem.C5721c();
        cVar2.f21727b = parse;
        cVar2.f21728c = "application/x-mpegURL";
        return factory2.m12012a(cVar2.m2844a());
    }
}
