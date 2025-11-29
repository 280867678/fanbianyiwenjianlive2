package tencent.p153e6;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseIntArray;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import tencent.p056b5.DrmInitData;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p056b5.DrmSessionManager;
import tencent.p057b6.Chunk;
import tencent.p120d5.DummyTrackOutput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.SeekMap;
import tencent.p120d5.TrackOutput;
import tencent.p153e6.HlsChunkSource;
import tencent.p153e6.HlsSampleStreamWrapper;
import tencent.p185f6.DefaultHlsPlaylistTracker;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;
import tencent.p587s5.EventMessage;
import tencent.p587s5.EventMessageDecoder;
import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.C;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p680v5.PrivFrame;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.DataReader;
import tencent.p712w6.DataSpec;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.HttpDataSource;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.Loader;
import tencent.p712w6.StatsDataSource;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p774y6.ParsableByteArray;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.SampleQueue;
import tencent.p804z5.SequenceableLoader;
import tencent.p804z5.TrackGroup;
import tencent.p804z5.TrackGroupArray;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.e6.q */
/* loaded from: classes.dex */
public final class HlsSampleStreamWrapper implements Loader.AbstractC6143b<Chunk>, Loader.AbstractC6147f, SequenceableLoader, ExtractorOutput, SampleQueue.AbstractC7158d {

    /* renamed from: h0 */
    public static final Set<Integer> f8355h0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* renamed from: A */
    public int f8356A;

    /* renamed from: B */
    public boolean f8357B;

    /* renamed from: C */
    public boolean f8358C;

    /* renamed from: D */
    public int f8359D;

    /* renamed from: O */
    public Format f8360O;

    /* renamed from: P */
    public Format f8361P;

    /* renamed from: Q */
    public boolean f8362Q;

    /* renamed from: R */
    public TrackGroupArray f8363R;

    /* renamed from: S */
    public Set<TrackGroup> f8364S;

    /* renamed from: T */
    public int[] f8365T;

    /* renamed from: U */
    public int f8366U;

    /* renamed from: V */
    public boolean f8367V;

    /* renamed from: Y */
    public long f8370Y;

    /* renamed from: Z */
    public long f8371Z;

    /* renamed from: a */
    public final int f8372a;

    /* renamed from: a0 */
    public boolean f8373a0;

    /* renamed from: b */
    public final AbstractC1719b f8374b;

    /* renamed from: b0 */
    public boolean f8375b0;

    /* renamed from: c */
    public final HlsChunkSource f8376c;

    /* renamed from: c0 */
    public boolean f8377c0;

    /* renamed from: d */
    public final DefaultAllocator f8378d;

    /* renamed from: d0 */
    public boolean f8379d0;

    /* renamed from: e */
    public final Format f8380e;

    /* renamed from: e0 */
    public long f8381e0;

    /* renamed from: f */
    public final DrmSessionManager f8382f;

    /* renamed from: f0 */
    public DrmInitData f8383f0;

    /* renamed from: g */
    public final DrmSessionEventListener.C1030a f8384g;

    /* renamed from: g0 */
    public HlsMediaChunk f8385g0;

    /* renamed from: h */
    public final LoadErrorHandlingPolicy f8386h;

    /* renamed from: j */
    public final MediaSourceEventListener.C7138a f8388j;

    /* renamed from: k */
    public final int f8389k;

    /* renamed from: m */
    public final ArrayList<HlsMediaChunk> f8391m;

    /* renamed from: n */
    public final List<HlsMediaChunk> f8392n;

    /* renamed from: s */
    public final Map<String, DrmInitData> f8397s;

    /* renamed from: t */
    public Chunk f8398t;

    /* renamed from: w */
    public Set<Integer> f8401w;

    /* renamed from: x */
    public SparseIntArray f8402x;

    /* renamed from: y */
    public TrackOutput f8403y;

    /* renamed from: z */
    public int f8404z;

    /* renamed from: i */
    public final Loader f8387i = new Loader("Loader:HlsSampleStreamWrapper");

    /* renamed from: l */
    public final HlsChunkSource.C1714b f8390l = new HlsChunkSource.C1714b();

    /* renamed from: v */
    public int[] f8400v = new int[0];

    /* renamed from: u */
    public C1721d[] f8399u = new C1721d[0];

    /* renamed from: X */
    public boolean[] f8369X = new boolean[0];

    /* renamed from: W */
    public boolean[] f8368W = new boolean[0];

    /* renamed from: r */
    public final ArrayList<HlsSampleStream> f8396r = new ArrayList<>();

    /* renamed from: o */
    public final Runnable f8393o = new Runnable() { // from class: tencent.e6.b
        @Override // java.lang.Runnable
        public final void run() {
            HlsSampleStreamWrapper.this.m8915D();
        }
    };

