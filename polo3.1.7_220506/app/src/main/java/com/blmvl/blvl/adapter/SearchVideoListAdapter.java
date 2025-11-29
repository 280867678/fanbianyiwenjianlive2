package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.SearchVideoListVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class SearchVideoListAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public String f1023a;

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new SearchVideoListVHDelegate(this.f1023a);
    }
}
