package com.google.android.exoplayer2.source.smoothstreaming.p208a;

import android.net.Uri;
import com.google.android.exoplayer2.offline.AbstractC6336m;
import com.google.android.exoplayer2.offline.C6327f;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6563a;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6566b;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6567c;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.C6800t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.a.c */
/* loaded from: classes4.dex */
public final class C6548c extends AbstractC6336m<C6563a, C6567c> {
    public C6548c(Uri uri, List<C6567c> list, C6327f fVar) {
        super(C6566b.m48878a(uri), list, fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6563a mo48953a(AbstractC6782h hVar, Uri uri) throws IOException {
        C6800t tVar = new C6800t(hVar, uri, 4, new SsManifestParser());
        tVar.mo47856b();
        return (C6563a) tVar.m47855c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<AbstractC6336m.C6337a> mo48952a(AbstractC6782h hVar, C6563a aVar, boolean z) {
        C6563a.C6565b[] bVarArr;
        ArrayList arrayList = new ArrayList();
        for (C6563a.C6565b bVar : aVar.f20959g) {
            for (int i = 0; i < bVar.f20977j.length; i++) {
                for (int i2 = 0; i2 < bVar.f20978k; i2++) {
                    arrayList.add(new AbstractC6336m.C6337a(bVar.m48883a(i2), new C6785j(bVar.m48882a(i, i2))));
                }
            }
        }
        return arrayList;
    }
}
