package com.niming.weipa.ui.promote;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class PromoteParentFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private PromoteParentFragment f9057b;

    @UiThread
    public PromoteParentFragment_ViewBinding(PromoteParentFragment promoteParentFragment, View view) {
        this.f9057b = promoteParentFragment;
        promoteParentFragment.ivQRCode = (ImageView) e.c(view, R.id.ivQRCode, "field 'ivQRCode'", ImageView.class);
        promoteParentFragment.tvQrInviteCode = (TextView) e.c(view, R.id.tvQrInviteCode, "field 'tvQrInviteCode'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PromoteParentFragment promoteParentFragment = this.f9057b;
        if (promoteParentFragment != null) {
            this.f9057b = null;
            promoteParentFragment.ivQRCode = null;
            promoteParentFragment.tvQrInviteCode = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
