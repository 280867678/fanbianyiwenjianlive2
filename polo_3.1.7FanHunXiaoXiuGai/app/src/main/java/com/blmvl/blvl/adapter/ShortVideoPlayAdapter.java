package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.ShortVideoPlayVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class ShortVideoPlayAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public int f1024a;

    public ShortVideoPlayAdapter(int i) {
        this.f1024a = i;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new ShortVideoPlayVHDelegate(this.f1024a);
    }
}
