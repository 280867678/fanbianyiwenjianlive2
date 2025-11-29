package com.niming.weipa.ui.welfare_cards;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.niming.framework.widget.TitleView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class InputInviteCodeActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private InputInviteCodeActivity f9238b;

    @UiThread
    public InputInviteCodeActivity_ViewBinding(InputInviteCodeActivity inputInviteCodeActivity) {
        this(inputInviteCodeActivity, inputInviteCodeActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        InputInviteCodeActivity inputInviteCodeActivity = this.f9238b;
        if (inputInviteCodeActivity != null) {
            this.f9238b = null;
            inputInviteCodeActivity.titleView = null;
            inputInviteCodeActivity.etCode = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public InputInviteCodeActivity_ViewBinding(InputInviteCodeActivity inputInviteCodeActivity, View view) {
        this.f9238b = inputInviteCodeActivity;
        inputInviteCodeActivity.titleView = (TitleView) e.c(view, R.id.title_view, "field 'titleView'", TitleView.class);
        inputInviteCodeActivity.etCode = (EditText) e.c(view, R.id.et_code, "field 'etCode'", EditText.class);
    }
}
