package com.fanchen.imovie.base;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class BaseListAdapter<T> extends BaseViewListAdapter<T> {
    @Override // com.fanchen.imovie.base.BaseViewListAdapter
    /* renamed from: a */
    public View mo31583a(ViewGroup viewGroup) {
        return this.f12803b.inflate(m31589b(), viewGroup, false);
    }

    /* renamed from: b */
    public abstract int m31589b();
}