    /* renamed from: p */
    public final Runnable f8394p = new Runnable() { // from class: tencent.e6.a
        @Override // java.lang.Runnable
        public final void run() {
            HlsSampleStreamWrapper qVar = HlsSampleStreamWrapper.this;
            qVar.f8357B = true;
            qVar.m8915D();
        }
    };

    /* renamed from: q */
    public final Handler f8395q = C6958m0.m617l();

    /* compiled from: HlsSampleStreamWrapper.java */
    /* renamed from: tencent.e6.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC1719b extends SequenceableLoader.AbstractC7160a<HlsSampleStreamWrapper> {
    }

    /* compiled from: HlsSampleStreamWrapper.java */
    /* renamed from: tencent.e6.q$c */
    /* loaded from: classes.dex */
    public static class C1720c implements TrackOutput {

        /* renamed from: g */
        public static final Format f8405g;

        /* renamed from: h */
        public static final Format f8406h;

        /* renamed from: a */
        public final EventMessageDecoder f8407a = new EventMessageDecoder();

        /* renamed from: b */
        public final TrackOutput f8408b;

        /* renamed from: c */
        public final Format f8409c;

        /* renamed from: d */
        public Format f8410d;

        /* renamed from: e */
        public byte[] f8411e;

        /* renamed from: f */
        public int f8412f;

        static {
            Format.C5784b bVar = new Format.C5784b();
            bVar.f22234k = "application/id3";
            f8405g = bVar.m2579a();
            Format.C5784b bVar2 = new Format.C5784b();
            bVar2.f22234k = "application/x-emsg";
            f8406h = bVar2.m2579a();
        }

        public C1720c(TrackOutput tVar, int i) {
            this.f8408b = tVar;
            if (i == 1) {
                this.f8409c = f8405g;
            } else if (i == 3) {
                this.f8409c = f8406h;
            } else {
                throw new IllegalArgumentException(outline.m3609p(33, "Unknown metadataType: ", i));
            }
            this.f8411e = new byte[0];
            this.f8412f = 0;
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: b */
        public int mo299b(DataReader hVar, int i, boolean z, int i2) {
            int i3 = this.f8412f + i;
            byte[] bArr = this.f8411e;
            if (bArr.length < i3) {
                this.f8411e = Arrays.copyOf(bArr, (i3 / 2) + i3);
            }
            int c = hVar.mo225c(this.f8411e, this.f8412f, i);
            if (c != -1) {
                this.f8412f += c;
                return c;
            } else if (z) {
                return -1;
            } else {
                throw new EOFException();
            }
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: c */
        public void mo298c(long j, int i, int i2, int i3, TrackOutput.C1492a aVar) {
            Objects.requireNonNull(this.f8410d);
            int i4 = this.f8412f - i3;
            ParsableByteArray b0Var = new ParsableByteArray(Arrays.copyOfRange(this.f8411e, i4 - i2, i4));
            byte[] bArr = this.f8411e;
            System.arraycopy(bArr, i4, bArr, 0, i3);
            this.f8412f = i3;
            if (!C6958m0.m628a(this.f8410d.f22205l, this.f8409c.f22205l)) {
                if ("application/x-emsg".equals(this.f8410d.f22205l)) {
                    EventMessage c = this.f8407a.m3583c(b0Var);
                    Format m = c.mo3585m();
                    if (!(m != null && C6958m0.m628a(this.f8409c.f22205l, m.f22205l))) {
                        Log.w("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f8409c.f22205l, c.mo3585m()));
                        return;
                    }
                    byte[] bArr2 = c.mo3585m() != null ? c.f20117e : null;
                    Objects.requireNonNull(bArr2);
                    b0Var = new ParsableByteArray(bArr2);
                } else {
                    String valueOf = String.valueOf(this.f8410d.f22205l);
                    Log.w("EmsgUnwrappingTrackOutput", valueOf.length() != 0 ? "Ignoring sample for unsupported format: ".concat(valueOf) : new String("Ignoring sample for unsupported format: "));
                    return;
                }
            }
            int a = b0Var.m730a();
            this.f8408b.m9212a(b0Var, a);
            this.f8408b.mo298c(j, i, a, i3, aVar);
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: d */
        public void mo297d(Format y0Var) {
            this.f8410d = y0Var;
            this.f8408b.mo297d(this.f8409c);
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: e */
        public void mo296e(ParsableByteArray b0Var, int i, int i2) {
            int i3 = this.f8412f + i;
            byte[] bArr = this.f8411e;
            if (bArr.length < i3) {
                this.f8411e = Arrays.copyOf(bArr, (i3 / 2) + i3);
            }
            b0Var.m726e(this.f8411e, this.f8412f, i);
            this.f8412f += i;
        }
    }

    /* compiled from: HlsSampleStreamWrapper.java */
    /* renamed from: tencent.e6.q$d */
    /* loaded from: classes.dex */
    public static final class C1721d extends SampleQueue {

        /* renamed from: I */
        public final Map<String, DrmInitData> f8413I;

        /* renamed from: J */
        public DrmInitData f8414J;

        public C1721d(DefaultAllocator nVar, Looper looper, DrmSessionManager xVar, DrmSessionEventListener.C1030a aVar, Map map, C1718a aVar2) {
            super(nVar, looper, xVar, aVar);
            this.f8413I = map;
        }

        @Override // tencent.p804z5.SampleQueue, tencent.p120d5.TrackOutput
        /* renamed from: c */
        public void mo298c(long j, int i, int i2, int i3, TrackOutput.C1492a aVar) {
            super.mo298c(j, i, i2, i3, aVar);
        }

        @Override // tencent.p804z5.SampleQueue
        /* renamed from: n */
        public Format mo288n(Format y0Var) {
            DrmInitData uVar;
            DrmInitData uVar2 = this.f8414J;
            if (uVar2 == null) {
                uVar2 = y0Var.f22208o;
            }
            if (!(uVar2 == null || (uVar = this.f8413I.get(uVar2.f5843c)) == null)) {
                uVar2 = uVar;
            }
            Metadata aVar = y0Var.f22203j;
            aVar = null;
            if (aVar != null) {
                int length = aVar.f17734a.length;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        i2 = -1;
                        break;
                    }
                    Metadata.AbstractC4477b bVar = aVar.f17734a[i2];
                    if ((bVar instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) bVar).f22328b)) {
                        break;
                    }
                    i2++;
                }
                if (i2 != -1) {
                    if (length != 1) {
                        Metadata.AbstractC4477b[] bVarArr = new Metadata.AbstractC4477b[length - 1];
                        while (i < length) {
                            if (i != i2) {
                                bVarArr[i < i2 ? i : i - 1] = aVar.f17734a[i];
                            }
                            i++;
                        }
                        aVar = new Metadata(bVarArr);
                    }
                }
                if (uVar2 == y0Var.f22208o || aVar != y0Var.f22203j) {
                    Format.C5784b a = y0Var.m2584a();
                    a.f22237n = uVar2;
                    a.f22232i = aVar;
                    y0Var = a.m2579a();
                }
                return super.mo288n(y0Var);
            }
            if (uVar2 == y0Var.f22208o) {
            }
            Format.C5784b a2 = y0Var.m2584a();
            a2.f22237n = uVar2;
            a2.f22232i = aVar;
            y0Var = a2.m2579a();
            return super.mo288n(y0Var);
        }
    }

