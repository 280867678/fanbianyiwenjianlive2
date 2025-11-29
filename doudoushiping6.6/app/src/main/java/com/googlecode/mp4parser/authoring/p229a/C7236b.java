package com.googlecode.mp4parser.authoring.p229a;

import com.google.android.exoplayer2.C6011c;
import com.googlecode.mp4parser.AbstractC7461e;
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
import com.p117c.p118a.p119a.C3834at;
import com.p117c.p118a.p119a.C3835au;
import com.p117c.p118a.p119a.C3836av;
import com.p117c.p118a.p119a.C3840ay;
import com.p117c.p118a.p119a.C3841az;
import com.p117c.p118a.p119a.C3848bb;
import com.p117c.p118a.p119a.C3849bc;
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
import com.p117c.p118a.p119a.p123d.C3880a;
import com.p117c.p118a.p119a.p124e.C3893h;
import com.p137d.p138a.p139a.C4323b;
import com.p137d.p138a.p139a.C4324c;
import com.p137d.p142b.p143a.C4342a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.googlecode.mp4parser.authoring.a.b */
/* loaded from: classes4.dex */
public class C7236b implements AbstractC7243e {

    /* renamed from: e */
    static final /* synthetic */ boolean f23871e = !C7236b.class.desiredAssertionStatus();

    /* renamed from: f */
    private static Logger f23872f = Logger.getLogger(C7236b.class.getName());

    /* renamed from: a */
    Set<C3841az> f23873a = new HashSet();

    /* renamed from: b */
    Set<C4323b> f23874b = new HashSet();

    /* renamed from: c */
    HashMap<AbstractC7259h, List<AbstractC7257f>> f23875c = new HashMap<>();

    /* renamed from: d */
    HashMap<AbstractC7259h, long[]> f23876d = new HashMap<>();

    /* renamed from: g */
    private AbstractC7239c f23877g;

    /* renamed from: c */
    protected AbstractC3879d m45952c(C7255d dVar) {
        return null;
    }

    /* renamed from: a */
    private static long m45958a(int[] iArr) {
        long j = 0;
        for (int i : iArr) {
            j += i;
        }
        return j;
    }

    /* renamed from: a */
    private static long m45957a(long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        return j;
    }

    /* renamed from: a */
    public static long m45968a(long j, long j2) {
        return j2 == 0 ? j : m45968a(j2, j % j2);
    }

    /* renamed from: a */
    public void m45967a(AbstractC7239c cVar) {
        this.f23877g = cVar;
    }

