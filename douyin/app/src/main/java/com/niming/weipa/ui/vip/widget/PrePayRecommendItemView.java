package com.niming.weipa.ui.vip.widget;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.utils.b0;
import com.wechat.zeroone_twenty_five_0125.R;
import java.math.BigDecimal;

/* loaded from: classes2.dex */
public class PrePayRecommendItemView extends BaseView<VipListsModel> {
    private TextView o0;
    private TextView p0;
    private TextView q0;
    private TextView r0;
    private TextView s0;
    private TextView t0;
    private LinearLayout u0;
    private CountDownTimer v0;
    b w0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends CountDownTimer {
        a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            PrePayRecommendItemView.this.t0.setVisibility(4);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            String b2 = b0.b(j / 1000);
            TextView textView = PrePayRecommendItemView.this.t0;
            textView.setText(b2 + "后结束");
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(PrePayRecommendItemView prePayRecommendItemView, VipListsModel vipListsModel);
    }

    public PrePayRecommendItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_pre_pay_recommend;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.u0 = (LinearLayout) findViewById(R.id.llVipContainer);
        this.o0 = (TextView) findViewById(R.id.tvTitle);
        this.s0 = (TextView) findViewById(R.id.tvTips);
        this.q0 = (TextView) findViewById(R.id.tvVipMoney);
        this.r0 = (TextView) findViewById(R.id.tvVipIntro);
        this.p0 = (TextView) findViewById(R.id.tvLabel);
        this.t0 = (TextView) findViewById(R.id.tvTimeDown);
        this.u0.setOnClickListener(this);
        this.r0.setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        int id = view.getId();
        if ((id == R.id.llVipContainer || id == R.id.tvVipIntro) && (bVar = this.w0) != null) {
            bVar.a(this, (VipListsModel) this.data);
        }
    }

    public void setRecommendItemViewListener(b bVar) {
        this.w0 = bVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.u0.setSelected(((VipListsModel) this.data).isSelected());
        BigDecimal bigDecimal = new BigDecimal(((VipListsModel) this.data).getPrice());
        TextView textView = this.q0;
        textView.setText(bigDecimal.intValue() + "");
        this.o0.setText(((VipListsModel) this.data).getTitle());
        this.r0.setText(((VipListsModel) this.data).getRemark().replace(",", "\n"));
        this.s0.setText(((VipListsModel) this.data).getIntro());
        this.p0.setText(((VipListsModel) this.data).getMark());
        this.p0.setVisibility(((VipListsModel) this.data).getMark().isEmpty() ? 4 : 0);
        a(((VipListsModel) this.data).getCountdown());
    }

    private void a(CountDown countDown) {
        if (countDown == null) {
            this.t0.setVisibility(4);
            return;
        }
        this.t0.setVisibility(0);
        LogUtils.b("countDown.setTime = " + countDown.getCountdown_time());
        if (countDown.getCountdown_time() < 0) {
            this.t0.setVisibility(4);
        } else if (this.v0 == null) {
            this.v0 = new a(((VipListsModel) this.data).getCountdown().getCountdown_time(), 1000L);
            this.v0.cancel();
            this.v0.start();
        }
    }
}
