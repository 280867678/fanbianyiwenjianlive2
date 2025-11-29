package com.dingmouren.layoutmanagergroup.slide;

import android.graphics.Canvas;
import android.support.p004v7.widget.RecyclerView;
import android.support.p004v7.widget.helper.ItemTouchHelper;
import android.view.View;
import java.util.List;
import p067e.p162h.p163a.p165b.OnSlideListener;

/* loaded from: classes.dex */
public class ItemTouchHelperCallback<T> extends ItemTouchHelper.Callback {

    /* renamed from: a */
    public final RecyclerView.Adapter f2003a;

    /* renamed from: b */
    public List<T> f2004b;

    /* renamed from: c */
    public OnSlideListener<T> f2005c;

    /* renamed from: a */
    public final float m19916a(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        return recyclerView.getWidth() * getSwipeThreshold(viewHolder);
    }

    @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
        viewHolder.itemView.setRotation(0.0f);
    }

    @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        return ItemTouchHelper.Callback.makeMovementFlags(0, recyclerView.getLayoutManager() instanceof SlideLayoutManager ? 12 : 0);
    }

    @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        super.onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, z);
        View view = viewHolder.itemView;
        if (i == 1) {
            float a = f / m19916a(recyclerView, viewHolder);
            if (a > 1.0f) {
                a = 1.0f;
            } else if (a < -1.0f) {
                a = -1.0f;
            }
            view.setRotation(15.0f * a);
            int childCount = recyclerView.getChildCount();
            if (childCount > 3) {
                for (int i2 = 1; i2 < childCount - 1; i2++) {
                    View childAt = recyclerView.getChildAt(i2);
                    float f3 = (childCount - i2) - 1;
                    float f4 = 1.0f - (f3 * 0.1f);
                    childAt.setScaleX((Math.abs(a) * 0.1f) + f4);
                    childAt.setScaleY(f4 + (Math.abs(a) * 0.1f));
                    childAt.setTranslationY(((f3 - Math.abs(a)) * view.getMeasuredHeight()) / 14.0f);
                }
            } else {
                for (int i3 = 0; i3 < childCount - 1; i3++) {
                    View childAt2 = recyclerView.getChildAt(i3);
                    float f5 = (childCount - i3) - 1;
                    float f6 = 1.0f - (f5 * 0.1f);
                    childAt2.setScaleX((Math.abs(a) * 0.1f) + f6);
                    childAt2.setScaleY(f6 + (Math.abs(a) * 0.1f));
                    childAt2.setTranslationY(((f5 - Math.abs(a)) * view.getMeasuredHeight()) / 14.0f);
                }
            }
            OnSlideListener<T> aVar = this.f2005c;
            if (aVar == null) {
                return;
            }
            if (a != 0.0f) {
                aVar.m8841a(viewHolder, a, a < 0.0f ? 4 : 8);
            } else {
                aVar.m8841a(viewHolder, a, 1);
            }
        }
    }

    @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        return false;
    }

    @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        OnSlideListener<T> aVar;
        viewHolder.itemView.setOnTouchListener(null);
        T remove = this.f2004b.remove(viewHolder.getLayoutPosition());
        this.f2003a.notifyDataSetChanged();
        OnSlideListener<T> aVar2 = this.f2005c;
        if (aVar2 != null) {
            int i2 = 4;
            if (i == 4) {
                i2 = 1;
            }
            aVar2.m8840a(viewHolder, (RecyclerView.ViewHolder) remove, i2);
        }
        if (this.f2003a.getItemCount() == 0 && (aVar = this.f2005c) != null) {
            aVar.m8842a();
        }
    }

    public void setOnSlideListener(OnSlideListener<T> aVar) {
        this.f2005c = aVar;
    }
}
