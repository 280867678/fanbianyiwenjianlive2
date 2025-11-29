package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.VideoCollectManageVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class VideoCollectManageAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new VideoCollectManageVHDelegate();
    }
}
