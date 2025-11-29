package com.niming.weipa.p298ui.vip.p313a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p298ui.vip.widget.VipPrivilegeItemView;

/* renamed from: com.niming.weipa.ui.vip.a.j */
/* loaded from: classes2.dex */
public class VipPrivilegeViewAdapter extends BaseAdapter<VipListsModel.VipCardAuthorityBean> {
    public VipPrivilegeViewAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new VipPrivilegeItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VipListsModel.VipCardAuthorityBean vipCardAuthorityBean) {
        if (view instanceof VipPrivilegeItemView) {
            ((VipPrivilegeItemView) view).setData(vipCardAuthorityBean);
        }
    }
}
