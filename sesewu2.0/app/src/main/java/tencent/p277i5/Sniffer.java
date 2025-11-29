package tencent.p277i5;

import androidx.recyclerview.widget.RecyclerView;
import tencent.p120d5.ExtractorInput;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.i5.f */
/* loaded from: classes.dex */
public final class Sniffer {

    /* renamed from: a */
    public final ParsableByteArray f10768a = new ParsableByteArray(8);

    /* renamed from: b */
    public int f10769b;

    /* renamed from: a */
    public final long m8149a(ExtractorInput hVar) {
        int i = 0;
        hVar.mo8335r(this.f10768a.f26283a, 0, 1);
        int i2 = this.f10768a.f26283a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = RecyclerView.AbstractC0155d0.FLAG_IGNORE;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        hVar.mo8335r(this.f10768a.f26283a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f10768a.f26283a[i] & 255) + (i5 << 8);
        }
        this.f10769b = i4 + 1 + this.f10769b;
        return i5;
    }
}
