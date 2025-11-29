package com.google.android.exoplayer2.source.hls.p192a;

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
    public HlsPlaylist mo24113a(DataSource hVar, Uri uri) throws IOException {
        return m24383c(hVar, uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<SegmentDownloader.C2625a> mo24112a(DataSource hVar, HlsPlaylist cVar, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar instanceof HlsMasterPlaylist) {
            HlsMasterPlaylist bVar = (HlsMasterPlaylist) cVar;
            m24386a(bVar.f18528r, bVar.f18521a, arrayList);
            m24386a(bVar.f18528r, bVar.f18522b, arrayList);
            m24386a(bVar.f18528r, bVar.f18523c, arrayList);
        } else {
            arrayList.add(Uri.parse(cVar.f18528r));
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            try {
                HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) m24383c(hVar, uri);
                arrayList2.add(new SegmentDownloader.C2625a(hlsMediaPlaylist.f18468f, new DataSpec(uri)));
                HlsMediaPlaylist.C2709a aVar = null;
                List<HlsMediaPlaylist.C2709a> list = hlsMediaPlaylist.f18478p;
                for (int i = 0; i < list.size(); i++) {
                    HlsMediaPlaylist.C2709a aVar2 = list.get(i);
                    HlsMediaPlaylist.C2709a aVar3 = aVar2.f18481b;
                    if (!(aVar3 == null || aVar3 == aVar)) {
                        m24385a(arrayList2, hlsMediaPlaylist, aVar3, hashSet);
                        aVar = aVar3;
                    }
                    m24385a(arrayList2, hlsMediaPlaylist, aVar2, hashSet);
                }
            } catch (IOException e) {
                if (z) {
                    arrayList2.add(new SegmentDownloader.C2625a(0L, new DataSpec(uri)));
                } else {
                    throw e;
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: c */
    private static HlsPlaylist m24383c(DataSource hVar, Uri uri) throws IOException {
        ParsingLoadable sVar = new ParsingLoadable(hVar, uri, 4, new HlsPlaylistParser());
        sVar.mo23019b();
        return (HlsPlaylist) sVar.m23018c();
    }

    /* renamed from: a */
    private static void m24385a(ArrayList<SegmentDownloader.C2625a> arrayList, HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.C2709a aVar, HashSet<Uri> hashSet) {
        long j = hlsMediaPlaylist.f18468f + aVar.f18484e;
        if (aVar.f18485f != null) {
            Uri a = UriUtil.m22981a(hlsMediaPlaylist.f18528r, aVar.f18485f);
            if (hashSet.add(a)) {
                arrayList.add(new SegmentDownloader.C2625a(j, new DataSpec(a)));
            }
        }
        arrayList.add(new SegmentDownloader.C2625a(j, new DataSpec(UriUtil.m22981a(hlsMediaPlaylist.f18528r, aVar.f18480a), aVar.f18487h, aVar.f18488i, null)));
    }

    /* renamed from: a */
    private static void m24386a(String str, List<HlsMasterPlaylist.C2713a> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            list2.add(UriUtil.m22981a(str, list.get(i).f18526a));
        }
    }
}
