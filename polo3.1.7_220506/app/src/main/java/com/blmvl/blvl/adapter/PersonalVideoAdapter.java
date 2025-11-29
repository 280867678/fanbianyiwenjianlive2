package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.PersonalVideoVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class PersonalVideoAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public int f1021a;

    public PersonalVideoAdapter(int i) {
        this.f1021a = i;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new PersonalVideoVHDelegate(this.f1021a);
    }
}
