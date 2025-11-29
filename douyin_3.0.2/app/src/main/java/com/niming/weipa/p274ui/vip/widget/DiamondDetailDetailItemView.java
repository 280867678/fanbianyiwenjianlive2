package com.niming.weipa.p274ui.vip.widget;

import android.content.Context;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.DiamondDetailDetailModel;

/* renamed from: com.niming.weipa.ui.vip.widget.DiamondDetailDetailItemView */
/* loaded from: classes2.dex */
public class DiamondDetailDetailItemView extends BaseView<DiamondDetailDetailModel> {

    /* renamed from: a */
    private TextView f28857a;

    /* renamed from: b */
    private TextView f28858b;

    /* renamed from: c */
    private TextView f28859c;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_diamond_detail;
    }

    public DiamondDetailDetailItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28857a = (TextView) findViewById(R.id.tvDiamondTitle);
        this.f28858b = (TextView) findViewById(R.id.tvTime);
        this.f28859c = (TextView) findViewById(R.id.tvDiamondNum);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        StringBuilder sb;
        this.f28857a.setText(((DiamondDetailDetailModel) this.data).getTitle());
        this.f28858b.setText(((DiamondDetailDetailModel) this.data).getCreated_at());
        TextView textView = this.f28859c;
        if (((DiamondDetailDetailModel) this.data).getCoins() > 0) {
            sb = new StringBuilder();
            sb.append("+");
            sb.append(((DiamondDetailDetailModel) this.data).getCoins());
        } else {
            sb = new StringBuilder();
            sb.append(((DiamondDetailDetailModel) this.data).getCoins());
            sb.append("");
        }
        textView.setText(sb.toString());
        this.f28859c.setTextColor(getResources().getColor(((DiamondDetailDetailModel) this.data).getCoins() > 0 ? R.color.color_bright_blue : R.color.color_red));
    }
}
