package com.one.cucumber.adapter.square.child;

import android.support.annotation.AbstractC0208af;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.LabelsBean;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;

/* loaded from: classes4.dex */
public class LabelChildAdapter extends QuickListRecyclerAdapter<LabelsBean> {
    public LabelChildAdapter() {
        super(C8607R.C8611layout.item_square_child_label);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, LabelsBean labelsBean) {
        ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_label)).setText(labelsBean.getName());
    }
}
