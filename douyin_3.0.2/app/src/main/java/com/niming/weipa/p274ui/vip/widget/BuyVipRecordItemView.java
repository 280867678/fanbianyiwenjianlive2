package com.niming.weipa.p274ui.vip.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.ObjectUtils;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.update.UploadProofDialogFragment;

/* renamed from: com.niming.weipa.ui.vip.widget.BuyVipRecordItemView */
/* loaded from: classes2.dex */
public class BuyVipRecordItemView extends BaseView<LogVipOrderModel.DataBean> {

    /* renamed from: a */
    TextView f28847a;

    /* renamed from: b */
    TextView f28848b;

    /* renamed from: c */
    TextView f28849c;

    /* renamed from: d */
    TextView f28850d;

    /* renamed from: e */
    TextView f28851e;

    /* renamed from: f */
    TextView f28852f;

    /* renamed from: g */
    TextView f28853g;

    /* renamed from: h */
    TextView f28854h;

    /* renamed from: i */
    TextView f28855i;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_buy_vip_record;
    }

    public BuyVipRecordItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28847a = (TextView) findViewById(R.id.tv_name);
        this.f28848b = (TextView) findViewById(R.id.iv_status);
        this.f28849c = (TextView) findViewById(R.id.tv_money);
        this.f28850d = (TextView) findViewById(R.id.tv_pay_type);
        this.f28851e = (TextView) findViewById(R.id.tv_order_id);
        this.f28852f = (TextView) findViewById(R.id.tv_order_time);
        this.f28853g = (TextView) findViewById(R.id.tv_valid_time);
        this.f28854h = (TextView) findViewById(R.id.tvUploadProof);
        this.f28855i = (TextView) findViewById(R.id.tvVipDays);
        this.f28854h.setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (((LogVipOrderModel.DataBean) this.data).getOrder_type() == 1) {
            this.f28847a.setText(((LogVipOrderModel.DataBean) this.data).getVip_title());
            this.f28855i.setVisibility(0);
            TextView textView = this.f28855i;
            textView.setText("会员天数：" + ((LogVipOrderModel.DataBean) this.data).getVip_days() + "天");
        } else if (((LogVipOrderModel.DataBean) this.data).getOrder_type() == 2) {
            this.f28847a.setText(((LogVipOrderModel.DataBean) this.data).getVip_title());
            this.f28855i.setVisibility(8);
        }
        if (((LogVipOrderModel.DataBean) this.data).getStatus() == 1) {
            this.f28848b.setBackgroundResource(R.drawable.icon_buy_success_bg);
            this.f28848b.setText("支付成功");
            this.f28854h.setVisibility(8);
            TextView textView2 = this.f28852f;
            Object[] objArr = new Object[1];
            objArr[0] = ObjectUtils.m27073b((CharSequence) ((LogVipOrderModel.DataBean) this.data).getPay_time()) ? ((LogVipOrderModel.DataBean) this.data).getPay_time() : "--";
            textView2.setText(String.format("交易時間:%1$s", objArr));
        } else {
            this.f28848b.setBackgroundResource(R.drawable.icon_buy_error_bg);
            this.f28848b.setText("支付失败");
            this.f28854h.setVisibility(0);
            TextView textView3 = this.f28852f;
            Object[] objArr2 = new Object[1];
            objArr2[0] = ObjectUtils.m27073b((CharSequence) ((LogVipOrderModel.DataBean) this.data).getCreated_at()) ? ((LogVipOrderModel.DataBean) this.data).getCreated_at() : "--";
            textView3.setText(String.format("交易時間:%1$s", objArr2));
            if (((LogVipOrderModel.DataBean) this.data).getIs_user_proof()) {
                this.f28854h.setText("已上傳憑證，正在處理");
                this.f28854h.setBackgroundResource(R.drawable.shape_gray_bg_r5);
                this.f28854h.setEnabled(false);
            } else {
                this.f28854h.setText("我已經充值成功，上傳憑據");
                this.f28854h.setBackgroundResource(R.drawable.shape_blue_r4);
                this.f28854h.setEnabled(true);
            }
        }
        TextView textView4 = this.f28849c;
        textView4.setText("¥" + ((LogVipOrderModel.DataBean) this.data).getOrder_amount());
        this.f28850d.setText(String.format("充值方式:%1$s", ((LogVipOrderModel.DataBean) this.data).getPay_type()));
        this.f28851e.setText(String.format("訂單編號:%1$s", ((LogVipOrderModel.DataBean) this.data).getOrder_sn()));
        this.f28853g.setVisibility(8);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.tvUploadProof) {
            UploadProofDialogFragment a = UploadProofDialogFragment.m6551a((LogVipOrderModel.DataBean) this.data);
            a.m6549a(new UploadProofDialogFragment.AbstractC5485b() { // from class: com.niming.weipa.ui.vip.widget.BuyVipRecordItemView.1
                @Override // com.niming.weipa.update.UploadProofDialogFragment.AbstractC5485b
                /* renamed from: a */
                public void mo6528a() {
                }

                @Override // com.niming.weipa.update.UploadProofDialogFragment.AbstractC5485b
                /* renamed from: b */
                public void mo6527b() {
                }

                @Override // com.niming.weipa.update.UploadProofDialogFragment.AbstractC5485b
                /* renamed from: c */
                public void mo6526c() {
                    ((LogVipOrderModel.DataBean) BuyVipRecordItemView.this.data).setIs_user_proof(1);
                    BuyVipRecordItemView.this.update();
                }
            });
            a.m6543c((Activity) this.context);
        }
    }
}
