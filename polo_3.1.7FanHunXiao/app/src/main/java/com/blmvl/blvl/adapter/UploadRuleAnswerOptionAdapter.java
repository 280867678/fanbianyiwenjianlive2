package com.blmvl.blvl.adapter;

import com.blmvl.blvl.bean.UploadRuleAnswerOptionBean;
import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.UploadRuleAnswerOptionVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class UploadRuleAnswerOptionAdapter extends BaseListViewAdapter<UploadRuleAnswerOptionBean> {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl<UploadRuleAnswerOptionBean> createVHDelegate(int i) {
        return new UploadRuleAnswerOptionVHDelegate();
    }
}
