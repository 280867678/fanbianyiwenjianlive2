package com.limit.cache.adapter;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseItemDraggableAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public class BaseMultiItemDragQuickAdapter<T extends MultiItemEntity, K extends BaseViewHolder> extends BaseItemDraggableAdapter<T, K> {

    /* renamed from: a */
    public static final C5370a f22886a = new C5370a(null);

    /* renamed from: b */
    private SparseArray<Integer> f22887b;

    /* renamed from: com.limit.cache.adapter.BaseMultiItemDragQuickAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5370a {
        private C5370a() {
        }

        public /* synthetic */ C5370a(C7598g c7598g) {
            this();
        }
    }

    private final int getLayoutId(int i) {
        SparseArray<Integer> sparseArray = this.f22887b;
        C7603l.m1982c(sparseArray);
        Integer num = sparseArray.get(i, -404);
        C7603l.m1981d(num, "layouts!![viewType, TYPE_NOT_FOUND]");
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(K k, T t) {
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected int getDefItemViewType(int i) {
        Object obj = this.mData.get(i);
        if (obj instanceof MultiItemEntity) {
            return ((MultiItemEntity) obj).getItemType();
        }
        return -255;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public K onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        C7603l.m1980e(viewGroup, "parent");
        return createBaseViewHolder(viewGroup, getLayoutId(i));
    }

    @Override // com.chad.library.adapter.base.BaseItemDraggableAdapter
    public void onItemDragMoving(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0675d0 abstractC0675d02) {
        C7603l.m1980e(abstractC0675d0, "source");
        C7603l.m1980e(abstractC0675d02, "target");
        int viewHolderPosition = getViewHolderPosition(abstractC0675d0);
        int viewHolderPosition2 = getViewHolderPosition(abstractC0675d02);
        if (viewHolderPosition == -1 || viewHolderPosition2 == -1) {
            return;
        }
        super.onItemDragMoving(abstractC0675d0, abstractC0675d02);
    }
}
