package com.google.android.exoplayer2.text.p209a;

import android.support.annotation.AbstractC0208af;
import android.text.Layout;
import com.google.android.exoplayer2.text.C6610b;

/* renamed from: com.google.android.exoplayer2.text.a.b */
/* loaded from: classes4.dex */
final class C6600b extends C6610b implements Comparable<C6600b> {

    /* renamed from: y */
    public static final int f21164y = -1;

    /* renamed from: z */
    public final int f21165z;

    public C6600b(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3, z, i4);
        this.f21165z = i5;
    }

    /* renamed from: a */
    public int compareTo(@AbstractC0208af C6600b bVar) {
        int i = bVar.f21165z;
        int i2 = this.f21165z;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }
}