    public HlsSampleStreamWrapper(int i, AbstractC1719b bVar, HlsChunkSource iVar, Map<String, DrmInitData> map, DefaultAllocator nVar, long j, Format y0Var, DrmSessionManager xVar, DrmSessionEventListener.C1030a aVar, LoadErrorHandlingPolicy wVar, MediaSourceEventListener.C7138a aVar2, int i2) {
        this.f8372a = i;
        this.f8374b = bVar;
        this.f8376c = iVar;
        this.f8397s = map;
        this.f8378d = nVar;
        this.f8380e = y0Var;
        this.f8382f = xVar;
        this.f8384g = aVar;
        this.f8386h = wVar;
        this.f8388j = aVar2;
        this.f8389k = i2;
        Set<Integer> set = f8355h0;
        this.f8401w = new HashSet(set.size());
        this.f8402x = new SparseIntArray(set.size());
        ArrayList<HlsMediaChunk> arrayList = new ArrayList<>();
        this.f8391m = arrayList;
        this.f8392n = Collections.unmodifiableList(arrayList);
        this.f8370Y = j;
        this.f8371Z = j;
    }

    /* renamed from: B */
    public static int m8917B(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    /* renamed from: w */
    public static DummyTrackOutput m8908w(int i, int i2) {
        Log.w("HlsSampleStreamWrapper", outline.m3607q(54, "Unmapped track with id ", i, " of type ", i2));
        return new DummyTrackOutput();
    }

    /* renamed from: y */
    public static Format m8906y(Format y0Var, Format y0Var2, boolean z) {
        String str;
        String str2;
        if (y0Var == null) {
            return y0Var2;
        }
        int i = MimeTypes.m569i(y0Var2.f22205l);
        if (C6958m0.m611r(y0Var.f22202i, i) == 1) {
            str2 = C6958m0.m610s(y0Var.f22202i, i);
            str = MimeTypes.m573e(str2);
        } else {
            str2 = MimeTypes.m575c(y0Var.f22202i, y0Var2.f22205l);
            str = y0Var2.f22205l;
        }
        Format.C5784b a = y0Var2.m2584a();
        a.f22224a = y0Var.f22194a;
        a.f22225b = y0Var.f22195b;
        a.f22226c = y0Var.f22196c;
        a.f22227d = y0Var.f22197d;
        a.f22228e = y0Var.f22198e;
        a.f22229f = z ? y0Var.f22199f : -1;
        a.f22230g = z ? y0Var.f22200g : -1;
        a.f22231h = str2;
        if (i == 2) {
            a.f22239p = y0Var.f22210q;
            a.f22240q = y0Var.f22211r;
            a.f22241r = y0Var.f22212s;
        }
        if (str != null) {
            a.f22234k = str;
        }
        int i2 = y0Var.f22218y;
        if (i2 != -1 && i == 1) {
            a.f22247x = i2;
        }
        Metadata aVar = y0Var.f22203j;
        if (aVar != null) {
            Metadata aVar2 = y0Var2.f22203j;
            if (aVar2 != null) {
                aVar = aVar2.m4719b(aVar);
            }
            a.f22232i = aVar;
        }
        return a.m2579a();
    }

    /* renamed from: A */
    public final HlsMediaChunk m8918A() {
        ArrayList<HlsMediaChunk> arrayList = this.f8391m;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: C */
    public final boolean m8916C() {
        return this.f8371Z != -9223372036854775807L;
    }

    /* renamed from: D */
    public final void m8915D() {
        if (!this.f8362Q && this.f8365T == null && this.f8357B) {
            boolean z = false;
            for (C1721d dVar : this.f8399u) {
                if (dVar.m282t() == null) {
                    return;
                }
            }
            TrackGroupArray r0Var = this.f8363R;
            if (r0Var != null) {
                int i = r0Var.f27210a;
                int[] iArr = new int[i];
                this.f8365T = iArr;
                Arrays.fill(iArr, -1);
                for (int i2 = 0; i2 < i; i2++) {
                    int i3 = 0;
                    while (true) {
                        C1721d[] dVarArr = this.f8399u;
                        if (i3 < dVarArr.length) {
                            Format t = dVarArr[i3].m282t();
                            C5817h0.m2418v(t);
                            Format y0Var = this.f8363R.f27211b[i2].f27206b[0];
                            String str = t.f22205l;
                            String str2 = y0Var.f22205l;
                            int i4 = MimeTypes.m569i(str);
                            if (i4 == 3 ? C6958m0.m628a(str, str2) && ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || t.f22191D == y0Var.f22191D) : i4 == MimeTypes.m569i(str2)) {
                                this.f8365T[i2] = i3;
                                break;
                            }
                            i3++;
                        }
                    }
                }
                Iterator<HlsSampleStream> it = this.f8396r.iterator();
                while (it.hasNext()) {
                    it.next().m8920b();
                }
                return;
            }
            int length = this.f8399u.length;
            int i5 = 0;
            int i6 = -1;
            int i7 = 7;
            while (true) {
                int i8 = 2;
                if (i5 >= length) {
                    break;
                }
                Format t2 = this.f8399u[i5].m282t();
                C5817h0.m2418v(t2);
                String str3 = t2.f22205l;
                if (!MimeTypes.m565m(str3)) {
                    if (MimeTypes.m567k(str3)) {
                        i8 = 1;
                    } else {
                        i8 = MimeTypes.m566l(str3) ? 3 : 7;
                    }
                }
                if (m8917B(i8) > m8917B(i7)) {
                    i6 = i5;
                    i7 = i8;
                } else if (i8 == i7 && i6 != -1) {
                    i6 = -1;
                }
                i5++;
            }
            TrackGroup q0Var = this.f8376c.f8279h;
            int i9 = q0Var.f27205a;
            this.f8366U = -1;
            this.f8365T = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                this.f8365T[i10] = i10;
            }
            TrackGroup[] q0VarArr = new TrackGroup[length];
            for (int i11 = 0; i11 < length; i11++) {
                Format t3 = this.f8399u[i11].m282t();
                C5817h0.m2418v(t3);
                if (i11 == i6) {
                    Format[] y0VarArr = new Format[i9];
                    if (i9 == 1) {
                        y0VarArr[0] = t3.m2580e(q0Var.f27206b[0]);
                    } else {
                        for (int i12 = 0; i12 < i9; i12++) {
                            y0VarArr[i12] = m8906y(q0Var.f27206b[i12], t3, true);
                        }
                    }
                    q0VarArr[i11] = new TrackGroup(y0VarArr);
                    this.f8366U = i11;
                } else {
                    q0VarArr[i11] = new TrackGroup(m8906y((i7 != 2 || !MimeTypes.m567k(t3.f22205l)) ? null : this.f8380e, t3, false));
                }
            }
            this.f8363R = m8907x(q0VarArr);
            if (this.f8364S == null) {
                z = true;
            }
            C5817h0.m2426r(z);
            this.f8364S = Collections.emptySet();
            this.f8358C = true;
            ((HlsMediaPeriod) this.f8374b).m8922q();
        }
    }

