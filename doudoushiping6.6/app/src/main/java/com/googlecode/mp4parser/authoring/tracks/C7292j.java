package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7250c;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3903i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.j */
/* loaded from: classes4.dex */
public class C7292j implements AbstractC7259h {

    /* renamed from: e */
    private static final Logger f24248e = Logger.getLogger(C7292j.class.getName());

    /* renamed from: a */
    AbstractC7259h f24249a;

    /* renamed from: b */
    List<C3903i.C3904a> f24250b;

    /* renamed from: c */
    long[] f24251c;

    /* renamed from: d */
    long f24252d;

    public C7292j(AbstractC7259h hVar, long j, long[] jArr) {
        this.f24249a = hVar;
        this.f24252d = j;
        double d = j;
        double b = hVar.mo45729o().m45863b();
        Double.isNaN(d);
        Double.isNaN(b);
        double d2 = d / b;
        this.f24250b = m45784a(hVar.mo45737a(), d2);
        this.f24251c = m45783a(hVar.mo45731m(), d2, jArr, m45785a(hVar, jArr, j));
    }

    /* renamed from: a */
    private static long[] m45785a(AbstractC7259h hVar, long[] jArr, long j) {
        long[] jArr2 = new long[jArr.length];
        long j2 = 0;
        int i = 0;
        int i2 = 1;
        while (true) {
            long j3 = i2;
            if (j3 > jArr[jArr.length - 1]) {
                return jArr2;
            }
            if (j3 == jArr[i]) {
                i++;
                jArr2[i] = (j2 * j) / hVar.mo45729o().m45863b();
            }
            j2 += hVar.mo45731m()[i2 - 1];
            i2++;
        }
    }

    /* renamed from: a */
    static List<C3903i.C3904a> m45784a(List<C3903i.C3904a> list, double d) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (C3903i.C3904a aVar : list) {
            int a = aVar.m57344a();
            double b = aVar.m57342b();
            Double.isNaN(b);
            arrayList.add(new C3903i.C3904a(a, (int) Math.round(b * d)));
        }
        return arrayList;
    }

    /* renamed from: a */
    static long[] m45783a(long[] jArr, double d, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[jArr.length];
        long j = 0;
        int i = 1;
        while (i <= jArr.length) {
            int i2 = i - 1;
            double d2 = jArr[i2];
            Double.isNaN(d2);
            long round = Math.round(d2 * d);
            int i3 = i + 1;
            int binarySearch = Arrays.binarySearch(jArr2, i3);
            if (binarySearch >= 0 && jArr3[binarySearch] != j) {
                long j2 = jArr3[binarySearch] - (j + round);
                f24248e.finest(String.format("Sample %d %d / %d - correct by %d", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(jArr3[binarySearch]), Long.valueOf(j2)));
                round += j2;
            }
            j += round;
            jArr4[i2] = round;
            i = i3;
        }
        return jArr4;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24249a.close();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24249a.mo45730n();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return this.f24251c;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return this.f24250b;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        return this.f24249a.mo45736b();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return this.f24249a.mo45735c();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        C7260i iVar = (C7260i) this.f24249a.mo45729o().clone();
        iVar.m45867a(this.f24252d);
        return iVar;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return this.f24249a.mo45728p();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24249a.mo45732l();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return this.f24249a.mo45734d();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: e */
    public long mo45741e() {
        long j = 0;
        for (long j2 : this.f24251c) {
            j += j2;
        }
        return j;
    }

    public String toString() {
        return "ChangeTimeScaleTrack{source=" + this.f24249a + '}';
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: f */
    public String mo45740f() {
        return "timeScale(" + this.f24249a.mo45740f() + ")";
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: g */
    public List<C7250c> mo45739g() {
        return this.f24249a.mo45739g();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: h */
    public Map<AbstractC7412b, long[]> mo45738h() {
        return this.f24249a.mo45738h();
    }
}
