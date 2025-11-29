package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.p242g.C7391a;
import com.googlecode.mp4parser.p235b.p242g.C7410b;
import com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7398e;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7401h;
import com.googlecode.mp4parser.p254f.AbstractC7475j;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.p124e.AbstractC3889f;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.p117c.p118a.p119a.p124e.C3893h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.e */
/* loaded from: classes4.dex */
public class C7285e extends AbstractC7234a {

    /* renamed from: f */
    private static AbstractC7475j f24222f = AbstractC7475j.m45117a(C7285e.class);

    /* renamed from: d */
    AbstractC7259h[] f24223d;

    /* renamed from: e */
    C3833as f24224e;

    /* renamed from: a */
    public static String m45790a(AbstractC7259h... hVarArr) {
        String str = "";
        for (AbstractC7259h hVar : hVarArr) {
            str = str + hVar.mo45740f() + " + ";
        }
        return str.substring(0, str.length() - 3);
    }

    public C7285e(AbstractC7259h... hVarArr) throws IOException {
        super(m45790a(hVarArr));
        this.f24223d = hVarArr;
        for (AbstractC7259h hVar : hVarArr) {
            C3833as asVar = this.f24224e;
            if (asVar == null) {
                this.f24224e = new C3833as();
                this.f24224e.mo45225a((AbstractC3879d) hVar.mo45730n().mo45090a(AbstractC3889f.class).get(0));
            } else {
                this.f24224e = m45795a(asVar, hVar.mo45730n());
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        for (AbstractC7259h hVar : this.f24223d) {
            hVar.close();
        }
    }

    /* renamed from: a */
    private C3833as m45795a(C3833as asVar, C3833as asVar2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            asVar.mo44141a(Channels.newChannel(byteArrayOutputStream));
            asVar2.mo44141a(Channels.newChannel(byteArrayOutputStream2));
            if (!Arrays.equals(byteArrayOutputStream2.toByteArray(), byteArrayOutputStream.toByteArray())) {
                AbstractC3889f a = m45793a((AbstractC3889f) asVar.mo45090a(AbstractC3889f.class).get(0), (AbstractC3889f) asVar2.mo45090a(AbstractC3889f.class).get(0));
                if (a != null) {
                    asVar.mo45222a(Collections.singletonList(a));
                } else {
                    throw new IOException("Cannot merge " + asVar.mo45090a(AbstractC3889f.class).get(0) + " and " + asVar2.mo45090a(AbstractC3889f.class).get(0));
                }
            }
            return asVar;
        } catch (IOException e) {
            f24222f.mo45114c(e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private AbstractC3889f m45793a(AbstractC3889f fVar, AbstractC3889f fVar2) {
        if (!fVar.mo44135h().equals(fVar2.mo44135h())) {
            return null;
        }
        if ((fVar instanceof C3893h) && (fVar2 instanceof C3893h)) {
            return m45792a((C3893h) fVar, (C3893h) fVar2);
        }
        if (!(fVar instanceof C3885c) || !(fVar2 instanceof C3885c)) {
            return null;
        }
        return m45794a((C3885c) fVar, (C3885c) fVar2);
    }

    /* renamed from: a */
    private C3893h m45792a(C3893h hVar, C3893h hVar2) {
        C3893h hVar3 = new C3893h();
        if (hVar.m57398i() == hVar2.m57398i()) {
            hVar3.m57408a(hVar.m57398i());
            hVar3.m57403b(hVar.m57395l());
            if (hVar.m57394m() == hVar2.m57394m()) {
                hVar3.m57399e(hVar.m57394m());
                if (hVar.m57396k() == hVar2.m57396k()) {
                    hVar3.m57400d(hVar.m57396k());
                    if (hVar.m57401d() == hVar2.m57401d()) {
                        hVar3.m57402c(hVar.m57401d());
                        if (hVar.m57406b() == hVar2.m57406b()) {
                            hVar3.m57404b(hVar.m57406b());
                            if (hVar.m57397j() == hVar2.m57397j()) {
                                hVar3.m57405b(hVar.m57397j());
                                if (hVar.m57398i() == hVar2.m57398i()) {
                                    hVar3.m57408a(hVar.m57398i());
                                    if (hVar.mo45220c().size() == hVar2.mo45220c().size()) {
                                        Iterator<AbstractC3879d> it2 = hVar2.mo45220c().iterator();
                                        for (AbstractC3879d dVar : hVar.mo45220c()) {
                                            AbstractC3879d next = it2.next();
                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                            try {
                                                dVar.mo44141a(Channels.newChannel(byteArrayOutputStream));
                                                next.mo44141a(Channels.newChannel(byteArrayOutputStream2));
                                                if (Arrays.equals(byteArrayOutputStream.toByteArray(), byteArrayOutputStream2.toByteArray())) {
                                                    hVar3.mo45225a(dVar);
                                                } else if ((dVar instanceof C7391a) && (next instanceof C7391a)) {
                                                    C7391a aVar = (C7391a) dVar;
                                                    aVar.m45434a(m45791a(aVar.m45431i(), ((C7391a) next).m45431i()));
                                                    hVar3.mo45225a(dVar);
                                                }
                                            } catch (IOException e) {
                                                f24222f.mo45115b(e.getMessage());
                                                return null;
                                            }
                                        }
                                    }
                                    return hVar3;
                                }
                                f24222f.mo45114c("horizontal resolution differs");
                                return null;
                            }
                            f24222f.mo45114c("vert resolution differs");
                            return null;
                        }
                        f24222f.mo45114c("width differs");
                        return null;
                    }
                    f24222f.mo45114c("height differs");
                    return null;
                }
                f24222f.mo45114c("frame count differs");
                return null;
            }
            f24222f.mo45114c("Depth differs");
            return null;
        }
        f24222f.mo45114c("Horizontal Resolution differs");
        return null;
    }

    /* renamed from: a */
    private C3885c m45794a(C3885c cVar, C3885c cVar2) {
        C3885c cVar3 = new C3885c(cVar2.mo44135h());
        if (cVar.m57444o() == cVar2.m57444o()) {
            cVar3.m57456d(cVar.m57444o());
            if (cVar.m57445n() == cVar2.m57445n()) {
                cVar3.m57459c(cVar.m57445n());
                if (cVar.m57443p() == cVar2.m57443p()) {
                    cVar3.m57454e(cVar.m57443p());
                    if (cVar.m57463b() == cVar2.m57463b()) {
                        cVar3.m57462b(cVar.m57463b());
                        if (cVar.m57447l() == cVar2.m57447l()) {
                            cVar3.m57453f(cVar.m57447l());
                            if (cVar.m57448k() == cVar2.m57448k()) {
                                cVar3.m57455e(cVar.m57448k());
                                if (cVar.m57450i() == cVar2.m57450i()) {
                                    cVar3.m57466a(cVar.m57450i());
                                    if (cVar.m57458d() == cVar2.m57458d()) {
                                        cVar3.m57460c(cVar.m57458d());
                                        if (cVar.m57446m() == cVar2.m57446m()) {
                                            cVar3.m57461b(cVar.m57446m());
                                            if (cVar.m57449j() == cVar2.m57449j()) {
                                                cVar3.m57457d(cVar.m57449j());
                                                if (Arrays.equals(cVar.m57442q(), cVar2.m57442q())) {
                                                    cVar3.m57464a(cVar.m57442q());
                                                    if (cVar.mo45220c().size() == cVar2.mo45220c().size()) {
                                                        Iterator<AbstractC3879d> it2 = cVar2.mo45220c().iterator();
                                                        for (AbstractC3879d dVar : cVar.mo45220c()) {
                                                            AbstractC3879d next = it2.next();
                                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                                            try {
                                                                dVar.mo44141a(Channels.newChannel(byteArrayOutputStream));
                                                                next.mo44141a(Channels.newChannel(byteArrayOutputStream2));
                                                                if (Arrays.equals(byteArrayOutputStream.toByteArray(), byteArrayOutputStream2.toByteArray())) {
                                                                    cVar3.mo45225a(dVar);
                                                                } else if (C7410b.f24709c.equals(dVar.mo44135h()) && C7410b.f24709c.equals(next.mo44135h())) {
                                                                    C7410b bVar = (C7410b) dVar;
                                                                    bVar.m45434a((AbstractC7395b) m45791a(bVar.m45341k(), ((C7410b) next).m45341k()));
                                                                    cVar3.mo45225a(dVar);
                                                                }
                                                            } catch (IOException e) {
                                                                f24222f.mo45115b(e.getMessage());
                                                                return null;
                                                            }
                                                        }
                                                    }
                                                    return cVar3;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return null;
                        }
                        f24222f.mo45114c("ChannelCount differ");
                    }
                    return null;
                }
                f24222f.mo45114c("BytesPerSample differ");
            }
            return null;
        }
        f24222f.mo45114c("BytesPerFrame differ");
        return null;
    }

    /* renamed from: a */
    private C7401h m45791a(AbstractC7395b bVar, AbstractC7395b bVar2) {
        if (!(bVar instanceof C7401h) || !(bVar2 instanceof C7401h)) {
            f24222f.mo45114c("I can only merge ESDescriptors");
            return null;
        }
        C7401h hVar = (C7401h) bVar;
        C7401h hVar2 = (C7401h) bVar2;
        if (hVar.m45356m() != hVar2.m45356m()) {
            return null;
        }
        hVar.m45353p();
        hVar2.m45353p();
        if (hVar.m45350s() != hVar2.m45350s() || hVar.m45361g() != hVar2.m45361g() || hVar.m45363f() != hVar2.m45363f() || hVar.m45355n() != hVar2.m45355n() || hVar.m45351r() != hVar2.m45351r() || hVar.m45357l() != hVar2.m45357l()) {
            return null;
        }
        hVar.m45354o();
        hVar2.m45354o();
        if (hVar.m45352q() != null) {
            hVar.m45352q().equals(hVar2.m45352q());
        } else {
            hVar2.m45352q();
        }
        if (hVar.m45369c() == null ? hVar2.m45369c() != null : !hVar.m45369c().equals(hVar2.m45369c())) {
            C7398e c = hVar.m45369c();
            C7398e c2 = hVar2.m45369c();
            if (c.m45389d() != null && c2.m45389d() != null && !c.m45389d().equals(c2.m45389d())) {
                return null;
            }
            if (c.m45381o() != c2.m45381o()) {
                c.m45392b((c.m45381o() + c2.m45381o()) / 2);
            }
            c.m45383m();
            c2.m45383m();
            if (c.m45391c() == null ? c2.m45391c() != null : !c.m45391c().equals(c2.m45391c())) {
                return null;
            }
            if (c.m45382n() != c2.m45382n()) {
                c.m45396a(Math.max(c.m45382n(), c2.m45382n()));
            }
            if (!(c.m45387e().equals(c2.m45387e()) && c.m45386f() == c2.m45386f() && c.m45385g() == c2.m45385g() && c.m45384l() == c2.m45384l())) {
                return null;
            }
        }
        if (hVar.m45365e() == null ? hVar2.m45365e() != null : !hVar.m45365e().equals(hVar2.m45365e())) {
            return null;
        }
        if (hVar.m45367d() == null ? hVar2.m45367d() == null : hVar.m45367d().equals(hVar2.m45367d())) {
            return hVar;
        }
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC7259h hVar : this.f24223d) {
            arrayList.addAll(hVar.mo45732l());
        }
        return arrayList;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24224e;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public synchronized long[] mo45731m() {
        long[] jArr;
        int i = 0;
        for (AbstractC7259h hVar : this.f24223d) {
            i += hVar.mo45731m().length;
        }
        jArr = new long[i];
        AbstractC7259h[] hVarArr = this.f24223d;
        int length = hVarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i3;
            for (long j : hVarArr[i2].mo45731m()) {
                i4++;
                jArr[i4] = j;
            }
            i2++;
            i3 = i4;
        }
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        if (this.f24223d[0].mo45737a() == null || this.f24223d[0].mo45737a().isEmpty()) {
            return null;
        }
        LinkedList<int[]> linkedList = new LinkedList();
        for (AbstractC7259h hVar : this.f24223d) {
            linkedList.add(C3903i.m57345b(hVar.mo45737a()));
        }
        LinkedList linkedList2 = new LinkedList();
        for (int[] iArr : linkedList) {
            for (int i : iArr) {
                if (linkedList2.isEmpty() || ((C3903i.C3904a) linkedList2.getLast()).m57342b() != i) {
                    linkedList2.add(new C3903i.C3904a(1, i));
                } else {
                    C3903i.C3904a aVar = (C3903i.C3904a) linkedList2.getLast();
                    aVar.m57343a(aVar.m57344a() + 1);
                }
            }
        }
        return linkedList2;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        AbstractC7259h hVar;
        if (this.f24223d[0].mo45736b() == null || this.f24223d[0].mo45736b().length <= 0) {
            return null;
        }
        int i = 0;
        for (AbstractC7259h hVar2 : this.f24223d) {
            i += hVar2.mo45736b().length;
        }
        long[] jArr = new long[i];
        long j = 0;
        AbstractC7259h[] hVarArr = this.f24223d;
        int length = hVarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i3;
            for (long j2 : hVarArr[i2].mo45736b()) {
                i4++;
                jArr[i4] = j2 + j;
            }
            j += hVar.mo45732l().size();
            i2++;
            i3 = i4;
        }
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        if (this.f24223d[0].mo45735c() == null || this.f24223d[0].mo45735c().isEmpty()) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (AbstractC7259h hVar : this.f24223d) {
            linkedList.addAll(hVar.mo45735c());
        }
        return linkedList;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24223d[0].mo45729o();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return this.f24223d[0].mo45728p();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return this.f24223d[0].mo45734d();
    }
}
