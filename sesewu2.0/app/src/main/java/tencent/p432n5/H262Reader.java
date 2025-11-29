package tencent.p432n5;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.p */
/* loaded from: classes.dex */
public final class H262Reader implements ElementaryStreamReader {

    /* renamed from: q */
    public static final double[] f14469q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a */
    public String f14470a;

    /* renamed from: b */
    public TrackOutput f14471b;

    /* renamed from: c */
    public final UserDataReader f14472c;

    /* renamed from: d */
    public final ParsableByteArray f14473d;

    /* renamed from: e */
    public final NalUnitTargetBuffer f14474e;

    /* renamed from: f */
    public final boolean[] f14475f = new boolean[4];

    /* renamed from: g */
    public final C3401a f14476g = new C3401a(RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: h */
    public long f14477h;

    /* renamed from: i */
    public boolean f14478i;

    /* renamed from: j */
    public boolean f14479j;

    /* renamed from: k */
    public long f14480k;

    /* renamed from: l */
    public long f14481l;

    /* renamed from: m */
    public long f14482m;

    /* renamed from: n */
    public long f14483n;

    /* renamed from: o */
    public boolean f14484o;

    /* renamed from: p */
    public boolean f14485p;

    /* compiled from: H262Reader.java */
    /* renamed from: tencent.n5.p$a */
    /* loaded from: classes.dex */
    public static final class C3401a {

        /* renamed from: e */
        public static final byte[] f14486e = {0, 0, 1};

        /* renamed from: a */
        public boolean f14487a;

        /* renamed from: b */
        public int f14488b;

        /* renamed from: c */
        public int f14489c;

        /* renamed from: d */
        public byte[] f14490d;

        public C3401a(int i) {
            this.f14490d = new byte[i];
        }

        /* renamed from: a */
        public void m6855a(byte[] bArr, int i, int i2) {
            if (this.f14487a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f14490d;
                int length = bArr2.length;
                int i4 = this.f14488b;
                if (length < i4 + i3) {
                    this.f14490d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f14490d, this.f14488b, i3);
                this.f14488b += i3;
            }
        }
    }

    public H262Reader(UserDataReader j0Var) {
        this.f14472c = j0Var;
        if (j0Var != null) {
            this.f14474e = new NalUnitTargetBuffer(178, RecyclerView.AbstractC0155d0.FLAG_IGNORE);
            this.f14473d = new ParsableByteArray();
            return;
        }
        this.f14474e = null;
        this.f14473d = null;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        NalUnitUtil.m564a(this.f14475f);
        C3401a aVar = this.f14476g;
        aVar.f14487a = false;
        aVar.f14488b = 0;
        aVar.f14489c = 0;
        NalUnitTargetBuffer wVar = this.f14474e;
        if (wVar != null) {
            wVar.m6839c();
        }
        this.f14477h = 0L;
        this.f14478i = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0202  */
    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6845c(tencent.p774y6.ParsableByteArray r26) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.H262Reader.mo6845c(tencent.y6.b0):void");
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        this.f14481l = j;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        this.f14470a = dVar.m6869b();
        this.f14471b = iVar.mo328q(dVar.m6868c(), 2);
        UserDataReader j0Var = this.f14472c;
        if (j0Var != null) {
            j0Var.m6865b(iVar, dVar);
        }
    }
}
