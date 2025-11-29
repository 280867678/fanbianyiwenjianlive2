package tencent.p778ya;

import androidx.recyclerview.widget.RecyclerView;
import tencent.p583s1.outline;

/* renamed from: tencent.ya.a */
/* loaded from: classes.dex */
public final class GenericGF {

    /* renamed from: g */
    public static final GenericGF f26433g = new GenericGF(67, 64, 1);

    /* renamed from: h */
    public static final GenericGF f26434h = new GenericGF(285, 256, 0);

    /* renamed from: i */
    public static final GenericGF f26435i = new GenericGF(301, 256, 1);

    /* renamed from: a */
    public final int[] f26436a;

    /* renamed from: b */
    public final int[] f26437b;

    /* renamed from: c */
    public final GenericGFPoly f26438c;

    /* renamed from: d */
    public final int f26439d;

    /* renamed from: e */
    public final int f26440e;

    /* renamed from: f */
    public final int f26441f;

    static {
        new GenericGF(4201, RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT, 1);
        new GenericGF(1033, 1024, 1);
        new GenericGF(19, 16, 1);
    }

    public GenericGF(int i, int i2, int i3) {
        this.f26440e = i;
        this.f26439d = i2;
        this.f26441f = i3;
        this.f26436a = new int[i2];
        this.f26437b = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f26436a[i5] = i4;
            i4 *= 2;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f26437b[this.f26436a[i6]] = i6;
        }
        this.f26438c = new GenericGFPoly(this, new int[]{0});
        new GenericGFPoly(this, new int[]{1});
    }

    /* renamed from: a */
    public int m553a(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f26436a;
        int[] iArr2 = this.f26437b;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f26439d - 1)];
    }

    public String toString() {
        StringBuilder T = outline.m3646T("GF(0x");
        T.append(Integer.toHexString(this.f26440e));
        T.append(',');
        return outline.m3658H(T, this.f26439d, ')');
    }
}
