package com.google.android.exoplayer2.source.hls.q;

import android.net.Uri;
import com.google.android.exoplayer2.offline.e;
import com.google.android.exoplayer2.offline.l;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.RenditionKey;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.s;
import com.google.android.exoplayer2.util.a0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: HlsDownloader.java */
/* loaded from: classes.dex */
public final class c extends l<com.google.android.exoplayer2.source.hls.playlist.c, RenditionKey> {
    public c(Uri uri, List<RenditionKey> list, e eVar) {
        super(uri, list, eVar);
    }

    private static com.google.android.exoplayer2.source.hls.playlist.c b(h hVar, Uri uri) throws IOException {
        s sVar = new s(hVar, uri, 4, new d());
        sVar.a();
        return (com.google.android.exoplayer2.source.hls.playlist.c) sVar.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.l
    public com.google.android.exoplayer2.source.hls.playlist.c a(h hVar, Uri uri) throws IOException {
        return b(hVar, uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<l.a> a(h hVar, com.google.android.exoplayer2.source.hls.playlist.c cVar, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar instanceof b) {
            b bVar = (b) cVar;
            a(bVar.f5256a, bVar.f5252c, arrayList);
            a(bVar.f5256a, bVar.f5253d, arrayList);
            a(bVar.f5256a, bVar.e, arrayList);
        } else {
            arrayList.add(Uri.parse(cVar.f5256a));
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            try {
                HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) b(hVar, uri);
                arrayList2.add(new l.a(hlsMediaPlaylist.e, new DataSpec(uri)));
                HlsMediaPlaylist.a aVar = null;
                List<HlsMediaPlaylist.a> list = hlsMediaPlaylist.o;
                for (int i = 0; i < list.size(); i++) {
                    HlsMediaPlaylist.a aVar2 = list.get(i);
                    HlsMediaPlaylist.a aVar3 = aVar2.p0;
                    if (!(aVar3 == null || aVar3 == aVar)) {
                        a(arrayList2, hlsMediaPlaylist, aVar3, hashSet);
                        aVar = aVar3;
                    }
                    a(arrayList2, hlsMediaPlaylist, aVar2, hashSet);
                }
            } catch (IOException e) {
                if (z) {
                    arrayList2.add(new l.a(0L, new DataSpec(uri)));
                } else {
                    throw e;
                }
            }
        }
        return arrayList2;
    }

    private static void a(ArrayList<l.a> arrayList, HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.a aVar, HashSet<Uri> hashSet) {
        long j = hlsMediaPlaylist.e + aVar.s0;
        String str = aVar.t0;
        if (str != null) {
            Uri b2 = a0.b(hlsMediaPlaylist.f5256a, str);
            if (hashSet.add(b2)) {
                arrayList.add(new l.a(j, new DataSpec(b2)));
            }
        }
        arrayList.add(new l.a(j, new DataSpec(a0.b(hlsMediaPlaylist.f5256a, aVar.o0), aVar.v0, aVar.w0, null)));
    }

    private static void a(String str, List<b.a> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            list2.add(a0.b(str, list.get(i).f5254a));
        }
    }
}
