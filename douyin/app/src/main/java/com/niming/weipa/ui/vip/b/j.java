package com.niming.weipa.ui.vip.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.ui.vip.widget.VipPrivilegeItemView;

/* compiled from: VipPrivilegeViewAdapter.java */
/* loaded from: classes2.dex */
public class j extends a<VipListsModel.VipCardAuthorityBean> {
    public j(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VipListsModel.VipCardAuthorityBean vipCardAuthorityBean) {
        if (view instanceof VipPrivilegeItemView) {
            ((VipPrivilegeItemView) view).setData(vipCardAuthorityBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new VipPrivilegeItemView(context);
    }
}
