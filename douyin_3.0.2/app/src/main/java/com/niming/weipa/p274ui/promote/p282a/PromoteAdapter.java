package com.niming.weipa.p274ui.promote.p282a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.RewardRules;
import com.niming.weipa.p274ui.promote.widget.PromoteAdapterItemView;

/* renamed from: com.niming.weipa.ui.promote.a.b */
/* loaded from: classes2.dex */
public class PromoteAdapter extends BaseAdapter<RewardRules> {
    public PromoteAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new PromoteAdapterItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, RewardRules rewardRules) {
        if (view instanceof PromoteAdapterItemView) {
            ((PromoteAdapterItemView) view).setData(rewardRules);
        }
    }
}
