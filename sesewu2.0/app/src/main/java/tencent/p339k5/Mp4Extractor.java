package tencent.p339k5;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.SeekMap;
import tencent.p120d5.SeekPoint;
import tencent.p120d5.TrackOutput;
import tencent.p339k5.Atom;
import tencent.p525q5.Metadata;
import tencent.p711w5.MotionPhotoMetadata;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.k5.i */
/* loaded from: classes.dex */
public final class Mp4Extractor implements Extractor, SeekMap {

    /* renamed from: y */
    public static final /* synthetic */ int f12480y = 0;

    /* renamed from: a */
    public final int f12481a;

    /* renamed from: b */
    public final ParsableByteArray f12482b;

    /* renamed from: c */
    public final ParsableByteArray f12483c;

    /* renamed from: d */
    public final ParsableByteArray f12484d;

    /* renamed from: e */
    public final ParsableByteArray f12485e;

    /* renamed from: f */
    public final ArrayDeque<Atom.C2832a> f12486f;

    /* renamed from: g */
    public final SefReader f12487g;

    /* renamed from: h */
    public final List<Metadata.AbstractC4477b> f12488h;

    /* renamed from: i */
    public int f12489i;

    /* renamed from: j */
    public int f12490j;

    /* renamed from: k */
    public long f12491k;

    /* renamed from: l */
    public int f12492l;

    /* renamed from: m */
    public ParsableByteArray f12493m;

    /* renamed from: n */
    public int f12494n;

    /* renamed from: o */
    public int f12495o;

    /* renamed from: p */
    public int f12496p;

    /* renamed from: q */
    public int f12497q;

    /* renamed from: r */
    public ExtractorOutput f12498r;

    /* renamed from: s */
    public C2839a[] f12499s;

    /* renamed from: t */
    public long[][] f12500t;

    /* renamed from: u */
    public int f12501u;

    /* renamed from: v */
    public long f12502v;

    /* renamed from: w */
    public int f12503w;

    /* renamed from: x */
    public MotionPhotoMetadata f12504x;

    /* compiled from: Mp4Extractor.java */
    /* renamed from: tencent.k5.i$a */
    /* loaded from: classes.dex */
    public static final class C2839a {

        /* renamed from: a */
        public final Track f12505a;

        /* renamed from: b */
        public final TrackSampleTable f12506b;

        /* renamed from: c */
        public final TrackOutput f12507c;

        /* renamed from: d */
        public int f12508d;

        public C2839a(Track mVar, TrackSampleTable pVar, TrackOutput tVar) {
            this.f12505a = mVar;
            this.f12506b = pVar;
            this.f12507c = tVar;
        }
    }

    static {
        C2830b bVar = C2830b.f12409a;
    }

    public Mp4Extractor(int i) {
        this.f12481a = i;
        this.f12489i = (i & 4) != 0 ? 3 : 0;
        this.f12487g = new SefReader();
        this.f12488h = new ArrayList();
        this.f12485e = new ParsableByteArray(16);
        this.f12486f = new ArrayDeque<>();
        this.f12482b = new ParsableByteArray(NalUnitUtil.f26397a);
        this.f12483c = new ParsableByteArray(4);
        this.f12484d = new ParsableByteArray();
        this.f12494n = -1;
    }

