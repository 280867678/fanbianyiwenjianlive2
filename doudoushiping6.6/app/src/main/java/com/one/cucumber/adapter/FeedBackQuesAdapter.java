package com.one.cucumber.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.QuesBean;
import java.util.List;

/* loaded from: classes4.dex */
public class FeedBackQuesAdapter extends BaseQuickAdapter<QuesBean, BaseViewHolder> {
    public FeedBackQuesAdapter(int i, List<QuesBean> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, QuesBean quesBean) {
        baseViewHolder.setText(C8607R.C8610id.f27771tv, quesBean.name);
        baseViewHolder.setBackgroundRes(C8607R.C8610id.f27771tv, quesBean.isChoose ? C8607R.C8609drawable.shape_4_theme_bg : C8607R.C8609drawable.shape_4_form_bg);
    }
}
