package com.niming.weipa.ui.promote.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.b;
import com.niming.weipa.model.InviteListModel;
import com.niming.weipa.ui.promote.widget.InviteRecordItemView;
import com.niming.weipa.ui.promote.widget.PromoteEmptyView;

/* compiled from: InviteRecordAdapter.java */
/* loaded from: classes2.dex */
public class a extends b<InviteListModel.DataBean> {
    private int q0;

    public a(Context context, int i) {
        super(context);
        this.q0 = i;
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new InviteRecordItemView(context);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new PromoteEmptyView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, InviteListModel.DataBean dataBean) {
        if (view instanceof PromoteEmptyView) {
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, this.q0));
        } else if (view instanceof InviteRecordItemView) {
            ((InviteRecordItemView) view).setData(dataBean);
        }
    }
}
