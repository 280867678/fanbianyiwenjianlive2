package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.C7316a;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.tencent.ugc.TXRecordCommon;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.b */
/* loaded from: classes4.dex */
public class C7277b extends AbstractC7234a {

    /* renamed from: d */
    static int[][][][] f24189d = (int[][][][]) Array.newInstance(int.class, 19, 2, 3, 2);

    /* renamed from: e */
    private final AbstractC7461e f24190e;

    /* renamed from: f */
    private List<AbstractC7257f> f24191f;

    /* renamed from: g */
    private long[] f24192g;

    /* renamed from: h */
    private C7260i f24193h;

    /* renamed from: i */
    private C3833as f24194i;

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

    public C7277b(AbstractC7461e eVar) throws IOException {
        this(eVar, "eng");
    }

    public C7277b(AbstractC7461e eVar, String str) throws IOException {
        super(eVar.toString());
        this.f24193h = new C7260i();
        this.f24190e = eVar;
        this.f24193h.m45865a(str);
        this.f24191f = m45807j();
        this.f24194i = new C3833as();
        C3885c i = m45808i();
        this.f24194i.mo45225a((AbstractC3879d) i);
        this.f24193h.m45859b(new Date());
        this.f24193h.m45864a(new Date());
        this.f24193h.m45865a(str);
        this.f24193h.m45867a(i.m57450i());
        this.f24193h.m45869a(1.0f);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24190e.close();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24191f;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24194i;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public synchronized long[] mo45731m() {
        return this.f24192g;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24193h;
    }

    /* renamed from: i */
    private C3885c m45808i() throws IOException {
        int i;
        C7396c cVar = new C7396c(this.f24191f.get(0).mo45515b());
        if (cVar.m45403a(16) == 2935) {
            cVar.m45403a(16);
            int a = cVar.m45403a(2);
            if (a == 0) {
                i = TXRecordCommon.AUDIO_SAMPLERATE_48000;
            } else if (a == 1) {
                i = TXRecordCommon.AUDIO_SAMPLERATE_44100;
            } else if (a == 2) {
                i = TXRecordCommon.AUDIO_SAMPLERATE_32000;
            } else {
                throw new RuntimeException("Unsupported Sample Rate");
            }
            int a2 = cVar.m45403a(6);
            int a3 = cVar.m45403a(5);
            int a4 = cVar.m45403a(3);
            int a5 = cVar.m45403a(3);
            if (a3 != 16) {
                if (a3 == 9) {
                    i /= 2;
                } else if (!(a3 == 8 || a3 == 6)) {
                    throw new RuntimeException("Unsupported bsid");
                }
                if (a5 != 1 && (a5 & 1) == 1) {
                    cVar.m45403a(2);
                }
                if ((a5 & 4) != 0) {
                    cVar.m45403a(2);
                }
                if (a5 == 2) {
                    cVar.m45403a(2);
                }
                switch (a5) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        int a6 = cVar.m45403a(1);
                        C3885c cVar2 = new C3885c(C3885c.f11431h);
                        cVar2.m57462b(2);
                        cVar2.m57466a(i);
                        cVar2.mo45626a(1);
                        cVar2.m57460c(16);
                        C7316a aVar = new C7316a();
                        aVar.m45718d(a5);
                        aVar.m45716f(a2 >> 1);
                        aVar.m45721b(a3);
                        aVar.m45719c(a4);
                        aVar.m45723a(a);
                        aVar.m45717e(a6);
                        aVar.m45715g(0);
                        cVar2.mo45225a(aVar);
                        return cVar2;
                    default:
                        throw new RuntimeException("Unsupported acmod");
                }
            } else {
                throw new RuntimeException("You cannot read E-AC-3 track with AC3TrackImpl.class - user EC3TrackImpl.class");
            }
        } else {
            throw new RuntimeException("Stream doesn't seem to be AC3");
        }
    }

