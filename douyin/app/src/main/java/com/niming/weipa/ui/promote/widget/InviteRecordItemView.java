package com.niming.weipa.ui.promote.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.InviteListModel;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class InviteRecordItemView extends BaseView<InviteListModel.DataBean> {
    private TextView o0;
    private TextView p0;

    public InviteRecordItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_invite_record;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (TextView) findViewById(R.id.tv_date);
        this.p0 = (TextView) findViewById(R.id.tv_nick);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.p0.setText(TextUtils.isEmpty(((InviteListModel.DataBean) this.data).getNick()) ? this.context.getString(R.string.anonymous_user) : ((InviteListModel.DataBean) this.data).getNick());
        this.o0.setText(((InviteListModel.DataBean) this.data).getCreated_at());
    }
}
