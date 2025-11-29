package com.googlecode.mp4parser.authoring.p229a;

import com.google.android.exoplayer2.C6011c;
import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7315b;
import com.googlecode.mp4parser.C7441d;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7250c;
import com.googlecode.mp4parser.authoring.C7255d;
import com.googlecode.mp4parser.authoring.tracks.AbstractC7290h;
import com.googlecode.mp4parser.p235b.p240e.C7385d;
import com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b;
import com.googlecode.mp4parser.p235b.p242g.p244b.C7416e;
import com.googlecode.mp4parser.p235b.p242g.p244b.C7417f;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7478m;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import com.p117c.p118a.p119a.C3816ad;
import com.p117c.p118a.p119a.C3817ae;
import com.p117c.p118a.p119a.C3818af;
import com.p117c.p118a.p119a.C3820ah;
import com.p117c.p118a.p119a.C3821ai;
import com.p117c.p118a.p119a.C3822aj;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3834at;
import com.p117c.p118a.p119a.C3835au;
import com.p117c.p118a.p119a.C3836av;
import com.p117c.p118a.p119a.C3839ax;
import com.p117c.p118a.p119a.C3840ay;
import com.p117c.p118a.p119a.C3841az;
import com.p117c.p118a.p119a.C3848bb;
import com.p117c.p118a.p119a.C3850bd;
import com.p117c.p118a.p119a.C3853bf;
import com.p117c.p118a.p119a.C3854bg;
import com.p117c.p118a.p119a.C3856bi;
import com.p117c.p118a.p119a.C3860bm;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.C3907l;
import com.p117c.p118a.p119a.C3909n;
import com.p117c.p118a.p119a.C3910o;
import com.p117c.p118a.p119a.C3912q;
import com.p117c.p118a.p119a.C3913r;
import com.p117c.p118a.p119a.C3915s;
import com.p117c.p118a.p119a.C3920x;
import com.p117c.p118a.p119a.C3921y;
import com.p117c.p118a.p119a.p122c.C3863a;
import com.p117c.p118a.p119a.p122c.C3864b;
import com.p117c.p118a.p119a.p122c.C3865c;
import com.p117c.p118a.p119a.p122c.C3866d;
import com.p117c.p118a.p119a.p122c.C3867e;
import com.p117c.p118a.p119a.p122c.C3868f;
import com.p117c.p118a.p119a.p122c.C3869g;
import com.p117c.p118a.p119a.p122c.C3871i;
import com.p117c.p118a.p119a.p122c.C3872j;
import com.p117c.p118a.p119a.p122c.C3873k;
import com.p117c.p118a.p119a.p122c.C3874l;
import com.p117c.p118a.p119a.p122c.C3875m;
import com.p117c.p118a.p119a.p122c.C3877n;
import com.p117c.p118a.p119a.p123d.C3880a;
import com.p117c.p118a.p119a.p124e.C3893h;
import com.p137d.p138a.p139a.C4323b;
import com.p137d.p138a.p139a.C4324c;
import com.p137d.p142b.p143a.C4342a;
import com.p137d.p142b.p143a.C4359c;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* renamed from: com.googlecode.mp4parser.authoring.a.d */
/* loaded from: classes4.dex */
public class C7240d implements AbstractC7243e {

    /* renamed from: b */
    static final /* synthetic */ boolean f23883b = !C7240d.class.desiredAssertionStatus();

    /* renamed from: c */
    private static final Logger f23884c = Logger.getLogger(C7240d.class.getName());

    /* renamed from: a */
    protected AbstractC7239c f23885a;

    /* renamed from: a */
    public Date m45943a() {
        return new Date();
    }

