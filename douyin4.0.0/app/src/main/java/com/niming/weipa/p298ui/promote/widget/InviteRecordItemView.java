package com.niming.weipa.p298ui.promote.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.InviteListModel;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.promote.widget.InviteRecordItemView */
/* loaded from: classes2.dex */
public class InviteRecordItemView extends BaseView<InviteListModel.DataBean> {

    /* renamed from: a */
    private TextView f31669a;

    /* renamed from: b */
    private TextView f31670b;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_invite_record;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public InviteRecordItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f31669a = (TextView) findViewById(R.id.tv_date);
        this.f31670b = (TextView) findViewById(R.id.tv_nick);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f31670b.setText(TextUtils.isEmpty(((InviteListModel.DataBean) this.data).getNick()) ? this.context.getString(R.string.anonymous_user) : ((InviteListModel.DataBean) this.data).getNick());
        this.f31669a.setText(((InviteListModel.DataBean) this.data).getCreated_at());
    }
}
