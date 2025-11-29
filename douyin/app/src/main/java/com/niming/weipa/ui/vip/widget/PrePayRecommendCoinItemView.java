package com.niming.weipa.ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.CoinPackage;
import com.wechat.zeroone_twenty_five_0125.R;
import java.math.BigDecimal;

/* loaded from: classes2.dex */
public class PrePayRecommendCoinItemView extends BaseView<CoinPackage> {
    private TextView o0;
    private TextView p0;
    private TextView q0;
    private LinearLayout r0;
    a s0;

    /* loaded from: classes2.dex */
    public interface a {
        void a(PrePayRecommendCoinItemView prePayRecommendCoinItemView, CoinPackage coinPackage);
    }

    public PrePayRecommendCoinItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_pre_pay_recommend_coin;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.r0 = (LinearLayout) findViewById(R.id.llVipContainer);
        this.o0 = (TextView) findViewById(R.id.tvDate);
        this.p0 = (TextView) findViewById(R.id.tvVipMoney);
        this.q0 = (TextView) findViewById(R.id.tvCoinIntro);
        this.r0.setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        if (view.getId() == R.id.llVipContainer && (aVar = this.s0) != null) {
            aVar.a(this, (CoinPackage) this.data);
        }
    }

    public void setRecommendItemViewListener(a aVar) {
        this.s0 = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.r0.setSelected(((CoinPackage) this.data).isSelected());
        BigDecimal bigDecimal = new BigDecimal(((CoinPackage) this.data).getPrice());
        TextView textView = this.p0;
        textView.setText(bigDecimal.intValue() + "");
        this.q0.setText(((CoinPackage) this.data).getIntro());
        TextView textView2 = this.o0;
        textView2.setText(((CoinPackage) this.data).getCoins() + "金币");
    }
}
