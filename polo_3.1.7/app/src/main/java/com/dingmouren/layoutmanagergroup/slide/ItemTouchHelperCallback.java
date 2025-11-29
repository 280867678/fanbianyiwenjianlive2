package com.dingmouren.layoutmanagergroup.slide;

import android.graphics.Canvas;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.view.View;
import e.h.a.b.a;
import java.util.List;

/* loaded from: classes.dex */
public class ItemTouchHelperCallback<T> extends ItemTouchHelper.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView.Adapter f1255a;

    /* renamed from: b  reason: collision with root package name */
    public List<T> f1256b;

    /* renamed from: c  reason: collision with root package name */
    public a<T> f1257c;

    public final float a(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        return recyclerView.getWidth() * getSwipeThreshold(viewHolder);
    }

    @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
        viewHolder.itemView.setRotation(0.0f);
    }

    @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        return ItemTouchHelper.Callback.makeMovementFlags(0, recyclerView.getLayoutManager() instanceof SlideLayoutManager ? 12 : 0);
    }

    @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f2, float f3, int i2, boolean z) {
        super.onChildDraw(canvas, recyclerView, viewHolder, f2, f3, i2, z);
        View view = viewHolder.itemView;
        if (i2 == 1) {
            float a2 = f2 / a(recyclerView, viewHolder);
            if (a2 > 1.0f) {
                a2 = 1.0f;
            } else if (a2 < -1.0f) {
                a2 = -1.0f;
            }
            view.setRotation(15.0f * a2);
            int childCount = recyclerView.getChildCount();
            if (childCount > 3) {
                for (int i3 = 1; i3 < childCount - 1; i3++) {
                    View childAt = recyclerView.getChildAt(i3);
                    float f4 = (childCount - i3) - 1;
                    float f5 = 1.0f - (f4 * 0.1f);
                    childAt.setScaleX((Math.abs(a2) * 0.1f) + f5);
                    childAt.setScaleY(f5 + (Math.abs(a2) * 0.1f));
                    childAt.setTranslationY(((f4 - Math.abs(a2)) * view.getMeasuredHeight()) / 14.0f);
                }
            } else {
                for (int i4 = 0; i4 < childCount - 1; i4++) {
                    View childAt2 = recyclerView.getChildAt(i4);
                    float f6 = (childCount - i4) - 1;
                    float f7 = 1.0f - (f6 * 0.1f);
                    childAt2.setScaleX((Math.abs(a2) * 0.1f) + f7);
                    childAt2.setScaleY(f7 + (Math.abs(a2) * 0.1f));
                    childAt2.setTranslationY(((f6 - Math.abs(a2)) * view.getMeasuredHeight()) / 14.0f);
                }
            }
            a<T> aVar = this.f1257c;
            if (aVar == null) {
                return;
            }
            if (a2 != 0.0f) {
                aVar.a(viewHolder, a2, a2 < 0.0f ? 4 : 8);
            } else {
                aVar.a(viewHolder, a2, 1);
            }
        }
    }

    @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        return false;
    }

    @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int i2) {
        a<T> aVar;
        viewHolder.itemView.setOnTouchListener(null);
        T remove = this.f1256b.remove(viewHolder.getLayoutPosition());
        this.f1255a.notifyDataSetChanged();
        a<T> aVar2 = this.f1257c;
        if (aVar2 != null) {
            int i3 = 4;
            if (i2 == 4) {
                i3 = 1;
            }
            aVar2.a(viewHolder, (RecyclerView.ViewHolder) remove, i3);
        }
        if (this.f1255a.getItemCount() == 0 && (aVar = this.f1257c) != null) {
            aVar.a();
        }
    }

    public void setOnSlideListener(a<T> aVar) {
        this.f1257c = aVar;
    }
}
