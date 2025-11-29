package com.niming.weipa.widget.adapter_view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class VipPayTypeItemView extends BaseAdapterView<VipListsModel.PaymentBean> {

    /* renamed from: a */
    private ImageView f33035a;

    /* renamed from: b */
    private TextView f33036b;

    /* renamed from: c */
    private LinearLayout f33037c;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_vip_pay_type_item;
    }

    public VipPayTypeItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f33035a = (ImageView) findViewById(R.id.iv_icon);
        this.f33036b = (TextView) findViewById(R.id.tv_name);
        this.f33037c = (LinearLayout) findViewById(R.id.ll_root);
        this.f33037c.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.adapter_view.VipPayTypeItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                for (T t : VipPayTypeItemView.this.adapter.getData()) {
                    t.setSelected(t.getId().equals(((VipListsModel.PaymentBean) VipPayTypeItemView.this.data).getId()));
                }
                VipPayTypeItemView.this.adapter.notifyDataSetHasChanged();
            }
        });
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f33037c.setSelected(((VipListsModel.PaymentBean) this.data).isSelected());
        this.f33036b.setText(((VipListsModel.PaymentBean) this.data).getName());
        ImageLoaderUtils.m11504c(this.context, ((VipListsModel.PaymentBean) this.data).getImg(), this.f33035a);
    }
}
