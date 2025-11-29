package com.niming.weipa.widget.adapter_view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p270b.ImageLoaderUtils;

/* loaded from: classes2.dex */
public class VipPayTypeItemView extends BaseAdapterView<VipListsModel.PaymentBean> {

    /* renamed from: a */
    private ImageView f29413a;

    /* renamed from: b */
    private TextView f29414b;

    /* renamed from: c */
    private LinearLayout f29415c;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_vip_pay_type_item;
    }

    public VipPayTypeItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29413a = (ImageView) findViewById(R.id.iv_icon);
        this.f29414b = (TextView) findViewById(R.id.tv_name);
        this.f29415c = (LinearLayout) findViewById(R.id.ll_root);
        this.f29415c.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.adapter_view.VipPayTypeItemView.1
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
        this.f29415c.setSelected(((VipListsModel.PaymentBean) this.data).isSelected());
        this.f29414b.setText(((VipListsModel.PaymentBean) this.data).getName());
        ImageLoaderUtils.m9148c(this.context, ((VipListsModel.PaymentBean) this.data).getImg(), this.f29413a);
    }
}
