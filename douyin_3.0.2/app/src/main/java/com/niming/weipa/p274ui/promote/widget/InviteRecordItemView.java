package com.niming.weipa.p274ui.promote.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.InviteListModel;

/* renamed from: com.niming.weipa.ui.promote.widget.InviteRecordItemView */
/* loaded from: classes2.dex */
public class InviteRecordItemView extends BaseView<InviteListModel.DataBean> {

    /* renamed from: a */
    private TextView f28489a;

    /* renamed from: b */
    private TextView f28490b;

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
        this.f28489a = (TextView) findViewById(R.id.tv_date);
        this.f28490b = (TextView) findViewById(R.id.tv_nick);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f28490b.setText(TextUtils.isEmpty(((InviteListModel.DataBean) this.data).getNick()) ? this.context.getString(R.string.anonymous_user) : ((InviteListModel.DataBean) this.data).getNick());
        this.f28489a.setText(((InviteListModel.DataBean) this.data).getCreated_at());
    }
}
