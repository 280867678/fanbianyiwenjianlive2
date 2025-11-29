package com.googlecode.mp4parser.authoring;

import com.google.android.exoplayer2.C6011c;
import com.googlecode.mp4parser.C7315b;
import com.googlecode.mp4parser.authoring.tracks.AbstractC7290h;
import com.googlecode.mp4parser.p254f.C7478m;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3895f;
import com.p117c.p118a.p119a.AbstractC3905j;
import com.p117c.p118a.p119a.C3820ah;
import com.p117c.p118a.p119a.C3839ax;
import com.p117c.p118a.p119a.C3853bf;
import com.p117c.p118a.p119a.p122c.C3863a;
import com.p117c.p118a.p119a.p122c.C3865c;
import com.p117c.p118a.p119a.p122c.C3873k;
import com.p117c.p118a.p119a.p122c.C3877n;
import com.p137d.p138a.p139a.C4323b;
import com.p137d.p138a.p139a.C4324c;
import com.p137d.p142b.p143a.C4342a;
import com.p137d.p142b.p143a.C4359c;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* renamed from: com.googlecode.mp4parser.authoring.b */
/* loaded from: classes4.dex */
public class C7247b extends C7256e implements AbstractC7290h {

    /* renamed from: d */
    static final /* synthetic */ boolean f23903d = !C7247b.class.desiredAssertionStatus();

    /* renamed from: g */
    private List<C4342a> f23904g;

    /* renamed from: h */
    private UUID f23905h;

    @Override // com.googlecode.mp4parser.authoring.tracks.AbstractC7290h
    /* renamed from: j */
    public boolean mo45787j() {
        return false;
    }

