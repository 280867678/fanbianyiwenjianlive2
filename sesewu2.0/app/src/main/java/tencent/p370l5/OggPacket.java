package tencent.p370l5;

import java.io.EOFException;
import tencent.p120d5.ExtractorInput;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.l5.e */
/* loaded from: classes.dex */
public final class OggPacket {

    /* renamed from: a */
    public final OggPageHeader f13098a = new OggPageHeader();

    /* renamed from: b */
    public final ParsableByteArray f13099b = new ParsableByteArray(new byte[65025], 0);

    /* renamed from: c */
    public int f13100c = -1;

    /* renamed from: d */
    public int f13101d;

    /* renamed from: e */
    public boolean f13102e;

    /* renamed from: a */
    public final int m7246a(int i) {
        int i2;
        int i3 = 0;
        this.f13101d = 0;
        do {
            int i4 = this.f13101d;
            int i5 = i + i4;
            OggPageHeader fVar = this.f13098a;
            if (i5 >= fVar.f13106d) {
                break;
            }
            int[] iArr = fVar.f13109g;
            this.f13101d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    /* renamed from: b */
    public boolean m7245b(ExtractorInput hVar) {
        boolean z;
        int i;
        boolean z2;
        C5817h0.m2426r(hVar != null);
        if (this.f13102e) {
            this.f13102e = false;
            this.f13099b.m736A(0);
        }
        while (!this.f13102e) {
            if (this.f13100c < 0) {
                if (!this.f13098a.m7242c(hVar, -1L) || !this.f13098a.m7244a(hVar, true)) {
                    return false;
                }
                OggPageHeader fVar = this.f13098a;
                int i2 = fVar.f13107e;
                if ((fVar.f13104b & 1) == 1 && this.f13099b.f26285c == 0) {
                    i2 += m7246a(0);
                    i = this.f13101d + 0;
                } else {
                    i = 0;
                }
                try {
                    hVar.mo8338k(i2);
                    z2 = true;
                } catch (EOFException unused) {
                    z2 = false;
                }
                if (!z2) {
                    return false;
                }
                this.f13100c = i;
            }
            int a = m7246a(this.f13100c);
            int i3 = this.f13100c + this.f13101d;
            if (a > 0) {
                ParsableByteArray b0Var = this.f13099b;
                b0Var.m729b(b0Var.f26285c + a);
                ParsableByteArray b0Var2 = this.f13099b;
                try {
                    hVar.readFully(b0Var2.f26283a, b0Var2.f26285c, a);
                    z = true;
                } catch (EOFException unused2) {
                    z = false;
                }
                if (!z) {
                    return false;
                }
                ParsableByteArray b0Var3 = this.f13099b;
                b0Var3.m733D(b0Var3.f26285c + a);
                this.f13102e = this.f13098a.f13109g[i3 + (-1)] != 255;
            }
            if (i3 == this.f13098a.f13106d) {
                i3 = -1;
            }
            this.f13100c = i3;
        }
        return true;
    }
}
