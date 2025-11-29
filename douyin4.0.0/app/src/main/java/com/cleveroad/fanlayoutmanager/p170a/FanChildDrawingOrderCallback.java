package com.cleveroad.fanlayoutmanager.p170a;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;

/* renamed from: com.cleveroad.fanlayoutmanager.a.a */
/* loaded from: classes.dex */
public class FanChildDrawingOrderCallback implements RecyclerView.AbstractC0935c {

    /* renamed from: a */
    private WeakReference<RecyclerView.AbstractC0938f> f14610a;

    public FanChildDrawingOrderCallback(RecyclerView.AbstractC0938f fVar) {
        this.f14610a = new WeakReference<>(fVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0935c
    /* renamed from: a */
    public int mo26785a(int i, int i2) {
        RecyclerView.AbstractC0938f fVar = this.f14610a.get();
        if (fVar == null) {
            return i2;
        }
        if (fVar.getPosition(fVar.getChildAt(0)) % 2 == 0) {
            if (i2 % 2 != 0) {
                int i3 = i2 + 1;
                return i3 >= i ? i2 : i3;
            } else if (i2 == 0) {
                return 0;
            } else {
                return i2 - 1;
            }
        } else if (i2 % 2 != 0) {
            return i2 - 1;
        } else {
            int i4 = i2 + 1;
            return i4 >= i ? i2 : i4;
        }
    }
}
