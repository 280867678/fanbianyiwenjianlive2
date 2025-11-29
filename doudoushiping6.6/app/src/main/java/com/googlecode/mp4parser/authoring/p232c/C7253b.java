package com.googlecode.mp4parser.authoring.p232c;

import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7478m;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import com.p117c.p118a.p119a.C3853bf;
import com.p117c.p118a.p119a.p122c.C3865c;
import com.p117c.p118a.p119a.p122c.C3871i;
import com.p117c.p118a.p119a.p122c.C3873k;
import com.p117c.p118a.p119a.p122c.C3874l;
import com.p117c.p118a.p119a.p122c.C3877n;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.googlecode.mp4parser.authoring.c.b */
/* loaded from: classes4.dex */
public class C7253b extends AbstractList<AbstractC7257f> {

    /* renamed from: a */
    AbstractC3905j f23929a;

    /* renamed from: b */
    C3927f[] f23930b;

    /* renamed from: c */
    C3853bf f23931c;

    /* renamed from: d */
    C3871i f23932d;

    /* renamed from: e */
    private SoftReference<AbstractC7257f>[] f23933e;

    /* renamed from: f */
    private List<C3873k> f23934f;

    /* renamed from: h */
    private int[] f23936h;

    /* renamed from: g */
    private Map<C3877n, SoftReference<ByteBuffer>> f23935g = new HashMap();

    /* renamed from: i */
    private int f23937i = -1;

    public C7253b(long j, AbstractC3905j jVar, C3927f... fVarArr) {
        this.f23931c = null;
        this.f23932d = null;
        this.f23929a = jVar;
        this.f23930b = fVarArr;
        for (C3853bf bfVar : C7478m.m45097b(jVar, "moov[0]/trak")) {
            if (bfVar.m57654a().m57635j() == j) {
                this.f23931c = bfVar;
            }
        }
        if (this.f23931c != null) {
            for (C3871i iVar : C7478m.m45097b(jVar, "moov[0]/mvex[0]/trex")) {
                if (iVar.m57572c() == this.f23931c.m57654a().m57635j()) {
                    this.f23932d = iVar;
                }
            }
            this.f23933e = (SoftReference[]) Array.newInstance(SoftReference.class, size());
            m45885a();
            return;
        }
        throw new RuntimeException("This MP4 does not contain track " + j);
    }

    /* renamed from: a */
    private List<C3873k> m45885a() {
        List<C3873k> list = this.f23934f;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (C3865c cVar : this.f23929a.mo45090a(C3865c.class)) {
            for (C3873k kVar : cVar.mo45090a(C3873k.class)) {
                if (kVar.m57562a().m57548m() == this.f23931c.m57654a().m57635j()) {
                    arrayList.add(kVar);
                }
            }
        }
        C3927f[] fVarArr = this.f23930b;
        if (fVarArr != null) {
            for (C3927f fVar : fVarArr) {
                for (C3865c cVar2 : fVar.mo45090a(C3865c.class)) {
                    for (C3873k kVar2 : cVar2.mo45090a(C3873k.class)) {
                        if (kVar2.m57562a().m57548m() == this.f23931c.m57654a().m57635j()) {
                            arrayList.add(kVar2);
                        }
                    }
                }
            }
        }
        this.f23934f = arrayList;
        this.f23936h = new int[this.f23934f.size()];
        int i = 1;
        for (int i2 = 0; i2 < this.f23934f.size(); i2++) {
            this.f23936h[i2] = i;
            i += m45883a(this.f23934f.get(i2));
        }
        return arrayList;
    }

