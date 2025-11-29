package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.InvitationCodeActivity_ViewBinding */
/* loaded from: classes6.dex */
public class InvitationCodeActivity_ViewBinding implements Unbinder {
    private InvitationCodeActivity target;

    @UiThread
    public InvitationCodeActivity_ViewBinding(InvitationCodeActivity invitationCodeActivity) {
        this(invitationCodeActivity, invitationCodeActivity.getWindow().getDecorView());
    }

    @UiThread
    public InvitationCodeActivity_ViewBinding(InvitationCodeActivity invitationCodeActivity, View view) {
        this.target = invitationCodeActivity;
        invitationCodeActivity.etCode = (EditText) Utils.findRequiredViewAsType(view, C5753R.C5758id.et_code, "field 'etCode'", EditText.class);
        invitationCodeActivity.textTip = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.text_tip, "field 'textTip'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        InvitationCodeActivity invitationCodeActivity = this.target;
        if (invitationCodeActivity != null) {
            this.target = null;
            invitationCodeActivity.etCode = null;
            invitationCodeActivity.textTip = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
