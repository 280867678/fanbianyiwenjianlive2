package com.niming.weipa.p298ui.vip.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.update.UploadProofDialogFragment;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.vip.widget.BuyVipRecordItemView */
/* loaded from: classes2.dex */
public class BuyVipRecordItemView extends BaseView<LogVipOrderModel.DataBean> {

    /* renamed from: a */
    TextView f32321a;

    /* renamed from: b */
    TextView f32322b;

    /* renamed from: c */
    TextView f32323c;

    /* renamed from: d */
    TextView f32324d;

    /* renamed from: e */
    TextView f32325e;

    /* renamed from: f */
    TextView f32326f;

    /* renamed from: g */
    TextView f32327g;

    /* renamed from: h */
    TextView f32328h;

    /* renamed from: i */
    TextView f32329i;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_buy_vip_record;
    }

    public BuyVipRecordItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32321a = (TextView) findViewById(R.id.tv_name);
        this.f32322b = (TextView) findViewById(R.id.iv_status);
        this.f32323c = (TextView) findViewById(R.id.tv_money);
        this.f32324d = (TextView) findViewById(R.id.tv_pay_type);
        this.f32325e = (TextView) findViewById(R.id.tv_order_id);
        this.f32326f = (TextView) findViewById(R.id.tv_order_time);
        this.f32327g = (TextView) findViewById(R.id.tv_valid_time);
        this.f32328h = (TextView) findViewById(R.id.tvUploadProof);
        this.f32329i = (TextView) findViewById(R.id.tvVipDays);
        this.f32328h.setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (((LogVipOrderModel.DataBean) this.data).getOrder_type() == 1) {
            this.f32321a.setText(((LogVipOrderModel.DataBean) this.data).getVip_title());
            this.f32329i.setVisibility(0);
            TextView textView = this.f32329i;
            textView.setText("会员天数：" + ((LogVipOrderModel.DataBean) this.data).getVip_days() + "天");
        } else if (((LogVipOrderModel.DataBean) this.data).getOrder_type() == 2) {
            this.f32321a.setText(((LogVipOrderModel.DataBean) this.data).getVip_title());
            this.f32329i.setVisibility(8);
        } else if (((LogVipOrderModel.DataBean) this.data).getOrder_type() == 3) {
            this.f32321a.setText(((LogVipOrderModel.DataBean) this.data).getVip_title());
            this.f32329i.setVisibility(8);
        } else if (((LogVipOrderModel.DataBean) this.data).getOrder_type() == 4) {
            this.f32321a.setText(((LogVipOrderModel.DataBean) this.data).getVip_title());
            this.f32329i.setVisibility(8);
        }
        if (((LogVipOrderModel.DataBean) this.data).getStatus() == 1) {
            this.f32322b.setBackgroundResource(R.drawable.icon_buy_success_bg);
            this.f32322b.setText("支付成功");
            this.f32328h.setVisibility(8);
            TextView textView2 = this.f32326f;
            Object[] objArr = new Object[1];
            objArr[0] = ObjectUtils.m30699b((CharSequence) ((LogVipOrderModel.DataBean) this.data).getPay_time()) ? ((LogVipOrderModel.DataBean) this.data).getPay_time() : "--";
            textView2.setText(String.format("交易时间:%1$s", objArr));
        } else {
            this.f32322b.setBackgroundResource(R.drawable.icon_buy_error_bg);
            this.f32322b.setText("支付失败");
            this.f32328h.setVisibility(0);
            TextView textView3 = this.f32326f;
            Object[] objArr2 = new Object[1];
            objArr2[0] = ObjectUtils.m30699b((CharSequence) ((LogVipOrderModel.DataBean) this.data).getCreated_at()) ? ((LogVipOrderModel.DataBean) this.data).getCreated_at() : "--";
            textView3.setText(String.format("交易时间:%1$s", objArr2));
            if (((LogVipOrderModel.DataBean) this.data).getIs_user_proof()) {
                this.f32328h.setText("已上传凭证，正在处理");
                this.f32328h.setBackgroundResource(R.drawable.shape_gray_bg_r5);
                this.f32328h.setEnabled(false);
            } else {
                if ("在线支付".equals(((LogVipOrderModel.DataBean) this.data).getPay_type())) {
                    this.f32328h.setText("联系客服,上传凭证");
                } else {
                    this.f32328h.setText("我已经充值成功，上传凭证");
                }
                this.f32328h.setBackgroundResource(R.drawable.shape_blue_r4);
                this.f32328h.setEnabled(true);
            }
        }
        TextView textView4 = this.f32323c;
        textView4.setText("¥" + ((LogVipOrderModel.DataBean) this.data).getOrder_amount());
        this.f32324d.setText(String.format("充值方式:%1$s", ((LogVipOrderModel.DataBean) this.data).getPay_type()));
        this.f32325e.setText(String.format("订单编号:%1$s", ((LogVipOrderModel.DataBean) this.data).getOrder_sn()));
        this.f32327g.setVisibility(8);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.tvUploadProof) {
            if (!TextUtils.isEmpty(((LogVipOrderModel.DataBean) this.data).getPay_url())) {
                ActivityJumpUtil.m6607a(getContext(), ((LogVipOrderModel.DataBean) this.data).getPay_url(), true);
                return;
            }
            UploadProofDialogFragment a = UploadProofDialogFragment.m6725a((LogVipOrderModel.DataBean) this.data);
            a.m6723a(new UploadProofDialogFragment.AbstractC6522b() { // from class: com.niming.weipa.ui.vip.widget.BuyVipRecordItemView.1
                @Override // com.niming.weipa.update.UploadProofDialogFragment.AbstractC6522b
                /* renamed from: a */
                public void mo6703a() {
                }

                @Override // com.niming.weipa.update.UploadProofDialogFragment.AbstractC6522b
                /* renamed from: b */
                public void mo6702b() {
                }

                @Override // com.niming.weipa.update.UploadProofDialogFragment.AbstractC6522b
                /* renamed from: c */
                public void mo6701c() {
                    ((LogVipOrderModel.DataBean) BuyVipRecordItemView.this.data).setIs_user_proof(1);
                    BuyVipRecordItemView.this.update();
                }
            });
            a.m6727a((Activity) this.context);
        }
    }
}
