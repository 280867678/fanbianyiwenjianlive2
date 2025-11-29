package tencent.p461o3;

import android.net.Uri;
import java.io.File;
import java.util.Map;
import tencent.p629tg.KuaiGouHlsMediaSource;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p712w6.TransferListener;
import tencent.p743x6.AbstractC6734c;
import tencent.p743x6.CacheDataSource;
import tencent.p804z5.AbstractC7134d0;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;

/* compiled from: AbstractMovieApplication.java */
/* renamed from: tencent.o3.i */
/* loaded from: classes.dex */
public class C3659i implements ExoMediaSourceInterceptListener {
    @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
    public AbstractC6127k.AbstractC6128a getHttpDataSourceFactory(String str, TransferListener d0Var, int i, int i2, Map<String, String> map, boolean z) {
        return null;
    }

    @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
    public AbstractC7134d0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
        AbstractC6734c cacheSingleInstance = ExoSourceManager.getCacheSingleInstance(AbstractApplicationC3661k.f15444c, file);
        CacheDataSource.C6740c cVar = new CacheDataSource.C6740c();
        cVar.f25255a = cacheSingleInstance;
        cVar.f25256b = new DefaultDataSourceFactory(AbstractApplicationC3661k.f15444c, AbstractApplicationC3661k.m6428f());
        cVar.f25259e = 2;
        cVar.f25258d = AbstractApplicationC3661k.m6428f();
        return new KuaiGouHlsMediaSource.C5476b(cVar).m3339a(Uri.parse(str));
    }
}
