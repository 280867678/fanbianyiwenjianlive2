package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.AppCenterItemVHDelegate;
import p067e.p103c.p104a.p107e.AppCenterTitleVHDelegate;
import p067e.p103c.p104a.p107e.BannerVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class AppCenterAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        if (i == 1) {
            return new BannerVHDelegate();
        }
        if (i == 2) {
            return new AppCenterTitleVHDelegate();
        }
        return new AppCenterItemVHDelegate();
    }
}
