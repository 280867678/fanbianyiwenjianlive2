package com.cleveroad.fanlayoutmanager;

import android.content.Context;
import android.graphics.PointF;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.cleveroad.fanlayoutmanager.c */
/* loaded from: classes.dex */
abstract class BaseSmoothScroller extends LinearSmoothScroller {
    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseSmoothScroller(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0826q
    /* renamed from: d */
    public PointF mo24098d(int i) {
        RecyclerView.AbstractC0811g e = m32647e();
        if (e == null || !(e instanceof FanLayoutManager)) {
            return new PointF();
        }
        if (m32640j() == 0) {
            return null;
        }
        return new PointF(i < e.m32746e(e.m32732j(0)) ? -1 : 1, 0.0f);
    }
}
