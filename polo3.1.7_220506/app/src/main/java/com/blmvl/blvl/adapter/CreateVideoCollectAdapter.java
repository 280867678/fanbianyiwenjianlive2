package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.CreateVideoCollectAddVHDelegate;
import p067e.p103c.p104a.p107e.CreateVideoCollectAddVideoVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class CreateVideoCollectAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        if (i == 1) {
            return new CreateVideoCollectAddVHDelegate();
        }
        return new CreateVideoCollectAddVideoVHDelegate();
    }
}
