package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ForgetPasswordActivity_ViewBinding */
/* loaded from: classes6.dex */
public class ForgetPasswordActivity_ViewBinding implements Unbinder {
    private ForgetPasswordActivity target;
    private View view7f0b01e6;
    private View view7f0b0230;
    private View view7f0b05cc;
    private View view7f0b0600;

    @UiThread
    public ForgetPasswordActivity_ViewBinding(ForgetPasswordActivity forgetPasswordActivity) {
        this(forgetPasswordActivity, forgetPasswordActivity.getWindow().getDecorView());
    }

    @UiThread
    public ForgetPasswordActivity_ViewBinding(final ForgetPasswordActivity forgetPasswordActivity, View view) {
        this.target = forgetPasswordActivity;
        forgetPasswordActivity.tvUserMobile = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_user_mobile, "field 'tvUserMobile'", TextView.class);
        forgetPasswordActivity.etUserCode = (EditText) Utils.findRequiredViewAsType(view, C5753R.C5758id.et_user_code, "field 'etUserCode'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, C5753R.C5758id.tv_user_verification, "field 'tvUserVerification' and method 'onClick'");
        forgetPasswordActivity.tvUserVerification = (TextView) Utils.castView(findRequiredView, C5753R.C5758id.tv_user_verification, "field 'tvUserVerification'", TextView.class);
        this.view7f0b0600 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ForgetPasswordActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                forgetPasswordActivity.onClick(view2);
            }
        });
        forgetPasswordActivity.etUserPassword = (EditText) Utils.findRequiredViewAsType(view, C5753R.C5758id.et_user_password, "field 'etUserPassword'", EditText.class);
        forgetPasswordActivity.tbUserEye = (ImageView) Utils.findRequiredViewAsType(view, C5753R.C5758id.img_user_eye, "field 'tbUserEye'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, C5753R.C5758id.tv_user_btn, "field 'tvUserBtn' and method 'onClick'");
        forgetPasswordActivity.tvUserBtn = (TextView) Utils.castView(findRequiredView2, C5753R.C5758id.tv_user_btn, "field 'tvUserBtn'", TextView.class);
        this.view7f0b05cc = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ForgetPasswordActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                forgetPasswordActivity.onClick(view2);
            }
        });
        View findRequiredView3 = Utils.findRequiredView(view, C5753R.C5758id.iv_vercode_close, "field 'mIvVercodeClose' and method 'onClick'");
        forgetPasswordActivity.mIvVercodeClose = (ImageView) Utils.castView(findRequiredView3, C5753R.C5758id.iv_vercode_close, "field 'mIvVercodeClose'", ImageView.class);
        this.view7f0b0230 = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ForgetPasswordActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                forgetPasswordActivity.onClick(view2);
            }
        });
        View findRequiredView4 = Utils.findRequiredView(view, C5753R.C5758id.iv_password_close, "field 'mIvPasswordClose' and method 'onClick'");
        forgetPasswordActivity.mIvPasswordClose = (ImageView) Utils.castView(findRequiredView4, C5753R.C5758id.iv_password_close, "field 'mIvPasswordClose'", ImageView.class);
        this.view7f0b01e6 = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.ForgetPasswordActivity_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                forgetPasswordActivity.onClick(view2);
            }
        });
        forgetPasswordActivity.mUserModifyPassword = (LinearLayout) Utils.findRequiredViewAsType(view, C5753R.C5758id.ll_user_modify_password, "field 'mUserModifyPassword'", LinearLayout.class);
        forgetPasswordActivity.mRlEyes = (RelativeLayout) Utils.findRequiredViewAsType(view, C5753R.C5758id.rl_eyes, "field 'mRlEyes'", RelativeLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ForgetPasswordActivity forgetPasswordActivity = this.target;
        if (forgetPasswordActivity != null) {
            this.target = null;
            forgetPasswordActivity.tvUserMobile = null;
            forgetPasswordActivity.etUserCode = null;
            forgetPasswordActivity.tvUserVerification = null;
            forgetPasswordActivity.etUserPassword = null;
            forgetPasswordActivity.tbUserEye = null;
            forgetPasswordActivity.tvUserBtn = null;
            forgetPasswordActivity.mIvVercodeClose = null;
            forgetPasswordActivity.mIvPasswordClose = null;
            forgetPasswordActivity.mUserModifyPassword = null;
            forgetPasswordActivity.mRlEyes = null;
            this.view7f0b0600.setOnClickListener(null);
            this.view7f0b0600 = null;
            this.view7f0b05cc.setOnClickListener(null);
            this.view7f0b05cc = null;
            this.view7f0b0230.setOnClickListener(null);
            this.view7f0b0230 = null;
            this.view7f0b01e6.setOnClickListener(null);
            this.view7f0b01e6 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
