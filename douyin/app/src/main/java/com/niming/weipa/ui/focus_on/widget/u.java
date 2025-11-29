package com.niming.weipa.ui.focus_on.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.blankj.utilcode.util.LogUtils;

/* compiled from: WaterfallDecoration.java */
/* loaded from: classes2.dex */
public class u extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private int f8754a;

    /* renamed from: b  reason: collision with root package name */
    private int f8755b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f8756c;

    public u(int i, boolean z, int i2) {
        this.f8754a = i;
        this.f8755b = i2;
        this.f8756c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
        int i = this.f8754a;
        rect.top = i / 2;
        rect.bottom = i / 2;
        if (layoutParams.j() == 0) {
            int i2 = this.f8754a;
            rect.left = this.f8755b + i2;
            rect.right = i2 / 2;
        } else if (layoutParams.j() == 1) {
            int i3 = this.f8754a;
            rect.left = i3 / 2;
            rect.right = i3 + this.f8755b;
        } else {
            LogUtils.b("picIndex-->" + layoutParams.j());
        }
        if (!this.f8756c && recyclerView.getChildAdapterPosition(view) == 0) {
            rect.left = 0;
            rect.right = 0;
            rect.top = 0;
            rect.bottom = 0;
        }
    }
}
