package com.niming.weipa.ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.c.a;
import com.niming.weipa.model.VipListsModel;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class VipPrivilegeItemView extends BaseView<VipListsModel.VipCardAuthorityBean> {
    private ImageView o0;
    private TextView p0;
    private TextView q0;

    public VipPrivilegeItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_vip_privilege;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (ImageView) findViewById(R.id.iv_icon);
        this.p0 = (TextView) findViewById(R.id.tv_title);
        this.q0 = (TextView) findViewById(R.id.tv_desc);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        a.a(this.context, ((VipListsModel.VipCardAuthorityBean) this.data).getCover(), this.o0);
        this.q0.setText(((VipListsModel.VipCardAuthorityBean) this.data).getRemark());
        this.p0.setText(((VipListsModel.VipCardAuthorityBean) this.data).getTitle());
    }
}
