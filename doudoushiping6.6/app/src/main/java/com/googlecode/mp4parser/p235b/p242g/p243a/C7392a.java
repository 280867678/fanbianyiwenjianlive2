package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.p117c.p118a.C3926e;
import com.p117c.p118a.C3930i;
import com.tencent.ugc.TXRecordCommon;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@AbstractC7400g(m45378a = {5}, m45377b = 64)
/* renamed from: com.googlecode.mp4parser.b.g.a.a */
/* loaded from: classes4.dex */
public class C7392a extends AbstractC7395b {

    /* renamed from: c */
    public static Map<Integer, Integer> f24580c = new HashMap();

    /* renamed from: d */
    public static Map<Integer, String> f24581d = new HashMap();

    /* renamed from: A */
    public boolean f24582A;

    /* renamed from: B */
    public boolean f24583B;

    /* renamed from: C */
    public boolean f24584C;

    /* renamed from: D */
    public int f24585D;

    /* renamed from: E */
    public boolean f24586E;

    /* renamed from: F */
    public int f24587F;

    /* renamed from: G */
    public int f24588G;

    /* renamed from: H */
    public int f24589H;

    /* renamed from: I */
    public int f24590I;

    /* renamed from: J */
    public int f24591J;

    /* renamed from: K */
    public int f24592K;

    /* renamed from: L */
    public int f24593L;

    /* renamed from: M */
    public int f24594M;

    /* renamed from: N */
    public int f24595N;

    /* renamed from: O */
    public int f24596O;

    /* renamed from: P */
    public int f24597P;

    /* renamed from: Q */
    public int f24598Q;

    /* renamed from: R */
    public int f24599R;

    /* renamed from: S */
    public int f24600S;

    /* renamed from: T */
    public boolean f24601T;

    /* renamed from: a */
    byte[] f24602a;

    /* renamed from: b */
    public C7393a f24603b;

    /* renamed from: e */
    public int f24604e;

    /* renamed from: f */
    public int f24605f;

    /* renamed from: g */
    public int f24606g;

    /* renamed from: h */
    public int f24607h;

    /* renamed from: i */
    public int f24608i;

    /* renamed from: j */
    public boolean f24609j;

    /* renamed from: k */
    public boolean f24610k;

    /* renamed from: l */
    public int f24611l;

    /* renamed from: m */
    public int f24612m;

    /* renamed from: n */
    public int f24613n;

    /* renamed from: o */
    public int f24614o;

    /* renamed from: p */
    public int f24615p;

    /* renamed from: q */
    public int f24616q;

    /* renamed from: r */
    public int f24617r;

    /* renamed from: s */
    public int f24618s;

    /* renamed from: t */
    public int f24619t;

    /* renamed from: u */
    public int f24620u;

    /* renamed from: v */
    public int f24621v;

    /* renamed from: w */
    public int f24622w;

    /* renamed from: x */
    public int f24623x;

    /* renamed from: y */
    public int f24624y;

    /* renamed from: z */
    public int f24625z;

    /* renamed from: l */
    private int m45411l() {
        return 0;
    }

