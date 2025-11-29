package com.niming.weipa.ui.welfare_cards.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.WelfareCard;
import com.niming.weipa.ui.welfare_cards.widget.WelfareCardEmptyItemView;
import com.niming.weipa.ui.welfare_cards.widget.WelfareCardItemView;

/* compiled from: WelfareCardAdapter.java */
/* loaded from: classes2.dex */
public class b extends com.niming.baseadapter.b<WelfareCard> {
    private int q0;
    WelfareCardItemView.a r0;

    public b(Context context) {
        super(context);
    }

    public void a(int i) {
        this.q0 = i;
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new WelfareCardEmptyItemView(context);
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new WelfareCardItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, WelfareCard welfareCard) {
        if (view instanceof WelfareCardEmptyItemView) {
            int i2 = this.q0;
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
            welfareCardItemView.setCardType(this.q0);
            welfareCardItemView.setWelfareCardItemViewListener(this.r0);
            welfareCardItemView.setData(welfareCard);
        }
    }

    public void a(WelfareCardItemView.a aVar) {
        this.r0 = aVar;
    }
}
