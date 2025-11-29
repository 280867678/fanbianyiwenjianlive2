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
import java.util.List;
import java.util.Map;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.n */
/* loaded from: classes4.dex */
public class C7298n implements AbstractC7259h {

    /* renamed from: a */
    AbstractC7259h f24308a;

    /* renamed from: b */
    private int f24309b;

    public C7298n(AbstractC7259h hVar, int i) {
        this.f24308a = hVar;
        this.f24309b = i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24308a.close();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24308a.mo45730n();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        long[] jArr = new long[this.f24308a.mo45731m().length];
        for (int i = 0; i < this.f24308a.mo45731m().length; i++) {
            jArr[i] = this.f24308a.mo45731m()[i] / this.f24309b;
        }
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return m45759i();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        return this.f24308a.mo45736b();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return this.f24308a.mo45735c();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        C7260i iVar = (C7260i) this.f24308a.mo45729o().clone();
        iVar.m45867a(this.f24308a.mo45729o().m45863b() / this.f24309b);
        return iVar;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return this.f24308a.mo45728p();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24308a.mo45732l();
    }

    /* renamed from: i */
    List<C3903i.C3904a> m45759i() {
        List<C3903i.C3904a> a = this.f24308a.mo45737a();
        if (a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(a.size());
        for (C3903i.C3904a aVar : a) {
            arrayList.add(new C3903i.C3904a(aVar.m57344a(), aVar.m57342b() / this.f24309b));
        }
        return arrayList;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return this.f24308a.mo45734d();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: e */
    public long mo45741e() {
        long j = 0;
        for (long j2 : mo45731m()) {
            j += j2;
        }
        return j;
    }

    public String toString() {
        return "MultiplyTimeScaleTrack{source=" + this.f24308a + '}';
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: f */
    public String mo45740f() {
        return "timscale(" + this.f24308a.mo45740f() + ")";
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: g */
    public List<C7250c> mo45739g() {
        return this.f24308a.mo45739g();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: h */
    public Map<AbstractC7412b, long[]> mo45738h() {
        return this.f24308a.mo45738h();
    }
}
