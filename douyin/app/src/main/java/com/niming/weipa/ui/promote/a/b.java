package com.niming.weipa.ui.promote.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.RewardRules;
import com.niming.weipa.ui.promote.widget.PromoteAdapterItemView;

/* compiled from: PromoteAdapter.java */
/* loaded from: classes2.dex */
public class b extends a<RewardRules> {
    public b(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, RewardRules rewardRules) {
        if (view instanceof PromoteAdapterItemView) {
            ((PromoteAdapterItemView) view).setData(rewardRules);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new PromoteAdapterItemView(context);
    }
}
