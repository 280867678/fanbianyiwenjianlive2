package tencent.p463o5;

import tencent.p120d5.ExtractorInput;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.o5.d */
/* loaded from: classes.dex */
public final class WavHeaderReader {

    /* renamed from: a */
    public final int f15495a;

    /* renamed from: b */
    public final long f15496b;

    public WavHeaderReader(int i, long j) {
        this.f15495a = i;
        this.f15496b = j;
    }

    /* renamed from: a */
    public static WavHeaderReader m6416a(ExtractorInput hVar, ParsableByteArray b0Var) {
        hVar.mo8335r(b0Var.f26283a, 0, 8);
        b0Var.m732E(0);
        return new WavHeaderReader(b0Var.m725f(), b0Var.m721j());
    }
}
