package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.source.n */
/* loaded from: classes.dex */
final class ExtractorMediaPeriod implements ExtractorOutput, MediaPeriod, SampleQueue.AbstractC2398b, Loader.AbstractC2474a<C2356a>, Loader.AbstractC2477d {

    /* renamed from: a */
    private static final long f16576a = 10000;

    /* renamed from: A */
    private TrackGroupArray f16577A;

    /* renamed from: C */
    private boolean[] f16579C;

    /* renamed from: D */
    private boolean[] f16580D;

    /* renamed from: E */
    private boolean[] f16581E;

    /* renamed from: F */
    private boolean f16582F;

    /* renamed from: H */
    private long f16584H;

    /* renamed from: J */
    private boolean f16586J;

    /* renamed from: K */
    private int f16587K;

    /* renamed from: L */
    private boolean f16588L;

    /* renamed from: M */
    private boolean f16589M;

    /* renamed from: b */
    private final Uri f16590b;

    /* renamed from: c */
    private final DataSource f16591c;

    /* renamed from: d */
    private final int f16592d;

    /* renamed from: e */
    private final MediaSourceEventListener.C2383a f16593e;

    /* renamed from: f */
    private final AbstractC2358c f16594f;

    /* renamed from: g */
    private final Allocator f16595g;
    @Nullable

    /* renamed from: h */
    private final String f16596h;

    /* renamed from: i */
    private final long f16597i;

    /* renamed from: k */
    private final C2357b f16599k;
    @Nullable

    /* renamed from: p */
    private MediaPeriod.AbstractC2366a f16604p;

    /* renamed from: q */
    private SeekMap f16605q;

    /* renamed from: t */
    private boolean f16608t;

    /* renamed from: u */
    private boolean f16609u;

    /* renamed from: v */
    private int f16610v;

    /* renamed from: w */
    private boolean f16611w;

    /* renamed from: x */
    private boolean f16612x;

    /* renamed from: y */
    private boolean f16613y;

    /* renamed from: z */
    private int f16614z;

    /* renamed from: j */
    private final Loader f16598j = new Loader("Loader:ExtractorMediaPeriod");

    /* renamed from: l */
    private final ConditionVariable f16600l = new ConditionVariable();

    /* renamed from: m */
    private final Runnable f16601m = new Runnable() { // from class: com.google.android.exoplayer2.source.n.1
        @Override // java.lang.Runnable
        public void run() {
            ExtractorMediaPeriod.this.m21592j();
        }
    };

    /* renamed from: n */
    private final Runnable f16602n = new Runnable() { // from class: com.google.android.exoplayer2.source.n.2
        @Override // java.lang.Runnable
        public void run() {
            if (!ExtractorMediaPeriod.this.f16589M) {
                ExtractorMediaPeriod.this.f16604p.mo21342a((MediaPeriod.AbstractC2366a) ExtractorMediaPeriod.this);
            }
        }
    };

    /* renamed from: o */
    private final Handler f16603o = new Handler();

    /* renamed from: s */
    private int[] f16607s = new int[0];

    /* renamed from: r */
    private SampleQueue[] f16606r = new SampleQueue[0];

    /* renamed from: I */
    private long f16585I = C2061C.f13111b;

    /* renamed from: G */
    private long f16583G = -1;

    /* renamed from: B */
    private long f16578B = C2061C.f13111b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.n$c */
    /* loaded from: classes.dex */
    public interface AbstractC2358c {
        /* renamed from: a */
        void mo21579a(long j, boolean z);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo21346a(long j) {
    }

    public ExtractorMediaPeriod(Uri uri, DataSource hVar, Extractor[] eVarArr, int i, MediaSourceEventListener.C2383a aVar, AbstractC2358c cVar, Allocator bVar, @Nullable String str, int i2) {
        this.f16590b = uri;
        this.f16591c = hVar;
        this.f16592d = i;
        this.f16593e = aVar;
        this.f16594f = cVar;
        this.f16595g = bVar;
        this.f16596h = str;
        this.f16597i = i2;
        this.f16599k = new C2357b(eVarArr, this);
        this.f16610v = i == -1 ? 3 : i;
        aVar.m21451a();
    }

