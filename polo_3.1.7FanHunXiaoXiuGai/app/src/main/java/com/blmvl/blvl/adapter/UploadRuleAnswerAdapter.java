package com.blmvl.blvl.adapter;

import android.view.View;
import com.blmvl.blvl.bean.UploadRuleAnswerItemBean;
import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.UploadRuleAnswerVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class UploadRuleAnswerAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public AbstractC0715a f1026a;

    /* renamed from: com.blmvl.blvl.adapter.UploadRuleAnswerAdapter$a */
    /* loaded from: classes.dex */
    public interface AbstractC0715a {
        /* renamed from: a */
        void mo10185a(View view, UploadRuleAnswerItemBean uploadRuleAnswerItemBean, int i);
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new UploadRuleAnswerVHDelegate(this.f1026a);
    }

    public void setOnNextClickListener(AbstractC0715a aVar) {
        this.f1026a = aVar;
    }
}
