package com.niming.weipa.p298ui.promote;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.promote.PromoteParentFragment_ViewBinding */
/* loaded from: classes2.dex */
public class PromoteParentFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private PromoteParentFragment f31667b;

    @UiThread
    public PromoteParentFragment_ViewBinding(PromoteParentFragment promoteParentFragment, View view) {
        this.f31667b = promoteParentFragment;
        promoteParentFragment.ivQRCode = (ImageView) Utils.m34300b(view, R.id.ivQRCode, "field 'ivQRCode'", ImageView.class);
        promoteParentFragment.tvQrInviteCode = (TextView) Utils.m34300b(view, R.id.tvQrInviteCode, "field 'tvQrInviteCode'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PromoteParentFragment promoteParentFragment = this.f31667b;
        if (promoteParentFragment != null) {
            this.f31667b = null;
            promoteParentFragment.ivQRCode = null;
            promoteParentFragment.tvQrInviteCode = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
