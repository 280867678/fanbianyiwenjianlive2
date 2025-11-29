package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.RechargeCoinHintVHDelegate;
import p067e.p103c.p104a.p107e.RechargeCoinVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class RechargeCoinAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        if (i == 2) {
            return new RechargeCoinHintVHDelegate();
        }
        return new RechargeCoinVHDelegate();
    }
}
