package com.niming.weipa.p274ui.vip.p285a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.p274ui.vip.VipPrivilege;
import com.niming.weipa.p274ui.vip.widget.VipPrivilegeItemView;

/* renamed from: com.niming.weipa.ui.vip.a.h */
/* loaded from: classes2.dex */
public class VipPrivilegeViewAdapter extends BaseAdapter<VipPrivilege> {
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
    public void onBindView(View view, int i, VipPrivilege vipPrivilege) {
        if (view instanceof VipPrivilegeItemView) {
            ((VipPrivilegeItemView) view).setData(vipPrivilege);
        }
    }
}
