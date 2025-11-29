package com.niming.weipa.ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.ui.profile.widget.InviteLinkDialogItem;

/* compiled from: InviteLinkDialogAdapter.java */
/* loaded from: classes2.dex */
public class f extends a<UserInfo2.ServiceLinkBean> {
    public f(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, UserInfo2.ServiceLinkBean serviceLinkBean) {
        if (view instanceof InviteLinkDialogItem) {
            ((InviteLinkDialogItem) view).setData(serviceLinkBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        InviteLinkDialogItem inviteLinkDialogItem = new InviteLinkDialogItem(context);
        inviteLinkDialogItem.addAdapterReference(this);
        return inviteLinkDialogItem;
    }
}
