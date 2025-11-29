package tencent.p339k5;

import android.util.Log;
import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import tencent.p056b5.DrmInitData;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p339k5.Atom;
import tencent.p583s1.outline;
import tencent.p587s5.EventMessageEncoder;
import tencent.p676v1.C5708a;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p774y6.C6958m0;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.k5.g */
/* loaded from: classes.dex */
public class FragmentedMp4Extractor implements Extractor {

    /* renamed from: I */
    public static final byte[] f12429I = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: J */
    public static final Format f12430J;

    /* renamed from: A */
    public int f12431A;

    /* renamed from: B */
    public int f12432B;

    /* renamed from: C */
    public int f12433C;

    /* renamed from: D */
    public boolean f12434D;

    /* renamed from: E */
    public ExtractorOutput f12435E;

    /* renamed from: F */
    public TrackOutput[] f12436F;

    /* renamed from: G */
    public TrackOutput[] f12437G;

    /* renamed from: H */
    public boolean f12438H;

    /* renamed from: a */
    public final int f12439a;

    /* renamed from: b */
    public final Track f12440b;

    /* renamed from: c */
    public final List<Format> f12441c;

    /* renamed from: d */
    public final SparseArray<C2838b> f12442d;

    /* renamed from: e */
    public final ParsableByteArray f12443e;

    /* renamed from: f */
    public final ParsableByteArray f12444f;

    /* renamed from: g */
    public final ParsableByteArray f12445g;

    /* renamed from: h */
    public final byte[] f12446h;

    /* renamed from: i */
    public final ParsableByteArray f12447i;

    /* renamed from: j */
    public final TimestampAdjuster f12448j;

    /* renamed from: k */
    public final EventMessageEncoder f12449k;

    /* renamed from: l */
    public final ParsableByteArray f12450l;

    /* renamed from: m */
    public final ArrayDeque<Atom.C2832a> f12451m;

    /* renamed from: n */
    public final ArrayDeque<C2837a> f12452n;

    /* renamed from: o */
    public final TrackOutput f12453o;

    /* renamed from: p */
    public int f12454p;

    /* renamed from: q */
    public int f12455q;

    /* renamed from: r */
    public long f12456r;

    /* renamed from: s */
    public int f12457s;

    /* renamed from: t */
    public ParsableByteArray f12458t;

    /* renamed from: u */
    public long f12459u;

    /* renamed from: v */
    public int f12460v;

    /* renamed from: w */
    public long f12461w;

    /* renamed from: x */
    public long f12462x;

    /* renamed from: y */
    public long f12463y;

    /* renamed from: z */
    public C2838b f12464z;

    /* compiled from: FragmentedMp4Extractor.java */
    /* renamed from: tencent.k5.g$a */
    /* loaded from: classes.dex */
    public static final class C2837a {

        /* renamed from: a */
        public final long f12465a;

        /* renamed from: b */
        public final int f12466b;

        public C2837a(long j, int i) {
            this.f12465a = j;
            this.f12466b = i;
        }
    }

    /* compiled from: FragmentedMp4Extractor.java */
    /* renamed from: tencent.k5.g$b */
    /* loaded from: classes.dex */
    public static final class C2838b {

        /* renamed from: a */
        public final TrackOutput f12467a;

        /* renamed from: d */
        public TrackSampleTable f12470d;

        /* renamed from: e */
        public DefaultSampleValues f12471e;

        /* renamed from: f */
        public int f12472f;

        /* renamed from: g */
        public int f12473g;

        /* renamed from: h */
        public int f12474h;

        /* renamed from: i */
        public int f12475i;

        /* renamed from: l */
        public boolean f12478l;

        /* renamed from: b */
        public final TrackFragment f12468b = new TrackFragment();

        /* renamed from: c */
        public final ParsableByteArray f12469c = new ParsableByteArray();

        /* renamed from: j */
        public final ParsableByteArray f12476j = new ParsableByteArray(1);

        /* renamed from: k */
        public final ParsableByteArray f12477k = new ParsableByteArray();

        public C2838b(TrackOutput tVar, TrackSampleTable pVar, DefaultSampleValues fVar) {
            this.f12467a = tVar;
            this.f12470d = pVar;
            this.f12471e = fVar;
            this.f12470d = pVar;
            this.f12471e = fVar;
            tVar.mo297d(pVar.f12554a.f12525f);
            m7471e();
        }

        /* renamed from: a */
        public long m7475a() {
            if (!this.f12478l) {
                return this.f12470d.f12556c[this.f12472f];
            }
            return this.f12468b.f12541f[this.f12474h];
        }

        /* renamed from: b */
        public TrackEncryptionBox m7474b() {
            if (!this.f12478l) {
                return null;
            }
            TrackFragment oVar = this.f12468b;
            DefaultSampleValues fVar = oVar.f12536a;
            int i = C6958m0.f26345a;
            int i2 = fVar.f12425a;
            TrackEncryptionBox nVar = oVar.f12549n;
            if (nVar == null) {
                nVar = this.f12470d.f12554a.m7460a(i2);
            }
            if (nVar == null || !nVar.f12531a) {
                return null;
            }
            return nVar;
        }

