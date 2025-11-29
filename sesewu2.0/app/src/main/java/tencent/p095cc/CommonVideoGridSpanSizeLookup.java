package tencent.p095cc;

import androidx.recyclerview.widget.GridLayoutManager;
import tencent.p244h3.GridSpanSizeLookup;
import tencent.p703vs.C5964j;

/* renamed from: tencent.cc.c */
/* loaded from: classes.dex */
public final class CommonVideoGridSpanSizeLookup implements GridSpanSizeLookup {
    @Override // tencent.p244h3.GridSpanSizeLookup
    /* renamed from: a */
    public int mo8351a(GridLayoutManager gridLayoutManager, int i, int i2) {
        C5964j.m2153e(gridLayoutManager, "gridLayoutManager");
        int i3 = i2 - ((i2 / 8) * 8);
        if (i3 == 0 || i3 == 7) {
            return gridLayoutManager.f975b;
        }
        return 1;
    }
}
