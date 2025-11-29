package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.LogUtils;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.utils.TimeUtil;
import com.wechat.gogogo_0423.R;
import java.math.BigDecimal;

/* renamed from: com.niming.weipa.ui.vip.widget.DiamondPayItemView */
/* loaded from: classes2.dex */
public class DiamondPayItemView extends BaseView<VipListsModel> {

    /* renamed from: a */
    AbstractC6467a f32333a;

    /* renamed from: b */
    private TextView f32334b;

    /* renamed from: c */
    private TextView f32335c;

    /* renamed from: d */
    private TextView f32336d;

    /* renamed from: e */
    private TextView f32337e;

    /* renamed from: f */
    private TextView f32338f;

    /* renamed from: g */
    private TextView f32339g;

    /* renamed from: h */
    private ConstraintLayout f32340h;

    /* renamed from: i */
    private CountDownTimer f32341i;

    /* renamed from: com.niming.weipa.ui.vip.widget.DiamondPayItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6467a {
        /* renamed from: a */
        void mo6868a(DiamondPayItemView diamondPayItemView, VipListsModel vipListsModel);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_diamond_pay;
    }

    public DiamondPayItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32340h = (ConstraintLayout) findViewById(R.id.llVipContainer);
        this.f32334b = (TextView) findViewById(R.id.tvTitle);
        this.f32338f = (TextView) findViewById(R.id.tvTips);
        this.f32336d = (TextView) findViewById(R.id.tvVipMoney);
        this.f32337e = (TextView) findViewById(R.id.tvVipIntro);
        this.f32335c = (TextView) findViewById(R.id.tvLabel);
        this.f32339g = (TextView) findViewById(R.id.tvTimeDown);
        this.f32340h.setOnClickListener(this);
        this.f32337e.setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f32340h.setSelected(((VipListsModel) this.data).isSelected());
        BigDecimal bigDecimal = new BigDecimal(((VipListsModel) this.data).getPrice());
        TextView textView = this.f32336d;
        textView.setText(bigDecimal.intValue() + "");
        this.f32334b.setText(((VipListsModel) this.data).getTitle());
        this.f32337e.setText(((VipListsModel) this.data).getRemark().replace(",", "\n"));
        this.f32338f.setText(((VipListsModel) this.data).getIntro());
        this.f32335c.setText(((VipListsModel) this.data).getMark());
        this.f32335c.setVisibility(((VipListsModel) this.data).getMark().isEmpty() ? 8 : 0);
        m6870a(((VipListsModel) this.data).getCountdown());
    }

    /* renamed from: a */
    private void m6870a(CountDown countDown) {
        if (countDown == null) {
            this.f32339g.setVisibility(4);
            return;
        }
        this.f32339g.setVisibility(0);
        LogUtils.m31413b("countDown.setTime = " + countDown.getCountdown_time());
        if (countDown.getCountdown_time() < 0) {
            this.f32339g.setVisibility(4);
        } else if (this.f32341i == null) {
            this.f32341i = new CountDownTimer(((VipListsModel) this.data).getCountdown().getCountdown_time(), 1000L) { // from class: com.niming.weipa.ui.vip.widget.DiamondPayItemView.1
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    String a = TimeUtil.m6625a(j / 1000);
                    TextView textView = DiamondPayItemView.this.f32339g;
                    textView.setText(a + "后结束");
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    DiamondPayItemView.this.f32339g.setVisibility(4);
                }
            };
            this.f32341i.cancel();
            this.f32341i.start();
        }
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC6467a aVar;
        int id = view.getId();
        if ((id == R.id.llVipContainer || id == R.id.tvVipIntro) && (aVar = this.f32333a) != null) {
            aVar.mo6868a(this, (VipListsModel) this.data);
        }
    }

    public void setRecommendItemViewListener(AbstractC6467a aVar) {
        this.f32333a = aVar;
    }
}
