package com.niming.weipa.p298ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p298ui.profile.widget.InviteLinkDialogItem;

/* renamed from: com.niming.weipa.ui.profile.adapter.f */
/* loaded from: classes2.dex */
public class InviteLinkDialogAdapter extends BaseAdapter<UserInfo2.ServiceLinkBean> {
    public InviteLinkDialogAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        InviteLinkDialogItem inviteLinkDialogItem = new InviteLinkDialogItem(context);
        inviteLinkDialogItem.addAdapterReference(this);
        return inviteLinkDialogItem;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, UserInfo2.ServiceLinkBean serviceLinkBean) {
        if (view instanceof InviteLinkDialogItem) {
            ((InviteLinkDialogItem) view).setData(serviceLinkBean);
        }
    }
}