        /* renamed from: c */
        public boolean m7473c() {
            this.f12472f++;
            if (!this.f12478l) {
                return false;
            }
            int i = this.f12473g + 1;
            this.f12473g = i;
            int[] iArr = this.f12468b.f12542g;
            int i2 = this.f12474h;
            if (i != iArr[i2]) {
                return true;
            }
            this.f12474h = i2 + 1;
            this.f12473g = 0;
            return false;
        }

        /* renamed from: d */
        public int m7472d(int i, int i2) {
            ParsableByteArray b0Var;
            TrackEncryptionBox b = m7474b();
            if (b == null) {
                return 0;
            }
            int i3 = b.f12534d;
            if (i3 != 0) {
                b0Var = this.f12468b.f12550o;
            } else {
                byte[] bArr = b.f12535e;
                int i4 = C6958m0.f26345a;
                ParsableByteArray b0Var2 = this.f12477k;
                int length = bArr.length;
                b0Var2.f26283a = bArr;
                b0Var2.f26285c = length;
                b0Var2.f26284b = 0;
                i3 = bArr.length;
                b0Var = b0Var2;
            }
            TrackFragment oVar = this.f12468b;
            boolean z = oVar.f12547l && oVar.f12548m[this.f12472f];
            boolean z2 = z || i2 != 0;
            ParsableByteArray b0Var3 = this.f12476j;
            b0Var3.f26283a[0] = (byte) ((z2 ? RecyclerView.AbstractC0155d0.FLAG_IGNORE : 0) | i3);
            b0Var3.m732E(0);
            this.f12467a.mo296e(this.f12476j, 1, 1);
            this.f12467a.mo296e(b0Var, i3, 1);
            if (!z2) {
                return i3 + 1;
            }
            if (!z) {
                this.f12469c.m736A(8);
                ParsableByteArray b0Var4 = this.f12469c;
                byte[] bArr2 = b0Var4.f26283a;
                bArr2[0] = 0;
                bArr2[1] = 1;
                bArr2[2] = (byte) ((i2 >> 8) & NeuQuant.maxnetpos);
                bArr2[3] = (byte) (i2 & NeuQuant.maxnetpos);
                bArr2[4] = (byte) ((i >> 24) & NeuQuant.maxnetpos);
                bArr2[5] = (byte) ((i >> 16) & NeuQuant.maxnetpos);
                bArr2[6] = (byte) ((i >> 8) & NeuQuant.maxnetpos);
                bArr2[7] = (byte) (i & NeuQuant.maxnetpos);
                this.f12467a.mo296e(b0Var4, 8, 1);
                return i3 + 1 + 8;
            }
            ParsableByteArray b0Var5 = this.f12468b.f12550o;
            int y = b0Var5.m706y();
            b0Var5.m731F(-2);
            int i5 = (y * 6) + 2;
            if (i2 != 0) {
                this.f12469c.m736A(i5);
                byte[] bArr3 = this.f12469c.f26283a;
                b0Var5.m726e(bArr3, 0, i5);
                int i6 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
                bArr3[2] = (byte) ((i6 >> 8) & NeuQuant.maxnetpos);
                bArr3[3] = (byte) (i6 & NeuQuant.maxnetpos);
                b0Var5 = this.f12469c;
            }
            this.f12467a.mo296e(b0Var5, i5, 1);
            return i3 + 1 + i5;
        }

        /* renamed from: e */
        public void m7471e() {
            TrackFragment oVar = this.f12468b;
            oVar.f12539d = 0;
            oVar.f12552q = 0L;
            oVar.f12553r = false;
            oVar.f12547l = false;
            oVar.f12551p = false;
            oVar.f12549n = null;
            this.f12472f = 0;
            this.f12474h = 0;
            this.f12473g = 0;
            this.f12475i = 0;
            this.f12478l = false;
        }
    }

    static {
        Format.C5784b bVar = new Format.C5784b();
        bVar.f22234k = "application/x-emsg";
        f12430J = bVar.m2579a();
    }

    public FragmentedMp4Extractor(int i, TimestampAdjuster l0Var, Track mVar, List<Format> list) {
        this(i, l0Var, mVar, list, null);
    }

    /* renamed from: b */
    public static int m7481b(int i) {
        if (i >= 0) {
            return i;
        }
        throw new ParserException(outline.m3609p(38, "Unexpected negative value: ", i));
    }