    public C7247b(String str, C3853bf bfVar, C3927f... fVarArr) throws IOException {
        super(str, bfVar, fVarArr);
        long j;
        int i;
        long j2;
        long j3;
        AbstractC3905j jVar;
        int i2;
        C3839ax axVar = (C3839ax) C7478m.m45101a((C7315b) bfVar, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schm[0]");
        if (f23903d || (axVar != null && (axVar.m57699c().equals(C6011c.f17752bd) || axVar.m57699c().equals(C6011c.f17753be)))) {
            this.f23904g = new ArrayList();
            long j4 = bfVar.m57654a().m57635j();
            if (bfVar.mo44138e().mo45090a(C3863a.class).size() > 0) {
                Iterator it2 = ((AbstractC3879d) bfVar.mo44138e()).mo44138e().mo45090a(C3865c.class).iterator();
                while (it2.hasNext()) {
                    C3865c cVar = (C3865c) it2.next();
                    Iterator it3 = cVar.mo45090a(C3873k.class).iterator();
                    while (it3.hasNext()) {
                        C3873k kVar = (C3873k) it3.next();
                        if (kVar.m57562a().m57548m() == j4) {
                            C4359c cVar2 = (C4359c) C7478m.m45101a((C7315b) bfVar, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schi[0]/tenc[0]");
                            this.f23905h = cVar2.m45563j();
                            if (kVar.m57562a().m57556c()) {
                                jVar = ((AbstractC3879d) bfVar.mo44138e()).mo44138e();
                                j3 = kVar.m57562a().m57547n();
                            } else {
                                jVar = cVar;
                                j3 = 0;
                            }
                            C7248a c = new C7248a(kVar).m45894c();
                            C4323b b = c.m45896b();
                            C4324c a = c.m45898a();
                            if (f23903d || b != null) {
                                long[] j5 = b.m56226j();
                                if (!f23903d) {
                                    j2 = j4;
                                    if (j5.length != kVar.mo45090a(C3877n.class).size()) {
                                        throw new AssertionError();
                                    }
                                } else {
                                    j2 = j4;
                                }
                                if (f23903d || a != null) {
                                    List a2 = kVar.mo45090a(C3877n.class);
                                    int i3 = 0;
                                    int i4 = 0;
                                    while (i3 < j5.length) {
                                        int size = ((C3877n) a2.get(i3)).m57504c().size();
                                        long j6 = j5[i3];
                                        a2 = a2;
                                        it2 = it2;
                                        int i5 = i4;
                                        cVar = cVar;
                                        it3 = it3;
                                        long j7 = 0;
                                        while (true) {
                                            i2 = i4 + size;
                                            if (i5 >= i2) {
                                                break;
                                            }
                                            j5 = j5;
                                            i4 = i4;
                                            j7 += a.m56221c(i5);
                                            i5++;
                                        }
                                        j5 = j5;
                                        ByteBuffer a3 = jVar.mo45226a(j3 + j6, j7);
                                        for (int i6 = i4; i6 < i2; i6++) {
                                            short c2 = a.m56221c(i6);
                                            List<C4342a> list = this.f23904g;
                                            int i7 = cVar2.m45564i();
                                            cVar2 = cVar2;
                                            list.add(m45899a(i7, a3, c2));
                                        }
                                        i3++;
                                        i4 = i2;
                                    }
                                } else {
                                    throw new AssertionError();
                                }
                            } else {
                                throw new AssertionError();
                            }
                        } else {
                            j2 = j4;
                        }
                        it2 = it2;
                        cVar = cVar;
                        it3 = it3;
                        j4 = j2;
                    }
                }
                return;
            }
            C4359c cVar3 = (C4359c) C7478m.m45101a((C7315b) bfVar, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schi[0]/tenc[0]");
            this.f23905h = cVar3.m45563j();
            AbstractC3895f fVar = (AbstractC3895f) C7478m.m45101a((C7315b) bfVar, "mdia[0]/minf[0]/stbl[0]/stco[0]");
            long[] c3 = bfVar.m57653b().m57716d().m57708c((fVar == null ? (AbstractC3895f) C7478m.m45101a((C7315b) bfVar, "mdia[0]/minf[0]/stbl[0]/co64[0]") : fVar).mo57393a().length);
            C7248a c4 = new C7248a((AbstractC3905j) C7478m.m45101a((C7315b) bfVar, "mdia[0]/minf[0]/stbl[0]")).m45894c();
            C4323b bVar = c4.f23910e;
            C4324c cVar4 = c4.f23909d;
            AbstractC3905j e = ((C3820ah) bfVar.mo44138e()).mo44138e();
            if (bVar.m56226j().length == 1) {
                long j8 = bVar.m56226j()[0];
                if (cVar4.m56217j() > 0) {
                    i = (cVar4.m56215l() * cVar4.m56217j()) + 0;
                } else {
                    int i8 = 0;
                    for (int i9 = 0; i9 < cVar4.m56215l(); i9++) {
                        i8 += cVar4.m56216k()[i9];
                    }
                    i = i8;
                }
                ByteBuffer a4 = e.mo45226a(j8, i);
                for (int i10 = 0; i10 < cVar4.m56215l(); i10++) {
                    this.f23904g.add(m45899a(cVar3.m45564i(), a4, cVar4.m56221c(i10)));
                }
            } else if (bVar.m56226j().length == c3.length) {
                int i11 = 0;
                for (int i12 = 0; i12 < c3.length; i12++) {
                    long j9 = bVar.m56226j()[i12];
                    if (cVar4.m56217j() > 0) {
                        j = (cVar4.m56215l() * c3[i12]) + 0;
                    } else {
                        j = 0;
                        for (int i13 = 0; i13 < c3[i12]; i13++) {
                            j += cVar4.m56221c(i11 + i13);
                        }
                    }
                    ByteBuffer a5 = e.mo45226a(j9, j);
                    for (int i14 = 0; i14 < c3[i12]; i14++) {
                        this.f23904g.add(m45899a(cVar3.m45564i(), a5, cVar4.m56221c(i11 + i14)));
                    }
                    i11 = (int) (i11 + c3[i12]);
                }
            } else {
                throw new RuntimeException("Number of saio offsets must be either 1 or number of chunks");
            }
        } else {
            throw new AssertionError("Track must be CENC (cenc or cbc1) encrypted");
        }
    }

    /* renamed from: a */
    private C4342a m45899a(int i, ByteBuffer byteBuffer, long j) {
        C4342a aVar = new C4342a();
        if (j > 0) {
            aVar.f12744a = new byte[i];
            byteBuffer.get(aVar.f12744a);
            if (j > i) {
                aVar.f12745b = new C4342a.AbstractC4353j[C3928g.m57278d(byteBuffer)];
                for (int i2 = 0; i2 < aVar.f12745b.length; i2++) {
                    aVar.f12745b[i2] = aVar.m56032a(C3928g.m57278d(byteBuffer), C3928g.m57280b(byteBuffer));
                }
            }
        }
        return aVar;
    }

    @Override // com.googlecode.mp4parser.authoring.tracks.AbstractC7290h
    /* renamed from: i */
    public UUID mo45788i() {
        return this.f23905h;
    }

    @Override // com.googlecode.mp4parser.authoring.tracks.AbstractC7290h
    /* renamed from: k */
    public List<C4342a> mo45786k() {
        return this.f23904g;
    }

    public String toString() {
        return "CencMp4TrackImpl{handler='" + mo45728p() + "'}";
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: f */
    public String mo45740f() {
        return "enc(" + super.mo45740f() + ")";
    }

    /* renamed from: com.googlecode.mp4parser.authoring.b$a */
    /* loaded from: classes4.dex */
    private class C7248a {

        /* renamed from: a */
        static final /* synthetic */ boolean f23906a = !C7247b.class.desiredAssertionStatus();

        /* renamed from: c */
        private AbstractC3905j f23908c;

        /* renamed from: d */
        private C4324c f23909d;

        /* renamed from: e */
        private C4323b f23910e;

        public C7248a(AbstractC3905j jVar) {
            this.f23908c = jVar;
        }

        /* renamed from: a */
        public C4324c m45898a() {
            return this.f23909d;
        }

        /* renamed from: b */
        public C4323b m45896b() {
            return this.f23910e;
        }

        /* renamed from: c */
        public C7248a m45894c() {
            List a = this.f23908c.mo45090a(C4324c.class);
            List a2 = this.f23908c.mo45090a(C4323b.class);
            if (f23906a || a.size() == a2.size()) {
                this.f23909d = null;
                this.f23910e = null;
                for (int i = 0; i < a.size(); i++) {
                    if (!(this.f23909d == null && ((C4324c) a.get(i)).m56222c() == null) && !C6011c.f17752bd.equals(((C4324c) a.get(i)).m56222c())) {
                        C4324c cVar = this.f23909d;
                        if (cVar == null || cVar.m56222c() != null || !C6011c.f17752bd.equals(((C4324c) a.get(i)).m56222c())) {
                            throw new RuntimeException("Are there two cenc labeled saiz?");
                        }
                        this.f23909d = (C4324c) a.get(i);
                    } else {
                        this.f23909d = (C4324c) a.get(i);
                    }
                    if (!(this.f23910e == null && ((C4323b) a2.get(i)).m56228c() == null) && !C6011c.f17752bd.equals(((C4323b) a2.get(i)).m56228c())) {
                        C4323b bVar = this.f23910e;
                        if (bVar == null || bVar.m56228c() != null || !C6011c.f17752bd.equals(((C4323b) a2.get(i)).m56228c())) {
                            throw new RuntimeException("Are there two cenc labeled saio?");
                        }
                        this.f23910e = (C4323b) a2.get(i);
                    } else {
                        this.f23910e = (C4323b) a2.get(i);
                    }
                }
                return this;
            }
            throw new AssertionError();
        }
    }
}
