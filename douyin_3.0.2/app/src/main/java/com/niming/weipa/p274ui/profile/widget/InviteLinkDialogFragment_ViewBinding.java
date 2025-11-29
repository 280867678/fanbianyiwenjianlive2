package com.niming.weipa.p274ui.profile.widget;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.profile.widget.InviteLinkDialogFragment_ViewBinding */
/* loaded from: classes2.dex */
public class InviteLinkDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private InviteLinkDialogFragment f28422b;

    @UiThread
    public InviteLinkDialogFragment_ViewBinding(InviteLinkDialogFragment inviteLinkDialogFragment, View view) {
        this.f28422b = inviteLinkDialogFragment;
        inviteLinkDialogFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        InviteLinkDialogFragment inviteLinkDialogFragment = this.f28422b;
        if (inviteLinkDialogFragment != null) {
            this.f28422b = null;
            inviteLinkDialogFragment.recyclerView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
