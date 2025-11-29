package com.googlecode.mp4parser.authoring;

import com.googlecode.mp4parser.p254f.C7477l;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.authoring.d */
/* loaded from: classes4.dex */
public class C7255d {

    /* renamed from: a */
    C7477l f23942a;

    /* renamed from: b */
    List<AbstractC7259h> f23943b;

    public C7255d() {
        this.f23942a = C7477l.f24951j;
        this.f23943b = new LinkedList();
    }

    public C7255d(List<AbstractC7259h> list) {
        this.f23942a = C7477l.f24951j;
        this.f23943b = new LinkedList();
        this.f23943b = list;
    }

    /* renamed from: a */
    public List<AbstractC7259h> m45882a() {
        return this.f23943b;
    }

    /* renamed from: a */
    public void m45877a(List<AbstractC7259h> list) {
        this.f23943b = list;
    }

    /* renamed from: a */
    public void m45879a(AbstractC7259h hVar) {
        if (m45881a(hVar.mo45729o().m45854g()) != null) {
            hVar.mo45729o().m45860b(m45876b());
        }
        this.f23943b.add(hVar);
    }

    public String toString() {
        String str = "Movie{ ";
        for (AbstractC7259h hVar : this.f23943b) {
            str = str + "track_" + hVar.mo45729o().m45854g() + " (" + hVar.mo45728p() + ") ";
        }
        return str + '}';
    }

    /* renamed from: b */
    public long m45876b() {
        long j = 0;
        for (AbstractC7259h hVar : this.f23943b) {
            if (j < hVar.mo45729o().m45854g()) {
                j = hVar.mo45729o().m45854g();
            }
        }
        return j + 1;
    }

    /* renamed from: a */
    public AbstractC7259h m45881a(long j) {
        for (AbstractC7259h hVar : this.f23943b) {
            if (hVar.mo45729o().m45854g() == j) {
                return hVar;
            }
        }
        return null;
    }

    /* renamed from: c */
    public long m45875c() {
        long b = m45882a().iterator().next().mo45729o().m45863b();
        for (AbstractC7259h hVar : m45882a()) {
            b = m45880a(hVar.mo45729o().m45863b(), b);
        }
        return b;
    }

    /* renamed from: d */
    public C7477l m45874d() {
        return this.f23942a;
    }

    /* renamed from: a */
    public void m45878a(C7477l lVar) {
        this.f23942a = lVar;
    }

    /* renamed from: a */
    public static long m45880a(long j, long j2) {
        return j2 == 0 ? j : m45880a(j2, j % j2);
    }
}
