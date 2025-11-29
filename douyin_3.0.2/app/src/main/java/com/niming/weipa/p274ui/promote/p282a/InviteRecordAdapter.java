package com.niming.weipa.p274ui.promote.p282a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.InviteListModel;
import com.niming.weipa.p274ui.promote.widget.InviteRecordItemView;
import com.niming.weipa.p274ui.promote.widget.PromoteEmptyView;

/* renamed from: com.niming.weipa.ui.promote.a.a */
/* loaded from: classes2.dex */
public class InviteRecordAdapter extends BaseEmptyAdapter<InviteListModel.DataBean> {

    /* renamed from: c */
    private int f28488c;

    public InviteRecordAdapter(Context context, int i) {
        super(context);
        this.f28488c = i;
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new InviteRecordItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6651b(Context context, int i, ViewGroup viewGroup) {
        return new PromoteEmptyView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, InviteListModel.DataBean dataBean) {
        if (view instanceof PromoteEmptyView) {
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, this.f28488c));
        } else if (view instanceof InviteRecordItemView) {
            ((InviteRecordItemView) view).setData(dataBean);
        }
    }
}
