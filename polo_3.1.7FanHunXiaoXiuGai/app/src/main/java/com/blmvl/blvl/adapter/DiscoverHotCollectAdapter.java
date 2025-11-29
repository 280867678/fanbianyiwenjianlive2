package com.blmvl.blvl.adapter;

import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.DiscoverHotVideoCollectVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class DiscoverHotCollectAdapter extends BaseListViewAdapter<VideoCollectInfoBean> {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl<VideoCollectInfoBean> createVHDelegate(int i) {
        return new DiscoverHotVideoCollectVHDelegate();
    }
}
