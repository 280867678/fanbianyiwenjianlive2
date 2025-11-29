package com.googlecode.mp4parser.authoring;

import com.googlecode.mp4parser.C7315b;
import com.googlecode.mp4parser.C7441d;
import com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b;
import com.googlecode.mp4parser.p235b.p242g.p244b.C7416e;
import com.googlecode.mp4parser.p235b.p242g.p244b.C7417f;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7478m;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import com.p117c.p118a.p119a.C3817ae;
import com.p117c.p118a.p119a.C3821ai;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3835au;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3850bd;
import com.p117c.p118a.p119a.C3853bf;
import com.p117c.p118a.p119a.C3854bg;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.C3913r;
import com.p117c.p118a.p119a.p122c.C3863a;
import com.p117c.p118a.p119a.p122c.C3865c;
import com.p117c.p118a.p119a.p122c.C3869g;
import com.p117c.p118a.p119a.p122c.C3871i;
import com.p117c.p118a.p119a.p122c.C3873k;
import com.p117c.p118a.p119a.p122c.C3874l;
import com.p117c.p118a.p119a.p122c.C3877n;
import com.p117c.p118a.p119a.p123d.C3881b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: com.googlecode.mp4parser.authoring.e */
/* loaded from: classes4.dex */
public class C7256e extends AbstractC7234a {

    /* renamed from: d */
    private List<AbstractC7257f> f23944d;

    /* renamed from: e */
    C3853bf f23945e;

    /* renamed from: f */
    C3927f[] f23946f;

    /* renamed from: g */
    private C3833as f23947g;

    /* renamed from: h */
    private long[] f23948h;

    /* renamed from: j */
    private long[] f23950j;

    /* renamed from: m */
    private String f23953m;

    /* renamed from: n */
    private C3845ba f23954n;

    /* renamed from: l */
    private C7260i f23952l = new C7260i();

    /* renamed from: i */
    private List<C3903i.C3904a> f23949i = new ArrayList();

    /* renamed from: k */
    private List<C3831ar.C3832a> f23951k = new ArrayList();

