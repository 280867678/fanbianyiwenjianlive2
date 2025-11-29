package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.SearchResultUserVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class SearchResultUserAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public String f1022a;

    /* renamed from: a */
    public void m20586a(String str) {
        this.f1022a = str;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new SearchResultUserVHDelegate(this.f1022a);
    }
}
