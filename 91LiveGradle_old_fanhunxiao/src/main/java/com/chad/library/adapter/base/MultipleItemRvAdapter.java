package com.chad.library.adapter.base;

import android.support.annotation.Nullable;
import android.util.SparseArray;
import android.view.View;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.annotation.ItemProviderTag;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import com.chad.library.adapter.base.util.ProviderDelegate;
import java.util.List;

public abstract class MultipleItemRvAdapter<T, V extends BaseViewHolder> extends BaseQuickAdapter<T, V> {
    private SparseArray<BaseItemProvider> mItemProviders;
    protected ProviderDelegate mProviderDelegate;

    /* access modifiers changed from: protected */
    public abstract int getViewType(T t);

    public abstract void registerItemProvider();

    public MultipleItemRvAdapter(@Nullable List<T> list) {
        super(list);
    }

    public void finishInitialize() {
        this.mProviderDelegate = new ProviderDelegate();
        setMultiTypeDelegate(new MultiTypeDelegate<T>() {
            /* class com.chad.library.adapter.base.MultipleItemRvAdapter.C11991 */

            /* access modifiers changed from: protected */
            @Override // com.chad.library.adapter.base.util.MultiTypeDelegate
            public int getItemType(T t) {
                return MultipleItemRvAdapter.this.getViewType(t);
            }
        });
        registerItemProvider();
        this.mItemProviders = this.mProviderDelegate.getItemProviders();
        for (int i = 0; i < this.mItemProviders.size(); i++) {
            int keyAt = this.mItemProviders.keyAt(i);
            BaseItemProvider baseItemProvider = this.mItemProviders.get(keyAt);
            baseItemProvider.mData = this.mData;
            getMultiTypeDelegate().registerItemType(keyAt, ((ItemProviderTag) baseItemProvider.getClass().getAnnotation(ItemProviderTag.class)).layout());
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(V v, T t) {
        BaseItemProvider baseItemProvider = this.mItemProviders.get(v.getItemViewType());
        baseItemProvider.mContext = v.itemView.getContext();
        int layoutPosition = v.getLayoutPosition() - getHeaderLayoutCount();
        baseItemProvider.convert(v, t, layoutPosition);
        bindClick(v, t, layoutPosition, baseItemProvider);
    }

    private void bindClick(final V v, final T t, final int i, final BaseItemProvider baseItemProvider) {
        View view = v.itemView;
        view.setOnClickListener(new View.OnClickListener() {
            /* class com.chad.library.adapter.base.MultipleItemRvAdapter.View$OnClickListenerC12002 */

            /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: com.chad.library.adapter.base.provider.BaseItemProvider */
            /* JADX WARN: Multi-variable type inference failed */
            public void onClick(View view) {
                baseItemProvider.onClick(v, t, i);
            }
        });
        view.setOnLongClickListener(new View.OnLongClickListener() {
            /* class com.chad.library.adapter.base.MultipleItemRvAdapter.View$OnLongClickListenerC12013 */

            /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: com.chad.library.adapter.base.provider.BaseItemProvider */
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onLongClick(View view) {
                return baseItemProvider.onLongClick(v, t, i);
            }
        });
    }
}