    static {
        f24580c.put(0, 96000);
        f24580c.put(1, 88200);
        f24580c.put(2, Integer.valueOf((int) C17720u.f56317ao));
        f24580c.put(3, Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_48000));
        f24580c.put(4, Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_44100));
        f24580c.put(5, Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_32000));
        f24580c.put(6, 24000);
        f24580c.put(7, 22050);
        f24580c.put(8, Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_16000));
        f24580c.put(9, 12000);
        f24580c.put(10, 11025);
        f24580c.put(11, 8000);
        f24581d.put(1, "AAC main");
        f24581d.put(2, "AAC LC");
        f24581d.put(3, "AAC SSR");
        f24581d.put(4, "AAC LTP");
        f24581d.put(5, "SBR");
        f24581d.put(6, "AAC Scalable");
        f24581d.put(7, "TwinVQ");
        f24581d.put(8, "CELP");
        f24581d.put(9, "HVXC");
        f24581d.put(10, "(reserved)");
        f24581d.put(11, "(reserved)");
        f24581d.put(12, "TTSI");
        f24581d.put(13, "Main synthetic");
        f24581d.put(14, "Wavetable synthesis");
        f24581d.put(15, "General MIDI");
        f24581d.put(16, "Algorithmic Synthesis and Audio FX");
        f24581d.put(17, "ER AAC LC");
        f24581d.put(18, "(reserved)");
        f24581d.put(19, "ER AAC LTP");
        f24581d.put(20, "ER AAC Scalable");
        f24581d.put(21, "ER TwinVQ");
        f24581d.put(22, "ER BSAC");
        f24581d.put(23, "ER AAC LD");
        f24581d.put(24, "ER CELP");
        f24581d.put(25, "ER HVXC");
        f24581d.put(26, "ER HILN");
        f24581d.put(27, "ER Parametric");
        f24581d.put(28, "SSC");
        f24581d.put(29, "PS");
        f24581d.put(30, "MPEG Surround");
        f24581d.put(31, "(escape)");
        f24581d.put(32, "Layer-1");
        f24581d.put(33, "Layer-2");
        f24581d.put(34, "Layer-3");
        f24581d.put(35, "DST");
        f24581d.put(36, "ALS");
        f24581d.put(37, "SLS");
        f24581d.put(38, "SLS non-core");
        f24581d.put(39, "ER AAC ELD");
        f24581d.put(40, "SMR Simple");
        f24581d.put(41, "SMR Main");
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    /* renamed from: a */
    public void mo45343a(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(this.f24652V);
        byteBuffer.position(byteBuffer.position() + this.f24652V);
        this.f24602a = new byte[this.f24652V];
        slice.get(this.f24602a);
        slice.rewind();
        C7396c cVar = new C7396c(slice);
        this.f24604e = m45426a(cVar);
        this.f24605f = cVar.m45403a(4);
        if (this.f24605f == 15) {
            this.f24606g = cVar.m45403a(24);
        }
        this.f24607h = cVar.m45403a(4);
        int i = this.f24604e;
        if (i == 5 || i == 29) {
            this.f24608i = 5;
            this.f24609j = true;
            if (this.f24604e == 29) {
                this.f24610k = true;
            }
            this.f24611l = cVar.m45403a(4);
            if (this.f24611l == 15) {
                this.f24612m = cVar.m45403a(24);
            }
            this.f24604e = m45426a(cVar);
            if (this.f24604e == 22) {
                this.f24613n = cVar.m45403a(4);
            }
        } else {
            this.f24608i = 0;
        }
        int i2 = this.f24604e;
        switch (i2) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                m45427a(this.f24605f, this.f24607h, i2, cVar);
                break;
            case 8:
                throw new UnsupportedOperationException("can't parse CelpSpecificConfig yet");
            case 9:
                throw new UnsupportedOperationException("can't parse HvxcSpecificConfig yet");
            case 12:
                throw new UnsupportedOperationException("can't parse TTSSpecificConfig yet");
            case 13:
            case 14:
            case 15:
            case 16:
                throw new UnsupportedOperationException("can't parse StructuredAudioSpecificConfig yet");
            case 24:
                throw new UnsupportedOperationException("can't parse ErrorResilientCelpSpecificConfig yet");
            case 25:
                throw new UnsupportedOperationException("can't parse ErrorResilientHvxcSpecificConfig yet");
            case 26:
            case 27:
                m45423b(this.f24605f, this.f24607h, i2, cVar);
                break;
            case 28:
                throw new UnsupportedOperationException("can't parse SSCSpecificConfig yet");
            case 30:
                this.f24614o = cVar.m45403a(1);
                throw new UnsupportedOperationException("can't parse SpatialSpecificConfig yet");
            case 32:
            case 33:
            case 34:
                throw new UnsupportedOperationException("can't parse MPEG_1_2_SpecificConfig yet");
            case 35:
                throw new UnsupportedOperationException("can't parse DSTSpecificConfig yet");
            case 36:
                this.f24615p = cVar.m45403a(5);
                throw new UnsupportedOperationException("can't parse ALSSpecificConfig yet");
            case 37:
            case 38:
                throw new UnsupportedOperationException("can't parse SLSSpecificConfig yet");
            case 39:
                this.f24603b = new C7393a(this.f24607h, cVar);
                break;
            case 40:
            case 41:
                throw new UnsupportedOperationException("can't parse SymbolicMusicSpecificConfig yet");
        }
        int i3 = this.f24604e;
        if (!(i3 == 17 || i3 == 39)) {
            switch (i3) {
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    if (this.f24608i != 5 && cVar.m45400d() >= 16) {
                        this.f24618s = cVar.m45403a(11);
                        if (this.f24618s == 695) {
                            this.f24608i = m45426a(cVar);
                            if (this.f24608i == 5) {
                                this.f24609j = cVar.m45404a();
                                if (this.f24609j) {
                                    this.f24611l = cVar.m45403a(4);
                                    if (this.f24611l == 15) {
                                        this.f24612m = cVar.m45403a(24);
                                    }
                                    if (cVar.m45400d() >= 12) {
                                        this.f24618s = cVar.m45403a(11);
                                        if (this.f24618s == 1352) {
                                            this.f24610k = cVar.m45404a();
                                        }
                                    }
                                }
                            }
                            if (this.f24608i == 22) {
                                this.f24609j = cVar.m45404a();
                                if (this.f24609j) {
                                    this.f24611l = cVar.m45403a(4);
                                    if (this.f24611l == 15) {
                                        this.f24612m = cVar.m45403a(24);
                                    }
                                }
                                this.f24613n = cVar.m45403a(4);
                                return;
                            }
                            return;
                        }
                        return;
                    }
            }
        }
        this.f24616q = cVar.m45403a(2);
        int i4 = this.f24616q;
        if (i4 == 2 || i4 == 3) {
            throw new UnsupportedOperationException("can't parse ErrorProtectionSpecificConfig yet");
        }
        if (i4 == 3) {
            this.f24617r = cVar.m45403a(1);
            if (this.f24617r == 0) {
                throw new RuntimeException("not implemented");
            }
        }
        if (this.f24608i != 5) {
        }
    }

    /* renamed from: com.googlecode.mp4parser.b.g.a.a$a */
    /* loaded from: classes4.dex */
    public class C7393a {

        /* renamed from: i */
        private static final int f24626i = 0;

        /* renamed from: a */
        public boolean f24627a;

        /* renamed from: b */
        public boolean f24628b;

        /* renamed from: c */
        public boolean f24629c;

        /* renamed from: d */
        public boolean f24630d;

        /* renamed from: e */
        public boolean f24631e;

        /* renamed from: f */
        public boolean f24632f;

        /* renamed from: g */
        public boolean f24633g;

        public C7393a(int i, C7396c cVar) {
            int i2;
            this.f24627a = cVar.m45404a();
            this.f24628b = cVar.m45404a();
            this.f24629c = cVar.m45404a();
            this.f24630d = cVar.m45404a();
            this.f24631e = cVar.m45404a();
            if (this.f24631e) {
                this.f24632f = cVar.m45404a();
                this.f24633g = cVar.m45404a();
                m45410a(i, cVar);
            }
            while (cVar.m45403a(4) != 0) {
                int a = cVar.m45403a(4);
                if (a == 15) {
                    i2 = cVar.m45403a(8);
                    a += i2;
                } else {
                    i2 = 0;
                }
                if (i2 == 255) {
                    a += cVar.m45403a(16);
                }
                for (int i3 = 0; i3 < a; i3++) {
                    cVar.m45403a(8);
                }
            }
        }

        /* renamed from: a */
        public void m45410a(int i, C7396c cVar) {
            int i2;
            switch (i) {
                case 1:
                case 2:
                    i2 = 1;
                    break;
                case 3:
                    i2 = 2;
                    break;
                case 4:
                case 5:
                case 6:
                    i2 = 3;
                    break;
                case 7:
                    i2 = 4;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                new C7394b(cVar);
            }
        }
    }

    /* renamed from: com.googlecode.mp4parser.b.g.a.a$b */
    /* loaded from: classes4.dex */
    public class C7394b {

        /* renamed from: a */
        public boolean f24635a;

        /* renamed from: b */
        public int f24636b;

        /* renamed from: c */
        public int f24637c;

        /* renamed from: d */
        public int f24638d;

        /* renamed from: e */
        public int f24639e;

        /* renamed from: f */
        public boolean f24640f;

        /* renamed from: g */
        public boolean f24641g;

        /* renamed from: h */
        public int f24642h;

        /* renamed from: i */
        public boolean f24643i;

        /* renamed from: j */
        public int f24644j;

        /* renamed from: k */
        public int f24645k;

        /* renamed from: l */
        public int f24646l;

        /* renamed from: m */
        public boolean f24647m;

        /* renamed from: n */
        public boolean f24648n;

        public C7394b(C7396c cVar) {
            this.f24635a = cVar.m45404a();
            this.f24636b = cVar.m45403a(4);
            this.f24637c = cVar.m45403a(4);
            this.f24638d = cVar.m45403a(3);
            this.f24639e = cVar.m45403a(2);
            this.f24640f = cVar.m45404a();
            this.f24641g = cVar.m45404a();
            if (this.f24640f) {
                this.f24642h = cVar.m45403a(2);
                this.f24643i = cVar.m45404a();
                this.f24644j = cVar.m45403a(2);
            }
            if (this.f24641g) {
                this.f24645k = cVar.m45403a(2);
                this.f24646l = cVar.m45403a(2);
                this.f24647m = cVar.m45404a();
            }
            this.f24648n = cVar.m45404a();
        }
    }

    /* renamed from: a */
    public int m45429a() {
        if (this.f24604e == 2) {
            return m45411l() + 4;
        }
        throw new UnsupportedOperationException("can't serialize that yet");
    }

    /* renamed from: b */
    public ByteBuffer m45425b() {
        ByteBuffer allocate = ByteBuffer.allocate(m45429a());
        C3930i.m57254d(allocate, 5);
        C3930i.m57254d(allocate, m45429a() - 2);
        C7397d dVar = new C7397d(allocate);
        dVar.m45399a(this.f24604e, 5);
        dVar.m45399a(this.f24605f, 4);
        if (this.f24605f != 15) {
            dVar.m45399a(this.f24607h, 4);
            return allocate;
        }
        throw new UnsupportedOperationException("can't serialize that yet");
    }

    /* renamed from: a */
    private int m45426a(C7396c cVar) throws IOException {
        int a = cVar.m45403a(5);
        return a == 31 ? cVar.m45403a(6) + 32 : a;
    }

    /* renamed from: a */
    private void m45427a(int i, int i2, int i3, C7396c cVar) throws IOException {
        this.f24619t = cVar.m45403a(1);
        this.f24620u = cVar.m45403a(1);
        if (this.f24620u == 1) {
            this.f24621v = cVar.m45403a(14);
        }
        this.f24622w = cVar.m45403a(1);
        if (i2 != 0) {
            if (i3 == 6 || i3 == 20) {
                this.f24623x = cVar.m45403a(3);
            }
            if (this.f24622w == 1) {
                if (i3 == 22) {
                    this.f24624y = cVar.m45403a(5);
                    this.f24625z = cVar.m45403a(11);
                }
                if (i3 == 17 || i3 == 19 || i3 == 20 || i3 == 23) {
                    this.f24582A = cVar.m45404a();
                    this.f24583B = cVar.m45404a();
                    this.f24584C = cVar.m45404a();
                }
                this.f24585D = cVar.m45403a(1);
                int i4 = this.f24585D;
            }
            this.f24586E = true;
            return;
        }
        throw new UnsupportedOperationException("can't parse program_config_element yet");
    }

    /* renamed from: b */
    private void m45423b(int i, int i2, int i3, C7396c cVar) throws IOException {
        this.f24587F = cVar.m45403a(1);
        if (this.f24587F == 1) {
            m45420c(i, i2, i3, cVar);
        } else {
            m45413f(i, i2, i3, cVar);
        }
    }

    /* renamed from: c */
    private void m45420c(int i, int i2, int i3, C7396c cVar) throws IOException {
        this.f24588G = cVar.m45403a(2);
        if (this.f24588G != 1) {
            m45417d(i, i2, i3, cVar);
        }
        if (this.f24588G != 0) {
            m45415e(i, i2, i3, cVar);
        }
        this.f24589H = cVar.m45403a(1);
        this.f24601T = true;
    }

    /* renamed from: d */
    private void m45417d(int i, int i2, int i3, C7396c cVar) throws IOException {
        this.f24590I = cVar.m45403a(1);
        this.f24591J = cVar.m45403a(2);
        this.f24592K = cVar.m45403a(1);
        if (this.f24592K == 1) {
            this.f24593L = cVar.m45403a(1);
        }
    }

    /* renamed from: e */
    private void m45415e(int i, int i2, int i3, C7396c cVar) throws IOException {
        this.f24594M = cVar.m45403a(1);
        this.f24595N = cVar.m45403a(8);
        this.f24596O = cVar.m45403a(4);
        this.f24597P = cVar.m45403a(12);
        this.f24598Q = cVar.m45403a(2);
    }

    /* renamed from: f */
    private void m45413f(int i, int i2, int i3, C7396c cVar) throws IOException {
        this.f24599R = cVar.m45403a(1);
        if (this.f24599R == 1) {
            this.f24600S = cVar.m45403a(2);
        }
    }

    /* renamed from: c */
    public byte[] m45422c() {
        return this.f24602a;
    }

    /* renamed from: d */
    public int m45419d() {
        return this.f24604e;
    }

    /* renamed from: e */
    public int m45416e() {
        return this.f24608i;
    }

    /* renamed from: a */
    public void m45428a(int i) {
        this.f24604e = i;
    }

    /* renamed from: b */
    public void m45424b(int i) {
        this.f24605f = i;
    }

    /* renamed from: c */
    public void m45421c(int i) {
        this.f24606g = i;
    }

    /* renamed from: d */
    public void m45418d(int i) {
        this.f24607h = i;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AudioSpecificConfig");
        sb.append("{configBytes=");
        sb.append(C3926e.m57290a(this.f24602a));
        sb.append(", audioObjectType=");
        sb.append(this.f24604e);
        sb.append(" (");
        sb.append(f24581d.get(Integer.valueOf(this.f24604e)));
        sb.append(")");
        sb.append(", samplingFrequencyIndex=");
        sb.append(this.f24605f);
        sb.append(" (");
        sb.append(f24580c.get(Integer.valueOf(this.f24605f)));
        sb.append(")");
        sb.append(", samplingFrequency=");
        sb.append(this.f24606g);
        sb.append(", channelConfiguration=");
        sb.append(this.f24607h);
        if (this.f24608i > 0) {
            sb.append(", extensionAudioObjectType=");
            sb.append(this.f24608i);
            sb.append(" (");
            sb.append(f24581d.get(Integer.valueOf(this.f24608i)));
            sb.append(")");
            sb.append(", sbrPresentFlag=");
            sb.append(this.f24609j);
            sb.append(", psPresentFlag=");
            sb.append(this.f24610k);
            sb.append(", extensionSamplingFrequencyIndex=");
            sb.append(this.f24611l);
            sb.append(" (");
            sb.append(f24580c.get(Integer.valueOf(this.f24611l)));
            sb.append(")");
            sb.append(", extensionSamplingFrequency=");
            sb.append(this.f24612m);
            sb.append(", extensionChannelConfiguration=");
            sb.append(this.f24613n);
        }
        sb.append(", syncExtensionType=");
        sb.append(this.f24618s);
        if (this.f24586E) {
            sb.append(", frameLengthFlag=");
            sb.append(this.f24619t);
            sb.append(", dependsOnCoreCoder=");
            sb.append(this.f24620u);
            sb.append(", coreCoderDelay=");
            sb.append(this.f24621v);
            sb.append(", extensionFlag=");
            sb.append(this.f24622w);
            sb.append(", layerNr=");
            sb.append(this.f24623x);
            sb.append(", numOfSubFrame=");
            sb.append(this.f24624y);
            sb.append(", layer_length=");
            sb.append(this.f24625z);
            sb.append(", aacSectionDataResilienceFlag=");
            sb.append(this.f24582A);
            sb.append(", aacScalefactorDataResilienceFlag=");
            sb.append(this.f24583B);
            sb.append(", aacSpectralDataResilienceFlag=");
            sb.append(this.f24584C);
            sb.append(", extensionFlag3=");
            sb.append(this.f24585D);
        }
        if (this.f24601T) {
            sb.append(", isBaseLayer=");
            sb.append(this.f24587F);
            sb.append(", paraMode=");
            sb.append(this.f24588G);
            sb.append(", paraExtensionFlag=");
            sb.append(this.f24589H);
            sb.append(", hvxcVarMode=");
            sb.append(this.f24590I);
            sb.append(", hvxcRateMode=");
            sb.append(this.f24591J);
            sb.append(", erHvxcExtensionFlag=");
            sb.append(this.f24592K);
            sb.append(", var_ScalableFlag=");
            sb.append(this.f24593L);
            sb.append(", hilnQuantMode=");
            sb.append(this.f24594M);
            sb.append(", hilnMaxNumLine=");
            sb.append(this.f24595N);
            sb.append(", hilnSampleRateCode=");
            sb.append(this.f24596O);
            sb.append(", hilnFrameLength=");
            sb.append(this.f24597P);
            sb.append(", hilnContMode=");
            sb.append(this.f24598Q);
            sb.append(", hilnEnhaLayer=");
            sb.append(this.f24599R);
            sb.append(", hilnEnhaQuantMode=");
            sb.append(this.f24600S);
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: f */
    public int m45414f() {
        int i = this.f24605f;
        return i == 15 ? this.f24606g : f24580c.get(Integer.valueOf(i)).intValue();
    }

    /* renamed from: g */
    public int m45412g() {
        return this.f24607h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7392a aVar = (C7392a) obj;
        return this.f24583B == aVar.f24583B && this.f24582A == aVar.f24582A && this.f24584C == aVar.f24584C && this.f24604e == aVar.f24604e && this.f24607h == aVar.f24607h && this.f24621v == aVar.f24621v && this.f24620u == aVar.f24620u && this.f24617r == aVar.f24617r && this.f24616q == aVar.f24616q && this.f24592K == aVar.f24592K && this.f24608i == aVar.f24608i && this.f24613n == aVar.f24613n && this.f24622w == aVar.f24622w && this.f24585D == aVar.f24585D && this.f24612m == aVar.f24612m && this.f24611l == aVar.f24611l && this.f24615p == aVar.f24615p && this.f24619t == aVar.f24619t && this.f24586E == aVar.f24586E && this.f24598Q == aVar.f24598Q && this.f24599R == aVar.f24599R && this.f24600S == aVar.f24600S && this.f24597P == aVar.f24597P && this.f24595N == aVar.f24595N && this.f24594M == aVar.f24594M && this.f24596O == aVar.f24596O && this.f24591J == aVar.f24591J && this.f24590I == aVar.f24590I && this.f24587F == aVar.f24587F && this.f24623x == aVar.f24623x && this.f24625z == aVar.f24625z && this.f24624y == aVar.f24624y && this.f24589H == aVar.f24589H && this.f24588G == aVar.f24588G && this.f24601T == aVar.f24601T && this.f24610k == aVar.f24610k && this.f24614o == aVar.f24614o && this.f24606g == aVar.f24606g && this.f24605f == aVar.f24605f && this.f24609j == aVar.f24609j && this.f24618s == aVar.f24618s && this.f24593L == aVar.f24593L && Arrays.equals(this.f24602a, aVar.f24602a);
    }

    public int hashCode() {
        byte[] bArr = this.f24602a;
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((bArr != null ? Arrays.hashCode(bArr) : 0) * 31) + this.f24604e) * 31) + this.f24605f) * 31) + this.f24606g) * 31) + this.f24607h) * 31) + this.f24608i) * 31) + (this.f24609j ? 1 : 0)) * 31) + (this.f24610k ? 1 : 0)) * 31) + this.f24611l) * 31) + this.f24612m) * 31) + this.f24613n) * 31) + this.f24614o) * 31) + this.f24615p) * 31) + this.f24616q) * 31) + this.f24617r) * 31) + this.f24618s) * 31) + this.f24619t) * 31) + this.f24620u) * 31) + this.f24621v) * 31) + this.f24622w) * 31) + this.f24623x) * 31) + this.f24624y) * 31) + this.f24625z) * 31) + (this.f24582A ? 1 : 0)) * 31) + (this.f24583B ? 1 : 0)) * 31) + (this.f24584C ? 1 : 0)) * 31) + this.f24585D) * 31) + (this.f24586E ? 1 : 0)) * 31) + this.f24587F) * 31) + this.f24588G) * 31) + this.f24589H) * 31) + this.f24590I) * 31) + this.f24591J) * 31) + this.f24592K) * 31) + this.f24593L) * 31) + this.f24594M) * 31) + this.f24595N) * 31) + this.f24596O) * 31) + this.f24597P) * 31) + this.f24598Q) * 31) + this.f24599R) * 31) + this.f24600S) * 31) + (this.f24601T ? 1 : 0);
    }
}
