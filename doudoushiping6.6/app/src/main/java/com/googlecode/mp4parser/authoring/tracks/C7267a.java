package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7260i;
import com.googlecode.mp4parser.p235b.p242g.C7410b;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7392a;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7398e;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7401h;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7408o;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.tencent.ugc.TXRecordCommon;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.a */
/* loaded from: classes4.dex */
public class C7267a extends AbstractC7234a {

    /* renamed from: d */
    static Map<Integer, String> f24096d = new HashMap();

    /* renamed from: e */
    public static Map<Integer, Integer> f24097e = new HashMap();

    /* renamed from: f */
    C7260i f24098f;

    /* renamed from: g */
    C3833as f24099g;

    /* renamed from: h */
    long[] f24100h;

    /* renamed from: i */
    C7269a f24101i;

    /* renamed from: j */
    int f24102j;

    /* renamed from: k */
    long f24103k;

    /* renamed from: l */
    long f24104l;

    /* renamed from: m */
    private AbstractC7461e f24105m;

    /* renamed from: n */
    private List<AbstractC7257f> f24106n;

    /* renamed from: o */
    private String f24107o;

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

    static {
        f24096d.put(1, "AAC Main");
        f24096d.put(2, "AAC LC (Low Complexity)");
        f24096d.put(3, "AAC SSR (Scalable Sample Rate)");
        f24096d.put(4, "AAC LTP (Long Term Prediction)");
        f24096d.put(5, "SBR (Spectral Band Replication)");
        f24096d.put(6, "AAC Scalable");
        f24096d.put(7, "TwinVQ");
        f24096d.put(8, "CELP (Code Excited Linear Prediction)");
        f24096d.put(9, "HXVC (Harmonic Vector eXcitation Coding)");
        f24096d.put(10, "Reserved");
        f24096d.put(11, "Reserved");
        f24096d.put(12, "TTSI (Text-To-Speech Interface)");
        f24096d.put(13, "Main Synthesis");
        f24096d.put(14, "Wavetable Synthesis");
        f24096d.put(15, "General MIDI");
        f24096d.put(16, "Algorithmic Synthesis and Audio Effects");
        f24096d.put(17, "ER (Error Resilient) AAC LC");
        f24096d.put(18, "Reserved");
        f24096d.put(19, "ER AAC LTP");
        f24096d.put(20, "ER AAC Scalable");
        f24096d.put(21, "ER TwinVQ");
        f24096d.put(22, "ER BSAC (Bit-Sliced Arithmetic Coding)");
        f24096d.put(23, "ER AAC LD (Low Delay)");
        f24096d.put(24, "ER CELP");
        f24096d.put(25, "ER HVXC");
        f24096d.put(26, "ER HILN (Harmonic and Individual Lines plus Noise)");
        f24096d.put(27, "ER Parametric");
        f24096d.put(28, "SSC (SinuSoidal Coding)");
        f24096d.put(29, "PS (Parametric Stereo)");
        f24096d.put(30, "MPEG Surround");
        f24096d.put(31, "(Escape value)");
        f24096d.put(32, "Layer-1");
        f24096d.put(33, "Layer-2");
        f24096d.put(34, "Layer-3");
        f24096d.put(35, "DST (Direct Stream Transfer)");
        f24096d.put(36, "ALS (Audio Lossless)");
        f24096d.put(37, "SLS (Scalable LosslesS)");
        f24096d.put(38, "SLS non-core");
        f24096d.put(39, "ER AAC ELD (Enhanced Low Delay)");
        f24096d.put(40, "SMR (Symbolic Music Representation) Simple");
        f24096d.put(41, "SMR Main");
        f24096d.put(42, "USAC (Unified Speech and Audio Coding) (no SBR)");
        f24096d.put(43, "SAOC (Spatial Audio Object Coding)");
        f24096d.put(44, "LD MPEG Surround");
        f24096d.put(45, "USAC");
        f24097e.put(96000, 0);
        f24097e.put(88200, 1);
        f24097e.put(Integer.valueOf((int) C17720u.f56317ao), 2);
        f24097e.put(Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_48000), 3);
        f24097e.put(Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_44100), 4);
        f24097e.put(Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_32000), 5);
        f24097e.put(24000, 6);
        f24097e.put(22050, 7);
        f24097e.put(Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_16000), 8);
        f24097e.put(12000, 9);
        f24097e.put(11025, 10);
        f24097e.put(8000, 11);
        f24097e.put(0, 96000);
        f24097e.put(1, 88200);
        f24097e.put(2, Integer.valueOf((int) C17720u.f56317ao));
        f24097e.put(3, Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_48000));
        f24097e.put(4, Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_44100));
        f24097e.put(5, Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_32000));
        f24097e.put(6, 24000);
        f24097e.put(7, 22050);
        f24097e.put(8, Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_16000));
        f24097e.put(9, 12000);
        f24097e.put(10, 11025);
        f24097e.put(11, 8000);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24105m.close();
    }

    public C7267a(AbstractC7461e eVar) throws IOException {
        this(eVar, "eng");
    }

    public C7267a(AbstractC7461e eVar, String str) throws IOException {
        super(eVar.toString());
        double d;
        double d2;
        this.f24098f = new C7260i();
        this.f24107o = "eng";
        this.f24107o = str;
        this.f24105m = eVar;
        this.f24106n = new ArrayList();
        this.f24101i = m45822b(eVar);
        double d3 = this.f24101i.f24116f;
        Double.isNaN(d3);
        double d4 = d3 / 1024.0d;
        double size = this.f24106n.size();
        Double.isNaN(size);
        double d5 = size / d4;
        LinkedList linkedList = new LinkedList();
        Iterator<AbstractC7257f> it2 = this.f24106n.iterator();
        long j = 0;
        while (true) {
            int i = 0;
            if (!it2.hasNext()) {
                break;
            }
            int a = (int) it2.next().mo45517a();
            j += a;
            linkedList.add(Integer.valueOf(a));
            while (linkedList.size() > d4) {
                linkedList.pop();
            }
            if (linkedList.size() == ((int) d4)) {
                Iterator it3 = linkedList.iterator();
                while (it3.hasNext()) {
                    i += ((Integer) it3.next()).intValue();
                }
                double d6 = i;
                Double.isNaN(d6);
                double size2 = linkedList.size();
                Double.isNaN(size2);
                if (((d6 * 8.0d) / size2) * d4 > this.f24103k) {
                    this.f24103k = (int) d2;
                }
            }
        }
        Double.isNaN(j * 8);
        this.f24104l = (int) (d / d5);
        this.f24102j = 1536;
        this.f24099g = new C3833as();
        C3885c cVar = new C3885c(C3885c.f11427d);
        if (this.f24101i.f24117g == 7) {
            cVar.m57462b(8);
        } else {
            cVar.m57462b(this.f24101i.f24117g);
        }
        cVar.m57466a(this.f24101i.f24116f);
        cVar.mo45626a(1);
        cVar.m57460c(16);
        C7410b bVar = new C7410b();
        C7401h hVar = new C7401h();
        hVar.m45370b(0);
        C7408o oVar = new C7408o();
        oVar.m45346a(2);
        hVar.m45373a(oVar);
        C7398e eVar2 = new C7398e();
        eVar2.m45397a(64);
        eVar2.m45393b(5);
        eVar2.m45388d(this.f24102j);
        eVar2.m45396a(this.f24103k);
        eVar2.m45392b(this.f24104l);
        C7392a aVar = new C7392a();
        aVar.m45428a(2);
        aVar.m45424b(this.f24101i.f24111a);
        aVar.m45418d(this.f24101i.f24117g);
        eVar2.m45395a(aVar);
        hVar.m45374a(eVar2);
        ByteBuffer b = hVar.m45371b();
        bVar.m45342a(hVar);
        bVar.m45432c(b);
        cVar.mo45225a(bVar);
        this.f24099g.mo45225a((AbstractC3879d) cVar);
        this.f24098f.m45859b(new Date());
        this.f24098f.m45864a(new Date());
        this.f24098f.m45865a(str);
        this.f24098f.m45869a(1.0f);
        this.f24098f.m45867a(this.f24101i.f24116f);
        this.f24100h = new long[this.f24106n.size()];
        Arrays.fill(this.f24100h, 1024L);
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: n */
    public C3833as mo45730n() {
        return this.f24099g;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return this.f24100h;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24098f;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: l */
    public List<AbstractC7257f> mo45732l() {
        return this.f24106n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.googlecode.mp4parser.authoring.tracks.a$a */
    /* loaded from: classes4.dex */
    public class C7269a {

        /* renamed from: a */
        int f24111a;

        /* renamed from: b */
        int f24112b;

        /* renamed from: c */
        int f24113c;

        /* renamed from: d */
        int f24114d;

        /* renamed from: e */
        int f24115e;

        /* renamed from: f */
        int f24116f;

        /* renamed from: g */
        int f24117g;

        /* renamed from: h */
        int f24118h;

        /* renamed from: i */
        int f24119i;

        /* renamed from: j */
        int f24120j;

        /* renamed from: k */
        int f24121k;

        /* renamed from: l */
        int f24122l;

        /* renamed from: m */
        int f24123m;

        /* renamed from: n */
        int f24124n;

        C7269a() {
        }

        /* renamed from: a */
        int m45821a() {
            return (this.f24114d == 0 ? 2 : 0) + 7;
        }
    }

    /* renamed from: a */
    private C7269a m45823a(AbstractC7461e eVar) throws IOException {
        C7269a aVar = new C7269a();
        ByteBuffer allocate = ByteBuffer.allocate(7);
        while (allocate.position() < 7) {
            if (eVar.mo45078a(allocate) == -1) {
                return null;
            }
        }
        C7396c cVar = new C7396c((ByteBuffer) allocate.rewind());
        if (cVar.m45403a(12) == 4095) {
            aVar.f24112b = cVar.m45403a(1);
            aVar.f24113c = cVar.m45403a(2);
            aVar.f24114d = cVar.m45403a(1);
            aVar.f24115e = cVar.m45403a(2) + 1;
            aVar.f24111a = cVar.m45403a(4);
            aVar.f24116f = f24097e.get(Integer.valueOf(aVar.f24111a)).intValue();
            cVar.m45403a(1);
            aVar.f24117g = cVar.m45403a(3);
            aVar.f24118h = cVar.m45403a(1);
            aVar.f24119i = cVar.m45403a(1);
            aVar.f24120j = cVar.m45403a(1);
            aVar.f24121k = cVar.m45403a(1);
            aVar.f24122l = cVar.m45403a(13);
            aVar.f24123m = cVar.m45403a(11);
            aVar.f24124n = cVar.m45403a(2) + 1;
            if (aVar.f24124n == 1) {
                if (aVar.f24114d == 0) {
                    eVar.mo45078a(ByteBuffer.allocate(2));
                }
                return aVar;
            }
            throw new IOException("This muxer can only work with 1 AAC frame per ADTS frame");
        }
        throw new IOException("Expected Start Word 0xfff");
    }

    /* renamed from: b */
    private C7269a m45822b(AbstractC7461e eVar) throws IOException {
        C7269a aVar = null;
        while (true) {
            C7269a a = m45823a(eVar);
            if (a == null) {
                return aVar;
            }
            if (aVar == null) {
                aVar = a;
            }
            final long b = eVar.mo45077b();
            final long a2 = a.f24122l - a.m45821a();
            this.f24106n.add(new AbstractC7257f() { // from class: com.googlecode.mp4parser.authoring.tracks.a.1
                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: a */
                public void mo45516a(WritableByteChannel writableByteChannel) throws IOException {
                    C7267a.this.f24105m.mo45079a(b, a2, writableByteChannel);
                }

                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: a */
                public long mo45517a() {
                    return a2;
                }

                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: b */
                public ByteBuffer mo45515b() {
                    try {
                        return C7267a.this.f24105m.mo45080a(b, a2);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
            eVar.mo45081a((eVar.mo45077b() + a.f24122l) - a.m45821a());
        }
    }

    public String toString() {
        return "AACTrackImpl{sampleRate=" + this.f24101i.f24116f + ", channelconfig=" + this.f24101i.f24117g + '}';
    }
}
