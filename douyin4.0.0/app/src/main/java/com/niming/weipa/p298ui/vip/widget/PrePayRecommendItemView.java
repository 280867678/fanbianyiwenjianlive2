package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.utils.TimeUtil;
import com.wechat.gogogo_0423.R;
import java.math.BigDecimal;

/* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendItemView */
/* loaded from: classes2.dex */
public class PrePayRecommendItemView extends BaseView<VipListsModel> {

    /* renamed from: a */
    AbstractC6475a f32371a;

    /* renamed from: b */
    private TextView f32372b;

    /* renamed from: c */
    private TextView f32373c;

    /* renamed from: d */
    private TextView f32374d;

    /* renamed from: e */
    private TextView f32375e;

    /* renamed from: f */
    private TextView f32376f;

    /* renamed from: g */
    private TextView f32377g;

    /* renamed from: h */
    private LinearLayout f32378h;

    /* renamed from: i */
    private CountDownTimer f32379i;

    /* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6475a {
        /* renamed from: a */
        void mo6856a(PrePayRecommendItemView prePayRecommendItemView, VipListsModel vipListsModel);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_pre_pay_recommend;
    }

    public PrePayRecommendItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32378h = (LinearLayout) findViewById(R.id.llVipContainer);
        this.f32372b = (TextView) findViewById(R.id.tvTitle);
        this.f32376f = (TextView) findViewById(R.id.tvTips);
        this.f32374d = (TextView) findViewById(R.id.tvVipMoney);
        this.f32375e = (TextView) findViewById(R.id.tvVipIntro);
        this.f32373c = (TextView) findViewById(R.id.tvLabel);
        this.f32377g = (TextView) findViewById(R.id.tvTimeDown);
        this.f32378h.setOnClickListener(this);
        this.f32375e.setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f32378h.setSelected(((VipListsModel) this.data).isSelected());
        BigDecimal bigDecimal = new BigDecimal(((VipListsModel) this.data).getPrice());
        TextView textView = this.f32374d;
        textView.setText(bigDecimal.intValue() + "");
        this.f32372b.setText(((VipListsModel) this.data).getTitle());
        this.f32375e.setText(((VipListsModel) this.data).getRemark().replace(",", "\n"));
        this.f32376f.setText(((VipListsModel) this.data).getIntro());
        this.f32373c.setText(((VipListsModel) this.data).getMark());
        this.f32373c.setVisibility(((VipListsModel) this.data).getMark().isEmpty() ? 4 : 0);
        m6858a(((VipListsModel) this.data).getCountdown());
    }

    /* renamed from: a */
    private void m6858a(CountDown countDown) {
        if (countDown == null) {
            this.f32377g.setVisibility(4);
            return;
        }
        this.f32377g.setVisibility(0);
        LogUtils.m31413b("countDown.setTime = " + countDown.getCountdown_time());
        if (countDown.getCountdown_time() < 0) {
            this.f32377g.setVisibility(4);
        } else if (this.f32379i == null) {
            this.f32379i = new CountDownTimer(((VipListsModel) this.data).getCountdown().getCountdown_time(), 1000L) { // from class: com.niming.weipa.ui.vip.widget.PrePayRecommendItemView.1
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    String a = TimeUtil.m6625a(j / 1000);
                    TextView textView = PrePayRecommendItemView.this.f32377g;
                    textView.setText(a + "后结束");
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    PrePayRecommendItemView.this.f32377g.setVisibility(4);
                }
            };
            this.f32379i.cancel();
            this.f32379i.start();
        }
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC6475a aVar;
        int id = view.getId();
        if ((id == R.id.llVipContainer || id == R.id.tvVipIntro) && (aVar = this.f32371a) != null) {
            aVar.mo6856a(this, (VipListsModel) this.data);
        }
    }

    public void setRecommendItemViewListener(AbstractC6475a aVar) {
        this.f32371a = aVar;
    }
}
