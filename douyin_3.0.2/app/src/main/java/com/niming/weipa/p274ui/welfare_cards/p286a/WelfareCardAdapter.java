package com.niming.weipa.p274ui.welfare_cards.p286a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.WelfareCard;
import com.niming.weipa.p274ui.welfare_cards.widget.WelfareCardEmptyItemView;
import com.niming.weipa.p274ui.welfare_cards.widget.WelfareCardItemView;

/* renamed from: com.niming.weipa.ui.welfare_cards.a.b */
/* loaded from: classes2.dex */
public class WelfareCardAdapter extends BaseEmptyAdapter<WelfareCard> {

    /* renamed from: c */
    WelfareCardItemView.AbstractC5463a f28923c;

    /* renamed from: d */
    private int f28924d;

    public WelfareCardAdapter(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m6655a(int i) {
        this.f28924d = i;
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new WelfareCardItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6651b(Context context, int i, ViewGroup viewGroup) {
        return new WelfareCardEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, WelfareCard welfareCard) {
        if (view instanceof WelfareCardEmptyItemView) {
            int i2 = this.f28924d;
            if (i2 == 1) {
                ((WelfareCardEmptyItemView) view).setData("您还没有未激活的福利卡～～");
            } else if (i2 == 2) {
                ((WelfareCardEmptyItemView) view).setData("您还没有可以使用的福利卡～～");
            } else if (i2 == 3) {
                ((WelfareCardEmptyItemView) view).setData("您还没有已失效的福利卡～～");
            } else {
                ((WelfareCardEmptyItemView) view).setData("");
            }
        } else if (view instanceof WelfareCardItemView) {
            WelfareCardItemView welfareCardItemView = (WelfareCardItemView) view;
            welfareCardItemView.setCardType(this.f28924d);
            welfareCardItemView.setWelfareCardItemViewListener(this.f28923c);
            welfareCardItemView.setData(welfareCard);
        }
    }

    /* renamed from: a */
    public void m6652a(WelfareCardItemView.AbstractC5463a aVar) {
        this.f28923c = aVar;
    }
}
