package com.niming.weipa.p274ui.welfare_cards;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;

/* renamed from: com.niming.weipa.ui.welfare_cards.InputInviteCodeActivity_ViewBinding */
/* loaded from: classes2.dex */
public class InputInviteCodeActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private InputInviteCodeActivity f28920b;

    @UiThread
    public InputInviteCodeActivity_ViewBinding(InputInviteCodeActivity inputInviteCodeActivity) {
        this(inputInviteCodeActivity, inputInviteCodeActivity.getWindow().getDecorView());
    }

    @UiThread
    public InputInviteCodeActivity_ViewBinding(InputInviteCodeActivity inputInviteCodeActivity, View view) {
        this.f28920b = inputInviteCodeActivity;
        inputInviteCodeActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        inputInviteCodeActivity.etCode = (EditText) Utils.m30443b(view, R.id.et_code, "field 'etCode'", EditText.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        InputInviteCodeActivity inputInviteCodeActivity = this.f28920b;
        if (inputInviteCodeActivity != null) {
            this.f28920b = null;
            inputInviteCodeActivity.titleView = null;
            inputInviteCodeActivity.etCode = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
