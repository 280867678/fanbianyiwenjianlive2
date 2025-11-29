package com.niming.weipa.p298ui.focus_on.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.blankj.utilcode.util.LogUtils;

/* renamed from: com.niming.weipa.ui.focus_on.widget.u */
/* loaded from: classes2.dex */
public class WaterfallDecoration extends RecyclerView.AbstractC0937e {

    /* renamed from: a */
    private int f30534a;

    /* renamed from: b */
    private int f30535b;

    /* renamed from: c */
    private boolean f30536c;

    public WaterfallDecoration(int i, boolean z, int i2) {
        this.f30534a = i;
        this.f30535b = i2;
        this.f30536c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
        int i = this.f30534a;
        rect.top = i / 2;
        rect.bottom = i / 2;
        if (layoutParams.m36548b() == 0) {
            int i2 = this.f30534a;
            rect.left = this.f30535b + i2;
            rect.right = i2 / 2;
        } else if (layoutParams.m36548b() == 1) {
            int i3 = this.f30534a;
            rect.left = i3 / 2;
            rect.right = i3 + this.f30535b;
        } else {
            LogUtils.m31413b("picIndex-->" + layoutParams.m36548b());
        }
        if (!this.f30536c && recyclerView.getChildAdapterPosition(view) == 0) {
            rect.left = 0;
            rect.right = 0;
            rect.top = 0;
            rect.bottom = 0;
        }
    }
}
