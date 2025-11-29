package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.tracks.AbstractC7282c;
import com.googlecode.mp4parser.p249d.p250a.C7448e;
import com.googlecode.mp4parser.p249d.p250a.C7452h;
import com.googlecode.mp4parser.p249d.p251b.C7457b;
import com.googlecode.mp4parser.p254f.C7479n;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.p124e.C3893h;
import com.p137d.p138a.p140b.C4325a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* loaded from: classes4.dex */
public class H264TrackImpl extends AbstractC7282c {

    /* renamed from: v */
    private static final Logger f23971v = Logger.getLogger(H264TrackImpl.class.getName());

    /* renamed from: A */
    private int f23972A;

    /* renamed from: B */
    private C7264c f23973B;

    /* renamed from: C */
    private boolean f23974C;

    /* renamed from: D */
    private String f23975D;

    /* renamed from: j */
    Map<Integer, byte[]> f23976j;

    /* renamed from: k */
    Map<Integer, C7452h> f23977k;

    /* renamed from: l */
    Map<Integer, byte[]> f23978l;

    /* renamed from: m */
    Map<Integer, C7448e> f23979m;

    /* renamed from: n */
    C3833as f23980n;

    /* renamed from: o */
    C7452h f23981o;

    /* renamed from: p */
    C7448e f23982p;

    /* renamed from: q */
    C7452h f23983q;

    /* renamed from: r */
    C7448e f23984r;

    /* renamed from: s */
    C7479n<Integer, byte[]> f23985s;

    /* renamed from: t */
    C7479n<Integer, byte[]> f23986t;

    /* renamed from: u */
    int f23987u;

    /* renamed from: w */
    private List<AbstractC7257f> f23988w;

    /* renamed from: x */
    private int f23989x;

    /* renamed from: y */
    private int f23990y;

    /* renamed from: z */
    private long f23991z;

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: p */
    public String mo45728p() {
        return "vide";
    }

    public H264TrackImpl(AbstractC7461e eVar, String str, long j, int i) throws IOException {
        super(eVar);
        this.f23976j = new HashMap();
        this.f23977k = new HashMap();
        this.f23978l = new HashMap();
        this.f23979m = new HashMap();
        this.f23981o = null;
        this.f23982p = null;
        this.f23983q = null;
        this.f23984r = null;
        this.f23985s = new C7479n<>();
        this.f23986t = new C7479n<>();
        this.f23987u = 0;
        this.f23974C = true;
        this.f23975D = "eng";
        this.f23975D = str;
        this.f23991z = j;
        this.f23972A = i;
        if (j > 0 && i > 0) {
            this.f23974C = false;
        }
        m45849b(new AbstractC7282c.C7283a(eVar));
    }

    public H264TrackImpl(AbstractC7461e eVar, String str) throws IOException {
        this(eVar, str, -1L, -1);
    }

    public H264TrackImpl(AbstractC7461e eVar) throws IOException {
        this(eVar, "eng");
    }

