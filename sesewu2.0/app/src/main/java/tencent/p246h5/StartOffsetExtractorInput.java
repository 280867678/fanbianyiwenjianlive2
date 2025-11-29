package tencent.p246h5;

import tencent.p120d5.ExtractorInput;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.h5.c */
/* loaded from: classes.dex */
public final class StartOffsetExtractorInput implements ExtractorInput {

    /* renamed from: a */
    public final ExtractorInput f10113a;

    /* renamed from: b */
    public final long f10114b;

    public StartOffsetExtractorInput(ExtractorInput hVar, long j) {
        this.f10113a = hVar;
        C5817h0.m2460f(hVar.mo8333t() >= j);
        this.f10114b = j;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: b */
    public long mo8343b() {
        return this.f10113a.mo8343b() - this.f10114b;
    }

    @Override // tencent.p120d5.ExtractorInput, tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        return this.f10113a.mo225c(bArr, i, i2);
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: e */
    public int mo8342e(int i) {
        return this.f10113a.mo8342e(i);
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: f */
    public boolean mo8341f(byte[] bArr, int i, int i2, boolean z) {
        return this.f10113a.mo8341f(bArr, i, i2, z);
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: h */
    public int mo8340h(byte[] bArr, int i, int i2) {
        return this.f10113a.mo8340h(bArr, i, i2);
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: j */
    public void mo8339j() {
        this.f10113a.mo8339j();
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: k */
    public void mo8338k(int i) {
        this.f10113a.mo8338k(i);
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: o */
    public boolean mo8337o(byte[] bArr, int i, int i2, boolean z) {
        return this.f10113a.mo8337o(bArr, i, i2, z);
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: p */
    public long mo8336p() {
        return this.f10113a.mo8336p() - this.f10114b;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: r */
    public void mo8335r(byte[] bArr, int i, int i2) {
        this.f10113a.mo8335r(bArr, i, i2);
    }

    @Override // tencent.p120d5.ExtractorInput
    public void readFully(byte[] bArr, int i, int i2) {
        this.f10113a.readFully(bArr, i, i2);
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: s */
    public void mo8334s(int i) {
        this.f10113a.mo8334s(i);
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: t */
    public long mo8333t() {
        return this.f10113a.mo8333t() - this.f10114b;
    }
}
