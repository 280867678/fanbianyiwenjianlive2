package com.niming.weipa.ui.vip.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.b;
import com.niming.weipa.model.DiamondDetailDetailModel;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.vip.widget.DiamondDetailDetailItemView;

/* compiled from: DiamondDetailDetailAdapter.java */
/* loaded from: classes2.dex */
public class c extends b<DiamondDetailDetailModel> {
    int q0;

    public c(Context context, int i) {
        super(context);
        this.q0 = i;
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new DiamondDetailDetailItemView(context, this.q0);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, DiamondDetailDetailModel diamondDetailDetailModel) {
        if (view instanceof DiamondDetailDetailItemView) {
            ((DiamondDetailDetailItemView) view).setData(diamondDetailDetailModel);
        } else if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～～");
        }
    }
}