    public C7256e(String str, C3853bf bfVar, C3927f... fVarArr) {
        super(str);
        long j;
        Iterator it2;
        Iterator it3;
        Iterator it4;
        Iterator it5;
        long j2;
        Iterator it6;
        Iterator it7;
        long j3;
        boolean z;
        Iterator it8;
        C3869g gVar;
        int i;
        int i2 = 0;
        this.f23950j = new long[0];
        this.f23954n = null;
        long j4 = bfVar.m57654a().m57635j();
        this.f23944d = new C3881b(bfVar, fVarArr);
        C3835au a = bfVar.m57652d().m57816a().m57803a();
        this.f23953m = bfVar.m57652d().m57814d().m57304c();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(a.m57714j().m57663c());
        if (a.m57712l() != null) {
            this.f23949i.addAll(a.m57712l().m57347a());
        }
        if (a.m57711m() != null) {
            this.f23951k.addAll(a.m57711m().m57735c());
        }
        if (a.m57713k() != null) {
            this.f23950j = a.m57713k().m57666c();
        }
        this.f23954n = (C3845ba) C7478m.m45101a((C7315b) a, C3845ba.f11300a);
        ArrayList<C3865c> arrayList2 = new ArrayList();
        arrayList2.addAll(((AbstractC3879d) bfVar.mo44138e()).mo44138e().mo45090a(C3865c.class));
        for (C3927f fVar : fVarArr) {
            arrayList2.addAll(fVar.mo45090a(C3865c.class));
        }
        this.f23947g = a.m57718a();
        List a2 = bfVar.mo44138e().mo45090a(C3863a.class);
        if (a2.size() > 0) {
            Iterator it9 = a2.iterator();
            while (it9.hasNext()) {
                Iterator it10 = ((C3863a) it9.next()).mo45090a(C3871i.class).iterator();
                while (it10.hasNext()) {
                    C3871i iVar = (C3871i) it10.next();
                    if (iVar.m57572c() == j4) {
                        if (C7478m.m45097b(((AbstractC3879d) bfVar.mo44138e()).mo44138e(), "/moof/traf/subs").size() > 0) {
                            this.f23954n = new C3845ba();
                        }
                        LinkedList<Long> linkedList = new LinkedList();
                        Iterator it11 = arrayList2.iterator();
                        long j5 = 1;
                        while (it11.hasNext()) {
                            Iterator it12 = ((C3865c) it11.next()).mo45090a(C3873k.class).iterator();
                            while (it12.hasNext()) {
                                C3873k kVar = (C3873k) it12.next();
                                if (kVar.m57562a().m57548m() == j4) {
                                    C3845ba baVar = (C3845ba) C7478m.m45101a((C7315b) kVar, C3845ba.f11300a);
                                    if (baVar != null) {
                                        it5 = it11;
                                        it4 = it12;
                                        long j6 = (j5 - i2) - 1;
                                        for (C3845ba.C3846a aVar : baVar.m57680c()) {
                                            C3845ba.C3846a aVar2 = new C3845ba.C3846a();
                                            it9 = it9;
                                            it10 = it10;
                                            aVar2.m57676c().addAll(aVar.m57676c());
                                            long j7 = 0;
                                            if (j6 != 0) {
                                                aVar2.m57678a(j6 + aVar.m57679a());
                                            } else {
                                                j7 = j6;
                                                aVar2.m57678a(aVar.m57679a());
                                            }
                                            j6 = j7;
                                            this.f23954n.m57680c().add(aVar2);
                                        }
                                        it7 = it9;
                                        it6 = it10;
                                    } else {
                                        it7 = it9;
                                        it6 = it10;
                                        it5 = it11;
                                        it4 = it12;
                                    }
                                    Iterator it13 = kVar.mo45090a(C3877n.class).iterator();
                                    while (it13.hasNext()) {
                                        C3877n nVar = (C3877n) it13.next();
                                        C3874l a3 = ((C3873k) nVar.mo44138e()).m57562a();
                                        int i3 = 1;
                                        boolean z2 = true;
                                        for (C3877n.C3878a aVar3 : nVar.m57504c()) {
                                            if (nVar.m57494n()) {
                                                if (arrayList.size() != 0) {
                                                    it8 = it13;
                                                    if (((C3850bd.C3851a) arrayList.get(arrayList.size() - 1)).m57660b() == aVar3.m57489a()) {
                                                        C3850bd.C3851a aVar4 = (C3850bd.C3851a) arrayList.get(arrayList.size() - i3);
                                                        j3 = j4;
                                                        z = z2;
                                                        aVar4.m57661a(aVar4.m57662a() + 1);
                                                    }
                                                } else {
                                                    it8 = it13;
                                                }
                                                j3 = j4;
                                                z = z2;
                                                arrayList.add(new C3850bd.C3851a(1L, aVar3.m57489a()));
                                            } else {
                                                it8 = it13;
                                                j3 = j4;
                                                z = z2;
                                                if (a3.m57551j()) {
                                                    arrayList.add(new C3850bd.C3851a(1L, a3.m57545p()));
                                                } else {
                                                    arrayList.add(new C3850bd.C3851a(1L, iVar.m57568j()));
                                                }
                                            }
                                            if (nVar.m57492p()) {
                                                if (this.f23949i.size() != 0) {
                                                    List<C3903i.C3904a> list = this.f23949i;
                                                    i = 1;
                                                    if (list.get(list.size() - 1).m57342b() == aVar3.m57475d()) {
                                                        List<C3903i.C3904a> list2 = this.f23949i;
                                                        C3903i.C3904a aVar5 = list2.get(list2.size() - 1);
                                                        aVar5.m57343a(aVar5.m57344a() + 1);
                                                    }
                                                } else {
                                                    i = 1;
                                                }
                                                this.f23949i.add(new C3903i.C3904a(i, C7466c.m45137a(aVar3.m57475d())));
                                            }
                                            if (nVar.m57493o()) {
                                                gVar = aVar3.m57478c();
                                            } else if (z && nVar.m57496l()) {
                                                gVar = nVar.m57490r();
                                            } else if (a3.m57549l()) {
                                                gVar = a3.m57543r();
                                            } else {
                                                gVar = iVar.m57566l();
                                            }
                                            if (gVar != null && !gVar.m57584f()) {
                                                linkedList.add(Long.valueOf(j5));
                                            }
                                            j5++;
                                            it13 = it8;
                                            j4 = j3;
                                            i3 = 1;
                                            z2 = false;
                                        }
                                    }
                                    j2 = j4;
                                } else {
                                    it7 = it9;
                                    j2 = j4;
                                    it6 = it10;
                                    it5 = it11;
                                    it4 = it12;
                                }
                                it11 = it5;
                                it12 = it4;
                                it9 = it7;
                                it10 = it6;
                                j4 = j2;
                                i2 = 0;
                            }
                        }
                        it3 = it9;
                        j = j4;
                        it2 = it10;
                        long[] jArr = this.f23950j;
                        this.f23950j = new long[jArr.length + linkedList.size()];
                        System.arraycopy(jArr, 0, this.f23950j, 0, jArr.length);
                        int length = jArr.length;
                        for (Long l : linkedList) {
                            length++;
                            this.f23950j[length] = l.longValue();
                        }
                    } else {
                        it3 = it9;
                        j = j4;
                        it2 = it10;
                    }
                    it9 = it3;
                    it10 = it2;
                    j4 = j;
                    i2 = 0;
                }
            }
            long j8 = j4;
            new ArrayList();
            new ArrayList();
            for (C3865c cVar : arrayList2) {
                for (C3873k kVar2 : cVar.mo45090a(C3873k.class)) {
                    if (kVar2.m57562a().m57548m() == j8) {
                        this.f23870l_ = m45873a(C7478m.m45097b((AbstractC3905j) kVar2, C7416e.f24725a), C7478m.m45097b((AbstractC3905j) kVar2, C7417f.f24728a), this.f23870l_);
                    }
                }
            }
        } else {
            this.f23870l_ = m45873a(a.mo45090a(C7416e.class), a.mo45090a(C7417f.class), this.f23870l_);
        }
        this.f23948h = C3850bd.m57664b(arrayList);
        C3817ae b = bfVar.m57652d().m57815b();
        C3854bg a4 = bfVar.m57654a();
        this.f23952l.m45860b(a4.m57635j());
        this.f23952l.m45859b(b.m57808c());
        this.f23952l.m45865a(b.m57804l());
        this.f23952l.m45864a(b.m57807i());
        this.f23952l.m45867a(b.m57806j());
        this.f23952l.m45862b(a4.m57628q());
        this.f23952l.m45870a(a4.m57629p());
        this.f23952l.m45868a(a4.m57633l());
        this.f23952l.m45866a(a4.m57630o());
        C3913r rVar = (C3913r) C7478m.m45101a((C7315b) bfVar, "edts/elst");
        C3821ai aiVar = (C3821ai) C7478m.m45101a((C7315b) bfVar, "../mvhd");
        if (rVar != null) {
            Iterator<C3913r.C3914a> it14 = rVar.m57329c().iterator();
            while (it14.hasNext()) {
                C3913r.C3914a next = it14.next();
                List<C7250c> list3 = this.f23869k_;
                long b2 = next.m57324b();
                long j9 = b.m57806j();
                double c = next.m57322c();
                double a5 = next.m57328a();
                b = b;
                it14 = it14;
                double j10 = aiVar.m57776j();
                Double.isNaN(a5);
                Double.isNaN(j10);
                list3.add(new C7250c(b2, j9, c, a5 / j10));
            }
        }
    }

