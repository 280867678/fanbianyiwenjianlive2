package com.chad.library.adapter.base.util;

import android.util.SparseArray;
import com.chad.library.adapter.base.provider.BaseItemProvider;

/* loaded from: classes6.dex */
public class ProviderDelegate {
    private SparseArray<BaseItemProvider> mItemProviders = new SparseArray<>();

    public BaseItemProvider getItemProvider(int i) {
        SparseArray<BaseItemProvider> sparseArray = this.mItemProviders;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    public SparseArray<BaseItemProvider> getItemProviders() {
        return this.mItemProviders;
    }

    public void registerProvider(BaseItemProvider baseItemProvider) {
        if (baseItemProvider != null) {
            int viewType = baseItemProvider.viewType();
            if (this.mItemProviders.get(viewType) == null) {
                this.mItemProviders.put(viewType, baseItemProvider);
                return;
            }
            return;
        }
        throw new ItemProviderException("ItemProvider can not be null");
    }
}
