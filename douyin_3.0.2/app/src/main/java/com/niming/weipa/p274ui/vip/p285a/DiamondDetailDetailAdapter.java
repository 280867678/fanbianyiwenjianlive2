package com.niming.weipa.p274ui.vip.p285a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.DiamondDetailDetailModel;
import com.niming.weipa.p274ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p274ui.vip.widget.DiamondDetailDetailItemView;

/* renamed from: com.niming.weipa.ui.vip.a.c */
/* loaded from: classes2.dex */
public class DiamondDetailDetailAdapter extends BaseEmptyAdapter<DiamondDetailDetailModel> {
    public DiamondDetailDetailAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new DiamondDetailDetailItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6651b(Context context, int i, ViewGroup viewGroup) {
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
