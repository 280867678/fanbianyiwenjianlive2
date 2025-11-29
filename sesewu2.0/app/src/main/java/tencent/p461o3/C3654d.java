package tencent.p461o3;

import android.net.Uri;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p056b5.DefaultDrmSessionManagerProvider;
import tencent.p056b5.DrmSessionManager;
import tencent.p153e6.DefaultHlsDataSourceFactory;
import tencent.p153e6.HlsExtractorFactory;
import tencent.p185f6.C1845b;
import tencent.p185f6.DefaultHlsPlaylistTracker;
import tencent.p185f6.FilteringHlsPlaylistParserFactory;
import tencent.p185f6.HlsPlaylistParserFactory;
import tencent.p583s1.outline;
import tencent.p661uh.LTCustomDefaultHlsPlaylistParserFactory;
import tencent.p661uh.LTCustomHlsMediaSource;
import tencent.p679v4.MediaItem;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.TransferListener;
import tencent.p743x6.AbstractC6734c;
import tencent.p743x6.CacheDataSource;
import tencent.p773y5.StreamKey;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.DefaultCompositeSequenceableLoaderFactory;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;

/* compiled from: AbstractMovieApplication.java */
/* renamed from: tencent.o3.d */
/* loaded from: classes.dex */
public class C3654d implements ExoMediaSourceInterceptListener {
    @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
    public AbstractC6127k.AbstractC6128a getHttpDataSourceFactory(String str, TransferListener d0Var, int i, int i2, Map<String, String> map, boolean z) {
        return null;
    }

    @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
    public AbstractC7134d0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
        AbstractC6734c cacheSingleInstance = ExoSourceManager.getCacheSingleInstance(AbstractApplicationC3661k.f15444c, file);
        CacheDataSource.C6740c cVar = new CacheDataSource.C6740c();
        cVar.f25255a = cacheSingleInstance;
        cVar.f25256b = new DefaultDataSourceFactory(AbstractApplicationC3661k.f15444c, AbstractApplicationC3661k.m6432b());
        cVar.f25259e = 2;
        cVar.f25258d = AbstractApplicationC3661k.m6432b();
        DefaultHlsDataSourceFactory fVar = new DefaultHlsDataSourceFactory(cVar);
        DefaultDrmSessionManagerProvider tVar = new DefaultDrmSessionManagerProvider();
        HlsPlaylistParserFactory aVar = new LTCustomDefaultHlsPlaylistParserFactory();
        C1845b bVar = C1845b.f8793a;
        HlsExtractorFactory kVar = HlsExtractorFactory.f8301a;
        DefaultLoadErrorHandlingPolicy rVar = new DefaultLoadErrorHandlingPolicy();
        DefaultCompositeSequenceableLoaderFactory sVar = new DefaultCompositeSequenceableLoaderFactory();
        List<StreamKey> emptyList = Collections.emptyList();
        Uri parse = Uri.parse(str);
        MediaItem.C5721c cVar2 = new MediaItem.C5721c();
        cVar2.f21727b = parse;
        cVar2.f21728c = "application/x-mpegURL";
        MediaItem a = cVar2.m2844a();
        Objects.requireNonNull(a.f21719b);
        if (!a.f21719b.f21775e.isEmpty()) {
            emptyList = a.f21719b.f21775e;
        }
        if (!emptyList.isEmpty()) {
            aVar = new FilteringHlsPlaylistParserFactory(aVar, emptyList);
        }
        MediaItem.C5725g gVar = a.f21719b;
        Object obj = gVar.f21778h;
        MediaItem j = gVar.f21775e.isEmpty() && !emptyList.isEmpty() ? outline.m3621j(a, emptyList) : a;
        DrmSessionManager b = tVar.m9769b(j);
        Objects.requireNonNull(bVar);
        return new LTCustomHlsMediaSource(j, fVar, kVar, sVar, b, rVar, new DefaultHlsPlaylistTracker(fVar, rVar, aVar), -9223372036854775807L, false, 1, false, null);
    }
}
