package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.FeedbackCustomerServiceVHDelegate;
import p067e.p103c.p104a.p107e.FeedbackImgVHDelegate;
import p067e.p103c.p104a.p107e.FeedbackTextVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class FeedbackListAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        if (i == 1) {
            return new FeedbackCustomerServiceVHDelegate();
        }
        if (i == 3) {
            return new FeedbackImgVHDelegate();
        }
        return new FeedbackTextVHDelegate();
    }
}
