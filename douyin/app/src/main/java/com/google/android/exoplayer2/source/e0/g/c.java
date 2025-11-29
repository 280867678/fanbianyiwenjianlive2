package com.google.android.exoplayer2.source.e0.g;

import android.net.Uri;
import com.google.android.exoplayer2.offline.e;
import com.google.android.exoplayer2.offline.l;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.b;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SsDownloader.java */
/* loaded from: classes.dex */
public final class c extends l<a, com.google.android.exoplayer2.source.smoothstreaming.manifest.c> {
    public c(Uri uri, List<com.google.android.exoplayer2.source.smoothstreaming.manifest.c> list, e eVar) {
        super(b.a(uri), list, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.l
    public a a(h hVar, Uri uri) throws IOException {
        s sVar = new s(hVar, uri, 4, new SsManifestParser());
        sVar.a();
        return (a) sVar.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<l.a> a(h hVar, a aVar, boolean z) {
        a.b[] bVarArr;
        ArrayList arrayList = new ArrayList();
        for (a.b bVar : aVar.f) {
            for (int i = 0; i < bVar.j.length; i++) {
                for (int i2 = 0; i2 < bVar.k; i2++) {
                    arrayList.add(new l.a(bVar.b(i2), new DataSpec(bVar.a(i, i2))));
                }
            }
        }
        return arrayList;
    }
}