    /* renamed from: f */
    public void m21597f() {
        if (this.f16609u) {
            for (SampleQueue wVar : this.f16606r) {
                wVar.m21356m();
            }
        }
        this.f16598j.m20646a(this);
        this.f16603o.removeCallbacksAndMessages(null);
        this.f16604p = null;
        this.f16589M = true;
        this.f16593e.m21434b();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2477d
    /* renamed from: g */
    public void mo20629g() {
        for (SampleQueue wVar : this.f16606r) {
            wVar.m21390a();
        }
        this.f16599k.m21582a();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21425a(MediaPeriod.AbstractC2366a aVar, long j) {
        this.f16604p = aVar;
        this.f16600l.m20286a();
        m21591k();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: j_ */
    public void mo21418j_() throws IOException {
        m21594h();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo21422b() {
        return this.f16577A;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21423a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        Assertions.m20400b(this.f16609u);
        int i = this.f16614z;
        int i2 = 0;
        for (int i3 = 0; i3 < fVarArr.length; i3++) {
            if (xVarArr[i3] != null && (fVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((C2359d) xVarArr[i3]).f16633b;
                Assertions.m20400b(this.f16579C[i4]);
                this.f16614z--;
                this.f16579C[i4] = false;
                xVarArr[i3] = null;
            }
        }
        boolean z = !this.f16611w ? j != 0 : i == 0;
        for (int i5 = 0; i5 < fVarArr.length; i5++) {
            if (xVarArr[i5] == null && fVarArr[i5] != null) {
                TrackSelection fVar = fVarArr[i5];
                Assertions.m20400b(fVar.mo20901g() == 1);
                Assertions.m20400b(fVar.mo20907b(0) == 0);
                int a = this.f16577A.m22209a(fVar.mo20902f());
                Assertions.m20400b(!this.f16579C[a]);
                this.f16614z++;
                this.f16579C[a] = true;
                xVarArr[i5] = new C2359d(a);
                zArr2[i5] = true;
                if (!z) {
                    SampleQueue wVar = this.f16606r[a];
                    wVar.m21358k();
                    z = wVar.m21371b(j, true, true) == -1 && wVar.m21363f() != 0;
                }
            }
        }
        if (this.f16614z == 0) {
            this.f16586J = false;
            this.f16612x = false;
            if (this.f16598j.m20642b()) {
                SampleQueue[] wVarArr = this.f16606r;
                int length = wVarArr.length;
                while (i2 < length) {
                    wVarArr[i2].m21356m();
                    i2++;
                }
                this.f16598j.m20640c();
            } else {
                SampleQueue[] wVarArr2 = this.f16606r;
                int length2 = wVarArr2.length;
                while (i2 < length2) {
                    wVarArr2[i2].m21390a();
                    i2++;
                }
            }
        } else if (z) {
            j = mo21421b(j);
            while (i2 < xVarArr.length) {
                if (xVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f16611w = true;
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21426a(long j, boolean z) {
        int length = this.f16606r.length;
        for (int i = 0; i < length; i++) {
            this.f16606r[i].m21385a(j, z, this.f16579C[i]);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        if (this.f16588L || this.f16586J) {
            return false;
        }
        if (this.f16609u && this.f16614z == 0) {
            return false;
        }
        boolean a = this.f16600l.m20286a();
        if (this.f16598j.m20642b()) {
            return a;
        }
        m21591k();
        return true;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo21343e() {
        if (this.f16614z == 0) {
            return Long.MIN_VALUE;
        }
        return mo21344d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo21419c() {
        if (!this.f16613y) {
            this.f16593e.m21429c();
            this.f16613y = true;
        }
        if (!this.f16612x) {
            return C2061C.f13111b;
        }
        if (!this.f16588L && m21590l() <= this.f16587K) {
            return C2061C.f13111b;
        }
        this.f16612x = false;
        return this.f16584H;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo21344d() {
        long j;
        if (this.f16588L) {
            return Long.MIN_VALUE;
        }
        if (m21588n()) {
            return this.f16585I;
        }
        if (this.f16582F) {
            j = Long.MAX_VALUE;
            int length = this.f16606r.length;
            for (int i = 0; i < length; i++) {
                if (this.f16580D[i]) {
                    j = Math.min(j, this.f16606r[i].m21360i());
                }
            }
        } else {
            j = m21589m();
        }
        return j == Long.MIN_VALUE ? this.f16584H : j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo21421b(long j) {
        if (!this.f16605q.mo22955a()) {
            j = 0;
        }
        this.f16584H = j;
        this.f16612x = false;
        if (!m21588n() && m21600d(j)) {
            return j;
        }
        this.f16586J = false;
        this.f16585I = j;
        this.f16588L = false;
        if (this.f16598j.m20642b()) {
            this.f16598j.m20640c();
        } else {
            for (SampleQueue wVar : this.f16606r) {
                wVar.m21390a();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21427a(long j, SeekParameters aaVar) {
        if (!this.f16605q.mo22955a()) {
            return 0L;
        }
        SeekMap.C2158a b = this.f16605q.mo22944b(j);
        return C2493ab.m20385a(j, aaVar, b.f14102a.f14751b, b.f14103b.f14751b);
    }

    /* renamed from: a */
    boolean m21616a(int i) {
        return !m21593i() && (this.f16588L || this.f16606r[i].m21367d());
    }

    /* renamed from: h */
    void m21594h() throws IOException {
        this.f16598j.mo20437a(this.f16610v);
    }

    /* renamed from: a */
    int m21613a(int i, FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (m21593i()) {
            return -3;
        }
        int a = this.f16606r[i].m21379a(mVar, decoderInputBuffer, z, this.f16588L, this.f16584H);
        if (a == -4) {
            m21604b(i);
        } else if (a == -3) {
            m21602c(i);
        }
        return a;
    }

    /* renamed from: a */
    int m21614a(int i, long j) {
        int i2 = 0;
        if (m21593i()) {
            return 0;
        }
        SampleQueue wVar = this.f16606r[i];
        if (!this.f16588L || j <= wVar.m21360i()) {
            int b = wVar.m21371b(j, true, true);
            if (b != -1) {
                i2 = b;
            }
        } else {
            i2 = wVar.m21355n();
        }
        if (i2 > 0) {
            m21604b(i);
        } else {
            m21602c(i);
        }
        return i2;
    }

    /* renamed from: b */
    private void m21604b(int i) {
        if (!this.f16581E[i]) {
            Format a = this.f16577A.m22210a(i).m22215a(0);
            this.f16593e.m21449a(MimeTypes.m20240h(a.f13187h), a, 0, (Object) null, this.f16584H);
            this.f16581E[i] = true;
        }
    }

    /* renamed from: c */
    private void m21602c(int i) {
        if (this.f16586J && this.f16580D[i] && !this.f16606r[i].m21367d()) {
            this.f16585I = 0L;
            this.f16586J = false;
            this.f16612x = true;
            this.f16584H = 0L;
            this.f16587K = 0;
            for (SampleQueue wVar : this.f16606r) {
                wVar.m21390a();
            }
            this.f16604p.mo21342a((MediaPeriod.AbstractC2366a) this);
        }
    }

    /* renamed from: i */
    private boolean m21593i() {
        return this.f16612x || m21588n();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20638a(C2356a aVar, long j, long j2) {
        if (this.f16578B == C2061C.f13111b) {
            long m = m21589m();
            this.f16578B = m == Long.MIN_VALUE ? 0L : m + 10000;
            this.f16594f.mo21579a(this.f16578B, this.f16605q.mo22955a());
        }
        this.f16593e.m21439a(aVar.f16626j, 1, -1, null, 0, null, aVar.f16625i, this.f16578B, j, j2, aVar.f16628l);
        m21611a(aVar);
        this.f16588L = true;
        this.f16604p.mo21342a((MediaPeriod.AbstractC2366a) this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20636a(C2356a aVar, long j, long j2, boolean z) {
        this.f16593e.m21431b(aVar.f16626j, 1, -1, null, 0, null, aVar.f16625i, this.f16578B, j, j2, aVar.f16628l);
        if (!z) {
            m21611a(aVar);
            for (SampleQueue wVar : this.f16606r) {
                wVar.m21390a();
            }
            if (this.f16614z > 0) {
                this.f16604p.mo21342a((MediaPeriod.AbstractC2366a) this);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo20637a(C2356a aVar, long j, long j2, IOException iOException) {
        boolean z;
        C2356a aVar2;
        boolean a = m21605a(iOException);
        this.f16593e.m21438a(aVar.f16626j, 1, -1, null, 0, null, aVar.f16625i, this.f16578B, j, j2, aVar.f16628l, iOException, a);
        m21611a(aVar);
        if (a) {
            return 3;
        }
        int l = m21590l();
        if (l > this.f16587K) {
            aVar2 = aVar;
            z = true;
        } else {
            aVar2 = aVar;
            z = false;
        }
        if (m21610a(aVar2, l)) {
            return z ? 1 : 0;
        }
        return 2;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo21615a(int i, int i2) {
        int length = this.f16606r.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.f16607s[i3] == i) {
                return this.f16606r[i3];
            }
        }
        SampleQueue wVar = new SampleQueue(this.f16595g);
        wVar.m21377a(this);
        int i4 = length + 1;
        this.f16607s = Arrays.copyOf(this.f16607s, i4);
        this.f16607s[length] = i;
        this.f16606r = (SampleQueue[]) Arrays.copyOf(this.f16606r, i4);
        this.f16606r[length] = wVar;
        return wVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo21617a() {
        this.f16608t = true;
        this.f16603o.post(this.f16601m);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo21612a(SeekMap mVar) {
        this.f16605q = mVar;
        this.f16603o.post(this.f16601m);
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.AbstractC2398b
    /* renamed from: a */
    public void mo21351a(Format format) {
        this.f16603o.post(this.f16601m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m21592j() {
        if (!(this.f16589M || this.f16609u || this.f16605q == null || !this.f16608t)) {
            for (SampleQueue wVar : this.f16606r) {
                if (wVar.m21361h() == null) {
                    return;
                }
            }
            this.f16600l.m20284b();
            int length = this.f16606r.length;
            TrackGroup[] trackGroupArr = new TrackGroup[length];
            this.f16580D = new boolean[length];
            this.f16579C = new boolean[length];
            this.f16581E = new boolean[length];
            this.f16578B = this.f16605q.mo22946b();
            int i = 0;
            while (true) {
                boolean z = true;
                if (i >= length) {
                    break;
                }
                Format h = this.f16606r[i].m21361h();
                trackGroupArr[i] = new TrackGroup(h);
                String str = h.f13187h;
                if (!MimeTypes.m20246b(str) && !MimeTypes.m20248a(str)) {
                    z = false;
                }
                this.f16580D[i] = z;
                this.f16582F = z | this.f16582F;
                i++;
            }
            this.f16577A = new TrackGroupArray(trackGroupArr);
            if (this.f16592d == -1 && this.f16583G == -1 && this.f16605q.mo22946b() == C2061C.f13111b) {
                this.f16610v = 6;
            }
            this.f16609u = true;
            this.f16594f.mo21579a(this.f16578B, this.f16605q.mo22955a());
            this.f16604p.mo21424a((MediaPeriod) this);
        }
    }

    /* renamed from: a */
    private void m21611a(C2356a aVar) {
        if (this.f16583G == -1) {
            this.f16583G = aVar.f16627k;
        }
    }

    /* renamed from: k */
    private void m21591k() {
        C2356a aVar = new C2356a(this.f16590b, this.f16591c, this.f16599k, this.f16600l);
        if (this.f16609u) {
            Assertions.m20400b(m21588n());
            long j = this.f16578B;
            if (j == C2061C.f13111b || this.f16585I < j) {
                aVar.m21587a(this.f16605q.mo22944b(this.f16585I).f14102a.f14752c, this.f16585I);
                this.f16585I = C2061C.f13111b;
            } else {
                this.f16588L = true;
                this.f16585I = C2061C.f13111b;
                return;
            }
        }
        this.f16587K = m21590l();
        this.f16593e.m21440a(aVar.f16626j, 1, -1, null, 0, null, aVar.f16625i, this.f16578B, this.f16598j.m20647a(aVar, this, this.f16610v));
    }

    /* renamed from: a */
    private boolean m21610a(C2356a aVar, int i) {
        SeekMap mVar;
        if (this.f16583G == -1 && ((mVar = this.f16605q) == null || mVar.mo22946b() == C2061C.f13111b)) {
            if (!this.f16609u || m21593i()) {
                this.f16612x = this.f16609u;
                this.f16584H = 0L;
                this.f16587K = 0;
                for (SampleQueue wVar : this.f16606r) {
                    wVar.m21390a();
                }
                aVar.m21587a(0L, 0L);
                return true;
            }
            this.f16586J = true;
            return false;
        }
        this.f16587K = i;
        return true;
    }

    /* renamed from: d */
    private boolean m21600d(long j) {
        int length = this.f16606r.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            SampleQueue wVar = this.f16606r[i];
            wVar.m21358k();
            if (wVar.m21371b(j, true, false) == -1) {
                z = false;
            }
            if (z || (!this.f16580D[i] && this.f16582F)) {
                i++;
            }
        }
        return false;
    }

    /* renamed from: l */
    private int m21590l() {
        int i = 0;
        for (SampleQueue wVar : this.f16606r) {
            i += wVar.m21370c();
        }
        return i;
    }

    /* renamed from: m */
    private long m21589m() {
        long j = Long.MIN_VALUE;
        for (SampleQueue wVar : this.f16606r) {
            j = Math.max(j, wVar.m21360i());
        }
        return j;
    }

    /* renamed from: n */
    private boolean m21588n() {
        return this.f16585I != C2061C.f13111b;
    }

    /* renamed from: a */
    private static boolean m21605a(IOException iOException) {
        return iOException instanceof UnrecognizedInputFormatException;
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.n$d */
    /* loaded from: classes.dex */
    private final class C2359d implements SampleStream {

        /* renamed from: b */
        private final int f16633b;

        public C2359d(int i) {
            this.f16633b = i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo21348b() {
            return ExtractorMediaPeriod.this.m21616a(this.f16633b);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: c */
        public void mo21347c() throws IOException {
            ExtractorMediaPeriod.this.m21594h();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo21350a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            return ExtractorMediaPeriod.this.m21613a(this.f16633b, mVar, decoderInputBuffer, z);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a_ */
        public int mo21349a_(long j) {
            return ExtractorMediaPeriod.this.m21614a(this.f16633b, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.n$a */
    /* loaded from: classes.dex */
    public final class C2356a implements Loader.AbstractC2476c {

        /* renamed from: b */
        private final Uri f16618b;

        /* renamed from: c */
        private final DataSource f16619c;

        /* renamed from: d */
        private final C2357b f16620d;

        /* renamed from: e */
        private final ConditionVariable f16621e;

        /* renamed from: g */
        private volatile boolean f16623g;

        /* renamed from: i */
        private long f16625i;

        /* renamed from: j */
        private DataSpec f16626j;

        /* renamed from: l */
        private long f16628l;

        /* renamed from: f */
        private final PositionHolder f16622f = new PositionHolder();

        /* renamed from: h */
        private boolean f16624h = true;

        /* renamed from: k */
        private long f16627k = -1;

        public C2356a(Uri uri, DataSource hVar, C2357b bVar, ConditionVariable fVar) {
            this.f16618b = (Uri) Assertions.m20406a(uri);
            this.f16619c = (DataSource) Assertions.m20406a(hVar);
            this.f16620d = (C2357b) Assertions.m20406a(bVar);
            this.f16621e = fVar;
        }

        /* renamed from: a */
        public void m21587a(long j, long j2) {
            this.f16622f.f14101a = j;
            this.f16625i = j2;
            this.f16624h = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
        /* renamed from: a */
        public void mo20436a() {
            this.f16623g = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
        /* renamed from: b */
        public void mo20434b() throws IOException, InterruptedException {
            Throwable th;
            int i = 0;
            while (i == 0 && !this.f16623g) {
                DefaultExtractorInput bVar = null;
                try {
                    long j = this.f16622f.f14101a;
                    this.f16626j = new DataSpec(this.f16618b, j, -1L, ExtractorMediaPeriod.this.f16596h);
                    this.f16627k = this.f16619c.mo9037a(this.f16626j);
                    if (this.f16627k != -1) {
                        this.f16627k += j;
                    }
                    bVar = new DefaultExtractorInput(this.f16619c, j, this.f16627k);
                    try {
                        Extractor a = this.f16620d.m21581a(bVar, this.f16619c.mo9033b());
                        if (this.f16624h) {
                            a.mo21708a(j, this.f16625i);
                            this.f16624h = false;
                        }
                        while (i == 0 && !this.f16623g) {
                            this.f16621e.m20283c();
                            i = a.mo21706a(bVar, this.f16622f);
                            if (bVar.mo23128c() > ExtractorMediaPeriod.this.f16597i + j) {
                                j = bVar.mo23128c();
                                this.f16621e.m20284b();
                                ExtractorMediaPeriod.this.f16603o.post(ExtractorMediaPeriod.this.f16602n);
                            }
                        }
                        if (i == 1) {
                            i = 0;
                        } else {
                            this.f16622f.f14101a = bVar.mo23128c();
                            this.f16628l = this.f16622f.f14101a - this.f16626j.f18004e;
                        }
                        C2493ab.m20374a(this.f16619c);
                    } catch (Throwable th2) {
                        th = th2;
                        if (!(i == 1 || bVar == null)) {
                            this.f16622f.f14101a = bVar.mo23128c();
                            this.f16628l = this.f16622f.f14101a - this.f16626j.f18004e;
                        }
                        C2493ab.m20374a(this.f16619c);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExtractorMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.n$b */
    /* loaded from: classes.dex */
    public static final class C2357b {

        /* renamed from: a */
        private final Extractor[] f16629a;

        /* renamed from: b */
        private final ExtractorOutput f16630b;

        /* renamed from: c */
        private Extractor f16631c;

        public C2357b(Extractor[] eVarArr, ExtractorOutput gVar) {
            this.f16629a = eVarArr;
            this.f16630b = gVar;
        }

        /* renamed from: a */
        public Extractor m21581a(ExtractorInput fVar, Uri uri) throws IOException, InterruptedException {
            Extractor eVar = this.f16631c;
            if (eVar != null) {
                return eVar;
            }
            Extractor[] eVarArr = this.f16629a;
            int length = eVarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Extractor eVar2 = eVarArr[i];
                try {
                } catch (EOFException unused) {
                } catch (Throwable th) {
                    fVar.mo23139a();
                    throw th;
                }
                if (eVar2.mo21707a(fVar)) {
                    this.f16631c = eVar2;
                    fVar.mo23139a();
                    break;
                }
                continue;
                fVar.mo23139a();
                i++;
            }
            Extractor eVar3 = this.f16631c;
            if (eVar3 != null) {
                eVar3.mo21705a(this.f16630b);
                return this.f16631c;
            }
            throw new UnrecognizedInputFormatException("None of the available extractors (" + C2493ab.m20353a(this.f16629a) + ") could read the stream.", uri);
        }

        /* renamed from: a */
        public void m21582a() {
            Extractor eVar = this.f16631c;
            if (eVar != null) {
                eVar.mo21704c();
                this.f16631c = null;
            }
        }
    }
}
