package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.CoinPackage;
import com.wechat.gogogo_0423.R;
import java.math.BigDecimal;

/* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendCoinItemView */
/* loaded from: classes2.dex */
public class PrePayRecommendCoinItemView extends BaseView<CoinPackage> {

    /* renamed from: a */
    AbstractC6471a f32359a;

    /* renamed from: b */
    private TextView f32360b;

    /* renamed from: c */
    private TextView f32361c;

    /* renamed from: d */
    private TextView f32362d;

    /* renamed from: e */
    private LinearLayout f32363e;

    /* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendCoinItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6471a {
        /* renamed from: a */
        void mo6862a(PrePayRecommendCoinItemView prePayRecommendCoinItemView, CoinPackage coinPackage);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_pre_pay_recommend_coin;
    }

    public PrePayRecommendCoinItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32363e = (LinearLayout) findViewById(R.id.llVipContainer);
        this.f32360b = (TextView) findViewById(R.id.tvDate);
        this.f32361c = (TextView) findViewById(R.id.tvVipMoney);
        this.f32362d = (TextView) findViewById(R.id.tvCoinIntro);
        this.f32363e.setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f32363e.setSelected(((CoinPackage) this.data).isSelected());
        BigDecimal bigDecimal = new BigDecimal(((CoinPackage) this.data).getPrice());
        TextView textView = this.f32361c;
        textView.setText(bigDecimal.intValue() + "");
        this.f32362d.setText(((CoinPackage) this.data).getIntro());
        TextView textView2 = this.f32360b;
        textView2.setText(((CoinPackage) this.data).getCoins() + "金币");
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC6471a aVar;
        if (view.getId() == R.id.llVipContainer && (aVar = this.f32359a) != null) {
            aVar.mo6862a(this, (CoinPackage) this.data);
        }
    }

    public void setRecommendItemViewListener(AbstractC6471a aVar) {
        this.f32359a = aVar;
    }
}
