package com.niming.weipa.p298ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p298ui.profile.widget.FocusOnItemView;

/* compiled from: FocusOnAdapter.java */
/* renamed from: com.niming.weipa.ui.profile.adapter.d */
/* loaded from: classes2.dex */
public class C6040d extends BaseAdapter<RelationListBean> {

    /* renamed from: a */
    boolean f31325a;

    public C6040d(Context context, boolean z) {
        super(context);
        this.f31325a = false;
        this.f31325a = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        FocusOnItemView focusOnItemView = new FocusOnItemView(context, this.f31325a);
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
