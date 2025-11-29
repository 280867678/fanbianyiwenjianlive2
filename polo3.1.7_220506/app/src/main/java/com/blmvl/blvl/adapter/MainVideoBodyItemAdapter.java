package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.MainVideoBodyDiscoverItemVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoBodySetItemVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoBodyTagItemVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class MainVideoBodyItemAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        if (i == 1) {
            return new MainVideoBodyTagItemVHDelegate();
        }
        if (i == 3) {
            return new MainVideoBodyTagItemVHDelegate();
        }
        if (i == 4) {
            return new MainVideoBodyDiscoverItemVHDelegate();
        }
        return new MainVideoBodySetItemVHDelegate();
    }
}