    /* renamed from: E */
    public void m8914E() {
        this.f8387i.m1849f(Integer.MIN_VALUE);
        HlsChunkSource iVar = this.f8376c;
        IOException iOException = iVar.f8284m;
        if (iOException == null) {
            Uri uri = iVar.f8285n;
            if (uri != null && iVar.f8289r) {
                ((DefaultHlsPlaylistTracker) iVar.f8278g).m8718f(uri);
                return;
            }
            return;
        }
        throw iOException;
    }

    /* renamed from: F */
    public void m8913F(TrackGroup[] q0VarArr, int i, int... iArr) {
        this.f8363R = m8907x(q0VarArr);
        this.f8364S = new HashSet();
        for (int i2 : iArr) {
            this.f8364S.add(this.f8363R.f27211b[i2]);
        }
        this.f8366U = i;
        Handler handler = this.f8395q;
        final AbstractC1719b bVar = this.f8374b;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: tencent.e6.c
            @Override // java.lang.Runnable
            public final void run() {
                ((HlsMediaPeriod) HlsSampleStreamWrapper.AbstractC1719b.this).m8922q();
            }
        });
        this.f8358C = true;
    }

    /* renamed from: G */
    public final void m8912G() {
        for (C1721d dVar : this.f8399u) {
            dVar.m304E(this.f8373a0);
        }
        this.f8373a0 = false;
    }

    /* renamed from: H */
    public boolean m8911H(long j, boolean z) {
        boolean z2;
        this.f8370Y = j;
        if (m8916C()) {
            this.f8371Z = j;
            return true;
        }
        if (this.f8357B && !z) {
            int length = this.f8399u.length;
            for (int i = 0; i < length; i++) {
                if (!this.f8399u[i].m302G(j, false) && (this.f8369X[i] || !this.f8367V)) {
                    z2 = false;
                    break;
                }
            }
            z2 = true;
            if (z2) {
                return false;
            }
        }
        this.f8371Z = j;
        this.f8377c0 = false;
        this.f8391m.clear();
        if (this.f8387i.m1850e()) {
            if (this.f8357B) {
                for (C1721d dVar : this.f8399u) {
                    dVar.m292j();
                }
            }
            this.f8387i.m1853b();
        } else {
            this.f8387i.f23556c = null;
            m8912G();
        }
        return true;
    }

    /* renamed from: I */
    public void m8910I(long j) {
        C1721d[] dVarArr;
        if (this.f8381e0 != j) {
            this.f8381e0 = j;
            for (C1721d dVar : this.f8399u) {
                if (dVar.f27126G != j) {
                    dVar.f27126G = j;
                    dVar.f27120A = true;
                }
            }
        }
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: a */
    public void mo333a(SeekMap rVar) {
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    public boolean mo219b() {
        return this.f8387i.m1850e();
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    public long mo217d() {
        if (m8916C()) {
            return this.f8371Z;
        }
        if (this.f8377c0) {
            return Long.MIN_VALUE;
        }
        return m8918A().f5891h;
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    public long mo216e() {
        ArrayList<HlsMediaChunk> arrayList;
        if (this.f8377c0) {
            return Long.MIN_VALUE;
        }
        if (m8916C()) {
            return this.f8371Z;
        }
        long j = this.f8370Y;
        HlsMediaChunk A = m8918A();
        if (!A.f8310H) {
            A = this.f8391m.size() > 1 ? this.f8391m.get(arrayList.size() - 2) : null;
        }
        if (A != null) {
            j = Math.max(j, A.f5891h);
        }
        if (this.f8357B) {
            for (C1721d dVar : this.f8399u) {
                j = Math.max(j, dVar.m287o());
            }
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0112  */
    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo215f(long r57) {
        /*
            Method dump skipped, instructions count: 1421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p153e6.HlsSampleStreamWrapper.mo215f(long):boolean");
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: g */
    public void mo332g() {
        this.f8379d0 = true;
        this.f8395q.post(this.f8394p);
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    public void mo214h(long j) {
        int i;
        if (!this.f8387i.m1851d() && !m8916C()) {
            if (this.f8387i.m1850e()) {
                Objects.requireNonNull(this.f8398t);
                HlsChunkSource iVar = this.f8376c;
                if (iVar.f8284m != null ? false : iVar.f8287p.m3104b(j, this.f8398t, this.f8392n)) {
                    this.f8387i.m1853b();
                    return;
                }
                return;
            }
            int size = this.f8392n.size();
            while (size > 0 && this.f8376c.m8933b(this.f8392n.get(size - 1)) == 2) {
                size--;
            }
            if (size < this.f8392n.size()) {
                m8905z(size);
            }
            HlsChunkSource iVar2 = this.f8376c;
            List<HlsMediaChunk> list = this.f8392n;
            if (iVar2.f8284m != null || iVar2.f8287p.length() < 2) {
                i = list.size();
            } else {
                i = iVar2.f8287p.mo3100h(j, list);
            }
            if (i < this.f8391m.size()) {
                m8905z(i);
            }
        }
    }

    @Override // tencent.p804z5.SampleQueue.AbstractC7158d
    /* renamed from: i */
    public void mo275i(Format y0Var) {
        this.f8395q.post(this.f8393o);
    }

    @Override // tencent.p712w6.Loader.AbstractC6147f
    /* renamed from: j */
    public void mo331j() {
        for (C1721d dVar : this.f8399u) {
            dVar.m305D();
        }
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: k */
    public void mo330k(Chunk fVar, long j, long j2, boolean z) {
        Chunk fVar2 = fVar;
        this.f8398t = null;
        long j3 = fVar2.f5884a;
        DataSpec mVar = fVar2.f5885b;
        StatsDataSource b0Var = fVar2.f5892i;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        Objects.requireNonNull(this.f8386h);
        this.f8388j.m352e(xVar, fVar2.f5886c, this.f8372a, fVar2.f5887d, fVar2.f5888e, fVar2.f5889f, fVar2.f5890g, fVar2.f5891h);
        if (!z) {
            if (m8916C() || this.f8359D == 0) {
                m8912G();
            }
            if (this.f8359D > 0) {
                ((HlsMediaPeriod) this.f8374b).mo212j(this);
            }
        }
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: p */
    public Loader.C6144c mo329p(Chunk fVar, long j, long j2, IOException iOException, int i) {
        boolean z;
        Loader.C6144c cVar;
        int i2;
        int i3;
        Chunk fVar2 = fVar;
        boolean z2 = fVar2 instanceof HlsMediaChunk;
        if (z2 && !((HlsMediaChunk) fVar2).f8313K && (iOException instanceof HttpDataSource.C6140f) && ((i3 = ((HttpDataSource.C6140f) iOException).responseCode) == 410 || i3 == 404)) {
            return Loader.f23551d;
        }
        long j3 = fVar2.f5892i.f23432b;
        long j4 = fVar2.f5884a;
        DataSpec mVar = fVar2.f5885b;
        StatsDataSource b0Var = fVar2.f5892i;
        LoadEventInfo xVar = new LoadEventInfo(j4, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, j3);
        C.m2787c(fVar2.f5890g);
        C.m2787c(fVar2.f5891h);
        DefaultLoadErrorHandlingPolicy rVar = (DefaultLoadErrorHandlingPolicy) this.f8386h;
        long j5 = (!(iOException instanceof HttpDataSource.C6140f) || !((i2 = ((HttpDataSource.C6140f) iOException).responseCode) == 403 || i2 == 404 || i2 == 410 || i2 == 416 || i2 == 500 || i2 == 503)) ? -9223372036854775807L : 60000L;
        boolean z3 = false;
        if (j5 != -9223372036854775807L) {
            HlsChunkSource iVar = this.f8376c;
            ExoTrackSelection gVar = iVar.f8287p;
            z = gVar.mo3105a(gVar.mo3083t(iVar.f8279h.m238a(fVar2.f5887d)), j5);
        } else {
            z = false;
        }
        if (z) {
            if (z2 && j3 == 0) {
                ArrayList<HlsMediaChunk> arrayList = this.f8391m;
                if (arrayList.remove(arrayList.size() - 1) == fVar2) {
                    z3 = true;
                }
                C5817h0.m2426r(z3);
                if (this.f8391m.isEmpty()) {
                    this.f8371Z = this.f8370Y;
                } else {
                    ((HlsMediaChunk) AnimatorSetCompat.m2361T(this.f8391m)).f8312J = true;
                }
            }
            cVar = Loader.f23552e;
        } else {
            DefaultLoadErrorHandlingPolicy rVar2 = (DefaultLoadErrorHandlingPolicy) this.f8386h;
            long m = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.C6136b) || (iOException instanceof Loader.C6149h)) ? -9223372036854775807L : outline.m3615m(i, -1, IjkMediaCodecInfo.RANK_MAX, 5000);
            if (m != -9223372036854775807L) {
                cVar = Loader.m1852c(false, m);
            } else {
                cVar = Loader.f23553f;
            }
        }
        Loader.C6144c cVar2 = cVar;
        boolean z4 = !cVar2.m1846a();
        this.f8388j.m347j(xVar, fVar2.f5886c, this.f8372a, fVar2.f5887d, fVar2.f5888e, fVar2.f5889f, fVar2.f5890g, fVar2.f5891h, iOException, z4);
        if (z4) {
            this.f8398t = null;
            Objects.requireNonNull(this.f8386h);
        }
        if (z) {
            if (!this.f8358C) {
                mo215f(this.f8370Y);
            } else {
                ((HlsMediaPeriod) this.f8374b).mo212j(this);
            }
        }
        return cVar2;
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: q */
    public TrackOutput mo328q(int i, int i2) {
        TrackOutput tVar;
        Set<Integer> set = f8355h0;
        boolean z = false;
        C1721d dVar = null;
        if (set.contains(Integer.valueOf(i2))) {
            C5817h0.m2460f(set.contains(Integer.valueOf(i2)));
            int i3 = this.f8402x.get(i2, -1);
            if (i3 != -1) {
                if (this.f8401w.add(Integer.valueOf(i2))) {
                    this.f8400v[i3] = i;
                }
                if (this.f8400v[i3] == i) {
                    tVar = this.f8399u[i3];
                } else {
                    tVar = m8908w(i, i2);
                }
                dVar = tVar;
            }
        } else {
            int i4 = 0;
            while (true) {
                C1721d[] dVarArr = this.f8399u;
                if (i4 >= dVarArr.length) {
                    break;
                } else if (this.f8400v[i4] == i) {
                    dVar = dVarArr[i4];
                    break;
                } else {
                    i4++;
                }
            }
        }
        if (dVar == null) {
            if (this.f8379d0) {
                return m8908w(i, i2);
            }
            int length = this.f8399u.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            C1721d dVar2 = new C1721d(this.f8378d, this.f8395q.getLooper(), this.f8382f, this.f8384g, this.f8397s, null);
            dVar2.f27148u = this.f8370Y;
            if (z) {
                dVar2.f8414J = this.f8383f0;
                dVar2.f27120A = true;
            }
            dVar2.m301H(this.f8381e0);
            HlsMediaChunk mVar = this.f8385g0;
            if (mVar != null) {
                dVar2.f27123D = mVar.f8314k;
            }
            dVar2.f27134g = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.f8400v, i5);
            this.f8400v = copyOf;
            copyOf[length] = i;
            C1721d[] dVarArr2 = this.f8399u;
            int i6 = C6958m0.f26345a;
            Object[] copyOf2 = Arrays.copyOf(dVarArr2, dVarArr2.length + 1);
            copyOf2[dVarArr2.length] = dVar2;
            this.f8399u = (C1721d[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f8369X, i5);
            this.f8369X = copyOf3;
            copyOf3[length] = z;
            this.f8367V = copyOf3[length] | this.f8367V;
            this.f8401w.add(Integer.valueOf(i2));
            this.f8402x.append(i2, length);
            if (m8917B(i2) > m8917B(this.f8404z)) {
                this.f8356A = length;
                this.f8404z = i2;
            }
            this.f8368W = Arrays.copyOf(this.f8368W, i5);
            dVar = dVar2;
        }
        if (i2 != 5) {
            return dVar;
        }
        if (this.f8403y == null) {
            this.f8403y = new C1720c(dVar, this.f8389k);
        }
        return this.f8403y;
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: r */
    public void mo327r(Chunk fVar, long j, long j2) {
        Chunk fVar2 = fVar;
        this.f8398t = null;
        HlsChunkSource iVar = this.f8376c;
        Objects.requireNonNull(iVar);
        if (fVar2 instanceof HlsChunkSource.C1713a) {
            HlsChunkSource.C1713a aVar = (HlsChunkSource.C1713a) fVar2;
            iVar.f8283l = aVar.f5928j;
            FullSegmentEncryptionKeyCache hVar = iVar.f8281j;
            Uri uri = aVar.f5885b.f23474a;
            byte[] bArr = aVar.f8290l;
            Objects.requireNonNull(bArr);
            LinkedHashMap<Uri, byte[]> linkedHashMap = hVar.f8271a;
            Objects.requireNonNull(uri);
            linkedHashMap.put(uri, bArr);
        }
        long j3 = fVar2.f5884a;
        DataSpec mVar = fVar2.f5885b;
        StatsDataSource b0Var = fVar2.f5892i;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        Objects.requireNonNull(this.f8386h);
        this.f8388j.m349h(xVar, fVar2.f5886c, this.f8372a, fVar2.f5887d, fVar2.f5888e, fVar2.f5889f, fVar2.f5890g, fVar2.f5891h);
        if (!this.f8358C) {
            mo215f(this.f8370Y);
        } else {
            ((HlsMediaPeriod) this.f8374b).mo212j(this);
        }
    }

    @EnsuresNonNull({"trackGroups", "optionalTrackGroups"})
    /* renamed from: v */
    public final void m8909v() {
        C5817h0.m2426r(this.f8358C);
        Objects.requireNonNull(this.f8363R);
        Objects.requireNonNull(this.f8364S);
    }

    /* renamed from: x */
    public final TrackGroupArray m8907x(TrackGroup[] q0VarArr) {
        for (int i = 0; i < q0VarArr.length; i++) {
            TrackGroup q0Var = q0VarArr[i];
            Format[] y0VarArr = new Format[q0Var.f27205a];
            for (int i2 = 0; i2 < q0Var.f27205a; i2++) {
                Format y0Var = q0Var.f27206b[i2];
                y0VarArr[i2] = y0Var.m2583b(this.f8382f.mo9748c(y0Var));
            }
            q0VarArr[i] = new TrackGroup(y0VarArr);
        }
        return new TrackGroupArray(q0VarArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        r0 = false;
     */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m8905z(int r11) {
        /*
            r10 = this;
            tencent.w6.x r0 = r10.f8387i
            boolean r0 = r0.m1850e()
            r1 = 1
            r0 = r0 ^ r1
            tencent.p681v6.C5817h0.m2426r(r0)
        Lb:
            java.util.ArrayList<tencent.e6.m> r0 = r10.f8391m
            int r0 = r0.size()
            r2 = -1
            r3 = 0
            if (r11 >= r0) goto L56
            r0 = r11
        L16:
            java.util.ArrayList<tencent.e6.m> r4 = r10.f8391m
            int r4 = r4.size()
            if (r0 >= r4) goto L2e
            java.util.ArrayList<tencent.e6.m> r4 = r10.f8391m
            java.lang.Object r4 = r4.get(r0)
            tencent.e6.m r4 = (tencent.p153e6.HlsMediaChunk) r4
            boolean r4 = r4.f8317n
            if (r4 == 0) goto L2b
            goto L4a
        L2b:
            int r0 = r0 + 1
            goto L16
        L2e:
            java.util.ArrayList<tencent.e6.m> r0 = r10.f8391m
            java.lang.Object r0 = r0.get(r11)
            tencent.e6.m r0 = (tencent.p153e6.HlsMediaChunk) r0
            r4 = r3
        L37:
            tencent.e6.q$d[] r5 = r10.f8399u
            int r5 = r5.length
            if (r4 >= r5) goto L4f
            int r5 = r0.m8926g(r4)
            tencent.e6.q$d[] r6 = r10.f8399u
            r6 = r6[r4]
            int r6 = r6.m285q()
            if (r6 <= r5) goto L4c
        L4a:
            r0 = r3
            goto L50
        L4c:
            int r4 = r4 + 1
            goto L37
        L4f:
            r0 = r1
        L50:
            if (r0 == 0) goto L53
            goto L57
        L53:
            int r11 = r11 + 1
            goto Lb
        L56:
            r11 = r2
        L57:
            if (r11 != r2) goto L5a
            return
        L5a:
            tencent.e6.m r0 = r10.m8918A()
            long r8 = r0.f5891h
            java.util.ArrayList<tencent.e6.m> r0 = r10.f8391m
            java.lang.Object r0 = r0.get(r11)
            tencent.e6.m r0 = (tencent.p153e6.HlsMediaChunk) r0
            java.util.ArrayList<tencent.e6.m> r2 = r10.f8391m
            int r4 = r2.size()
            tencent.p774y6.C6958m0.m638O(r2, r11, r4)
            r11 = r3
        L72:
            tencent.e6.q$d[] r2 = r10.f8399u
            int r2 = r2.length
            if (r11 >= r2) goto L85
            int r2 = r0.m8926g(r11)
            tencent.e6.q$d[] r4 = r10.f8399u
            r4 = r4[r11]
            r4.m290l(r2)
            int r11 = r11 + 1
            goto L72
        L85:
            java.util.ArrayList<tencent.e6.m> r11 = r10.f8391m
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L92
            long r1 = r10.f8370Y
            r10.f8371Z = r1
            goto L9c
        L92:
            java.util.ArrayList<tencent.e6.m> r11 = r10.f8391m
            java.lang.Object r11 = tencent.p682v7.AnimatorSetCompat.m2361T(r11)
            tencent.e6.m r11 = (tencent.p153e6.HlsMediaChunk) r11
            r11.f8312J = r1
        L9c:
            r10.f8377c0 = r3
            tencent.z5.e0$a r4 = r10.f8388j
            int r5 = r10.f8404z
            long r6 = r0.f5890g
            r4.m341p(r5, r6, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p153e6.HlsSampleStreamWrapper.m8905z(int):void");
    }
}