    /* renamed from: b */
    public AbstractC3879d m45924b(C7255d dVar) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(C3893h.f11477d);
        return new C3915s("isom", 0L, linkedList);
    }

    /* renamed from: a */
    protected List<AbstractC7259h> m45931a(List<AbstractC7259h> list, final int i, final Map<AbstractC7259h, long[]> map) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList, new Comparator<AbstractC7259h>() { // from class: com.googlecode.mp4parser.authoring.a.d.1
            /* renamed from: a */
            public int compare(AbstractC7259h hVar, AbstractC7259h hVar2) {
                long j = ((long[]) map.get(hVar))[i];
                long j2 = ((long[]) map.get(hVar2))[i];
                long[] m = hVar.mo45731m();
                long[] m2 = hVar2.mo45731m();
                long j3 = 0;
                for (int i2 = 1; i2 < j; i2++) {
                    j3 += m[i2 - 1];
                }
                long j4 = 0;
                for (int i3 = 1; i3 < j2; i3++) {
                    j4 += m2[i3 - 1];
                }
                double d = j3;
                double b = hVar.mo45729o().m45863b();
                Double.isNaN(d);
                Double.isNaN(b);
                double d2 = d / b;
                double d3 = j4;
                double b2 = hVar2.mo45729o().m45863b();
                Double.isNaN(d3);
                Double.isNaN(b2);
                return (int) ((d2 - (d3 / b2)) * 100.0d);
            }
        });
        return linkedList;
    }

    /* renamed from: c */
    protected List<AbstractC3879d> m45919c(C7255d dVar) {
        List<AbstractC3879d> linkedList = new LinkedList<>();
        HashMap hashMap = new HashMap();
        int i = 0;
        for (AbstractC7259h hVar : dVar.m45882a()) {
            long[] a = this.f23885a.mo45900a(hVar);
            hashMap.put(hVar, a);
            i = Math.max(i, a.length);
        }
        int i2 = 1;
        int i3 = 0;
        while (i3 < i) {
            int i4 = i2;
            for (AbstractC7259h hVar2 : m45931a(dVar.m45882a(), i3, hashMap)) {
                i4 = m45930a(linkedList, hVar2, (long[]) hashMap.get(hVar2), i3, i4);
            }
            i3++;
            i2 = i4;
        }
        return linkedList;
    }

    /* renamed from: a */
    protected int m45930a(List<AbstractC3879d> list, AbstractC7259h hVar, long[] jArr, int i, int i2) {
        if (i >= jArr.length) {
            return i2;
        }
        long j = jArr[i];
        int i3 = i + 1;
        long size = i3 < jArr.length ? jArr[i3] : hVar.mo45732l().size() + 1;
        if (j == size) {
            return i2;
        }
        long j2 = size;
        list.add(m45916d(j, j2, hVar, i2));
        int i4 = i2 + 1;
        list.add(m45942a(j, j2, hVar, i2));
        return i4;
    }

    @Override // com.googlecode.mp4parser.authoring.p229a.AbstractC7243e
    /* renamed from: a */
    public AbstractC3905j mo45906a(C7255d dVar) {
        Logger logger = f23884c;
        logger.fine("Creating movie " + dVar);
        if (this.f23885a == null) {
            AbstractC7259h hVar = null;
            Iterator<AbstractC7259h> it2 = dVar.m45882a().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AbstractC7259h next = it2.next();
                if (next.mo45728p().equals("vide")) {
                    hVar = next;
                    break;
                }
            }
            this.f23885a = new C7245g(dVar, hVar, -1);
        }
        C7441d dVar2 = new C7441d();
        dVar2.mo45225a(m45924b(dVar));
        dVar2.mo45225a(m45912e(dVar));
        for (AbstractC3879d dVar3 : m45919c(dVar)) {
            dVar2.mo45225a(dVar3);
        }
        dVar2.mo45225a(m45936a(dVar, dVar2));
        return dVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.googlecode.mp4parser.authoring.a.d$a */
    /* loaded from: classes4.dex */
    public class C7242a implements AbstractC3879d {

        /* renamed from: a */
        AbstractC3905j f23889a;

        /* renamed from: b */
        long f23890b = -1;

        /* renamed from: c */
        final /* synthetic */ long f23891c;

        /* renamed from: d */
        final /* synthetic */ long f23892d;

        /* renamed from: e */
        final /* synthetic */ AbstractC7259h f23893e;

        /* renamed from: f */
        final /* synthetic */ int f23894f;

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: a */
        public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: h */
        public String mo44135h() {
            return C3880a.f11408a;
        }

        C7242a(long j, long j2, AbstractC7259h hVar, int i) {
            this.f23891c = j;
            this.f23892d = j2;
            this.f23893e = hVar;
            this.f23894f = i;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: e */
        public AbstractC3905j mo44138e() {
            return this.f23889a;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: a */
        public void mo44143a(AbstractC3905j jVar) {
            this.f23889a = jVar;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: g */
        public long mo44136g() {
            throw new RuntimeException("Doesn't have any meaning for programmatically created boxes");
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: f */
        public long mo44137f() {
            long j = this.f23890b;
            if (j != -1) {
                return j;
            }
            long j2 = 8;
            for (AbstractC7257f fVar : C7240d.this.m45928b(this.f23891c, this.f23892d, this.f23893e, this.f23894f)) {
                j2 += fVar.mo45517a();
            }
            this.f23890b = j2;
            return j2;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: a */
        public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
            ByteBuffer allocate = ByteBuffer.allocate(8);
            C3930i.m57260b(allocate, C7466c.m45137a(mo44137f()));
            allocate.put(C3927f.m57287a(mo44135h()));
            allocate.rewind();
            writableByteChannel.write(allocate);
            for (AbstractC7257f fVar : C7240d.this.m45928b(this.f23891c, this.f23892d, this.f23893e, this.f23894f)) {
                fVar.mo45516a(writableByteChannel);
            }
        }
    }

    /* renamed from: a */
    protected AbstractC3879d m45942a(long j, long j2, AbstractC7259h hVar, int i) {
        return new C7242a(j, j2, hVar, i);
    }

    /* renamed from: a */
    protected void m45940a(long j, long j2, AbstractC7259h hVar, int i, C3873k kVar) {
        C3874l lVar = new C3874l();
        lVar.m57560a(new C3869g());
        lVar.m57558b(-1L);
        lVar.m57561a(hVar.mo45729o().m45854g());
        lVar.m57557b(true);
        kVar.mo45225a(lVar);
    }

    /* renamed from: a */
    protected void m45941a(long j, long j2, AbstractC7259h hVar, int i, C3865c cVar) {
        C3866d dVar = new C3866d();
        dVar.m57600a(i);
        cVar.mo45225a(dVar);
    }

    /* renamed from: b */
    protected void m45927b(long j, long j2, AbstractC7259h hVar, int i, C3865c cVar) {
        long j3;
        C3873k kVar = new C3873k();
        cVar.mo45225a((AbstractC3879d) kVar);
        m45940a(j, j2, hVar, i, kVar);
        m45938a(j, hVar, kVar);
        m45926b(j, j2, hVar, i, kVar);
        if (hVar instanceof AbstractC7290h) {
            AbstractC7290h hVar2 = (AbstractC7290h) hVar;
            m45920c(j, j2, hVar2, i, kVar);
            m45939a(j, j2, hVar2, i, kVar);
            m45925b(j, j2, hVar2, i, kVar);
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry<AbstractC7412b, long[]> entry : hVar.mo45738h().entrySet()) {
            String a = entry.getKey().mo45296a();
            List list = (List) hashMap.get(a);
            if (list == null) {
                list = new ArrayList();
                hashMap.put(a, list);
            }
            list.add(entry.getKey());
        }
        Iterator it2 = hashMap.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            C7416e eVar = new C7416e();
            eVar.m45314a((List) entry2.getValue());
            C7417f fVar = new C7417f();
            fVar.m45310a((String) entry2.getKey());
            C7417f.C7418a aVar = null;
            long j4 = 1;
            int a2 = C7466c.m45137a(j - 1);
            while (a2 < C7466c.m45137a(j2 - j4)) {
                int i2 = 0;
                for (int i3 = 0; i3 < ((List) entry2.getValue()).size(); i3++) {
                    it2 = it2;
                    entry2 = entry2;
                    if (Arrays.binarySearch(hVar.mo45738h().get((AbstractC7412b) ((List) entry2.getValue()).get(i3)), a2) >= 0) {
                        i2 = i3 + 1;
                    }
                }
                it2 = it2;
                entry2 = entry2;
                if (aVar == null || aVar.m45301b() != i2) {
                    j3 = 1;
                    aVar = new C7417f.C7418a(1L, i2);
                    fVar.m45305j().add(aVar);
                } else {
                    aVar.m45302a(aVar.m45304a() + 1);
                    j3 = 1;
                }
                a2++;
                j4 = j3;
            }
            kVar.mo45225a(eVar);
            kVar.mo45225a(fVar);
        }
    }

    /* renamed from: a */
    protected void m45939a(long j, long j2, AbstractC7290h hVar, int i, C3873k kVar) {
        C7385d dVar = new C7385d();
        dVar.m45708a(hVar.mo45787j());
        dVar.m45709a(hVar.mo45786k().subList(C7466c.m45137a(j - 1), C7466c.m45137a(j2 - 1)));
        kVar.mo45225a(dVar);
    }

    /* renamed from: b */
    protected void m45925b(long j, long j2, AbstractC7290h hVar, int i, C3873k kVar) {
        AbstractC3879d next;
        C3839ax axVar = (C3839ax) C7478m.m45101a((C7315b) hVar.mo45730n(), "enc.[0]/sinf[0]/schm[0]");
        C4323b bVar = new C4323b();
        kVar.mo45225a(bVar);
        if (f23883b || kVar.mo45090a(C3877n.class).size() == 1) {
            bVar.m56231a(C6011c.f17752bd);
            bVar.mo45088b(1);
            long j3 = 8;
            Iterator<AbstractC3879d> it2 = kVar.mo45220c().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AbstractC3879d next2 = it2.next();
                if (next2 instanceof C7385d) {
                    j3 += ((C7385d) next2).m45707c();
                    break;
                }
                j3 += next2.mo44137f();
            }
            long j4 = j3 + 16;
            Iterator<AbstractC3879d> it3 = ((C3865c) kVar.mo44138e()).mo45220c().iterator();
            while (it3.hasNext() && (next = it3.next()) != kVar) {
                j4 += next.mo44137f();
            }
            bVar.m56230a(new long[]{j4});
            return;
        }
        throw new AssertionError("Don't know how to deal with multiple Track Run Boxes when encrypting");
    }

    /* renamed from: c */
    protected void m45920c(long j, long j2, AbstractC7290h hVar, int i, C3873k kVar) {
        C3833as n = hVar.mo45730n();
        C3839ax axVar = (C3839ax) C7478m.m45101a((C7315b) n, "enc.[0]/sinf[0]/schm[0]");
        C4359c cVar = (C4359c) C7478m.m45101a((C7315b) n, "enc.[0]/sinf[0]/schi[0]/tenc[0]");
        C4324c cVar2 = new C4324c();
        cVar2.m56225a(C6011c.f17752bd);
        cVar2.mo45088b(1);
        if (hVar.mo45787j()) {
            short[] sArr = new short[C7466c.m45137a(j2 - j)];
            List<C4342a> subList = hVar.mo45786k().subList(C7466c.m45137a(j - 1), C7466c.m45137a(j2 - 1));
            for (int i2 = 0; i2 < sArr.length; i2++) {
                sArr[i2] = (short) subList.get(i2).m56033a();
            }
            cVar2.m56224a(sArr);
        } else {
            cVar2.m56220d(cVar.m45564i());
            cVar2.m56219e(C7466c.m45137a(j2 - j));
        }
        kVar.mo45225a(cVar2);
    }

    /* renamed from: b */
    protected List<AbstractC7257f> m45928b(long j, long j2, AbstractC7259h hVar, int i) {
        return hVar.mo45732l().subList(C7466c.m45137a(j) - 1, C7466c.m45137a(j2) - 1);
    }

    /* renamed from: c */
    protected long[] m45921c(long j, long j2, AbstractC7259h hVar, int i) {
        List<AbstractC7257f> b = m45928b(j, j2, hVar, i);
        long[] jArr = new long[b.size()];
        for (int i2 = 0; i2 < jArr.length; i2++) {
            jArr[i2] = b.get(i2).mo45517a();
        }
        return jArr;
    }

    /* renamed from: a */
    protected void m45938a(long j, AbstractC7259h hVar, C3873k kVar) {
        C3872j jVar = new C3872j();
        jVar.mo45086b_(1);
        long[] m = hVar.mo45731m();
        long j2 = 0;
        for (int i = 1; i < j; i++) {
            j2 += m[i - 1];
        }
        jVar.m57564a(j2);
        kVar.mo45225a(jVar);
    }

    /* renamed from: b */
    protected void m45926b(long j, long j2, AbstractC7259h hVar, int i, C3873k kVar) {
        C3877n nVar = new C3877n();
        nVar.mo45086b_(1);
        long[] c = m45921c(j, j2, hVar, i);
        nVar.m57502c(true);
        nVar.m57505b(true);
        ArrayList arrayList = new ArrayList(C7466c.m45137a(j2 - j));
        List<C3903i.C3904a> a = hVar.mo45737a();
        C3903i.C3904a[] aVarArr = (a == null || a.size() <= 0) ? null : (C3903i.C3904a[]) a.toArray(new C3903i.C3904a[a.size()]);
        long a2 = aVarArr != null ? aVarArr[0].m57344a() : -1L;
        nVar.m57500e(a2 > 0);
        long j3 = a2;
        int i2 = 0;
        for (long j4 = 1; j4 < j; j4++) {
            if (aVarArr != null) {
                j3--;
                if (j3 == 0 && aVarArr.length - i2 > 1) {
                    i2++;
                    j3 = aVarArr[i2].m57344a();
                }
            }
        }
        boolean z = (hVar.mo45735c() != null && !hVar.mo45735c().isEmpty()) || !(hVar.mo45736b() == null || hVar.mo45736b().length == 0);
        nVar.m57501d(z);
        for (int i3 = 0; i3 < c.length; i3++) {
            C3877n.C3878a aVar = new C3877n.C3878a();
            aVar.m57481b(c[i3]);
            if (z) {
                C3869g gVar = new C3869g();
                if (hVar.mo45735c() != null && !hVar.mo45735c().isEmpty()) {
                    C3831ar.C3832a aVar2 = hVar.mo45735c().get(i3);
                    gVar.m57591b(aVar2.m57731b());
                    gVar.m57589c(aVar2.m57729c());
                    gVar.m57587d(aVar2.m57727d());
                }
                if (hVar.mo45736b() != null && hVar.mo45736b().length > 0) {
                    if (Arrays.binarySearch(hVar.mo45736b(), j + i3) >= 0) {
                        gVar.m57593a(false);
                        gVar.m57591b(2);
                    } else {
                        gVar.m57593a(true);
                        gVar.m57591b(1);
                    }
                }
                aVar.m57486a(gVar);
            }
            aVar.m57487a(hVar.mo45731m()[C7466c.m45137a((j + i3) - 1)]);
            if (aVarArr != null) {
                aVar.m57488a(aVarArr[i2].m57342b());
                j3--;
                if (j3 == 0 && aVarArr.length - i2 > 1) {
                    i2++;
                    j3 = aVarArr[i2].m57344a();
                }
            }
            arrayList.add(aVar);
        }
        nVar.m57507a(arrayList);
        kVar.mo45225a(nVar);
    }

    /* renamed from: d */
    protected AbstractC3879d m45916d(long j, long j2, AbstractC7259h hVar, int i) {
        C3865c cVar = new C3865c();
        m45941a(j, j2, hVar, i, cVar);
        m45927b(j, j2, hVar, i, cVar);
        C3877n nVar = cVar.m57602i().get(0);
        nVar.m57503c(1);
        nVar.m57503c((int) (cVar.mo44137f() + 8));
        return cVar;
    }

    /* renamed from: d */
    protected AbstractC3879d m45915d(C7255d dVar) {
        C3821ai aiVar = new C3821ai();
        aiVar.mo45086b_(1);
        aiVar.m57788a(m45943a());
        aiVar.m57786b(m45943a());
        long j = 0;
        aiVar.m57787b(0L);
        aiVar.m57790a(dVar.m45875c());
        for (AbstractC7259h hVar : dVar.m45882a()) {
            if (j < hVar.mo45729o().m45854g()) {
                j = hVar.mo45729o().m45854g();
            }
        }
        aiVar.m57783c(j + 1);
        return aiVar;
    }

    /* renamed from: e */
    protected AbstractC3879d m45912e(C7255d dVar) {
        C3820ah ahVar = new C3820ah();
        ahVar.mo45225a(m45915d(dVar));
        for (AbstractC7259h hVar : dVar.m45882a()) {
            ahVar.mo45225a(m45913d(hVar, dVar));
        }
        ahVar.mo45225a(m45909f(dVar));
        return ahVar;
    }

    /* renamed from: a */
    protected AbstractC3879d m45933a(AbstractC7259h hVar, AbstractC3905j jVar) {
        C3869g gVar;
        long j;
        List list;
        List list2;
        int i;
        C3871i iVar;
        int i2;
        int i3;
        LinkedList linkedList;
        C3875m mVar;
        AbstractC3879d dVar;
        Iterator<AbstractC3879d> it2;
        LinkedList linkedList2;
        C3875m mVar2 = new C3875m();
        mVar2.mo45086b_(1);
        LinkedList linkedList3 = new LinkedList();
        C3871i iVar2 = null;
        for (C3871i iVar3 : C7478m.m45097b(jVar, "moov/mvex/trex")) {
            if (iVar3.m57572c() == hVar.mo45729o().m45854g()) {
                iVar2 = iVar3;
            }
        }
        Iterator<AbstractC3879d> it3 = jVar.mo45220c().iterator();
        long j2 = 0;
        long j3 = 0;
        while (it3.hasNext()) {
            AbstractC3879d next = it3.next();
            if (next instanceof C3865c) {
                List a = ((C3865c) next).mo45090a(C3873k.class);
                int i4 = 0;
                while (i4 < a.size()) {
                    C3873k kVar = (C3873k) a.get(i4);
                    if (kVar.m57562a().m57548m() == hVar.mo45729o().m45854g()) {
                        List a2 = kVar.mo45090a(C3877n.class);
                        int i5 = 0;
                        while (i5 < a2.size()) {
                            LinkedList linkedList4 = new LinkedList();
                            C3877n nVar = (C3877n) a2.get(i5);
                            long j4 = j3;
                            int i6 = 0;
                            while (i6 < nVar.m57504c().size()) {
                                C3877n.C3878a aVar = nVar.m57504c().get(i6);
                                if (i6 == 0 && nVar.m57496l()) {
                                    gVar = nVar.m57490r();
                                } else if (nVar.m57493o()) {
                                    gVar = aVar.m57478c();
                                } else {
                                    gVar = iVar2.m57566l();
                                }
                                if (gVar != null || !hVar.mo45728p().equals("vide")) {
                                    if (gVar == null || gVar.m57592b() == 2) {
                                        i = i4;
                                        list2 = a2;
                                        it2 = it3;
                                        dVar = next;
                                        mVar = mVar2;
                                        linkedList = linkedList3;
                                        i3 = i6;
                                        iVar = iVar2;
                                        i2 = i5;
                                        linkedList2 = linkedList4;
                                        j = j2;
                                        list = a;
                                        linkedList2.add(new C3875m.C3876a(j4, j2, i4 + 1, i5 + 1, i6 + 1));
                                    } else {
                                        mVar = mVar2;
                                        linkedList = linkedList3;
                                        it2 = it3;
                                        dVar = next;
                                        iVar = iVar2;
                                        j = j2;
                                        i3 = i6;
                                        i2 = i5;
                                        linkedList2 = linkedList4;
                                        i = i4;
                                        list2 = a2;
                                        list = a;
                                    }
                                    j4 += aVar.m57489a();
                                    i6 = i3 + 1;
                                    linkedList4 = linkedList2;
                                    it3 = it2;
                                    next = dVar;
                                    mVar2 = mVar;
                                    linkedList3 = linkedList;
                                    i5 = i2;
                                    iVar2 = iVar;
                                    i4 = i;
                                    a2 = list2;
                                    a = list;
                                    j2 = j;
                                } else {
                                    throw new RuntimeException("Cannot find SampleFlags for video track but it's required to build tfra");
                                }
                            }
                            mVar2 = mVar2;
                            LinkedList linkedList5 = linkedList3;
                            it3 = it3;
                            next = next;
                            iVar2 = iVar2;
                            j2 = j2;
                            int i7 = i5;
                            LinkedList linkedList6 = linkedList4;
                            i4 = i4;
                            a2 = a2;
                            a = a;
                            if (linkedList6.size() != nVar.m57504c().size() || nVar.m57504c().size() <= 0) {
                                linkedList3 = linkedList5;
                                linkedList3.addAll(linkedList6);
                            } else {
                                linkedList3 = linkedList5;
                                linkedList3.add(linkedList6.get(0));
                            }
                            i5 = i7 + 1;
                            j3 = j4;
                        }
                        continue;
                    }
                    mVar2 = mVar2;
                    it3 = it3;
                    next = next;
                    iVar2 = iVar2;
                    j2 = j2;
                    a = a;
                    i4++;
                }
                continue;
            }
            mVar2 = mVar2;
            it3 = it3;
            iVar2 = iVar2;
            j2 += next.mo44137f();
        }
        mVar2.m57539a(linkedList3);
        mVar2.m57540a(hVar.mo45729o().m45854g());
        return mVar2;
    }

    /* renamed from: a */
    protected AbstractC3879d m45936a(C7255d dVar, AbstractC3905j jVar) {
        C3867e eVar = new C3867e();
        for (AbstractC7259h hVar : dVar.m45882a()) {
            eVar.mo45225a(m45933a(hVar, jVar));
        }
        C3868f fVar = new C3868f();
        eVar.mo45225a(fVar);
        fVar.m57598a(eVar.mo44137f());
        return eVar;
    }

    /* renamed from: a */
    protected AbstractC3879d m45935a(C7255d dVar, AbstractC7259h hVar) {
        C3871i iVar = new C3871i();
        iVar.m57575a(hVar.mo45729o().m45854g());
        iVar.m57573b(1L);
        iVar.m57571c(0L);
        iVar.m57570d(0L);
        C3869g gVar = new C3869g();
        if ("soun".equals(hVar.mo45728p()) || "subt".equals(hVar.mo45728p())) {
            gVar.m57591b(2);
            gVar.m57589c(2);
        }
        iVar.m57574a(gVar);
        return iVar;
    }

    /* renamed from: f */
    protected AbstractC3879d m45909f(C7255d dVar) {
        C3863a aVar = new C3863a();
        C3864b bVar = new C3864b();
        bVar.mo45086b_(1);
        for (AbstractC7259h hVar : dVar.m45882a()) {
            long f = m45908f(dVar, hVar);
            if (bVar.m57607c() < f) {
                bVar.m57608a(f);
            }
        }
        aVar.mo45225a(bVar);
        for (AbstractC7259h hVar2 : dVar.m45882a()) {
            aVar.mo45225a(m45935a(dVar, hVar2));
        }
        return aVar;
    }

    /* renamed from: b */
    protected AbstractC3879d m45923b(C7255d dVar, AbstractC7259h hVar) {
        C3854bg bgVar = new C3854bg();
        bgVar.mo45086b_(1);
        bgVar.mo45088b(7);
        bgVar.m57638d(hVar.mo45729o().m45851j());
        bgVar.m57647a(hVar.mo45729o().m45857d());
        bgVar.m57644b(0L);
        bgVar.m57645b(hVar.mo45729o().m45855f());
        bgVar.m57651a(hVar.mo45729o().m45856e());
        bgVar.m57640c(hVar.mo45729o().m45853h());
        bgVar.m57643b(m45943a());
        bgVar.m57649a(hVar.mo45729o().m45854g());
        bgVar.m57650a(hVar.mo45729o().m45852i());
        return bgVar;
    }

    /* renamed from: f */
    private long m45908f(C7255d dVar, AbstractC7259h hVar) {
        return (hVar.mo45741e() * dVar.m45875c()) / hVar.mo45729o().m45863b();
    }

    /* renamed from: c */
    protected AbstractC3879d m45918c(C7255d dVar, AbstractC7259h hVar) {
        C3817ae aeVar = new C3817ae();
        aeVar.m57811a(hVar.mo45729o().m45857d());
        aeVar.m57809b(m45943a());
        aeVar.m57810b(0L);
        aeVar.m57813a(hVar.mo45729o().m45863b());
        aeVar.m57812a(hVar.mo45729o().m45871a());
        return aeVar;
    }

    /* renamed from: d */
    protected AbstractC3879d m45914d(C7255d dVar, AbstractC7259h hVar) {
        C3835au auVar = new C3835au();
        m45934a(hVar, auVar);
        auVar.mo45225a(new C3850bd());
        auVar.mo45225a(new C3836av());
        auVar.mo45225a(new C3834at());
        auVar.mo45225a(new C3841az());
        return auVar;
    }

    /* renamed from: a */
    protected void m45934a(AbstractC7259h hVar, C3835au auVar) {
        auVar.mo45225a((AbstractC3879d) hVar.mo45730n());
    }

    /* renamed from: a */
    protected AbstractC3879d m45932a(AbstractC7259h hVar, C7255d dVar) {
        C3818af afVar = new C3818af();
        if (hVar.mo45728p().equals("vide")) {
            afVar.mo45225a(new C3860bm());
        } else if (hVar.mo45728p().equals("soun")) {
            afVar.mo45225a(new C3840ay());
        } else if (hVar.mo45728p().equals("text")) {
            afVar.mo45225a(new C3822aj());
        } else if (hVar.mo45728p().equals("subt")) {
            afVar.mo45225a(new C3848bb());
        } else if (hVar.mo45728p().equals(C3856bi.f11334a)) {
            afVar.mo45225a(new C3921y());
        } else if (hVar.mo45728p().equals("sbtl")) {
            afVar.mo45225a(new C3822aj());
        }
        afVar.mo45225a((AbstractC3879d) m45911e(dVar, hVar));
        afVar.mo45225a(m45914d(dVar, hVar));
        return afVar;
    }

    /* renamed from: b */
    protected AbstractC3879d m45922b(AbstractC7259h hVar, C7255d dVar) {
        C3920x xVar = new C3920x();
        xVar.m57305b(hVar.mo45728p());
        return xVar;
    }

    /* renamed from: c */
    protected AbstractC3879d m45917c(AbstractC7259h hVar, C7255d dVar) {
        C3816ad adVar = new C3816ad();
        adVar.mo45225a(m45918c(dVar, hVar));
        adVar.mo45225a(m45922b(hVar, dVar));
        adVar.mo45225a(m45932a(hVar, dVar));
        return adVar;
    }

    /* renamed from: d */
    protected AbstractC3879d m45913d(AbstractC7259h hVar, C7255d dVar) {
        Logger logger = f23884c;
        logger.fine("Creating Track " + hVar);
        C3853bf bfVar = new C3853bf();
        bfVar.mo45225a(m45923b(dVar, hVar));
        AbstractC3879d e = m45910e(hVar, dVar);
        if (e != null) {
            bfVar.mo45225a(e);
        }
        bfVar.mo45225a(m45917c(hVar, dVar));
        return bfVar;
    }

    /* renamed from: e */
    protected AbstractC3879d m45910e(AbstractC7259h hVar, C7255d dVar) {
        if (hVar.mo45739g() == null || hVar.mo45739g().size() <= 0) {
            return null;
        }
        C3913r rVar = new C3913r();
        rVar.mo45086b_(1);
        ArrayList arrayList = new ArrayList();
        for (C7250c cVar : hVar.mo45739g()) {
            double b = cVar.m45890b();
            double c = dVar.m45875c();
            Double.isNaN(c);
            arrayList.add(new C3913r.C3914a(rVar, Math.round(b * c), (cVar.m45889c() * hVar.mo45729o().m45863b()) / cVar.m45891a(), cVar.m45888d()));
        }
        rVar.m57330a(arrayList);
        C3912q qVar = new C3912q();
        qVar.mo45225a(rVar);
        return qVar;
    }

    /* renamed from: e */
    protected C3909n m45911e(C7255d dVar, AbstractC7259h hVar) {
        C3909n nVar = new C3909n();
        C3910o oVar = new C3910o();
        nVar.mo45225a((AbstractC3879d) oVar);
        C3907l lVar = new C3907l();
        lVar.mo45088b(1);
        oVar.mo45225a(lVar);
        return nVar;
    }

    /* renamed from: b */
    public AbstractC7239c m45929b() {
        return this.f23885a;
    }

    /* renamed from: a */
    public void m45937a(AbstractC7239c cVar) {
        this.f23885a = cVar;
    }
}
