package tencent.p370l5;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import tencent.p370l5.StreamReader;
import tencent.p676v1.C5708a;
import tencent.p679v4.Format;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.l5.h */
/* loaded from: classes.dex */
public final class OpusReader extends StreamReader {

    /* renamed from: o */
    public static final byte[] f13111o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: n */
    public boolean f13112n;

    @Override // tencent.p370l5.StreamReader
    /* renamed from: c */
    public long mo7236c(ParsableByteArray b0Var) {
        int i;
        byte[] bArr = b0Var.f26283a;
        int i2 = bArr[0] & 255;
        int i3 = i2 & 3;
        int i4 = 2;
        if (i3 == 0) {
            i4 = 1;
        } else if (!(i3 == 1 || i3 == 2)) {
            i4 = bArr[1] & 63;
        }
        int i5 = i2 >> 3;
        return m7241a(i4 * (i5 >= 16 ? 2500 << i : i5 >= 12 ? 10000 << (i & 1) : (i5 & 3) == 3 ? 60000 : 10000 << i));
    }

    @Override // tencent.p370l5.StreamReader
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: d */
    public boolean mo7235d(ParsableByteArray b0Var, long j, StreamReader.C3038b bVar) {
        boolean z = true;
        if (!this.f13112n) {
            byte[] copyOf = Arrays.copyOf(b0Var.f26283a, b0Var.f26285c);
            List<byte[]> A = C5708a.m2938A(copyOf);
            Format.C5784b bVar2 = new Format.C5784b();
            bVar2.f22234k = "audio/opus";
            bVar2.f22247x = copyOf[9] & 255;
            bVar2.f22248y = 48000;
            bVar2.f22236m = A;
            bVar.f13126a = bVar2.m2579a();
            this.f13112n = true;
            return true;
        }
        Objects.requireNonNull(bVar.f13126a);
        if (b0Var.m725f() != 1332770163) {
            z = false;
        }
        b0Var.m732E(0);
        return z;
    }

    @Override // tencent.p370l5.StreamReader
    /* renamed from: e */
    public void mo7234e(boolean z) {
        super.mo7234e(z);
        if (z) {
            this.f13112n = false;
        }
    }
}