    /* renamed from: g */
    public static DrmInitData m7478g(List<Atom.C2833b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Atom.C2833b bVar = list.get(i);
            if (bVar.f12411a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.f12415b.f26283a;
                PsshAtomUtil m0 = C5708a.m2882m0(bArr);
                UUID uuid = m0 == null ? null : m0.f12509a;
                if (uuid == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.C1027b(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(null, false, (DrmInitData.C1027b[]) arrayList.toArray(new DrmInitData.C1027b[0]));
    }

    /* renamed from: i */
    public static void m7477i(ParsableByteArray b0Var, int i, TrackFragment oVar) {
        b0Var.m732E(i + 8);
        int f = b0Var.m725f() & 16777215;
        if ((f & 1) == 0) {
            boolean z = (f & 2) != 0;
            int w = b0Var.m708w();
            if (w == 0) {
                Arrays.fill(oVar.f12548m, 0, oVar.f12540e, false);
            } else if (w == oVar.f12540e) {
                Arrays.fill(oVar.f12548m, 0, w, z);
                int a = b0Var.m730a();
                ParsableByteArray b0Var2 = oVar.f12550o;
                byte[] bArr = b0Var2.f26283a;
                if (bArr.length < a) {
                    bArr = new byte[a];
                }
                b0Var2.f26283a = bArr;
                b0Var2.f26285c = a;
                b0Var2.f26284b = 0;
                oVar.f12547l = true;
                oVar.f12551p = true;
                b0Var.m726e(bArr, 0, a);
                oVar.f12550o.m732E(0);
                oVar.f12551p = false;
            } else {
                throw new ParserException(outline.m3607q(80, "Senc sample count ", w, " is different from fragment sample count", oVar.f12540e));
            }
        } else {
            throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
        }
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        int size = this.f12442d.size();
        for (int i = 0; i < size; i++) {
            this.f12442d.valueAt(i).m7471e();
        }
        this.f12452n.clear();
        this.f12460v = 0;
        this.f12461w = j2;
        this.f12451m.clear();
        m7480d();
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        int i;
        this.f12435E = iVar;
        m7480d();
        TrackOutput[] tVarArr = new TrackOutput[2];
        this.f12436F = tVarArr;
        TrackOutput tVar = this.f12453o;
        if (tVar != null) {
            tVarArr[0] = tVar;
            i = 1;
        } else {
            i = 0;
        }
        int i2 = 100;
        if ((this.f12439a & 4) != 0) {
            i++;
            ExtractorOutput iVar2 = this.f12435E;
            i2 = UMErrorCode.E_UM_BE_SAVE_FAILED;
            tVarArr[i] = iVar2.mo328q(100, 5);
        }
        TrackOutput[] tVarArr2 = (TrackOutput[]) C6958m0.m641L(this.f12436F, i);
        this.f12436F = tVarArr2;
        for (TrackOutput tVar2 : tVarArr2) {
            tVar2.mo297d(f12430J);
        }
        this.f12437G = new TrackOutput[this.f12441c.size()];
        for (int i3 = 0; i3 < this.f12437G.length; i3++) {
            i2++;
            TrackOutput q = this.f12435E.mo328q(i2, 3);
            q.mo297d(this.f12441c.get(i3));
            this.f12437G[i3] = q;
        }
        Track mVar = this.f12440b;
        if (mVar != null) {
            this.f12442d.put(0, new C2838b(iVar.mo328q(0, mVar.f12521b), new TrackSampleTable(this.f12440b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new DefaultSampleValues(0, 0, 0, 0)));
            this.f12435E.mo332g();
        }
    }

    /* renamed from: d */
    public final void m7480d() {
        this.f12454p = 0;
        this.f12457s = 0;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        return C2841l.m7461a(hVar, true, false);
    }

    /* renamed from: f */
    public final DefaultSampleValues m7479f(SparseArray<DefaultSampleValues> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        DefaultSampleValues fVar = sparseArray.get(i);
        Objects.requireNonNull(fVar);
        return fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:342:0x02e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0782 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0784 A[SYNTHETIC] */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo6422h(tencent.p120d5.ExtractorInput r29, tencent.p120d5.PositionHolder r30) {
        /*
            Method dump skipped, instructions count: 1943
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p339k5.FragmentedMp4Extractor.mo6422h(tencent.d5.h, tencent.d5.q):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x03a4  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7476j(long r48) {
        /*
            Method dump skipped, instructions count: 1964
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p339k5.FragmentedMp4Extractor.m7476j(long):void");
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }

    public FragmentedMp4Extractor(int i, TimestampAdjuster l0Var, Track mVar, List<Format> list, TrackOutput tVar) {
        this.f12439a = i;
        this.f12448j = l0Var;
        this.f12440b = mVar;
        this.f12441c = Collections.unmodifiableList(list);
        this.f12453o = tVar;
        this.f12449k = new EventMessageEncoder();
        this.f12450l = new ParsableByteArray(16);
        this.f12443e = new ParsableByteArray(NalUnitUtil.f26397a);
        this.f12444f = new ParsableByteArray(5);
        this.f12445g = new ParsableByteArray();
        byte[] bArr = new byte[16];
        this.f12446h = bArr;
        this.f12447i = new ParsableByteArray(bArr);
        this.f12451m = new ArrayDeque<>();
        this.f12452n = new ArrayDeque<>();
        this.f12442d = new SparseArray<>();
        this.f12462x = -9223372036854775807L;
        this.f12461w = -9223372036854775807L;
        this.f12463y = -9223372036854775807L;
        this.f12435E = ExtractorOutput.f7263F;
        this.f12436F = new TrackOutput[0];
        this.f12437G = new TrackOutput[0];
    }
}
