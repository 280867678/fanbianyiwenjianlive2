package com.niming.weipa.p298ui.welfare_cards;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.TitleView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.welfare_cards.InputInviteCodeActivity_ViewBinding */
/* loaded from: classes2.dex */
public class InputInviteCodeActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private InputInviteCodeActivity f32406b;

    @UiThread
    public InputInviteCodeActivity_ViewBinding(InputInviteCodeActivity inputInviteCodeActivity) {
        this(inputInviteCodeActivity, inputInviteCodeActivity.getWindow().getDecorView());
    }

    @UiThread
    public InputInviteCodeActivity_ViewBinding(InputInviteCodeActivity inputInviteCodeActivity, View view) {
        this.f32406b = inputInviteCodeActivity;
        inputInviteCodeActivity.titleView = (TitleView) Utils.m34300b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        inputInviteCodeActivity.etCode = (EditText) Utils.m34300b(view, R.id.et_code, "field 'etCode'", EditText.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        InputInviteCodeActivity inputInviteCodeActivity = this.f32406b;
        if (inputInviteCodeActivity != null) {
            this.f32406b = null;
            inputInviteCodeActivity.titleView = null;
            inputInviteCodeActivity.etCode = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
