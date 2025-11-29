package com.niming.weipa.p274ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VipListsModel;
import java.math.BigDecimal;

/* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendItemView */
/* loaded from: classes2.dex */
public class PrePayRecommendItemView extends BaseView<VipListsModel> {

    /* renamed from: a */
    AbstractC5439a f28887a;

    /* renamed from: b */
    private TextView f28888b;

    /* renamed from: c */
    private TextView f28889c;

    /* renamed from: d */
    private TextView f28890d;

    /* renamed from: e */
    private TextView f28891e;

    /* renamed from: f */
    private LinearLayout f28892f;

    /* renamed from: g */
    private boolean f28893g;

    /* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5439a {
        /* renamed from: a */
        void mo6678a(PrePayRecommendItemView prePayRecommendItemView, VipListsModel vipListsModel);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_pre_pay_recommend;
    }

    public PrePayRecommendItemView(Context context, boolean z) {
        super(context);
        this.f28893g = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28892f = (LinearLayout) findViewById(R.id.llVipContainer);
        this.f28888b = (TextView) findViewById(R.id.tvTitle);
        this.f28889c = (TextView) findViewById(R.id.tvDate);
        this.f28890d = (TextView) findViewById(R.id.tvVipMoney);
        this.f28891e = (TextView) findViewById(R.id.tvVipIntro);
        this.f28891e.setOnClickListener(this);
        this.f28892f.setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f28892f.setSelected(((VipListsModel) this.data).isSelected());
        BigDecimal bigDecimal = new BigDecimal(((VipListsModel) this.data).getPrice());
        TextView textView = this.f28890d;
        textView.setText(bigDecimal.intValue() + "");
        this.f28888b.setText(((VipListsModel) this.data).getTitle());
        this.f28891e.setText(((VipListsModel) this.data).getRemark());
        this.f28889c.setText(((VipListsModel) this.data).getDay());
        this.f28889c.setVisibility(this.f28893g ? 0 : 8);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC5439a aVar;
        int id = view.getId();
        if ((id == R.id.llVipContainer || id == R.id.tvVipIntro) && (aVar = this.f28887a) != null) {
            aVar.mo6678a(this, (VipListsModel) this.data);
        }
    }

    public void setRecommendItemViewListener(AbstractC5439a aVar) {
        this.f28887a = aVar;
    }
}
