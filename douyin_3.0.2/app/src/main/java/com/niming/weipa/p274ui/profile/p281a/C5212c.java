package com.niming.weipa.p274ui.profile.p281a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p274ui.profile.view.FocusOnItemView;

/* compiled from: FocusOnAdapter.java */
/* renamed from: com.niming.weipa.ui.profile.a.c */
/* loaded from: classes2.dex */
public class C5212c extends BaseAdapter<RelationListBean> {
    public C5212c(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        FocusOnItemView focusOnItemView = new FocusOnItemView(context);
        focusOnItemView.addAdapterReference(this);
        return focusOnItemView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, RelationListBean relationListBean) {
        if (view instanceof FocusOnItemView) {
            ((FocusOnItemView) view).setData(relationListBean, i);
        }
    }
}
