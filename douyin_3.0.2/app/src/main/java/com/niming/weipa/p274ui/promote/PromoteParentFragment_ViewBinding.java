package com.niming.weipa.p274ui.promote;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.promote.PromoteParentFragment_ViewBinding */
/* loaded from: classes2.dex */
public class PromoteParentFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private PromoteParentFragment f28487b;

    @UiThread
    public PromoteParentFragment_ViewBinding(PromoteParentFragment promoteParentFragment, View view) {
        this.f28487b = promoteParentFragment;
        promoteParentFragment.ivQRCode = (ImageView) Utils.m30443b(view, R.id.ivQRCode, "field 'ivQRCode'", ImageView.class);
        promoteParentFragment.tvQrInviteCode = (TextView) Utils.m30443b(view, R.id.tvQrInviteCode, "field 'tvQrInviteCode'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PromoteParentFragment promoteParentFragment = this.f28487b;
        if (promoteParentFragment != null) {
            this.f28487b = null;
            promoteParentFragment.ivQRCode = null;
            promoteParentFragment.tvQrInviteCode = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