    /* renamed from: k */
    public static long m7463k(TrackSampleTable pVar, long j, long j2) {
        int a = pVar.m7459a(j);
        if (a == -1) {
            a = pVar.m7458b(j);
        }
        return a == -1 ? j2 : Math.min(pVar.f12556c[a], j2);
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        this.f12486f.clear();
        this.f12492l = 0;
        this.f12494n = -1;
        this.f12495o = 0;
        this.f12496p = 0;
        this.f12497q = 0;
        if (j != 0) {
            C2839a[] aVarArr = this.f12499s;
            if (aVarArr != null) {
                for (C2839a aVar : aVarArr) {
                    TrackSampleTable pVar = aVar.f12506b;
                    int a = pVar.m7459a(j2);
                    if (a == -1) {
                        a = pVar.m7458b(j2);
                    }
                    aVar.f12508d = a;
                }
            }
        } else if (this.f12489i != 3) {
            m7464j();
        } else {
            SefReader kVar = this.f12487g;
            kVar.f12514a.clear();
            kVar.f12515b = 0;
            this.f12488h.clear();
        }
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f12498r = iVar;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        return C2841l.m7461a(hVar, false, (this.f12481a & 2) != 0);
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: f */
    public boolean mo6414f() {
        return true;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: g */
    public SeekMap.C1490a mo6413g(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int b;
        long j6 = j;
        C2839a[] aVarArr = this.f12499s;
        Objects.requireNonNull(aVarArr);
        if (aVarArr.length == 0) {
            return new SeekMap.C1490a(SeekPoint.f7294c);
        }
        long j7 = -1;
        int i = this.f12501u;
        if (i != -1) {
            TrackSampleTable pVar = this.f12499s[i].f12506b;
            int a = pVar.m7459a(j6);
            if (a == -1) {
                a = pVar.m7458b(j6);
            }
            if (a == -1) {
                return new SeekMap.C1490a(SeekPoint.f7294c);
            }
            long j8 = pVar.f12559f[a];
            j2 = pVar.f12556c[a];
            if (j8 >= j6 || a >= pVar.f12555b - 1 || (b = pVar.m7458b(j6)) == -1 || b == a) {
                j5 = -9223372036854775807L;
            } else {
                j5 = pVar.f12559f[b];
                j7 = pVar.f12556c[b];
            }
            j3 = j7;
            j4 = j5;
            j6 = j8;
        } else {
            j2 = RecyclerView.FOREVER_NS;
            j3 = -1;
            j4 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            C2839a[] aVarArr2 = this.f12499s;
            if (i2 >= aVarArr2.length) {
                break;
            }
            if (i2 != this.f12501u) {
                TrackSampleTable pVar2 = aVarArr2[i2].f12506b;
                long k = m7463k(pVar2, j6, j2);
                if (j4 != -9223372036854775807L) {
                    j3 = m7463k(pVar2, j4, j3);
                }
                j2 = k;
            }
            i2++;
        }
        SeekPoint sVar = new SeekPoint(j6, j2);
        if (j4 == -9223372036854775807L) {
            return new SeekMap.C1490a(sVar);
        }
        return new SeekMap.C1490a(sVar, new SeekPoint(j4, j3));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0483 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0694 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0006 A[SYNTHETIC] */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo6422h(tencent.p120d5.ExtractorInput r40, tencent.p120d5.PositionHolder r41) {
        /*
            Method dump skipped, instructions count: 1716
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p339k5.Mp4Extractor.mo6422h(tencent.d5.h, tencent.d5.q):int");
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: i */
    public long mo6412i() {
        return this.f12502v;
    }

    /* renamed from: j */
    public final void m7464j() {
        this.f12489i = 0;
        this.f12492l = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01da, code lost:
        if (r9 != 1851878757) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01dc, code lost:
        r6 = r3.m716o(r11 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01e6, code lost:
        if (r9 != 1684108385) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e8, code lost:
        r5 = r11;
        r0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01eb, code lost:
        r3.m731F(r11 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01f3, code lost:
        r19 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f5, code lost:
        if (r13 == null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01f7, code lost:
        if (r6 == null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01fa, code lost:
        if (r0 != (-1)) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01fe, code lost:
        r3.m732E(r0);
        r3.m731F(16);
        r0 = new tencent.p680v5.InternalFrame(r13, r6, r3.m716o(r5 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0214, code lost:
        r19 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0218, code lost:
        r19 = r8;
        r8 = 16777215 & r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0221, code lost:
        if (r8 != 6516084) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0223, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7470a(r5, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0229, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x022f, code lost:
        if (r8 == 7233901) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0234, code lost:
        if (r8 != 7631467) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x023b, code lost:
        if (r8 == 6516589) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0240, code lost:
        if (r8 != 7828084) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0247, code lost:
        if (r8 != 6578553) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0249, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TDRC", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0254, code lost:
        if (r8 != 4280916) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0256, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TPE1", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0260, code lost:
        if (r8 != 7630703) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0262, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TSSE", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
        if (r8 != 6384738) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x026e, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TALB", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0278, code lost:
        if (r8 != 7108978) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x027a, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "USLT", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0284, code lost:
        if (r8 != 6776174) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0286, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TCON", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x028e, code lost:
        if (r8 != 6779504) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0290, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TIT1", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0297, code lost:
        r5 = java.lang.String.valueOf(tencent.p339k5.Atom.m7492a(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02a5, code lost:
        if (r5.length() == 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02a7, code lost:
        r5 = "Skipped unknown metadata entry: ".concat(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02ac, code lost:
        r5 = new java.lang.String("Skipped unknown metadata entry: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02b1, code lost:
        android.util.Log.d("MetadataUtil", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02b4, code lost:
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02b6, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TCOM", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02bd, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TIT2", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02c6, code lost:
        if (r0 == null) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02c8, code lost:
        r4.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02cb, code lost:
        r13 = null;
        r8 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02d4, code lost:
        r3.m732E(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02d7, code lost:
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02d8, code lost:
        r17 = r0;
        r19 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02e0, code lost:
        if (r4.isEmpty() == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02e3, code lost:
        r0 = new tencent.p525q5.Metadata(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0096, code lost:
        r3.m732E(r6);
        r6 = r6 + r7;
        r3.m731F(r9);
        r4 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
        r5 = r3.f26284b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
        if (r5 >= r6) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
        r7 = r3.m725f() + r5;
        r5 = r3.m725f();
        r9 = (r5 >> 24) & com.shuyu.gsyvideoplayer.utils.NeuQuant.maxnetpos;
        r6 = r6;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bd, code lost:
        if (r9 == 169) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c1, code lost:
        if (r9 != 253) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
        if (r5 != 1735291493) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ca, code lost:
        r5 = tencent.p339k5.MetadataUtil.m7465f(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ce, code lost:
        if (r5 <= 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d0, code lost:
        r9 = tencent.p339k5.MetadataUtil.f12479a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d3, code lost:
        if (r5 > r9.length) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d5, code lost:
        r5 = r9[r5 - 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00da, code lost:
        r5 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00db, code lost:
        if (r5 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dd, code lost:
        r0 = new tencent.p680v5.TextInformationFrame("TCON", r13, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e4, code lost:
        android.util.Log.w("MetadataUtil", "Failed to parse standard genre code");
        r19 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f0, code lost:
        if (r5 != 1684632427) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f2, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7468c(r5, "TPOS", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fd, code lost:
        if (r5 != 1953655662) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ff, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7468c(r5, "TRCK", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010a, code lost:
        if (r5 != 1953329263) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010c, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7466e(r5, "TBPM", r3, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011a, code lost:
        if (r5 != 1668311404) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x011c, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7466e(r5, "TCMP", r3, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0127, code lost:
        if (r5 != 1668249202) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0129, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7469b(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0132, code lost:
        if (r5 != 1631670868) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0134, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TPE2", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013f, code lost:
        if (r5 != 1936682605) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0141, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TSOT", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014b, code lost:
        if (r5 != 1936679276) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014d, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TSO2", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0157, code lost:
        if (r5 != 1936679282) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0159, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TSOA", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0163, code lost:
        if (r5 != 1936679265) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0165, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TSOP", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016f, code lost:
        if (r5 != 1936679791) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0171, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TSOC", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x017b, code lost:
        if (r5 != 1920233063) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x017d, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7466e(r5, "ITUNESADVISORY", r3, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0189, code lost:
        if (r5 != 1885823344) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x018b, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7466e(r5, "ITUNESGAPLESS", r3, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0196, code lost:
        if (r5 != 1936683886) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0198, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TVSHOWSORT", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a2, code lost:
        if (r5 != 1953919848) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a4, code lost:
        r0 = tencent.p339k5.MetadataUtil.m7467d(r5, "TVSHOW", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01aa, code lost:
        r19 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b1, code lost:
        if (r5 != 757935405) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01b3, code lost:
        r0 = -1;
        r5 = -1;
        r6 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b6, code lost:
        r9 = r3.f26284b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b8, code lost:
        if (r9 >= r7) goto L344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ba, code lost:
        r11 = r3.m725f();
        r9 = r3.m725f();
        r8 = r8;
        r3.m731F(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01cd, code lost:
        if (r9 != 1835360622) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01cf, code lost:
        r13 = r3.m716o(r11 - 12);
     */
    /* JADX WARN: Removed duplicated region for block: B:234:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0597 A[LOOP:11: B:284:0x0594->B:286:0x0597, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x05f9 A[LOOP:12: B:298:0x05f6->B:300:0x05f9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0616  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7462l(long r23) {
        /*
            Method dump skipped, instructions count: 1677
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p339k5.Mp4Extractor.m7462l(long):void");
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}
