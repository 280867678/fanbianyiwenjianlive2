package tencent.p432n5;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.q */
/* loaded from: classes.dex */
public final class H263Reader implements ElementaryStreamReader {

    /* renamed from: l */
    public static final float[] f14491l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: a */
    public final UserDataReader f14492a;

    /* renamed from: f */
    public C3403b f14497f;

    /* renamed from: g */
    public long f14498g;

    /* renamed from: h */
    public String f14499h;

    /* renamed from: i */
    public TrackOutput f14500i;

    /* renamed from: j */
    public boolean f14501j;

    /* renamed from: k */
    public long f14502k;

    /* renamed from: c */
    public final boolean[] f14494c = new boolean[4];

    /* renamed from: d */
    public final C3402a f14495d = new C3402a(RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: e */
    public final NalUnitTargetBuffer f14496e = new NalUnitTargetBuffer(178, RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: b */
    public final ParsableByteArray f14493b = new ParsableByteArray();

    /* compiled from: H263Reader.java */
    /* renamed from: tencent.n5.q$a */
    /* loaded from: classes.dex */
    public static final class C3402a {

        /* renamed from: f */
        public static final byte[] f14503f = {0, 0, 1};

        /* renamed from: a */
        public boolean f14504a;

        /* renamed from: b */
        public int f14505b;

        /* renamed from: c */
        public int f14506c;

        /* renamed from: d */
        public int f14507d;

        /* renamed from: e */
        public byte[] f14508e;

        public C3402a(int i) {
            this.f14508e = new byte[i];
        }

        /* renamed from: a */
        public void m6854a(byte[] bArr, int i, int i2) {
            if (this.f14504a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f14508e;
                int length = bArr2.length;
                int i4 = this.f14506c;
                if (length < i4 + i3) {
                    this.f14508e = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f14508e, this.f14506c, i3);
                this.f14506c += i3;
            }
        }

        /* renamed from: b */
        public void m6853b() {
            this.f14504a = false;
            this.f14506c = 0;
            this.f14505b = 0;
        }
    }

    /* compiled from: H263Reader.java */
    /* renamed from: tencent.n5.q$b */
    /* loaded from: classes.dex */
    public static final class C3403b {

        /* renamed from: a */
        public final TrackOutput f14509a;

        /* renamed from: b */
        public boolean f14510b;

        /* renamed from: c */
        public boolean f14511c;

        /* renamed from: d */
        public boolean f14512d;

        /* renamed from: e */
        public int f14513e;

        /* renamed from: f */
        public int f14514f;

        /* renamed from: g */
        public long f14515g;

        /* renamed from: h */
        public long f14516h;

        public C3403b(TrackOutput tVar) {
            this.f14509a = tVar;
        }

        /* renamed from: a */
        public void m6852a(byte[] bArr, int i, int i2) {
            if (this.f14511c) {
                int i3 = this.f14514f;
                int i4 = (i + 1) - i3;
                if (i4 < i2) {
                    this.f14512d = ((bArr[i4] & 192) >> 6) == 0;
                    this.f14511c = false;
                    return;
                }
                this.f14514f = (i2 - i) + i3;
            }
        }
    }

    public H263Reader(UserDataReader j0Var) {
        this.f14492a = j0Var;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        NalUnitUtil.m564a(this.f14494c);
        this.f14495d.m6853b();
        C3403b bVar = this.f14497f;
        if (bVar != null) {
            bVar.f14510b = false;
            bVar.f14511c = false;
            bVar.f14512d = false;
            bVar.f14513e = -1;
        }
        NalUnitTargetBuffer wVar = this.f14496e;
        if (wVar != null) {
            wVar.m6839c();
        }
        this.f14498g = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ec  */
    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6845c(tencent.p774y6.ParsableByteArray r26) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.H263Reader.mo6845c(tencent.y6.b0):void");
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        this.f14502k = j;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        this.f14499h = dVar.m6869b();
        TrackOutput q = iVar.mo328q(dVar.m6868c(), 2);
        this.f14500i = q;
        this.f14497f = new C3403b(q);
        UserDataReader j0Var = this.f14492a;
        if (j0Var != null) {
            j0Var.m6865b(iVar, dVar);
        }
    }
}
