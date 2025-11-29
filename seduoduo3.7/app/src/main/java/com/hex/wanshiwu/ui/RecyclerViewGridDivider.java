package com.hex.wanshiwu.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.base.C4194L;

/* renamed from: com.hex.wanshiwu.ui.RecyclerViewGridDivider */
/* loaded from: classes2.dex */
public class RecyclerViewGridDivider extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public static final int[] f28721a = {16843284};

    /* renamed from: b */
    public Drawable f28722b;

    /* renamed from: c */
    public int f28723c;

    public RecyclerViewGridDivider(Context context) {
        this.f28723c = 2;
        this.f28722b = ContextCompat.m40140c(context, R.drawable.recycler_view_custom);
        this.f28723c = this.f28722b.getIntrinsicHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: a */
    public void mo14724a(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.mo14724a(canvas, recyclerView, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: b */
    public void mo14722b(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.mo14722b(canvas, recyclerView, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: a */
    public void mo8803a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.mo8803a(rect, view, recyclerView, state);
        C4194L.m14954a("getItemOffsets");
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            m14723a(rect, recyclerView);
        }
    }

    /* renamed from: a */
    public final void m14723a(Rect rect, RecyclerView recyclerView) {
        int i = this.f28723c;
        rect.set(0, i, i, 0);
    }
}
