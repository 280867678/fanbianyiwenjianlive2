package com.chad.library.adapter.base.util;

import android.util.SparseArray;
import com.chad.library.adapter.base.provider.BaseItemProvider;

/* loaded from: classes.dex */
public class ProviderDelegate {
    private SparseArray<BaseItemProvider> mItemProviders = new SparseArray<>();

    public SparseArray<BaseItemProvider> getItemProviders() {
        return this.mItemProviders;
    }

    public void registerProvider(BaseItemProvider baseItemProvider) {
        if (baseItemProvider != null) {
            int viewType = baseItemProvider.viewType();
            if (this.mItemProviders.get(viewType) != null) {
                return;
            }
            this.mItemProviders.put(viewType, baseItemProvider);
            return;
        }
        throw new ItemProviderException("ItemProvider can not be null");
    }
}
