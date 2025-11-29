package com.google.android.exoplayer2.source.hls.p207a;

import android.net.Uri;
import com.google.android.exoplayer2.offline.AbstractC6336m;
import com.google.android.exoplayer2.offline.C6327f;
import com.google.android.exoplayer2.source.hls.playlist.AbstractC6512d;
import com.google.android.exoplayer2.source.hls.playlist.C6507b;
import com.google.android.exoplayer2.source.hls.playlist.C6509c;
import com.google.android.exoplayer2.source.hls.playlist.C6513e;
import com.google.android.exoplayer2.source.hls.playlist.C6515f;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.util.C6811ac;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.a.c */
/* loaded from: classes4.dex */
public final class C6479c extends AbstractC6336m<AbstractC6512d, C6515f> {
    public C6479c(Uri uri, List<C6515f> list, C6327f fVar) {
        super(uri, list, fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public AbstractC6512d mo48953a(AbstractC6782h hVar, Uri uri) throws IOException {
        return m49222c(hVar, uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<AbstractC6336m.C6337a> mo48952a(AbstractC6782h hVar, AbstractC6512d dVar, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (dVar instanceof C6507b) {
            C6507b bVar = (C6507b) dVar;
            m49225a(bVar.f20646r, bVar.f20612a, arrayList);
            m49225a(bVar.f20646r, bVar.f20613b, arrayList);
            m49225a(bVar.f20646r, bVar.f20614c, arrayList);
        } else {
            arrayList.add(Uri.parse(dVar.f20646r));
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Uri uri = (Uri) it2.next();
            try {
                C6509c cVar = (C6509c) m49222c(hVar, uri);
                arrayList2.add(new AbstractC6336m.C6337a(cVar.f20624f, new C6785j(uri)));
                C6509c.C6511b bVar2 = null;
                List<C6509c.C6511b> list = cVar.f20634p;
                for (int i = 0; i < list.size(); i++) {
                    C6509c.C6511b bVar3 = list.get(i);
                    C6509c.C6511b bVar4 = bVar3.f20637b;
                    if (!(bVar4 == null || bVar4 == bVar2)) {
                        m49224a(arrayList2, cVar, bVar4, hashSet);
                        bVar2 = bVar4;
                    }
                    m49224a(arrayList2, cVar, bVar3, hashSet);
                }
            } catch (IOException e) {
                if (z) {
                    arrayList2.add(new AbstractC6336m.C6337a(0L, new C6785j(uri)));
                } else {
                    throw e;
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: c */
    private static AbstractC6512d m49222c(AbstractC6782h hVar, Uri uri) throws IOException {
        C6800t tVar = new C6800t(hVar, uri, 4, new C6513e());
        tVar.mo47856b();
        return (AbstractC6512d) tVar.m47855c();
    }

    /* renamed from: a */
    private static void m49224a(ArrayList<AbstractC6336m.C6337a> arrayList, C6509c cVar, C6509c.C6511b bVar, HashSet<Uri> hashSet) {
        long j = cVar.f20624f + bVar.f20640e;
        if (bVar.f20641f != null) {
            Uri a = C6811ac.m47804a(cVar.f20646r, bVar.f20641f);
            if (hashSet.add(a)) {
                arrayList.add(new AbstractC6336m.C6337a(j, new C6785j(a)));
            }
        }
        arrayList.add(new AbstractC6336m.C6337a(j, new C6785j(C6811ac.m47804a(cVar.f20646r, bVar.f20636a), bVar.f20643h, bVar.f20644i, null)));
    }

    /* renamed from: a */
    private static void m49225a(String str, List<C6507b.C6508a> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            list2.add(C6811ac.m47804a(str, list.get(i).f20617a));
        }
    }
}