    /* renamed from: a */
    private Map<AbstractC7412b, long[]> m45873a(List<C7416e> list, List<C7417f> list2, Map<AbstractC7412b, long[]> map) {
        for (C7416e eVar : list) {
            boolean z = false;
            for (C7417f fVar : list2) {
                if (fVar.m45307c().equals(eVar.m45311i().get(0).mo45296a())) {
                    int i = 0;
                    for (C7417f.C7418a aVar : fVar.m45305j()) {
                        if (aVar.m45301b() > 0) {
                            AbstractC7412b bVar = eVar.m45311i().get(aVar.m45301b() - 1);
                            long[] jArr = map.get(bVar);
                            if (jArr == null) {
                                jArr = new long[0];
                            }
                            long[] jArr2 = new long[C7466c.m45137a(aVar.m45304a()) + jArr.length];
                            System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
                            for (int i2 = 0; i2 < aVar.m45304a(); i2++) {
                                jArr2[jArr.length + i2] = i + i2;
                            }
                            map.put(bVar, jArr2);
                        }
                        i = (int) (i + aVar.m45304a());
                    }
                    z = true;
                }
            }
            if (!z) {
                throw new RuntimeException("Could not find SampleToGroupBox for " + eVar.m45311i().get(0).mo45296a() + ".");
            }
        }
        return map;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        AbstractC3905j e = this.f23945e.mo44138e();
        if (e instanceof C7441d) {
            ((C7441d) e).close();
        }
        for (C3927f fVar : this.f23946f) {
            fVar.close();
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f23944d;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public synchronized long[] mo45731m() {
        return this.f23948h;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f23947g;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return this.f23949i;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        if (this.f23950j.length == this.f23944d.size()) {
            return null;
        }
        return this.f23950j;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return this.f23951k;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f23952l;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return this.f23953m;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return this.f23954n;
    }
}
