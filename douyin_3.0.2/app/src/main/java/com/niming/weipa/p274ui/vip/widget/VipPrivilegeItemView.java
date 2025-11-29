package com.niming.weipa.p274ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.vip.VipPrivilege;

/* renamed from: com.niming.weipa.ui.vip.widget.VipPrivilegeItemView */
/* loaded from: classes2.dex */
public class VipPrivilegeItemView extends BaseView<VipPrivilege> {

    /* renamed from: a */
    private ImageView f28913a;

    /* renamed from: b */
    private TextView f28914b;

    /* renamed from: c */
    private TextView f28915c;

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
        this.f28913a = (ImageView) findViewById(R.id.iv_icon);
        this.f28914b = (TextView) findViewById(R.id.tv_title);
        this.f28915c = (TextView) findViewById(R.id.tv_desc);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m9144e(this.context, ((VipPrivilege) this.data).getIcon(), this.f28913a);
        this.f28915c.setText(((VipPrivilege) this.data).getSub_title());
        this.f28914b.setText(((VipPrivilege) this.data).getTitle());
    }
}
