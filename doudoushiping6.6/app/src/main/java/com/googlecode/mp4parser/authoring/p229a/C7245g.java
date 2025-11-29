package com.googlecode.mp4parser.authoring.p229a;

import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7255d;
import com.googlecode.mp4parser.p254f.C7476k;
import com.googlecode.mp4parser.p254f.C7478m;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3824al;
import com.p117c.p118a.p119a.p124e.AbstractC3883a;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.p117c.p118a.p119a.p124e.C3893h;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: com.googlecode.mp4parser.authoring.a.g */
/* loaded from: classes4.dex */
public class C7245g implements AbstractC7239c {

    /* renamed from: a */
    private static Logger f23897a = Logger.getLogger(C7245g.class.getName());

    /* renamed from: b */
    private final int f23898b;

    /* renamed from: c */
    private C7255d f23899c;

    /* renamed from: d */
    private AbstractC7259h f23900d;

    public C7245g(C7255d dVar, AbstractC7259h hVar, int i) {
        this.f23899c = dVar;
        this.f23900d = hVar;
        this.f23898b = i;
    }

    /* renamed from: b */
    static String m45901b(AbstractC7259h hVar) {
        AbstractC3883a d = hVar.mo45730n().m57725d();
        String h = d.mo44135h();
        return (h.equals(C3893h.f11482i) || h.equals(C3885c.f11437n) || h.equals(C3893h.f11482i)) ? ((C3824al) C7478m.m45105a((AbstractC3879d) d, "sinf/frma")).m57758a() : h;
    }

