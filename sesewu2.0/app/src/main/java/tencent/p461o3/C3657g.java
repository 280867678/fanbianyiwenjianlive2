package tencent.p461o3;

import android.net.Uri;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p056b5.DefaultDrmSessionManagerProvider;
import tencent.p056b5.DrmSessionManager;
import tencent.p127dc.AppConst;
import tencent.p153e6.DefaultHlsDataSourceFactory;
import tencent.p153e6.HlsExtractorFactory;
import tencent.p185f6.C1845b;
import tencent.p185f6.DefaultHlsPlaylistTracker;
import tencent.p185f6.FilteringHlsPlaylistParserFactory;
import tencent.p185f6.HlsPlaylistParserFactory;
import tencent.p583s1.outline;
import tencent.p657ud.AVFHlsMediaSource;
import tencent.p657ud.AVFHlsPlaylistParserFactory;
import tencent.p657ud.AVFHttpDataSource;
import tencent.p679v4.MediaItem;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.TransferListener;
import tencent.p773y5.StreamKey;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.DefaultCompositeSequenceableLoaderFactory;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: AbstractMovieApplication.java */
/* renamed from: tencent.o3.g */
/* loaded from: classes.dex */
public class C3657g implements ExoMediaSourceInterceptListener {
    @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
    public AbstractC6127k.AbstractC6128a getHttpDataSourceFactory(String str, TransferListener d0Var, int i, int i2, Map<String, String> map, boolean z) {
        return null;
    }

    @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
    public AbstractC7134d0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
        if (AbstractApplicationC3661k.f15450i == null) {
            AbstractApplicationC3661k kVar = AbstractApplicationC3661k.f15444c;
            AVFHttpDataSource.C5591b bVar = new AVFHttpDataSource.C5591b();
            bVar.f21375b = AppConst.m9087a();
            AbstractApplicationC3661k.f15450i = new DefaultDataSourceFactory(kVar, (TransferListener) null, bVar);
        }
        DefaultHlsDataSourceFactory fVar = new DefaultHlsDataSourceFactory(AbstractApplicationC3661k.f15450i);
        DefaultDrmSessionManagerProvider tVar = new DefaultDrmSessionManagerProvider();
        HlsPlaylistParserFactory cVar = new AVFHlsPlaylistParserFactory();
        C1845b bVar2 = C1845b.f8793a;
        HlsExtractorFactory kVar2 = HlsExtractorFactory.f8301a;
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
            cVar = new FilteringHlsPlaylistParserFactory(cVar, emptyList);
        }
        MediaItem.C5725g gVar = a.f21719b;
        Object obj = gVar.f21778h;
        MediaItem j = gVar.f21775e.isEmpty() && !emptyList.isEmpty() ? outline.m3621j(a, emptyList) : a;
        DrmSessionManager b = tVar.m9769b(j);
        Objects.requireNonNull(bVar2);
        return new AVFHlsMediaSource(j, fVar, kVar2, sVar, b, rVar, new DefaultHlsPlaylistTracker(fVar, rVar, cVar), -9223372036854775807L, false, 1, false, null);
    }
}
