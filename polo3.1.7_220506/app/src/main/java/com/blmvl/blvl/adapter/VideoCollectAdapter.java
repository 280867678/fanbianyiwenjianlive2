package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.VideoCollectVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class VideoCollectAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public int f1027a;

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new VideoCollectVHDelegate(this, this.f1027a);
    }
}