    /* renamed from: b */
    private void m45849b(AbstractC7282c.C7283a aVar) throws IOException {
        this.f23988w = new LinkedList();
        if (!m45846c(aVar)) {
            throw new IOException();
        } else if (m45843j()) {
            this.f23980n = new C3833as();
            C3893h hVar = new C3893h(C3893h.f11477d);
            hVar.mo45626a(1);
            hVar.m57399e(24);
            hVar.m57400d(1);
            hVar.m57408a(72.0d);
            hVar.m57405b(72.0d);
            hVar.m57404b(this.f23989x);
            hVar.m57402c(this.f23990y);
            hVar.m57403b("AVC Coding");
            C4325a aVar2 = new C4325a();
            aVar2.m56212a(new ArrayList(this.f23976j.values()));
            aVar2.m56208b(new ArrayList(this.f23978l.values()));
            aVar2.m56204d(this.f23981o.f24882y);
            aVar2.m56209b(this.f23981o.f24874q);
            aVar2.m56201g(this.f23981o.f24871n);
            aVar2.m56200h(this.f23981o.f24872o);
            aVar2.m56202f(this.f23981o.f24866i.m45209a());
            aVar2.m56213a(1);
            aVar2.m56203e(3);
            int i = 0;
            int i2 = (this.f23981o.f24876s ? 128 : 0) + (this.f23981o.f24877t ? 64 : 0) + (this.f23981o.f24878u ? 32 : 0) + (this.f23981o.f24879v ? 16 : 0);
            if (this.f23981o.f24880w) {
                i = 8;
            }
            aVar2.m56206c(i2 + i + ((int) (this.f23981o.f24875r & 3)));
            hVar.mo45225a(aVar2);
            this.f23980n.mo45225a((AbstractC3879d) hVar);
            this.f24213i_.m45859b(new Date());
            this.f24213i_.m45864a(new Date());
            this.f24213i_.m45865a(this.f23975D);
            this.f24213i_.m45867a(this.f23991z);
            this.f24213i_.m45870a(this.f23989x);
            this.f24213i_.m45862b(this.f23990y);
        } else {
            throw new IOException();
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f23980n;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f23988w;
    }

    /* renamed from: j */
    private boolean m45843j() {
        int i;
        this.f23989x = (this.f23981o.f24870m + 1) * 16;
        int i2 = this.f23981o.f24848F ? 1 : 2;
        this.f23990y = (this.f23981o.f24869l + 1) * 16 * i2;
        if (this.f23981o.f24849G) {
            int i3 = 0;
            if (!this.f23981o.f24843A) {
                i3 = this.f23981o.f24866i.m45209a();
            }
            if (i3 != 0) {
                i = this.f23981o.f24866i.m45207b();
                i2 *= this.f23981o.f24866i.m45206c();
            } else {
                i = 1;
            }
            this.f23989x -= i * (this.f23981o.f24850H + this.f23981o.f24851I);
            this.f23990y -= i2 * (this.f23981o.f24852J + this.f23981o.f24853K);
        }
        return true;
    }

    /* renamed from: c */
    private boolean m45846c(AbstractC7282c.C7283a aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        C7262a aVar2 = null;
        while (true) {
            ByteBuffer a = m45805a(aVar);
            if (a != null) {
                byte b = a.get(0);
                int i = (b >> 5) & 3;
                int i2 = b & 31;
                switch (i2) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        C7262a aVar3 = new C7262a(a, i, i2);
                        if (aVar2 != null) {
                            if (aVar2.m45841a(aVar3)) {
                                m45847b(arrayList);
                            }
                            arrayList.add((ByteBuffer) a.rewind());
                            break;
                        }
                        aVar2 = aVar3;
                        arrayList.add((ByteBuffer) a.rewind());
                    case 6:
                        if (aVar2 != null) {
                            m45847b(arrayList);
                            aVar2 = null;
                        }
                        this.f23973B = new C7264c(m45804a(new C7263b(a)), this.f23983q);
                        arrayList.add(a);
                        break;
                    case 7:
                        if (aVar2 != null) {
                            m45847b(arrayList);
                            aVar2 = null;
                        }
                        m45845c((ByteBuffer) a.rewind());
                        break;
                    case 8:
                        if (aVar2 != null) {
                            m45847b(arrayList);
                            aVar2 = null;
                        }
                        m45848b((ByteBuffer) a.rewind());
                        break;
                    case 9:
                        if (aVar2 != null) {
                            m45847b(arrayList);
                            aVar2 = null;
                        }
                        arrayList.add(a);
                        break;
                    case 10:
                    case 11:
                        break;
                    case 12:
                    default:
                        System.err.println("Unknown NAL unit type: " + i2);
                        break;
                    case 13:
                        throw new RuntimeException("Sequence parameter set extension is not yet handled. Needs TLC.");
                }
            }
        }
        m45847b(arrayList);
        this.f24209e_ = new long[this.f23988w.size()];
        Arrays.fill(this.f24209e_, this.f23972A);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.googlecode.mp4parser.authoring.tracks.H264TrackImpl$a */
    /* loaded from: classes4.dex */
    public class C7262a {

        /* renamed from: a */
        int f24010a;

        /* renamed from: b */
        int f24011b;

        /* renamed from: c */
        boolean f24012c;

        /* renamed from: d */
        boolean f24013d;

        /* renamed from: e */
        int f24014e;

        /* renamed from: f */
        int f24015f;

        /* renamed from: g */
        int f24016g;

        /* renamed from: h */
        int f24017h;

        /* renamed from: i */
        int f24018i;

        /* renamed from: j */
        int f24019j;

        /* renamed from: k */
        boolean f24020k;

        /* renamed from: l */
        int f24021l;

        public C7262a(ByteBuffer byteBuffer, int i, int i2) {
            SliceHeader sliceHeader = new SliceHeader(AbstractC7282c.m45804a(new C7263b(byteBuffer)), H264TrackImpl.this.f23977k, H264TrackImpl.this.f23979m, i2 == 5);
            this.f24010a = sliceHeader.f23996e;
            this.f24011b = sliceHeader.f23994c;
            this.f24012c = sliceHeader.f23997f;
            this.f24013d = sliceHeader.f23998g;
            this.f24014e = i;
            this.f24015f = H264TrackImpl.this.f23977k.get(Integer.valueOf(H264TrackImpl.this.f23979m.get(Integer.valueOf(sliceHeader.f23994c)).f24817f)).f24858a;
            this.f24016g = sliceHeader.f24001j;
            this.f24017h = sliceHeader.f24000i;
            this.f24018i = sliceHeader.f24002k;
            this.f24019j = sliceHeader.f24003l;
            this.f24021l = sliceHeader.f23999h;
        }

        /* renamed from: a */
        boolean m45841a(C7262a aVar) {
            boolean z;
            boolean z2;
            boolean z3;
            if (aVar.f24010a != this.f24010a || aVar.f24011b != this.f24011b || (z = aVar.f24012c) != this.f24012c) {
                return true;
            }
            if ((z && aVar.f24013d != this.f24013d) || aVar.f24014e != this.f24014e) {
                return true;
            }
            if (aVar.f24015f == 0 && this.f24015f == 0 && (aVar.f24017h != this.f24017h || aVar.f24016g != this.f24016g)) {
                return true;
            }
            if ((aVar.f24015f != 1 || this.f24015f != 1 || (aVar.f24018i == this.f24018i && aVar.f24019j == this.f24019j)) && (z2 = aVar.f24020k) == (z3 = this.f24020k)) {
                return z2 && z3 && aVar.f24021l != this.f24021l;
            }
            return true;
        }
    }

    /* renamed from: b */
    private void m45847b(List<ByteBuffer> list) throws IOException {
        int i = 0;
        boolean z = false;
        for (ByteBuffer byteBuffer : list) {
            if ((byteBuffer.get(0) & 31) == 5) {
                z = true;
            }
        }
        int i2 = z ? 38 : 22;
        if (new SliceHeader(m45804a(new C7263b(list.get(list.size() - 1))), this.f23977k, this.f23979m, z).f23993b == SliceHeader.SliceType.B) {
            i2 += 4;
        }
        AbstractC7257f a = m45802a(list);
        list.clear();
        C7264c cVar = this.f23973B;
        if (cVar == null || cVar.f24038n == 0) {
            this.f23987u = 0;
        }
        C7264c cVar2 = this.f23973B;
        if (cVar2 == null || !cVar2.f24030f) {
            C7264c cVar3 = this.f23973B;
            if (cVar3 != null && cVar3.f24027c) {
                i = this.f23973B.f24029e / 2;
            }
        } else {
            i = this.f23973B.f24038n - this.f23987u;
        }
        this.f24210f_.add(new C3903i.C3904a(1, i * this.f23972A));
        this.f24211g_.add(new C3831ar.C3832a(i2));
        this.f23987u++;
        this.f23988w.add(a);
        if (z) {
            this.f24212h_.add(Integer.valueOf(this.f23988w.size()));
        }
    }

    /* renamed from: b */
    private void m45848b(ByteBuffer byteBuffer) throws IOException {
        C7263b bVar = new C7263b(byteBuffer);
        bVar.read();
        C7448e a = C7448e.m45205a(bVar);
        if (this.f23982p == null) {
            this.f23982p = a;
        }
        this.f23984r = a;
        byte[] a2 = m45803a((ByteBuffer) byteBuffer.rewind());
        byte[] bArr = this.f23978l.get(Integer.valueOf(a.f24816e));
        if (bArr == null || Arrays.equals(bArr, a2)) {
            if (bArr == null) {
                this.f23986t.put(Integer.valueOf(this.f23988w.size()), a2);
            }
            this.f23978l.put(Integer.valueOf(a.f24816e), a2);
            this.f23979m.put(Integer.valueOf(a.f24816e), a);
            return;
        }
        throw new RuntimeException("OMG - I got two SPS with same ID but different settings! (AVC3 is the solution)");
    }

    /* renamed from: c */
    private void m45845c(ByteBuffer byteBuffer) throws IOException {
        InputStream a = m45804a(new C7263b(byteBuffer));
        a.read();
        C7452h a2 = C7452h.m45197a(a);
        if (this.f23981o == null) {
            this.f23981o = a2;
            m45842k();
        }
        this.f23983q = a2;
        byte[] a3 = m45803a((ByteBuffer) byteBuffer.rewind());
        byte[] bArr = this.f23976j.get(Integer.valueOf(a2.f24883z));
        if (bArr == null || Arrays.equals(bArr, a3)) {
            if (bArr != null) {
                this.f23985s.put(Integer.valueOf(this.f23988w.size()), a3);
            }
            this.f23976j.put(Integer.valueOf(a2.f24883z), a3);
            this.f23977k.put(Integer.valueOf(a2.f24883z), a2);
            return;
        }
        throw new RuntimeException("OMG - I got two SPS with same ID but different settings!");
    }

    /* renamed from: k */
    private void m45842k() {
        if (!this.f23974C) {
            return;
        }
        if (this.f23981o.f24855M != null) {
            this.f23991z = this.f23981o.f24855M.f24901r >> 1;
            this.f23972A = this.f23981o.f24855M.f24900q;
            if (this.f23991z == 0 || this.f23972A == 0) {
                PrintStream printStream = System.err;
                printStream.println("Warning: vuiParams contain invalid values: time_scale: " + this.f23991z + " and frame_tick: " + this.f23972A + ". Setting frame rate to 25fps");
                this.f23991z = 90000L;
                this.f23972A = 3600;
                return;
            }
            return;
        }
        System.err.println("Warning: Can't determine frame rate. Guessing 25 fps");
        this.f23991z = 90000L;
        this.f23972A = 3600;
    }

    /* loaded from: classes4.dex */
    public static class SliceHeader {

        /* renamed from: a */
        public int f23992a;

        /* renamed from: b */
        public SliceType f23993b;

        /* renamed from: c */
        public int f23994c;

        /* renamed from: d */
        public int f23995d;

        /* renamed from: e */
        public int f23996e;

        /* renamed from: f */
        public boolean f23997f;

        /* renamed from: g */
        public boolean f23998g;

        /* renamed from: h */
        public int f23999h;

        /* renamed from: i */
        public int f24000i;

        /* renamed from: j */
        public int f24001j;

        /* renamed from: k */
        public int f24002k;

        /* renamed from: l */
        public int f24003l;

        /* loaded from: classes4.dex */
        public enum SliceType {
            P,
            B,
            I,
            SP,
            SI
        }

        public SliceHeader(InputStream inputStream, Map<Integer, C7452h> map, Map<Integer, C7448e> map2, boolean z) {
            this.f23997f = false;
            this.f23998g = false;
            try {
                inputStream.read();
                C7457b bVar = new C7457b(inputStream);
                this.f23992a = bVar.m45176a("SliceHeader: first_mb_in_slice");
                switch (bVar.m45176a("SliceHeader: slice_type")) {
                    case 0:
                    case 5:
                        this.f23993b = SliceType.P;
                        break;
                    case 1:
                    case 6:
                        this.f23993b = SliceType.B;
                        break;
                    case 2:
                    case 7:
                        this.f23993b = SliceType.I;
                        break;
                    case 3:
                    case 8:
                        this.f23993b = SliceType.SP;
                        break;
                    case 4:
                    case 9:
                        this.f23993b = SliceType.SI;
                        break;
                }
                this.f23994c = bVar.m45176a("SliceHeader: pic_parameter_set_id");
                C7448e eVar = map2.get(Integer.valueOf(this.f23994c));
                C7452h hVar = map.get(Integer.valueOf(eVar.f24817f));
                if (hVar.f24843A) {
                    this.f23995d = bVar.m45174b(2, "SliceHeader: colour_plane_id");
                }
                this.f23996e = bVar.m45174b(hVar.f24867j + 4, "SliceHeader: frame_num");
                if (!hVar.f24848F) {
                    this.f23997f = bVar.m45171c("SliceHeader: field_pic_flag");
                    if (this.f23997f) {
                        this.f23998g = bVar.m45171c("SliceHeader: bottom_field_flag");
                    }
                }
                if (z) {
                    this.f23999h = bVar.m45176a("SliceHeader: idr_pic_id");
                }
                if (hVar.f24858a == 0) {
                    this.f24000i = bVar.m45174b(hVar.f24868k + 4, "SliceHeader: pic_order_cnt_lsb");
                    if (eVar.f24818g && !this.f23997f) {
                        this.f24001j = bVar.m45173b("SliceHeader: delta_pic_order_cnt_bottom");
                    }
                }
                if (hVar.f24858a == 1 && !hVar.f24860c) {
                    this.f24002k = bVar.m45173b("delta_pic_order_cnt_0");
                    if (eVar.f24818g && !this.f23997f) {
                        this.f24003l = bVar.m45173b("delta_pic_order_cnt_1");
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        public String toString() {
            return "SliceHeader{first_mb_in_slice=" + this.f23992a + ", slice_type=" + this.f23993b + ", pic_parameter_set_id=" + this.f23994c + ", colour_plane_id=" + this.f23995d + ", frame_num=" + this.f23996e + ", field_pic_flag=" + this.f23997f + ", bottom_field_flag=" + this.f23998g + ", idr_pic_id=" + this.f23999h + ", pic_order_cnt_lsb=" + this.f24000i + ", delta_pic_order_cnt_bottom=" + this.f24001j + '}';
        }
    }

    /* renamed from: com.googlecode.mp4parser.authoring.tracks.H264TrackImpl$b */
    /* loaded from: classes4.dex */
    public class C7263b extends InputStream {

        /* renamed from: b */
        private final ByteBuffer f24024b;

        public C7263b(ByteBuffer byteBuffer) {
            this.f24024b = byteBuffer.duplicate();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (!this.f24024b.hasRemaining()) {
                return -1;
            }
            return this.f24024b.get() & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!this.f24024b.hasRemaining()) {
                return -1;
            }
            int min = Math.min(i2, this.f24024b.remaining());
            this.f24024b.get(bArr, i, min);
            return min;
        }
    }

    /* renamed from: com.googlecode.mp4parser.authoring.tracks.H264TrackImpl$c */
    /* loaded from: classes4.dex */
    public class C7264c {

        /* renamed from: a */
        int f24025a;

        /* renamed from: b */
        int f24026b;

        /* renamed from: c */
        boolean f24027c;

        /* renamed from: d */
        int f24028d;

        /* renamed from: e */
        int f24029e;

        /* renamed from: f */
        boolean f24030f;

        /* renamed from: g */
        int f24031g;

        /* renamed from: h */
        int f24032h;

        /* renamed from: i */
        int f24033i;

        /* renamed from: j */
        int f24034j;

        /* renamed from: k */
        int f24035k;

        /* renamed from: l */
        int f24036l;

        /* renamed from: m */
        int f24037m;

        /* renamed from: n */
        int f24038n;

        /* renamed from: o */
        int f24039o;

        /* renamed from: p */
        int f24040p;

        /* renamed from: q */
        int f24041q;

        /* renamed from: r */
        int f24042r;

        /* renamed from: s */
        int f24043s;

        /* renamed from: t */
        C7452h f24044t;

        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        public C7264c(InputStream inputStream, C7452h hVar) throws IOException {
            int i;
            ?? r1 = 0;
            this.f24025a = 0;
            this.f24026b = 0;
            this.f24044t = hVar;
            inputStream.read();
            int available = inputStream.available();
            int i2 = 0;
            while (i2 < available) {
                int i3 = r1 == true ? 1 : 0;
                int i4 = r1 == true ? 1 : 0;
                this.f24025a = i3;
                this.f24026b = r1;
                int read = inputStream.read();
                while (true) {
                    i2++;
                    if (read == 255) {
                        this.f24025a += read;
                        read = inputStream.read();
                    } else {
                        this.f24025a += read;
                        int read2 = inputStream.read();
                        while (true) {
                            i2++;
                            if (read2 == 255) {
                                this.f24026b += read2;
                                read2 = inputStream.read();
                            } else {
                                this.f24026b += read2;
                                if (available - i2 < this.f24026b) {
                                    i2 = available;
                                } else if (this.f24025a != 1) {
                                    for (int i5 = 0; i5 < this.f24026b; i5++) {
                                        inputStream.read();
                                        i2++;
                                    }
                                } else if (hVar.f24855M == null || (hVar.f24855M.f24905v == null && hVar.f24855M.f24906w == null && !hVar.f24855M.f24904u)) {
                                    for (int i6 = 0; i6 < this.f24026b; i6++) {
                                        inputStream.read();
                                        i2++;
                                    }
                                } else {
                                    byte[] bArr = new byte[this.f24026b];
                                    inputStream.read(bArr);
                                    i2 += this.f24026b;
                                    C7457b bVar = new C7457b(new ByteArrayInputStream(bArr));
                                    if (hVar.f24855M.f24905v == null && hVar.f24855M.f24906w == null) {
                                        this.f24027c = r1;
                                    } else {
                                        this.f24027c = true;
                                        this.f24028d = bVar.m45174b(hVar.f24855M.f24905v.f24809h + 1, "SEI: cpb_removal_delay");
                                        this.f24029e = bVar.m45174b(hVar.f24855M.f24905v.f24810i + 1, "SEI: dpb_removal_delay");
                                    }
                                    if (hVar.f24855M.f24904u) {
                                        this.f24031g = bVar.m45174b(4, "SEI: pic_struct");
                                        switch (this.f24031g) {
                                            case 3:
                                            case 4:
                                            case 7:
                                                i = 2;
                                                break;
                                            case 5:
                                            case 6:
                                            case 8:
                                                i = 3;
                                                break;
                                            default:
                                                i = 1;
                                                break;
                                        }
                                        for (int i7 = 0; i7 < i; i7++) {
                                            this.f24030f = bVar.m45171c("pic_timing SEI: clock_timestamp_flag[" + i7 + "]");
                                            if (this.f24030f) {
                                                this.f24032h = bVar.m45174b(2, "pic_timing SEI: ct_type");
                                                this.f24033i = bVar.m45174b(1, "pic_timing SEI: nuit_field_based_flag");
                                                this.f24034j = bVar.m45174b(5, "pic_timing SEI: counting_type");
                                                this.f24035k = bVar.m45174b(1, "pic_timing SEI: full_timestamp_flag");
                                                this.f24036l = bVar.m45174b(1, "pic_timing SEI: discontinuity_flag");
                                                this.f24037m = bVar.m45174b(1, "pic_timing SEI: cnt_dropped_flag");
                                                this.f24038n = bVar.m45174b(8, "pic_timing SEI: n_frames");
                                                if (this.f24035k == 1) {
                                                    this.f24039o = bVar.m45174b(6, "pic_timing SEI: seconds_value");
                                                    this.f24040p = bVar.m45174b(6, "pic_timing SEI: minutes_value");
                                                    this.f24041q = bVar.m45174b(5, "pic_timing SEI: hours_value");
                                                } else if (bVar.m45171c("pic_timing SEI: seconds_flag")) {
                                                    this.f24039o = bVar.m45174b(6, "pic_timing SEI: seconds_value");
                                                    if (bVar.m45171c("pic_timing SEI: minutes_flag")) {
                                                        this.f24040p = bVar.m45174b(6, "pic_timing SEI: minutes_value");
                                                        if (bVar.m45171c("pic_timing SEI: hours_flag")) {
                                                            this.f24041q = bVar.m45174b(5, "pic_timing SEI: hours_value");
                                                        }
                                                    }
                                                }
                                                if (hVar.f24855M.f24905v != null) {
                                                    this.f24042r = hVar.f24855M.f24905v.f24811j;
                                                } else if (hVar.f24855M.f24906w != null) {
                                                    this.f24042r = hVar.f24855M.f24906w.f24811j;
                                                } else {
                                                    this.f24042r = 24;
                                                }
                                                this.f24043s = bVar.m45174b(24, "pic_timing SEI: time_offset");
                                            }
                                        }
                                    }
                                }
                                H264TrackImpl.f23971v.fine(toString());
                                r1 = 0;
                            }
                        }
                    }
                }
            }
        }

        public String toString() {
            String str = "SEIMessage{payloadType=" + this.f24025a + ", payloadSize=" + this.f24026b;
            if (this.f24025a == 1) {
                if (!(this.f24044t.f24855M.f24905v == null && this.f24044t.f24855M.f24906w == null)) {
                    str = str + ", cpb_removal_delay=" + this.f24028d + ", dpb_removal_delay=" + this.f24029e;
                }
                if (this.f24044t.f24855M.f24904u) {
                    str = str + ", pic_struct=" + this.f24031g;
                    if (this.f24030f) {
                        str = str + ", ct_type=" + this.f24032h + ", nuit_field_based_flag=" + this.f24033i + ", counting_type=" + this.f24034j + ", full_timestamp_flag=" + this.f24035k + ", discontinuity_flag=" + this.f24036l + ", cnt_dropped_flag=" + this.f24037m + ", n_frames=" + this.f24038n + ", seconds_value=" + this.f24039o + ", minutes_value=" + this.f24040p + ", hours_value=" + this.f24041q + ", time_offset_length=" + this.f24042r + ", time_offset=" + this.f24043s;
                    }
                }
            }
            return str + '}';
        }
    }
}
