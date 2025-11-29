package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.vip.widget.VipPrivilegeItemView */
/* loaded from: classes2.dex */
public class VipPrivilegeItemView extends BaseView<VipListsModel.VipCardAuthorityBean> {

    /* renamed from: a */
    private ImageView f32399a;

    /* renamed from: b */
    private TextView f32400b;

    /* renamed from: c */
    private TextView f32401c;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_vip_privilege;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public VipPrivilegeItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32399a = (ImageView) findViewById(R.id.iv_icon);
        this.f32400b = (TextView) findViewById(R.id.tv_title);
        this.f32401c = (TextView) findViewById(R.id.tv_desc);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m11498f(this.context, ((VipListsModel.VipCardAuthorityBean) this.data).getCover(), this.f32399a);
        this.f32401c.setText(((VipListsModel.VipCardAuthorityBean) this.data).getRemark());
        this.f32400b.setText(((VipListsModel.VipCardAuthorityBean) this.data).getTitle());
    }
}
