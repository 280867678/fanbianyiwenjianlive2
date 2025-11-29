package com.niming.baseadapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.niming.baseadapter.b */
/* loaded from: classes2.dex */
public abstract class BaseEmptyAdapter<T> extends BaseAdapter<T> {

    /* renamed from: a */
    public static final int f26444a = 1;

    /* renamed from: b */
    public static final int f26445b = 2;

    /* renamed from: a */
    protected abstract View mo6654a(Context context, int i, ViewGroup viewGroup);

    /* renamed from: b */
    protected abstract View mo6651b(Context context, int i, ViewGroup viewGroup);

    public BaseEmptyAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        if (i == 2) {
            return mo6651b(context, i, viewGroup);
        }
        return mo6654a(context, i, viewGroup);
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView.AbstractC0811g layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.m33114a(new GridLayoutManager.AbstractC0790b() { // from class: com.niming.baseadapter.b.1
                @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0790b
                /* renamed from: a */
                public int mo9814a(int i) {
                    if (BaseEmptyAdapter.this.getItemViewType(i) == 2) {
                        return gridLayoutManager.m33103c();
                    }
                    return 1;
                }
            });
        }
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        if (getData().size() == 0) {
            return super.getItemCount() + 1;
        }
        return super.getItemCount();
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    protected IMulItemViewType<T> offerMultiItemViewType() {
        return new IMulItemViewType<T>() { // from class: com.niming.baseadapter.b.2
            @Override // com.niming.baseadapter.IMulItemViewType
            public View getItemView(int i) {
                return null;
            }

            @Override // com.niming.baseadapter.IMulItemViewType
            public int getViewTypeCount() {
                return 2;
            }

            @Override // com.niming.baseadapter.IMulItemViewType
            public int getItemViewType(int i, T t) {
                return BaseEmptyAdapter.this.getData().size() == 0 ? 2 : 1;
            }
        };
    }
}
