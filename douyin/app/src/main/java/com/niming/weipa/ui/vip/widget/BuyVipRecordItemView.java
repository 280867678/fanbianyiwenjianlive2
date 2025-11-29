package com.niming.weipa.ui.vip.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.k0;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.update.UploadProofDialogFragment;
import com.niming.weipa.utils.b;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class BuyVipRecordItemView extends BaseView<LogVipOrderModel.DataBean> {
    TextView o0;
    TextView p0;
    TextView q0;
    TextView r0;
    TextView s0;
    TextView t0;
    TextView u0;
    TextView v0;
    TextView w0;

    /* loaded from: classes2.dex */
    class a implements UploadProofDialogFragment.f {
        a() {
        }

        @Override // com.niming.weipa.update.UploadProofDialogFragment.f
        public void a() {
            ((LogVipOrderModel.DataBean) ((BaseView) BuyVipRecordItemView.this).data).setIs_user_proof(1);
            BuyVipRecordItemView.this.update();
        }

        @Override // com.niming.weipa.update.UploadProofDialogFragment.f
        public void b() {
        }

        @Override // com.niming.weipa.update.UploadProofDialogFragment.f
        public void dismiss() {
        }
    }

    public BuyVipRecordItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_buy_vip_record;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (TextView) findViewById(R.id.tv_name);
        this.p0 = (TextView) findViewById(R.id.iv_status);
        this.q0 = (TextView) findViewById(R.id.tv_money);
        this.r0 = (TextView) findViewById(R.id.tv_pay_type);
        this.s0 = (TextView) findViewById(R.id.tv_order_id);
        this.t0 = (TextView) findViewById(R.id.tv_order_time);
        this.u0 = (TextView) findViewById(R.id.tv_valid_time);
        this.v0 = (TextView) findViewById(R.id.tvUploadProof);
        this.w0 = (TextView) findViewById(R.id.tvVipDays);
        this.v0.setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.tvUploadProof) {
            if (!TextUtils.isEmpty(((LogVipOrderModel.DataBean) this.data).getPay_url())) {
                b.a(getContext(), ((LogVipOrderModel.DataBean) this.data).getPay_url(), true);
                return;
            }
            UploadProofDialogFragment a2 = UploadProofDialogFragment.a((LogVipOrderModel.DataBean) this.data);
            a2.a(new a());
            a2.c((Activity) this.context);
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (((LogVipOrderModel.DataBean) this.data).getOrder_type() == 1) {
            this.o0.setText(((LogVipOrderModel.DataBean) this.data).getVip_title());
            this.w0.setVisibility(0);
            TextView textView = this.w0;
            textView.setText("会员天数：" + ((LogVipOrderModel.DataBean) this.data).getVip_days() + "天");
        } else if (((LogVipOrderModel.DataBean) this.data).getOrder_type() == 2) {
            this.o0.setText(((LogVipOrderModel.DataBean) this.data).getVip_title());
            this.w0.setVisibility(8);
        } else if (((LogVipOrderModel.DataBean) this.data).getOrder_type() == 3) {
            this.o0.setText(((LogVipOrderModel.DataBean) this.data).getVip_title());
            this.w0.setVisibility(8);
        } else if (((LogVipOrderModel.DataBean) this.data).getOrder_type() == 4) {
            this.o0.setText(((LogVipOrderModel.DataBean) this.data).getVip_title());
            this.w0.setVisibility(8);
        }
        String str = "--";
        if (((LogVipOrderModel.DataBean) this.data).getStatus() == 1) {
            this.p0.setBackgroundResource(R.drawable.icon_buy_success_bg);
            this.p0.setText("支付成功");
            this.v0.setVisibility(8);
            TextView textView2 = this.t0;
            Object[] objArr = new Object[1];
            if (k0.b((CharSequence) ((LogVipOrderModel.DataBean) this.data).getPay_time())) {
                str = ((LogVipOrderModel.DataBean) this.data).getPay_time();
            }
            objArr[0] = str;
            textView2.setText(String.format("交易时间:%1$s", objArr));
        } else {
            this.p0.setBackgroundResource(R.drawable.icon_buy_error_bg);
            this.p0.setText("支付失败");
            this.v0.setVisibility(0);
            TextView textView3 = this.t0;
            Object[] objArr2 = new Object[1];
            if (k0.b((CharSequence) ((LogVipOrderModel.DataBean) this.data).getCreated_at())) {
                str = ((LogVipOrderModel.DataBean) this.data).getCreated_at();
            }
            objArr2[0] = str;
            textView3.setText(String.format("交易时间:%1$s", objArr2));
            if (((LogVipOrderModel.DataBean) this.data).getIs_user_proof()) {
                this.v0.setText("已上传凭证，正在处理");
                this.v0.setBackgroundResource(R.drawable.shape_gray_bg_r5);
                this.v0.setEnabled(false);
            } else {
                if ("在线支付".equals(((LogVipOrderModel.DataBean) this.data).getPay_type())) {
                    this.v0.setText("联系客服,上传凭证");
                } else {
                    this.v0.setText("我已经充值成功，上传凭证");
                }
                this.v0.setBackgroundResource(R.drawable.shape_blue_r4);
                this.v0.setEnabled(true);
            }
        }
        TextView textView4 = this.q0;
        textView4.setText("¥" + ((LogVipOrderModel.DataBean) this.data).getOrder_amount());
        this.r0.setText(String.format("充值方式:%1$s", ((LogVipOrderModel.DataBean) this.data).getPay_type()));
        this.s0.setText(String.format("订单编号:%1$s", ((LogVipOrderModel.DataBean) this.data).getOrder_sn()));
        this.u0.setVisibility(8);
    }
}