    @Override // com.googlecode.mp4parser.authoring.p229a.AbstractC7239c
    /* renamed from: a */
    public long[] mo45900a(AbstractC7259h hVar) {
        if (!"vide".equals(hVar.mo45728p())) {
            long j = 1;
            int i = 0;
            if ("soun".equals(hVar.mo45728p())) {
                if (this.f23900d == null) {
                    for (AbstractC7259h hVar2 : this.f23899c.m45882a()) {
                        if (hVar2.mo45736b() != null && "vide".equals(hVar2.mo45728p()) && hVar2.mo45736b().length > 0) {
                            this.f23900d = hVar2;
                        }
                    }
                }
                AbstractC7259h hVar3 = this.f23900d;
                if (hVar3 != null) {
                    long[] a = mo45900a(hVar3);
                    int size = this.f23900d.mo45732l().size();
                    long[] jArr = new long[a.length];
                    long j2 = 192000;
                    Iterator<AbstractC7259h> it2 = this.f23899c.m45882a().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        AbstractC7259h next = it2.next();
                        if (m45901b(hVar).equals(m45901b(next))) {
                            C3885c cVar = (C3885c) next.mo45730n().m57725d();
                            if (cVar.m57450i() < 192000) {
                                j2 = cVar.m57450i();
                                double d = size;
                                Double.isNaN(r12);
                                Double.isNaN(d);
                                double d2 = r12 / d;
                                long j3 = next.mo45731m()[0];
                                int i2 = 0;
                                while (i2 < jArr.length) {
                                    double d3 = a[i2] - j;
                                    Double.isNaN(d3);
                                    double d4 = j3;
                                    Double.isNaN(d4);
                                    jArr[i2] = (long) Math.ceil(d3 * d2 * d4);
                                    i2++;
                                    j = 1;
                                }
                            }
                        }
                        j = 1;
                    }
                    long j4 = hVar.mo45731m()[0];
                    double i3 = ((C3885c) hVar.mo45730n().m57725d()).m57450i();
                    double d5 = j2;
                    Double.isNaN(i3);
                    Double.isNaN(d5);
                    double d6 = i3 / d5;
                    if (d6 == Math.rint(d6)) {
                        while (i < jArr.length) {
                            double d7 = jArr[i];
                            Double.isNaN(d7);
                            double d8 = j4;
                            Double.isNaN(d8);
                            jArr[i] = (long) (((d7 * d6) / d8) + 1.0d);
                            i++;
                        }
                        return jArr;
                    }
                    throw new RuntimeException("Sample rates must be a multiple of the lowest sample rate to create a correct file!");
                }
                throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
            }
            for (AbstractC7259h hVar4 : this.f23899c.m45882a()) {
                if (hVar4.mo45736b() != null && hVar4.mo45736b().length > 0) {
                    long[] a2 = mo45900a(hVar4);
                    int size2 = hVar4.mo45732l().size();
                    long[] jArr2 = new long[a2.length];
                    double d9 = size2;
                    Double.isNaN(r4);
                    Double.isNaN(d9);
                    double d10 = r4 / d9;
                    while (i < jArr2.length) {
                        double d11 = a2[i] - 1;
                        Double.isNaN(d11);
                        jArr2[i] = ((long) Math.ceil(d11 * d10)) + 1;
                        i++;
                    }
                    return jArr2;
                }
            }
            throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
        } else if (hVar.mo45736b() == null || hVar.mo45736b().length <= 0) {
            throw new RuntimeException("Video Tracks need sync samples. Only tracks other than video may have no sync samples.");
        } else {
            List<long[]> a3 = m45905a(this.f23899c, hVar);
            return m45903a(hVar.mo45736b(), m45904a(hVar, this.f23899c), hVar.mo45729o().m45863b(), (long[][]) a3.toArray(new long[a3.size()]));
        }
    }

    /* renamed from: a */
    public static List<long[]> m45905a(C7255d dVar, AbstractC7259h hVar) {
        long[] b;
        LinkedList linkedList = new LinkedList();
        for (AbstractC7259h hVar2 : dVar.m45882a()) {
            if (hVar2.mo45728p().equals(hVar.mo45728p()) && (b = hVar2.mo45736b()) != null && b.length > 0) {
                linkedList.add(m45904a(hVar2, dVar));
            }
        }
        return linkedList;
    }

    /* renamed from: a */
    public long[] m45903a(long[] jArr, long[] jArr2, long j, long[]... jArr3) {
        LinkedList<Long> linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (int i = 0; i < jArr2.length; i++) {
            boolean z = true;
            for (long[] jArr4 : jArr3) {
                z &= Arrays.binarySearch(jArr4, jArr2[i]) >= 0;
            }
            if (z) {
                linkedList.add(Long.valueOf(jArr[i]));
                linkedList2.add(Long.valueOf(jArr2[i]));
            }
        }
        double length = jArr.length;
        Double.isNaN(length);
        if (linkedList.size() < length * 0.25d) {
            String str = "" + String.format("%5d - Common:  [", Integer.valueOf(linkedList.size()));
            for (Long l : linkedList) {
                long longValue = l.longValue();
                str = str + String.format("%10d,", Long.valueOf(longValue));
            }
            f23897a.warning(str + "]");
            String str2 = "" + String.format("%5d - In    :  [", Integer.valueOf(jArr.length));
            for (long j2 : jArr) {
                str2 = str2 + String.format("%10d,", Long.valueOf(j2));
            }
            f23897a.warning(str2 + "]");
            f23897a.warning("There are less than 25% of common sync samples in the given track.");
            throw new RuntimeException("There are less than 25% of common sync samples in the given track.");
        }
        double length2 = jArr.length;
        Double.isNaN(length2);
        if (linkedList.size() < length2 * 0.5d) {
            f23897a.fine("There are less than 50% of common sync samples in the given track. This is implausible but I'm ok to continue.");
        } else if (linkedList.size() < jArr.length) {
            f23897a.finest("Common SyncSample positions vs. this tracks SyncSample positions: " + linkedList.size() + " vs. " + jArr.length);
        }
        LinkedList linkedList3 = new LinkedList();
        if (this.f23898b > 0) {
            Iterator it2 = linkedList.iterator();
            Iterator it3 = linkedList2.iterator();
            long j3 = -1;
            long j4 = -1;
            while (it2.hasNext() && it3.hasNext()) {
                long longValue2 = ((Long) it2.next()).longValue();
                long longValue3 = ((Long) it3.next()).longValue();
                if (j4 == j3 || (longValue3 - j4) / j >= this.f23898b) {
                    linkedList3.add(Long.valueOf(longValue2));
                    j4 = longValue3;
                }
                j3 = -1;
            }
        } else {
            linkedList3 = linkedList;
        }
        long[] jArr5 = new long[linkedList3.size()];
        for (int i2 = 0; i2 < jArr5.length; i2++) {
            jArr5[i2] = ((Long) linkedList3.get(i2)).longValue();
        }
        return jArr5;
    }

    /* renamed from: a */
    private static long[] m45904a(AbstractC7259h hVar, C7255d dVar) {
        long[] b = hVar.mo45736b();
        long[] jArr = new long[b.length];
        long b2 = m45902b(dVar, hVar);
        long j = 0;
        int i = 0;
        int i2 = 1;
        while (true) {
            long j2 = i2;
            if (j2 > b[b.length - 1]) {
                return jArr;
            }
            if (j2 == b[i]) {
                i++;
                jArr[i] = j * b2;
            }
            i2++;
            j += hVar.mo45731m()[i2 - 1];
        }
    }

    /* renamed from: b */
    private static long m45902b(C7255d dVar, AbstractC7259h hVar) {
        long j = 1;
        for (AbstractC7259h hVar2 : dVar.m45882a()) {
            if (hVar2.mo45728p().equals(hVar.mo45728p()) && hVar2.mo45729o().m45863b() != hVar.mo45729o().m45863b()) {
                j = C7476k.m45110b(j, hVar2.mo45729o().m45863b());
            }
        }
        return j;
    }
}
