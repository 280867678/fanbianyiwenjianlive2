package com.niming.baseadapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: BaseEmptyAdapter.java */
/* loaded from: classes2.dex */
public abstract class b<T> extends com.niming.baseadapter.a<T> {
    public static final int o0 = 1;
    public static final int p0 = 2;

    /* compiled from: BaseEmptyAdapter.java */
    /* loaded from: classes2.dex */
    class a extends GridLayoutManager.b {
        final /* synthetic */ GridLayoutManager e;

        a(GridLayoutManager gridLayoutManager) {
            this.e = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int a(int i) {
            if (b.this.getItemViewType(i) == 2) {
                return this.e.f();
            }
            return 1;
        }
    }

    /* compiled from: BaseEmptyAdapter.java */
    /* renamed from: com.niming.baseadapter.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0285b implements j<T> {
        C0285b() {
        }

        @Override // com.niming.baseadapter.j
        public View getItemView(int i) {
            return null;
        }

        @Override // com.niming.baseadapter.j
        public int getItemViewType(int i, T t) {
            return b.this.getData().size() == 0 ? 2 : 1;
        }

        @Override // com.niming.baseadapter.j
        public int getViewTypeCount() {
            return 2;
        }
    }

    public b(Context context) {
        super(context);
    }

    protected abstract View a(Context context, int i, ViewGroup viewGroup);

    protected abstract View b(Context context, int i, ViewGroup viewGroup);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        if (i == 2) {
            return b(context, i, viewGroup);
        }
        return a(context, i, viewGroup);
    }

    @Override // com.niming.baseadapter.p, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (getData().size() == 0) {
            return super.getItemCount() + 1;
        }
        return super.getItemCount();
    }

    @Override // com.niming.baseadapter.p
    protected j<T> offerMultiItemViewType() {
        return new C0285b();
    }

    @Override // com.niming.baseadapter.p, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.a(new a(gridLayoutManager));
        }
        super.onAttachedToRecyclerView(recyclerView);
    }
}
