package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.PayWayVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class PayWayAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public int f1020a;

    public PayWayAdapter(int i) {
        this.f1020a = i;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new PayWayVHDelegate(this.f1020a);
    }
}
