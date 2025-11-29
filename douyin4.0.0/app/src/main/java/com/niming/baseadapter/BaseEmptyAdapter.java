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
    public static final int f28629a = 1;

    /* renamed from: b */
    public static final int f28630b = 2;

    /* renamed from: a */
    protected abstract View mo6830a(Context context, int i, ViewGroup viewGroup);

    /* renamed from: b */
    protected abstract View mo6827b(Context context, int i, ViewGroup viewGroup);

    public BaseEmptyAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        if (i == 2) {
            return mo6827b(context, i, viewGroup);
        }
        return mo6830a(context, i, viewGroup);
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView.AbstractC0938f layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.m36811a(new GridLayoutManager.AbstractC0916b() { // from class: com.niming.baseadapter.b.1
                @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0916b
                /* renamed from: a */
                public int mo7704a(int i) {
                    if (BaseEmptyAdapter.this.getItemViewType(i) == 2) {
                        return gridLayoutManager.m36804b();
                    }
                    return 1;
                }
            });
        }
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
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