    @Override // com.googlecode.mp4parser.authoring.p229a.AbstractC7243e
    /* renamed from: a */
    public AbstractC3905j mo45906a(C7255d dVar) {
        AbstractC3879d next;
        if (this.f23877g == null) {
            this.f23877g = new C7246h(dVar, 2);
        }
        Logger logger = f23872f;
        logger.fine("Creating movie " + dVar);
        Iterator<AbstractC7259h> it2 = dVar.m45882a().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            AbstractC7259h next2 = it2.next();
            List<AbstractC7257f> l = next2.mo45732l();
            m45961a(next2, l);
            long[] jArr = new long[l.size()];
            for (int i = 0; i < jArr.length; i++) {
                jArr[i] = l.get(i).mo45517a();
            }
            this.f23876d.put(next2, jArr);
        }
        C7441d dVar2 = new C7441d();
        dVar2.mo45225a(m45956b(dVar));
        HashMap hashMap = new HashMap();
        for (AbstractC7259h hVar : dVar.m45882a()) {
            hashMap.put(hVar, m45954b(hVar, dVar));
        }
        C3820ah a = m45966a(dVar, hashMap);
        dVar2.mo45225a(a);
        long j = 0;
        for (C3834at atVar : C7478m.m45098b((AbstractC3879d) a, "trak/mdia/minf/stbl/stsz")) {
            j += m45957a(atVar.m57719j());
        }
        C7238a aVar = new C7238a(dVar, hashMap, j);
        dVar2.mo45225a(aVar);
        long a2 = aVar.m45945a();
        for (C3841az azVar : this.f23873a) {
            long[] a3 = azVar.mo57393a();
            for (int i2 = 0; i2 < a3.length; i2++) {
                a3[i2] = a3[i2] + a2;
            }
        }
        for (C4323b bVar : this.f23874b) {
            long f = bVar.mo44137f() + 44;
            AbstractC3905j jVar = bVar;
            while (true) {
                AbstractC3905j e = jVar.mo44138e();
                Iterator<AbstractC3879d> it3 = e.mo45220c().iterator();
                while (it3.hasNext() && (next = it3.next()) != jVar) {
                    f += next.mo44137f();
                }
                if (!(e instanceof AbstractC3879d)) {
                    break;
                }
                jVar = e;
            }
            long[] j2 = bVar.m56226j();
            for (int i3 = 0; i3 < j2.length; i3++) {
                j2[i3] = j2[i3] + f;
            }
            bVar.m56230a(j2);
        }
        return dVar2;
    }

    /* renamed from: a */
    protected List<AbstractC7257f> m45961a(AbstractC7259h hVar, List<AbstractC7257f> list) {
        return this.f23875c.put(hVar, list);
    }

    /* renamed from: b */
    protected C3915s m45956b(C7255d dVar) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(C3893h.f11477d);
        return new C3915s("isom", 0L, linkedList);
    }

    /* renamed from: a */
    protected C3820ah m45966a(C7255d dVar, Map<AbstractC7259h, int[]> map) {
        long j;
        C3820ah ahVar = new C3820ah();
        C3821ai aiVar = new C3821ai();
        aiVar.m57788a(new Date());
        aiVar.m57786b(new Date());
        aiVar.m57789a(dVar.m45874d());
        long d = m45950d(dVar);
        long j2 = 0;
        long j3 = 0;
        for (AbstractC7259h hVar : dVar.m45882a()) {
            if (hVar.mo45739g() == null || hVar.mo45739g().isEmpty()) {
                j = (hVar.mo45741e() * m45950d(dVar)) / hVar.mo45729o().m45863b();
            } else {
                long j4 = 0;
                for (C7250c cVar : hVar.mo45739g()) {
                    j4 += (long) cVar.m45890b();
                }
                j = j4 * m45950d(dVar);
            }
            if (j > j3) {
                j3 = j;
            }
        }
        aiVar.m57787b(j3);
        aiVar.m57790a(d);
        for (AbstractC7259h hVar2 : dVar.m45882a()) {
            if (j2 < hVar2.mo45729o().m45854g()) {
                j2 = hVar2.mo45729o().m45854g();
            }
        }
        aiVar.m57783c(j2 + 1);
        ahVar.mo45225a(aiVar);
        for (AbstractC7259h hVar3 : dVar.m45882a()) {
            ahVar.mo45225a((AbstractC3879d) m45963a(hVar3, dVar, map));
        }
        AbstractC3879d c = m45952c(dVar);
        if (c != null) {
            ahVar.mo45225a(c);
        }
        return ahVar;
    }

    /* renamed from: a */
    protected C3853bf m45963a(AbstractC7259h hVar, C7255d dVar, Map<AbstractC7259h, int[]> map) {
        C3853bf bfVar = new C3853bf();
        C3854bg bgVar = new C3854bg();
        bgVar.m57646a(true);
        bgVar.m57642b(true);
        bgVar.m57639c(true);
        bgVar.m57637d(true);
        bgVar.m57648a(hVar.mo45729o().m45850k());
        bgVar.m57638d(hVar.mo45729o().m45851j());
        bgVar.m57647a(hVar.mo45729o().m45857d());
        if (hVar.mo45739g() == null || hVar.mo45739g().isEmpty()) {
            bgVar.m57644b((hVar.mo45741e() * m45950d(dVar)) / hVar.mo45729o().m45863b());
        } else {
            long j = 0;
            for (C7250c cVar : hVar.mo45739g()) {
                j += (long) cVar.m45890b();
            }
            bgVar.m57644b(j * hVar.mo45729o().m45863b());
        }
        bgVar.m57645b(hVar.mo45729o().m45855f());
        bgVar.m57651a(hVar.mo45729o().m45856e());
        bgVar.m57640c(hVar.mo45729o().m45853h());
        bgVar.m57643b(new Date());
        bgVar.m57649a(hVar.mo45729o().m45854g());
        bgVar.m57650a(hVar.mo45729o().m45852i());
        bfVar.mo45225a(bgVar);
        bfVar.mo45225a(m45964a(hVar, dVar));
        C3816ad adVar = new C3816ad();
        bfVar.mo45225a((AbstractC3879d) adVar);
        C3817ae aeVar = new C3817ae();
        aeVar.m57811a(hVar.mo45729o().m45857d());
        aeVar.m57810b(hVar.mo45741e());
        aeVar.m57813a(hVar.mo45729o().m45863b());
        aeVar.m57812a(hVar.mo45729o().m45871a());
        adVar.mo45225a(aeVar);
        C3920x xVar = new C3920x();
        adVar.mo45225a(xVar);
        xVar.m57305b(hVar.mo45728p());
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
        C3909n nVar = new C3909n();
        C3910o oVar = new C3910o();
        nVar.mo45225a((AbstractC3879d) oVar);
        C3907l lVar = new C3907l();
        lVar.mo45088b(1);
        oVar.mo45225a(lVar);
        afVar.mo45225a((AbstractC3879d) nVar);
        afVar.mo45225a(m45953b(hVar, dVar, map));
        adVar.mo45225a((AbstractC3879d) afVar);
        return bfVar;
    }

    /* renamed from: a */
    protected AbstractC3879d m45964a(AbstractC7259h hVar, C7255d dVar) {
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

    /* renamed from: b */
    protected AbstractC3879d m45953b(AbstractC7259h hVar, C7255d dVar, Map<AbstractC7259h, int[]> map) {
        C3835au auVar = new C3835au();
        m45955b(hVar, auVar);
        m45946g(hVar, auVar);
        m45947f(hVar, auVar);
        m45948e(hVar, auVar);
        m45949d(hVar, auVar);
        m45960a(hVar, map, auVar);
        m45951c(hVar, auVar);
        m45962a(hVar, dVar, map, auVar);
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
        for (Map.Entry entry2 : hashMap.entrySet()) {
            C7416e eVar = new C7416e();
            eVar.m45314a((List) entry2.getValue());
            C7417f fVar = new C7417f();
            fVar.m45310a((String) entry2.getKey());
            C7417f.C7418a aVar = null;
            for (int i = 0; i < hVar.mo45732l().size(); i++) {
                int i2 = 0;
                for (int i3 = 0; i3 < ((List) entry2.getValue()).size(); i3++) {
                    if (Arrays.binarySearch(hVar.mo45738h().get((AbstractC7412b) ((List) entry2.getValue()).get(i3)), i) >= 0) {
                        i2 = i3 + 1;
                    }
                }
                if (aVar == null || aVar.m45301b() != i2) {
                    aVar = new C7417f.C7418a(1L, i2);
                    fVar.m45305j().add(aVar);
                } else {
                    aVar.m45302a(aVar.m45304a() + 1);
                }
            }
            auVar.mo45225a(eVar);
            auVar.mo45225a(fVar);
        }
        if (hVar instanceof AbstractC7290h) {
            m45959a((AbstractC7290h) hVar, auVar, map.get(hVar));
        }
        m45965a(hVar, auVar);
        return auVar;
    }

    /* renamed from: a */
    protected void m45965a(AbstractC7259h hVar, C3835au auVar) {
        if (hVar.mo45734d() != null) {
            auVar.mo45225a(hVar.mo45734d());
        }
    }

    /* renamed from: a */
    protected void m45959a(AbstractC7290h hVar, C3835au auVar, int[] iArr) {
        C4324c cVar = new C4324c();
        cVar.m56225a(C6011c.f17752bd);
        cVar.mo45088b(1);
        List<C4342a> k = hVar.mo45786k();
        if (hVar.mo45787j()) {
            short[] sArr = new short[k.size()];
            for (int i = 0; i < sArr.length; i++) {
                sArr[i] = (short) k.get(i).m56033a();
            }
            cVar.m56224a(sArr);
        } else {
            cVar.m56220d(8);
            cVar.m56219e(hVar.mo45732l().size());
        }
        C4323b bVar = new C4323b();
        C7385d dVar = new C7385d();
        dVar.m45708a(hVar.mo45787j());
        dVar.m45709a(k);
        long c = dVar.m45707c();
        long[] jArr = new long[iArr.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < iArr.length) {
            jArr[i2] = c;
            int i4 = i3;
            for (int i5 = 0; i5 < iArr[i2]; i5++) {
                i4++;
                c += k.get(i4).m56033a();
            }
            i2++;
            i3 = i4;
        }
        bVar.m56230a(jArr);
        auVar.mo45225a(cVar);
        auVar.mo45225a(bVar);
        auVar.mo45225a(dVar);
        this.f23874b.add(bVar);
    }

    /* renamed from: b */
    protected void m45955b(AbstractC7259h hVar, C3835au auVar) {
        auVar.mo45225a((AbstractC3879d) hVar.mo45730n());
    }

    /* renamed from: a */
    protected void m45962a(AbstractC7259h hVar, C7255d dVar, Map<AbstractC7259h, int[]> map, C3835au auVar) {
        String str;
        long[] jArr;
        Iterator<AbstractC7259h> it2;
        Map<AbstractC7259h, int[]> map2 = map;
        int[] iArr = map2.get(hVar);
        C3841az azVar = new C3841az();
        this.f23873a.add(azVar);
        long[] jArr2 = new long[iArr.length];
        String str2 = "Calculating chunk offsets for track_";
        if (f23872f.isLoggable(Level.FINE)) {
            Logger logger = f23872f;
            logger.fine(str2 + hVar.mo45729o().m45854g());
        }
        int i = 0;
        long j = 0;
        while (i < iArr.length) {
            if (f23872f.isLoggable(Level.FINER)) {
                Logger logger2 = f23872f;
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                str = str2;
                sb.append(hVar.mo45729o().m45854g());
                sb.append(" chunk ");
                sb.append(i);
                logger2.finer(sb.toString());
            } else {
                str = str2;
            }
            Iterator<AbstractC7259h> it3 = dVar.m45882a().iterator();
            while (it3.hasNext()) {
                AbstractC7259h next = it3.next();
                if (f23872f.isLoggable(Level.FINEST)) {
                    Logger logger3 = f23872f;
                    logger3.finest("Adding offsets of track_" + next.mo45729o().m45854g());
                }
                int[] iArr2 = map2.get(next);
                long j2 = 0;
                for (int i2 = 0; i2 < i; i2++) {
                    iArr = iArr;
                    j2 += iArr2[i2];
                }
                iArr = iArr;
                if (next == hVar) {
                    jArr2[i] = j;
                }
                int a = C7466c.m45137a(j2);
                azVar = azVar;
                while (true) {
                    jArr = jArr2;
                    it2 = it3;
                    if (a < iArr2[i] + j2) {
                        j += this.f23876d.get(next)[a];
                        a++;
                        jArr2 = jArr;
                        it3 = it2;
                    }
                }
                map2 = map;
                jArr2 = jArr;
                it3 = it2;
            }
            i++;
            map2 = map;
            str2 = str;
        }
        C3841az azVar2 = azVar;
        azVar2.mo57392a(jArr2);
        auVar.mo45225a(azVar2);
    }

    /* renamed from: c */
    protected void m45951c(AbstractC7259h hVar, C3835au auVar) {
        C3834at atVar = new C3834at();
        atVar.m57723a(this.f23876d.get(hVar));
        auVar.mo45225a(atVar);
    }

    /* renamed from: a */
    protected void m45960a(AbstractC7259h hVar, Map<AbstractC7259h, int[]> map, C3835au auVar) {
        int[] iArr = map.get(hVar);
        C3836av avVar = new C3836av();
        avVar.m57710a(new LinkedList());
        long j = -2147483648L;
        for (int i = 0; i < iArr.length; i++) {
            if (j != iArr[i]) {
                avVar.m57709c().add(new C3836av.C3837a(i + 1, iArr[i], 1L));
                j = iArr[i];
            }
        }
        auVar.mo45225a(avVar);
    }

    /* renamed from: d */
    protected void m45949d(AbstractC7259h hVar, C3835au auVar) {
        if (hVar.mo45735c() != null && !hVar.mo45735c().isEmpty()) {
            C3831ar arVar = new C3831ar();
            arVar.m57736a(hVar.mo45735c());
            auVar.mo45225a(arVar);
        }
    }

    /* renamed from: e */
    protected void m45948e(AbstractC7259h hVar, C3835au auVar) {
        long[] b = hVar.mo45736b();
        if (b != null && b.length > 0) {
            C3849bc bcVar = new C3849bc();
            bcVar.m57667a(b);
            auVar.mo45225a(bcVar);
        }
    }

    /* renamed from: f */
    protected void m45947f(AbstractC7259h hVar, C3835au auVar) {
        List<C3903i.C3904a> a = hVar.mo45737a();
        if (a != null && !a.isEmpty()) {
            C3903i iVar = new C3903i();
            iVar.m57346a(a);
            auVar.mo45225a(iVar);
        }
    }

    /* renamed from: g */
    protected void m45946g(AbstractC7259h hVar, C3835au auVar) {
        long[] m;
        ArrayList arrayList = new ArrayList();
        C3850bd.C3851a aVar = null;
        for (long j : hVar.mo45731m()) {
            if (aVar == null || aVar.m57660b() != j) {
                aVar = new C3850bd.C3851a(1L, j);
                arrayList.add(aVar);
            } else {
                aVar.m57661a(aVar.m57662a() + 1);
            }
        }
        C3850bd bdVar = new C3850bd();
        bdVar.m57665a(arrayList);
        auVar.mo45225a(bdVar);
    }

    /* renamed from: b */
    int[] m45954b(AbstractC7259h hVar, C7255d dVar) {
        long j;
        long[] a = this.f23877g.mo45900a(hVar);
        int[] iArr = new int[a.length];
        int i = 0;
        while (i < a.length) {
            long j2 = a[i] - 1;
            int i2 = i + 1;
            if (a.length == i2) {
                j = hVar.mo45732l().size();
            } else {
                j = a[i2] - 1;
            }
            iArr[i] = C7466c.m45137a(j - j2);
            i = i2;
        }
        if (f23871e || this.f23875c.get(hVar).size() == m45958a(iArr)) {
            return iArr;
        }
        throw new AssertionError("The number of samples and the sum of all chunk lengths must be equal");
    }

    /* renamed from: d */
    public long m45950d(C7255d dVar) {
        long b = dVar.m45882a().iterator().next().mo45729o().m45863b();
        for (AbstractC7259h hVar : dVar.m45882a()) {
            b = m45968a(hVar.mo45729o().m45863b(), b);
        }
        return b;
    }

    /* renamed from: com.googlecode.mp4parser.authoring.a.b$a */
    /* loaded from: classes4.dex */
    private class C7238a implements AbstractC3879d {

        /* renamed from: a */
        List<AbstractC7259h> f23878a;

        /* renamed from: b */
        List<List<AbstractC7257f>> f23879b;

        /* renamed from: c */
        AbstractC3905j f23880c;

        /* renamed from: d */
        long f23881d;

        /* renamed from: a */
        private boolean m45944a(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: a */
        public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: h */
        public String mo44135h() {
            return C3880a.f11408a;
        }

        private C7238a(C7255d dVar, Map<AbstractC7259h, int[]> map, long j) {
            this.f23879b = new ArrayList();
            this.f23881d = j;
            this.f23878a = dVar.m45882a();
            for (int i = 0; i < map.values().iterator().next().length; i++) {
                for (AbstractC7259h hVar : this.f23878a) {
                    int[] iArr = map.get(hVar);
                    long j2 = 0;
                    for (int i2 = 0; i2 < i; i2++) {
                        j2 += iArr[i2];
                    }
                    this.f23879b.add(C7236b.this.f23875c.get(hVar).subList(C7466c.m45137a(j2), C7466c.m45137a(j2 + iArr[i])));
                }
            }
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: e */
        public AbstractC3905j mo44138e() {
            return this.f23880c;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: a */
        public void mo44143a(AbstractC3905j jVar) {
            this.f23880c = jVar;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: g */
        public long mo44136g() {
            throw new RuntimeException("Doesn't have any meaning for programmatically created boxes");
        }

        /* renamed from: a */
        public long m45945a() {
            AbstractC3879d next;
            long j = 16;
            AbstractC3905j jVar = this;
            while (jVar instanceof AbstractC3879d) {
                C7238a aVar = jVar;
                Iterator<AbstractC3879d> it2 = aVar.mo44138e().mo45220c().iterator();
                while (it2.hasNext() && jVar != (next = it2.next())) {
                    j += next.mo44137f();
                }
                jVar = aVar.mo44138e();
            }
            return j;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: f */
        public long mo44137f() {
            return this.f23881d + 16;
        }

        @Override // com.p117c.p118a.p119a.AbstractC3879d
        /* renamed from: a */
        public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long f = mo44137f();
            if (m45944a(f)) {
                C3930i.m57260b(allocate, f);
            } else {
                C3930i.m57260b(allocate, 1L);
            }
            allocate.put(C3927f.m57287a(C3880a.f11408a));
            if (m45944a(f)) {
                allocate.put(new byte[8]);
            } else {
                C3930i.m57264a(allocate, f);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
            for (List<AbstractC7257f> list : this.f23879b) {
                for (AbstractC7257f fVar : list) {
                    fVar.mo45516a(writableByteChannel);
                }
            }
        }
    }
}
