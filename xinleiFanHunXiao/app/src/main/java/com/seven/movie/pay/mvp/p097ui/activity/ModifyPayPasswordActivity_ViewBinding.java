package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.ModifyPayPasswordActivity_ViewBinding */
/* loaded from: classes2.dex */
public class ModifyPayPasswordActivity_ViewBinding implements Unbinder {
    private ModifyPayPasswordActivity target;
    private View view7f0b0165;
    private View view7f0b03d0;
    private View view7f0b03d7;

    @UiThread
    public ModifyPayPasswordActivity_ViewBinding(ModifyPayPasswordActivity modifyPayPasswordActivity) {
        this(modifyPayPasswordActivity, modifyPayPasswordActivity.getWindow().getDecorView());
    }

    @UiThread
    public ModifyPayPasswordActivity_ViewBinding(final ModifyPayPasswordActivity modifyPayPasswordActivity, View view) {
        this.target = modifyPayPasswordActivity;
        modifyPayPasswordActivity.tvUserMobile = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_user_mobile, "field 'tvUserMobile'", TextView.class);
        modifyPayPasswordActivity.etUserCode = (EditText) Utils.findRequiredViewAsType(view, C5080R.C5085id.et_user_code, "field 'etUserCode'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, C5080R.C5085id.iv_vercode_close, "field 'ivVercodeClose' and method 'onClick'");
        modifyPayPasswordActivity.ivVercodeClose = (ImageView) Utils.castView(findRequiredView, C5080R.C5085id.iv_vercode_close, "field 'ivVercodeClose'", ImageView.class);
        this.view7f0b0165 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.ModifyPayPasswordActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                modifyPayPasswordActivity.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C5080R.C5085id.tv_user_verification, "field 'tvUserVerification' and method 'onClick'");
        modifyPayPasswordActivity.tvUserVerification = (TextView) Utils.castView(findRequiredView2, C5080R.C5085id.tv_user_verification, "field 'tvUserVerification'", TextView.class);
        this.view7f0b03d7 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.ModifyPayPasswordActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                modifyPayPasswordActivity.onClick(view2);
            }
        });
        View findRequiredView3 = Utils.findRequiredView(view, C5080R.C5085id.tv_user_btn, "field 'tvUserBtn' and method 'onClick'");
        modifyPayPasswordActivity.tvUserBtn = (TextView) Utils.castView(findRequiredView3, C5080R.C5085id.tv_user_btn, "field 'tvUserBtn'", TextView.class);
        this.view7f0b03d0 = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.ModifyPayPasswordActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                modifyPayPasswordActivity.onClick(view2);
            }
        });
        modifyPayPasswordActivity.llUserModifyPassword = (LinearLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.ll_user_modify_password, "field 'llUserModifyPassword'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ModifyPayPasswordActivity modifyPayPasswordActivity = this.target;
        if (modifyPayPasswordActivity != null) {
            this.target = null;
            modifyPayPasswordActivity.tvUserMobile = null;
            modifyPayPasswordActivity.etUserCode = null;
            modifyPayPasswordActivity.ivVercodeClose = null;
            modifyPayPasswordActivity.tvUserVerification = null;
            modifyPayPasswordActivity.tvUserBtn = null;
            modifyPayPasswordActivity.llUserModifyPassword = null;
            this.view7f0b0165.setOnClickListener(null);
            this.view7f0b0165 = null;
            this.view7f0b03d7.setOnClickListener(null);
            this.view7f0b03d7 = null;
            this.view7f0b03d0.setOnClickListener(null);
            this.view7f0b03d0 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
