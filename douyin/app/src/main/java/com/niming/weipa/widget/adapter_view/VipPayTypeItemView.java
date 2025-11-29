package com.niming.weipa.widget.adapter_view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VipListsModel;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class VipPayTypeItemView extends BaseAdapterView<VipListsModel.PaymentBean> {
    private ImageView o0;
    private TextView p0;
    private LinearLayout q0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (T t : ((BaseAdapterView) VipPayTypeItemView.this).adapter.getData()) {
                t.setSelected(t.getId().equals(((VipListsModel.PaymentBean) ((BaseView) VipPayTypeItemView.this).data).getId()));
            }
            ((BaseAdapterView) VipPayTypeItemView.this).adapter.notifyDataSetHasChanged();
        }
    }

    public VipPayTypeItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_vip_pay_type_item;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (ImageView) findViewById(R.id.iv_icon);
        this.p0 = (TextView) findViewById(R.id.tv_name);
        this.q0 = (LinearLayout) findViewById(R.id.ll_root);
        this.q0.setOnClickListener(new a());
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.q0.setSelected(((VipListsModel.PaymentBean) this.data).isSelected());
        this.p0.setText(((VipListsModel.PaymentBean) this.data).getName());
        com.niming.weipa.c.a.b(this.context, ((VipListsModel.PaymentBean) this.data).getImg(), this.o0);
    }
}
