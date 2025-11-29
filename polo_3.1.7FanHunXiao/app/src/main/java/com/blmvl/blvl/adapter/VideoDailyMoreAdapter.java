package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.VideoDailyMoreLineVHDelegate;
import p067e.p103c.p104a.p107e.VideoDailyMoreTitleVHDelegate;
import p067e.p103c.p104a.p107e.VideoDailyMoreVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class VideoDailyMoreAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        if (i == 1) {
            return new VideoDailyMoreTitleVHDelegate();
        }
        if (i == 3) {
            return new VideoDailyMoreLineVHDelegate();
        }
        return new VideoDailyMoreVHDelegate();
    }
}
