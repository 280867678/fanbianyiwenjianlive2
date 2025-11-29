package com.cleveroad.fanlayoutmanager.p151a;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;

/* renamed from: com.cleveroad.fanlayoutmanager.a.a */
/* loaded from: classes.dex */
public class FanChildDrawingOrderCallback implements RecyclerView.AbstractC0808d {

    /* renamed from: a */
    private WeakReference<RecyclerView.AbstractC0811g> f12672a;

    public FanChildDrawingOrderCallback(RecyclerView.AbstractC0811g gVar) {
        this.f12672a = new WeakReference<>(gVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0808d
    /* renamed from: a */
    public int mo24107a(int i, int i2) {
        RecyclerView.AbstractC0811g gVar = this.f12672a.get();
        if (gVar == null) {
            return i2;
        }
        if (gVar.m32746e(gVar.m32732j(0)) % 2 == 0) {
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
