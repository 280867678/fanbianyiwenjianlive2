package com.seven.movie.pay.mvp.ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.PayPasswordView;
import com.seven.movie.pay.R;

public class ModifyPasswordActivity_ViewBinding implements Unbinder {
    private ModifyPasswordActivity target;
    private View view7f0b0333;
    private View view7f0b03d0;

    @UiThread
    public ModifyPasswordActivity_ViewBinding(ModifyPasswordActivity modifyPasswordActivity) {
        this(modifyPasswordActivity, modifyPasswordActivity.getWindow().getDecorView());
    }

    @UiThread
    public ModifyPasswordActivity_ViewBinding(final ModifyPasswordActivity modifyPasswordActivity, View view) {
        this.target = modifyPasswordActivity;
        modifyPasswordActivity.pvPassword = (PayPasswordView) Utils.findRequiredViewAsType(view, R.id.pv_password, "field 'pvPassword'", PayPasswordView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_forget_password, "field 'tvForgetPassword' and method 'onClick'");
        modifyPasswordActivity.tvForgetPassword = (TextView) Utils.castView(findRequiredView, R.id.tv_forget_password, "field 'tvForgetPassword'", TextView.class);
        this.view7f0b0333 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                modifyPasswordActivity.onClick(view);
            }
        });
        findRequiredView = Utils.findRequiredView(view, R.id.tv_user_btn, "field 'tvUserBtn' and method 'onClick'");
        modifyPasswordActivity.tvUserBtn = (TextView) Utils.castView(findRequiredView, R.id.tv_user_btn, "field 'tvUserBtn'", TextView.class);
        this.view7f0b03d0 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                modifyPasswordActivity.onClick(view);
            }
        });
        modifyPasswordActivity.mTvPayInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_pay_info, "field 'mTvPayInfo'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        ModifyPasswordActivity modifyPasswordActivity = this.target;
        if (modifyPasswordActivity != null) {
            this.target = null;
            modifyPasswordActivity.pvPassword = null;
            modifyPasswordActivity.tvForgetPassword = null;
            modifyPasswordActivity.tvUserBtn = null;
            modifyPasswordActivity.mTvPayInfo = null;
            this.view7f0b0333.setOnClickListener(null);
            this.view7f0b0333 = null;
            this.view7f0b03d0.setOnClickListener(null);
            this.view7f0b03d0 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
