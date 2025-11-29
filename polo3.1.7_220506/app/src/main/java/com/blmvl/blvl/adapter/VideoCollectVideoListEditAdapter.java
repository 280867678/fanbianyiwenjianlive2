package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.VideoCollectVideoListEditVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class VideoCollectVideoListEditAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public int f1028a;

    public VideoCollectVideoListEditAdapter(int i) {
        this.f1028a = i;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new VideoCollectVideoListEditVHDelegate(this.f1028a);
    }
}
