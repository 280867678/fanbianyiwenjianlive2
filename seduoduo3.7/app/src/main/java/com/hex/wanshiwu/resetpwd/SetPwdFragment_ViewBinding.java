package com.hex.wanshiwu.resetpwd;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;

/* loaded from: classes2.dex */
public class SetPwdFragment_ViewBinding implements Unbinder {

    /* renamed from: a */
    public SetPwdFragment f28704a;

    @UiThread
    public SetPwdFragment_ViewBinding(SetPwdFragment setPwdFragment, View view) {
        this.f28704a = setPwdFragment;
        setPwdFragment.resetEdit = (EditText) Utils.m36106b(view, R.id.reset_password, "field 'resetEdit'", EditText.class);
        setPwdFragment.reResetEdit = (EditText) Utils.m36106b(view, R.id.reset_password_again, "field 'reResetEdit'", EditText.class);
        setPwdFragment.resetBtn = (Button) Utils.m36106b(view, R.id.reset_btn, "field 'resetBtn'", Button.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        SetPwdFragment setPwdFragment = this.f28704a;
        if (setPwdFragment != null) {
            this.f28704a = null;
            setPwdFragment.resetEdit = null;
            setPwdFragment.reResetEdit = null;
            setPwdFragment.resetBtn = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