    /* renamed from: a */
    private int m45809a(int i, int i2) {
        int i3 = i >>> 1;
        int i4 = i & 1;
        if (i3 <= 18 && i4 <= 1 && i2 <= 2) {
            return f24189d[i3][i4][i2][1] * 2;
        }
        throw new RuntimeException("Cannot determine framesize of current sample");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.googlecode.mp4parser.authoring.tracks.b$a */
    /* loaded from: classes4.dex */
    public class C7278a implements AbstractC7257f {

        /* renamed from: b */
        private final long f24196b;

        /* renamed from: c */
        private final long f24197c;

        /* renamed from: d */
        private final AbstractC7461e f24198d;

        public C7278a(long j, long j2, AbstractC7461e eVar) {
            this.f24196b = j;
            this.f24197c = j2;
            this.f24198d = eVar;
        }

        @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
        /* renamed from: a */
        public void mo45516a(WritableByteChannel writableByteChannel) throws IOException {
            this.f24198d.mo45079a(this.f24196b, this.f24197c, writableByteChannel);
        }

        @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
        /* renamed from: a */
        public long mo45517a() {
            return this.f24197c;
        }

        @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
        /* renamed from: b */
        public ByteBuffer mo45515b() {
            try {
                return this.f24198d.mo45080a(this.f24196b, this.f24197c);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: j */
    private List<AbstractC7257f> m45807j() throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(5);
        ArrayList arrayList = new ArrayList();
        while (-1 != this.f24190e.mo45078a(allocate)) {
            long a = m45809a(allocate.get(4) & 63, allocate.get(4) >> 6);
            arrayList.add(new C7278a(this.f24190e.mo45077b() - 5, a, this.f24190e));
            AbstractC7461e eVar = this.f24190e;
            eVar.mo45081a((eVar.mo45077b() - 5) + a);
            allocate.rewind();
        }
        this.f24192g = new long[arrayList.size()];
        Arrays.fill(this.f24192g, 1536L);
        return arrayList;
    }

    static {
        int[][][][] iArr = f24189d;
        iArr[0][0][0][0] = 32;
        iArr[0][1][0][0] = 32;
        iArr[0][0][0][1] = 64;
        iArr[0][1][0][1] = 64;
        iArr[1][0][0][0] = 40;
        iArr[1][1][0][0] = 40;
        iArr[1][0][0][1] = 80;
        iArr[1][1][0][1] = 80;
        iArr[2][0][0][0] = 48;
        iArr[2][1][0][0] = 48;
        iArr[2][0][0][1] = 96;
        iArr[2][1][0][1] = 96;
        iArr[3][0][0][0] = 56;
        iArr[3][1][0][0] = 56;
        iArr[3][0][0][1] = 112;
        iArr[3][1][0][1] = 112;
        iArr[4][0][0][0] = 64;
        iArr[4][1][0][0] = 64;
        iArr[4][0][0][1] = 128;
        iArr[4][1][0][1] = 128;
        iArr[5][0][0][0] = 80;
        iArr[5][1][0][0] = 80;
        iArr[5][0][0][1] = 160;
        iArr[5][1][0][1] = 160;
        iArr[6][0][0][0] = 96;
        iArr[6][1][0][0] = 96;
        iArr[6][0][0][1] = 192;
        iArr[6][1][0][1] = 192;
        iArr[7][0][0][0] = 112;
        iArr[7][1][0][0] = 112;
        iArr[7][0][0][1] = 224;
        iArr[7][1][0][1] = 224;
        iArr[8][0][0][0] = 128;
        iArr[8][1][0][0] = 128;
        iArr[8][0][0][1] = 256;
        iArr[8][1][0][1] = 256;
        iArr[9][0][0][0] = 160;
        iArr[9][1][0][0] = 160;
        iArr[9][0][0][1] = 320;
        iArr[9][1][0][1] = 320;
        iArr[10][0][0][0] = 192;
        iArr[10][1][0][0] = 192;
        iArr[10][0][0][1] = 384;
        iArr[10][1][0][1] = 384;
        iArr[11][0][0][0] = 224;
        iArr[11][1][0][0] = 224;
        iArr[11][0][0][1] = 448;
        iArr[11][1][0][1] = 448;
        iArr[12][0][0][0] = 256;
        iArr[12][1][0][0] = 256;
        iArr[12][0][0][1] = 512;
        iArr[12][1][0][1] = 512;
        iArr[13][0][0][0] = 320;
        iArr[13][1][0][0] = 320;
        iArr[13][0][0][1] = 640;
        iArr[13][1][0][1] = 640;
        iArr[14][0][0][0] = 384;
        iArr[14][1][0][0] = 384;
        iArr[14][0][0][1] = 768;
        iArr[14][1][0][1] = 768;
        iArr[15][0][0][0] = 448;
        iArr[15][1][0][0] = 448;
        iArr[15][0][0][1] = 896;
        iArr[15][1][0][1] = 896;
        iArr[16][0][0][0] = 512;
        iArr[16][1][0][0] = 512;
        iArr[16][0][0][1] = 1024;
        iArr[16][1][0][1] = 1024;
        iArr[17][0][0][0] = 576;
        iArr[17][1][0][0] = 576;
        iArr[17][0][0][1] = 1152;
        iArr[17][1][0][1] = 1152;
        iArr[18][0][0][0] = 640;
        iArr[18][1][0][0] = 640;
        iArr[18][0][0][1] = 1280;
        iArr[18][1][0][1] = 1280;
        iArr[0][0][1][0] = 32;
        iArr[0][1][1][0] = 32;
        iArr[0][0][1][1] = 69;
        iArr[0][1][1][1] = 70;
        iArr[1][0][1][0] = 40;
        iArr[1][1][1][0] = 40;
        iArr[1][0][1][1] = 87;
        iArr[1][1][1][1] = 88;
        iArr[2][0][1][0] = 48;
        iArr[2][1][1][0] = 48;
        iArr[2][0][1][1] = 104;
        iArr[2][1][1][1] = 105;
        iArr[3][0][1][0] = 56;
        iArr[3][1][1][0] = 56;
        iArr[3][0][1][1] = 121;
        iArr[3][1][1][1] = 122;
        iArr[4][0][1][0] = 64;
        iArr[4][1][1][0] = 64;
        iArr[4][0][1][1] = 139;
        iArr[4][1][1][1] = 140;
        iArr[5][0][1][0] = 80;
        iArr[5][1][1][0] = 80;
        iArr[5][0][1][1] = 174;
        iArr[5][1][1][1] = 175;
        iArr[6][0][1][0] = 96;
        iArr[6][1][1][0] = 96;
        iArr[6][0][1][1] = 208;
        iArr[6][1][1][1] = 209;
        iArr[7][0][1][0] = 112;
        iArr[7][1][1][0] = 112;
        iArr[7][0][1][1] = 243;
        iArr[7][1][1][1] = 244;
        iArr[8][0][1][0] = 128;
        iArr[8][1][1][0] = 128;
        iArr[8][0][1][1] = 278;
        iArr[8][1][1][1] = 279;
        iArr[9][0][1][0] = 160;
        iArr[9][1][1][0] = 160;
        iArr[9][0][1][1] = 348;
        iArr[9][1][1][1] = 349;
        iArr[10][0][1][0] = 192;
        iArr[10][1][1][0] = 192;
        iArr[10][0][1][1] = 417;
        iArr[10][1][1][1] = 418;
        iArr[11][0][1][0] = 224;
        iArr[11][1][1][0] = 224;
        iArr[11][0][1][1] = 487;
        iArr[11][1][1][1] = 488;
        iArr[12][0][1][0] = 256;
        iArr[12][1][1][0] = 256;
        iArr[12][0][1][1] = 557;
        iArr[12][1][1][1] = 558;
        iArr[13][0][1][0] = 320;
        iArr[13][1][1][0] = 320;
        iArr[13][0][1][1] = 696;
        iArr[13][1][1][1] = 697;
        iArr[14][0][1][0] = 384;
        iArr[14][1][1][0] = 384;
        iArr[14][0][1][1] = 835;
        iArr[14][1][1][1] = 836;
        iArr[15][0][1][0] = 448;
        iArr[15][1][1][0] = 448;
        iArr[15][0][1][1] = 975;
        iArr[15][1][1][1] = 975;
        iArr[16][0][1][0] = 512;
        iArr[16][1][1][0] = 512;
        iArr[16][0][1][1] = 1114;
        iArr[16][1][1][1] = 1115;
        iArr[17][0][1][0] = 576;
        iArr[17][1][1][0] = 576;
        iArr[17][0][1][1] = 1253;
        iArr[17][1][1][1] = 1254;
        iArr[18][0][1][0] = 640;
        iArr[18][1][1][0] = 640;
        iArr[18][0][1][1] = 1393;
        iArr[18][1][1][1] = 1394;
        iArr[0][0][2][0] = 32;
        iArr[0][1][2][0] = 32;
        iArr[0][0][2][1] = 96;
        iArr[0][1][2][1] = 96;
        iArr[1][0][2][0] = 40;
        iArr[1][1][2][0] = 40;
        iArr[1][0][2][1] = 120;
        iArr[1][1][2][1] = 120;
        iArr[2][0][2][0] = 48;
        iArr[2][1][2][0] = 48;
        iArr[2][0][2][1] = 144;
        iArr[2][1][2][1] = 144;
        iArr[3][0][2][0] = 56;
        iArr[3][1][2][0] = 56;
        iArr[3][0][2][1] = 168;
        iArr[3][1][2][1] = 168;
        iArr[4][0][2][0] = 64;
        iArr[4][1][2][0] = 64;
        iArr[4][0][2][1] = 192;
        iArr[4][1][2][1] = 192;
        iArr[5][0][2][0] = 80;
        iArr[5][1][2][0] = 80;
        iArr[5][0][2][1] = 240;
        iArr[5][1][2][1] = 240;
        iArr[6][0][2][0] = 96;
        iArr[6][1][2][0] = 96;
        iArr[6][0][2][1] = 288;
        iArr[6][1][2][1] = 288;
        iArr[7][0][2][0] = 112;
        iArr[7][1][2][0] = 112;
        iArr[7][0][2][1] = 336;
        iArr[7][1][2][1] = 336;
        iArr[8][0][2][0] = 128;
        iArr[8][1][2][0] = 128;
        iArr[8][0][2][1] = 384;
        iArr[8][1][2][1] = 384;
        iArr[9][0][2][0] = 160;
        iArr[9][1][2][0] = 160;
        iArr[9][0][2][1] = 480;
        iArr[9][1][2][1] = 480;
        iArr[10][0][2][0] = 192;
        iArr[10][1][2][0] = 192;
        iArr[10][0][2][1] = 576;
        iArr[10][1][2][1] = 576;
        iArr[11][0][2][0] = 224;
        iArr[11][1][2][0] = 224;
        iArr[11][0][2][1] = 672;
        iArr[11][1][2][1] = 672;
        iArr[12][0][2][0] = 256;
        iArr[12][1][2][0] = 256;
        iArr[12][0][2][1] = 768;
        iArr[12][1][2][1] = 768;
        iArr[13][0][2][0] = 320;
        iArr[13][1][2][0] = 320;
        iArr[13][0][2][1] = 960;
        iArr[13][1][2][1] = 960;
        iArr[14][0][2][0] = 384;
        iArr[14][1][2][0] = 384;
        iArr[14][0][2][1] = 1152;
        iArr[14][1][2][1] = 1152;
        iArr[15][0][2][0] = 448;
        iArr[15][1][2][0] = 448;
        iArr[15][0][2][1] = 1344;
        iArr[15][1][2][1] = 1344;
        iArr[16][0][2][0] = 512;
        iArr[16][1][2][0] = 512;
        iArr[16][0][2][1] = 1536;
        iArr[16][1][2][1] = 1536;
        iArr[17][0][2][0] = 576;
        iArr[17][1][2][0] = 576;
        iArr[17][0][2][1] = 1728;
        iArr[17][1][2][1] = 1728;
        iArr[18][0][2][0] = 640;
        iArr[18][1][2][0] = 640;
        iArr[18][0][2][1] = 1920;
        iArr[18][1][2][1] = 1920;
    }
}
