package com.niming.weipa.p298ui.profile.widget;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.widget.InviteLinkDialogFragment_ViewBinding */
/* loaded from: classes2.dex */
public class InviteLinkDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private InviteLinkDialogFragment f31555b;

    @UiThread
    public InviteLinkDialogFragment_ViewBinding(InviteLinkDialogFragment inviteLinkDialogFragment, View view) {
        this.f31555b = inviteLinkDialogFragment;
        inviteLinkDialogFragment.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        InviteLinkDialogFragment inviteLinkDialogFragment = this.f31555b;
        if (inviteLinkDialogFragment != null) {
            this.f31555b = null;
            inviteLinkDialogFragment.recyclerView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