    /* renamed from: a */
    private int m45883a(C3873k kVar) {
        List<AbstractC3879d> c = kVar.mo45220c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            AbstractC3879d dVar = c.get(i2);
            if (dVar instanceof C3877n) {
                i += C7466c.m45137a(((C3877n) dVar).m57498j());
            }
        }
        return i;
    }

    /* renamed from: a */
    public AbstractC7257f get(int i) {
        long j;
        AbstractC7257f fVar;
        SoftReference<AbstractC7257f>[] softReferenceArr = this.f23933e;
        if (!(softReferenceArr[i] == null || (fVar = softReferenceArr[i].get()) == null)) {
            return fVar;
        }
        int i2 = i + 1;
        int length = this.f23936h.length;
        while (true) {
            length--;
            if (i2 - this.f23936h[length] >= 0) {
                break;
            }
        }
        C3873k kVar = this.f23934f.get(length);
        int i3 = i2 - this.f23936h[length];
        C3865c cVar = (C3865c) kVar.mo44138e();
        int i4 = 0;
        for (AbstractC3879d dVar : kVar.mo45220c()) {
            if (dVar instanceof C3877n) {
                C3877n nVar = (C3877n) dVar;
                int i5 = i3 - i4;
                if (nVar.m57504c().size() < i5) {
                    i4 += nVar.m57504c().size();
                } else {
                    List<C3877n.C3878a> c = nVar.m57504c();
                    C3874l a = kVar.m57562a();
                    boolean m = nVar.m57495m();
                    boolean k = a.m57550k();
                    long j2 = 0;
                    if (m) {
                        j = 0;
                    } else if (k) {
                        j = a.m57544q();
                    } else {
                        C3871i iVar = this.f23932d;
                        if (iVar != null) {
                            j = iVar.m57567k();
                        } else {
                            throw new RuntimeException("File doesn't contain trex box but track fragments aren't fully self contained. Cannot determine sample size.");
                        }
                    }
                    SoftReference<ByteBuffer> softReference = this.f23935g.get(nVar);
                    final ByteBuffer byteBuffer = softReference != null ? softReference.get() : null;
                    if (byteBuffer == null) {
                        AbstractC3905j jVar = cVar;
                        if (a.m57556c()) {
                            j2 = 0 + a.m57547n();
                            jVar = cVar.mo44138e();
                        }
                        if (nVar.m57497k()) {
                            j2 += nVar.m57491q();
                        }
                        int i6 = 0;
                        for (C3877n.C3878a aVar : c) {
                            i6 = (int) (m ? i6 + aVar.m57482b() : i6 + j);
                        }
                        try {
                            ByteBuffer a2 = jVar.mo45226a(j2, i6);
                            this.f23935g.put(nVar, new SoftReference<>(a2));
                            byteBuffer = a2;
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    final int i7 = 0;
                    for (int i8 = 0; i8 < i5; i8++) {
                        i7 = (int) (m ? i7 + c.get(i8).m57482b() : i7 + j);
                    }
                    final long b = m ? c.get(i5).m57482b() : j;
                    AbstractC7257f fVar2 = new AbstractC7257f() { // from class: com.googlecode.mp4parser.authoring.c.b.1
                        @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                        /* renamed from: a */
                        public void mo45516a(WritableByteChannel writableByteChannel) throws IOException {
                            writableByteChannel.write(mo45515b());
                        }

                        @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                        /* renamed from: a */
                        public long mo45517a() {
                            return b;
                        }

                        @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                        /* renamed from: b */
                        public ByteBuffer mo45515b() {
                            return (ByteBuffer) ((ByteBuffer) byteBuffer.position(i7)).slice().limit(C7466c.m45137a(b));
                        }
                    };
                    this.f23933e[i] = new SoftReference<>(fVar2);
                    return fVar2;
                }
            }
        }
        throw new RuntimeException("Couldn't find sample in the traf I was looking");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        int i = this.f23937i;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (C3865c cVar : this.f23929a.mo45090a(C3865c.class)) {
            for (C3873k kVar : cVar.mo45090a(C3873k.class)) {
                if (kVar.m57562a().m57548m() == this.f23931c.m57654a().m57635j()) {
                    i2 = (int) (i2 + ((C3877n) kVar.mo45090a(C3877n.class).get(0)).m57498j());
                }
            }
        }
        int i3 = i2;
        for (C3927f fVar : this.f23930b) {
            for (C3865c cVar2 : fVar.mo45090a(C3865c.class)) {
                for (C3873k kVar2 : cVar2.mo45090a(C3873k.class)) {
                    if (kVar2.m57562a().m57548m() == this.f23931c.m57654a().m57635j()) {
                        i3 = (int) (i3 + ((C3877n) kVar2.mo45090a(C3877n.class).get(0)).m57498j());
                    }
                }
            }
        }
        this.f23937i = i3;
        return i3;
    }
}
