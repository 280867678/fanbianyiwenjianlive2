package tencent.p432n5;

import androidx.recyclerview.widget.RecyclerView;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p741x4.MpegAudioUtil;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.v */
/* loaded from: classes.dex */
public final class MpegAudioReader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableByteArray f14620a;

    /* renamed from: c */
    public final String f14622c;

    /* renamed from: d */
    public TrackOutput f14623d;

    /* renamed from: e */
    public String f14624e;

    /* renamed from: g */
    public int f14626g;

    /* renamed from: h */
    public boolean f14627h;

    /* renamed from: i */
    public boolean f14628i;

    /* renamed from: j */
    public long f14629j;

    /* renamed from: k */
    public int f14630k;

    /* renamed from: l */
    public long f14631l;

    /* renamed from: f */
    public int f14625f = 0;

    /* renamed from: b */
    public final MpegAudioUtil.C6689a f14621b = new MpegAudioUtil.C6689a();

    public MpegAudioReader(String str) {
        ParsableByteArray b0Var = new ParsableByteArray(4);
        this.f14620a = b0Var;
        b0Var.f26283a[0] = -1;
        this.f14622c = str;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        this.f14625f = 0;
        this.f14626g = 0;
        this.f14628i = false;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    public void mo6845c(ParsableByteArray b0Var) {
        C5817h0.m2418v(this.f14623d);
        while (b0Var.m730a() > 0) {
            int i = this.f14625f;
            if (i == 0) {
                byte[] bArr = b0Var.f26283a;
                int i2 = b0Var.f26284b;
                int i3 = b0Var.f26285c;
                while (true) {
                    if (i2 >= i3) {
                        b0Var.m732E(i3);
                        break;
                    }
                    boolean z = (bArr[i2] & 255) == 255;
                    boolean z2 = this.f14628i && (bArr[i2] & 224) == 224;
                    this.f14628i = z;
                    if (z2) {
                        b0Var.m732E(i2 + 1);
                        this.f14628i = false;
                        this.f14620a.f26283a[1] = bArr[i2];
                        this.f14626g = 2;
                        this.f14625f = 1;
                        break;
                    }
                    i2++;
                }
            } else if (i == 1) {
                int min = Math.min(b0Var.m730a(), 4 - this.f14626g);
                b0Var.m726e(this.f14620a.f26283a, this.f14626g, min);
                int i4 = this.f14626g + min;
                this.f14626g = i4;
                if (i4 >= 4) {
                    this.f14620a.m732E(0);
                    if (!this.f14621b.m1448a(this.f14620a.m725f())) {
                        this.f14626g = 0;
                        this.f14625f = 1;
                    } else {
                        MpegAudioUtil.C6689a aVar = this.f14621b;
                        this.f14630k = aVar.f24939c;
                        if (!this.f14627h) {
                            int i5 = aVar.f24940d;
                            this.f14629j = (aVar.f24943g * 1000000) / i5;
                            Format.C5784b bVar = new Format.C5784b();
                            bVar.f22224a = this.f14624e;
                            bVar.f22234k = aVar.f24938b;
                            bVar.f22235l = RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT;
                            bVar.f22247x = aVar.f24941e;
                            bVar.f22248y = i5;
                            bVar.f22226c = this.f14622c;
                            this.f14623d.mo297d(bVar.m2579a());
                            this.f14627h = true;
                        }
                        this.f14620a.m732E(0);
                        this.f14623d.m9212a(this.f14620a, 4);
                        this.f14625f = 2;
                    }
                }
            } else if (i == 2) {
                int min2 = Math.min(b0Var.m730a(), this.f14630k - this.f14626g);
                this.f14623d.m9212a(b0Var, min2);
                int i6 = this.f14626g + min2;
                this.f14626g = i6;
                int i7 = this.f14630k;
                if (i6 >= i7) {
                    this.f14623d.mo298c(this.f14631l, 1, i7, 0, null);
                    this.f14631l += this.f14629j;
                    this.f14626g = 0;
                    this.f14625f = 0;
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        this.f14631l = j;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        this.f14624e = dVar.m6869b();
        this.f14623d = iVar.mo328q(dVar.m6868c(), 1);
    }
}
