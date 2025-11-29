package com.niming.weipa.ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.ui.profile.widget.FocusOnItemView;

/* compiled from: FocusOnAdapter.java */
/* loaded from: classes2.dex */
public class d extends a<RelationListBean> {
    boolean o0;

    public d(Context context, boolean z) {
        super(context);
        this.o0 = false;
        this.o0 = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, RelationListBean relationListBean) {
        if (view instanceof FocusOnItemView) {
            ((FocusOnItemView) view).setData(relationListBean, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        FocusOnItemView focusOnItemView = new FocusOnItemView(context, this.o0);
        focusOnItemView.addAdapterReference(this);
        return focusOnItemView;
    }
}
