package com.google.android.exoplayer2.source.hls.p172a;

import android.net.Uri;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.hls.playlist.RenditionKey;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.UriUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.a.c */
/* loaded from: classes.dex */
public final class HlsDownloader extends SegmentDownloader<HlsPlaylist, RenditionKey> {
    public HlsDownloader(Uri uri, List<RenditionKey> list, DownloaderConstructorHelper eVar) {
        super(uri, list, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public HlsPlaylist mo21528a(DataSource hVar, Uri uri) throws IOException {
        return m21798c(hVar, uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<SegmentDownloader.C2263a> mo21527a(DataSource hVar, HlsPlaylist cVar, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar instanceof HlsMasterPlaylist) {
            HlsMasterPlaylist bVar = (HlsMasterPlaylist) cVar;
            m21801a(bVar.f16502r, bVar.f16495a, arrayList);
            m21801a(bVar.f16502r, bVar.f16496b, arrayList);
            m21801a(bVar.f16502r, bVar.f16497c, arrayList);
        } else {
            arrayList.add(Uri.parse(cVar.f16502r));
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            try {
                HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) m21798c(hVar, uri);
                arrayList2.add(new SegmentDownloader.C2263a(hlsMediaPlaylist.f16442f, new DataSpec(uri)));
                HlsMediaPlaylist.C2347a aVar = null;
                List<HlsMediaPlaylist.C2347a> list = hlsMediaPlaylist.f16452p;
                for (int i = 0; i < list.size(); i++) {
                    HlsMediaPlaylist.C2347a aVar2 = list.get(i);
                    HlsMediaPlaylist.C2347a aVar3 = aVar2.f16455b;
                    if (!(aVar3 == null || aVar3 == aVar)) {
                        m21800a(arrayList2, hlsMediaPlaylist, aVar3, hashSet);
                        aVar = aVar3;
                    }
                    m21800a(arrayList2, hlsMediaPlaylist, aVar2, hashSet);
                }
            } catch (IOException e) {
                if (z) {
                    arrayList2.add(new SegmentDownloader.C2263a(0L, new DataSpec(uri)));
                } else {
                    throw e;
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: c */
    private static HlsPlaylist m21798c(DataSource hVar, Uri uri) throws IOException {
        ParsingLoadable sVar = new ParsingLoadable(hVar, uri, 4, new HlsPlaylistParser());
        sVar.mo20434b();
        return (HlsPlaylist) sVar.m20433c();
    }

    /* renamed from: a */
    private static void m21800a(ArrayList<SegmentDownloader.C2263a> arrayList, HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.C2347a aVar, HashSet<Uri> hashSet) {
        long j = hlsMediaPlaylist.f16442f + aVar.f16458e;
        if (aVar.f16459f != null) {
            Uri a = UriUtil.m20396a(hlsMediaPlaylist.f16502r, aVar.f16459f);
            if (hashSet.add(a)) {
                arrayList.add(new SegmentDownloader.C2263a(j, new DataSpec(a)));
            }
        }
        arrayList.add(new SegmentDownloader.C2263a(j, new DataSpec(UriUtil.m20396a(hlsMediaPlaylist.f16502r, aVar.f16454a), aVar.f16461h, aVar.f16462i, null)));
    }

    /* renamed from: a */
    private static void m21801a(String str, List<HlsMasterPlaylist.C2351a> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            list2.add(UriUtil.m20396a(str, list.get(i).f16500a));
        }
    }
}
