package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.C7378e;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.tencent.ugc.TXRecordCommon;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.o */
/* loaded from: classes4.dex */
public class C7299o extends AbstractC7234a {

    /* renamed from: f */
    private static final long f24310f = 20;

    /* renamed from: e */
    C3833as f24312e;

    /* renamed from: g */
    private final AbstractC7461e f24313g;

    /* renamed from: h */
    private int f24314h;

    /* renamed from: i */
    private int f24315i;

    /* renamed from: k */
    private List<AbstractC7257f> f24317k;

    /* renamed from: l */
    private long[] f24318l;

    /* renamed from: d */
    C7260i f24311d = new C7260i();

    /* renamed from: j */
    private List<C7301a> f24316j = new LinkedList();

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return "soun";
    }

    public C7299o(AbstractC7461e eVar) throws IOException {
        super(eVar.toString());
        this.f24313g = eVar;
        boolean z = false;
        while (!z) {
            C7301a i = m45756i();
            if (i != null) {
                for (C7301a aVar : this.f24316j) {
                    if (i.f24325e != 1 && aVar.f24322b == i.f24322b) {
                        z = true;
                    }
                }
                if (!z) {
                    this.f24316j.add(i);
                }
            } else {
                throw new IOException();
            }
        }
        if (this.f24316j.size() != 0) {
            int i2 = this.f24316j.get(0).f24324d;
            this.f24312e = new C3833as();
            C3885c cVar = new C3885c(C3885c.f11432i);
            cVar.m57462b(2);
            long j = i2;
            cVar.m57466a(j);
            cVar.mo45626a(1);
            cVar.m57460c(16);
            C7378e eVar2 = new C7378e();
            int[] iArr = new int[this.f24316j.size()];
            int[] iArr2 = new int[this.f24316j.size()];
            for (C7301a aVar2 : this.f24316j) {
                if (aVar2.f24325e == 1) {
                    int i3 = aVar2.f24322b;
                    iArr[i3] = iArr[i3] + 1;
                    iArr2[aVar2.f24322b] = ((aVar2.f24326f >> 5) & 255) | ((aVar2.f24326f >> 6) & 256);
                }
            }
            for (C7301a aVar3 : this.f24316j) {
                if (aVar3.f24325e != 1) {
                    C7378e.C7379a aVar4 = new C7378e.C7379a();
                    aVar4.f24524g = aVar3.f24524g;
                    aVar4.f24525h = aVar3.f24525h;
                    aVar4.f24526i = aVar3.f24526i;
                    aVar4.f24527j = aVar3.f24527j;
                    aVar4.f24528k = aVar3.f24528k;
                    aVar4.f24529l = 0;
                    aVar4.f24530m = iArr[aVar3.f24322b];
                    aVar4.f24531n = iArr2[aVar3.f24322b];
                    aVar4.f24532o = 0;
                    eVar2.m45512a(aVar4);
                }
                this.f24314h += aVar3.f24323c;
                this.f24315i += aVar3.f24321a;
            }
            eVar2.m45513a(this.f24314h / 1000);
            cVar.mo45225a(eVar2);
            this.f24312e.mo45225a((AbstractC3879d) cVar);
            this.f24311d.m45859b(new Date());
            this.f24311d.m45864a(new Date());
            this.f24311d.m45867a(j);
            this.f24311d.m45869a(1.0f);
            eVar.mo45081a(0L);
            this.f24317k = m45755j();
            this.f24318l = new long[this.f24317k.size()];
            Arrays.fill(this.f24318l, 1536L);
            return;
        }
        throw new IOException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24313g.close();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24317k;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24312e;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return this.f24318l;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24311d;
    }

    /* renamed from: i */
    private C7301a m45756i() throws IOException {
        int i;
        long b = this.f24313g.mo45077b();
        ByteBuffer allocate = ByteBuffer.allocate(200);
        this.f24313g.mo45078a(allocate);
        allocate.rewind();
        C7396c cVar = new C7396c(allocate);
        if (cVar.m45403a(16) != 2935) {
            return null;
        }
        C7301a aVar = new C7301a();
        aVar.f24325e = cVar.m45403a(2);
        aVar.f24322b = cVar.m45403a(3);
        aVar.f24321a = (cVar.m45403a(11) + 1) * 2;
        aVar.f24524g = cVar.m45403a(2);
        int i2 = -1;
        if (aVar.f24524g == 3) {
            i2 = cVar.m45403a(2);
            i = 3;
        } else {
            i = cVar.m45403a(2);
        }
        int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? 0 : 6 : 3 : 2 : 1;
        aVar.f24321a *= 6 / i3;
        aVar.f24527j = cVar.m45403a(3);
        aVar.f24528k = cVar.m45403a(1);
        aVar.f24525h = cVar.m45403a(5);
        cVar.m45403a(5);
        if (1 == cVar.m45403a(1)) {
            cVar.m45403a(8);
        }
        if (aVar.f24527j == 0) {
            cVar.m45403a(5);
            if (1 == cVar.m45403a(1)) {
                cVar.m45403a(8);
            }
        }
        if (1 == aVar.f24325e && 1 == cVar.m45403a(1)) {
            aVar.f24326f = cVar.m45403a(16);
        }
        if (1 == cVar.m45403a(1)) {
            if (aVar.f24527j > 2) {
                cVar.m45403a(2);
            }
            if (1 == (aVar.f24527j & 1) && aVar.f24527j > 2) {
                cVar.m45403a(3);
                cVar.m45403a(3);
            }
            if ((aVar.f24527j & 4) > 0) {
                cVar.m45403a(3);
                cVar.m45403a(3);
            }
            if (1 == aVar.f24528k && 1 == cVar.m45403a(1)) {
                cVar.m45403a(5);
            }
            if (aVar.f24325e == 0) {
                if (1 == cVar.m45403a(1)) {
                    cVar.m45403a(6);
                }
                if (aVar.f24527j == 0 && 1 == cVar.m45403a(1)) {
                    cVar.m45403a(6);
                }
                if (1 == cVar.m45403a(1)) {
                    cVar.m45403a(6);
                }
                int a = cVar.m45403a(2);
                if (1 == a) {
                    cVar.m45403a(5);
                } else if (2 == a) {
                    cVar.m45403a(12);
                } else if (3 == a) {
                    int a2 = cVar.m45403a(5);
                    if (1 == cVar.m45403a(1)) {
                        cVar.m45403a(5);
                        if (1 == cVar.m45403a(1)) {
                            cVar.m45403a(4);
                        }
                        if (1 == cVar.m45403a(1)) {
                            cVar.m45403a(4);
                        }
                        if (1 == cVar.m45403a(1)) {
                            cVar.m45403a(4);
                        }
                        if (1 == cVar.m45403a(1)) {
                            cVar.m45403a(4);
                        }
                        if (1 == cVar.m45403a(1)) {
                            cVar.m45403a(4);
                        }
                        if (1 == cVar.m45403a(1)) {
                            cVar.m45403a(4);
                        }
                        if (1 == cVar.m45403a(1)) {
                            cVar.m45403a(4);
                        }
                        if (1 == cVar.m45403a(1)) {
                            if (1 == cVar.m45403a(1)) {
                                cVar.m45403a(4);
                            }
                            if (1 == cVar.m45403a(1)) {
                                cVar.m45403a(4);
                            }
                        }
                    }
                    if (1 == cVar.m45403a(1)) {
                        cVar.m45403a(5);
                        if (1 == cVar.m45403a(1)) {
                            cVar.m45403a(7);
                            if (1 == cVar.m45403a(1)) {
                                cVar.m45403a(8);
                            }
                        }
                    }
                    for (int i4 = 0; i4 < a2 + 2; i4++) {
                        cVar.m45403a(8);
                    }
                    cVar.m45401c();
                }
                if (aVar.f24527j < 2) {
                    if (1 == cVar.m45403a(1)) {
                        cVar.m45403a(14);
                    }
                    if (aVar.f24527j == 0 && 1 == cVar.m45403a(1)) {
                        cVar.m45403a(14);
                    }
                    if (1 == cVar.m45403a(1)) {
                        if (i == 0) {
                            cVar.m45403a(5);
                        } else {
                            for (int i5 = 0; i5 < i3; i5++) {
                                if (1 == cVar.m45403a(1)) {
                                    cVar.m45403a(5);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (1 == cVar.m45403a(1)) {
            aVar.f24526i = cVar.m45403a(3);
        }
        int i6 = aVar.f24524g;
        if (i6 == 0) {
            aVar.f24324d = TXRecordCommon.AUDIO_SAMPLERATE_48000;
        } else if (i6 == 1) {
            aVar.f24324d = TXRecordCommon.AUDIO_SAMPLERATE_44100;
        } else if (i6 == 2) {
            aVar.f24324d = TXRecordCommon.AUDIO_SAMPLERATE_32000;
        } else if (i6 == 3) {
            if (i2 == 0) {
                aVar.f24324d = 24000;
            } else if (i2 == 1) {
                aVar.f24324d = 22050;
            } else if (i2 == 2) {
                aVar.f24324d = TXRecordCommon.AUDIO_SAMPLERATE_16000;
            } else if (i2 == 3) {
                aVar.f24324d = 0;
            }
        }
        if (aVar.f24324d == 0) {
            return null;
        }
        double d = aVar.f24324d;
        Double.isNaN(d);
        double d2 = aVar.f24321a;
        Double.isNaN(d2);
        aVar.f24323c = (int) ((d / 1536.0d) * d2 * 8.0d);
        this.f24313g.mo45081a(b + aVar.f24321a);
        return aVar;
    }

    /* renamed from: j */
    private List<AbstractC7257f> m45755j() throws IOException {
        int a = C7466c.m45137a((this.f24313g.mo45082a() - this.f24313g.mo45077b()) / this.f24315i);
        ArrayList arrayList = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            final int i2 = this.f24315i * i;
            arrayList.add(new AbstractC7257f() { // from class: com.googlecode.mp4parser.authoring.tracks.o.1
                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: a */
                public void mo45516a(WritableByteChannel writableByteChannel) throws IOException {
                    C7299o.this.f24313g.mo45079a(i2, C7299o.this.f24315i, writableByteChannel);
                }

                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: a */
                public long mo45517a() {
                    return C7299o.this.f24315i;
                }

                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: b */
                public ByteBuffer mo45515b() {
                    try {
                        return C7299o.this.f24313g.mo45080a(i2, C7299o.this.f24315i);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
        return arrayList;
    }

    /* renamed from: com.googlecode.mp4parser.authoring.tracks.o$a */
    /* loaded from: classes4.dex */
    public static class C7301a extends C7378e.C7379a {

        /* renamed from: a */
        public int f24321a;

        /* renamed from: b */
        public int f24322b;

        /* renamed from: c */
        public int f24323c;

        /* renamed from: d */
        public int f24324d;

        /* renamed from: e */
        public int f24325e;

        /* renamed from: f */
        public int f24326f;

        @Override // com.googlecode.mp4parser.p235b.C7378e.C7379a
        public String toString() {
            return "BitStreamInfo{frameSize=" + this.f24321a + ", substreamid=" + this.f24322b + ", bitrate=" + this.f24323c + ", samplerate=" + this.f24324d + ", strmtyp=" + this.f24325e + ", chanmap=" + this.f24326f + '}';
        }
    }

    public String toString() {
        return "EC3TrackImpl{bitrate=" + this.f24314h + ", bitStreamInfos=" + this.f24316j + '}';
    }
}
