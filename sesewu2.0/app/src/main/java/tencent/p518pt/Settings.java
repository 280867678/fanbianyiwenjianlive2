package tencent.p518pt;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: tencent.pt.u */
/* loaded from: classes.dex */
public final class Settings {

    /* renamed from: a */
    public int f17530a;

    /* renamed from: b */
    public final int[] f17531b = new int[10];

    /* renamed from: a */
    public int m4815a() {
        if ((this.f17530a & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0) {
            return this.f17531b[7];
        }
        return 65535;
    }

    /* renamed from: b */
    public Settings m4814b(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f17531b;
            if (i < iArr.length) {
                this.f17530a = (1 << i) | this.f17530a;
                iArr[i] = i2;
            }
        }
        return this;
    }
}
