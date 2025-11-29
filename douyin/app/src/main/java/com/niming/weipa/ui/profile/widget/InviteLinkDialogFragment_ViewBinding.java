package com.niming.weipa.ui.profile.widget;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class InviteLinkDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private InviteLinkDialogFragment f9024b;

    @UiThread
    public InviteLinkDialogFragment_ViewBinding(InviteLinkDialogFragment inviteLinkDialogFragment, View view) {
        this.f9024b = inviteLinkDialogFragment;
        inviteLinkDialogFragment.recyclerView = (RecyclerView) e.c(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        InviteLinkDialogFragment inviteLinkDialogFragment = this.f9024b;
        if (inviteLinkDialogFragment != null) {
            this.f9024b = null;
            inviteLinkDialogFragment.recyclerView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
