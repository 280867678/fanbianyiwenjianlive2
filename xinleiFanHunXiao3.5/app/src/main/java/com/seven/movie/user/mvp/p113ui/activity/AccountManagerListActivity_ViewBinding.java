package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity_ViewBinding */
/* loaded from: classes6.dex */
public class AccountManagerListActivity_ViewBinding implements Unbinder {
    private AccountManagerListActivity target;
    private View view7f0b027a;
    private View view7f0b02a2;
    private View view7f0b02c1;
    private View view7f0b02d8;
    private View view7f0b02dd;
    private View view7f0b02de;
    private View view7f0b05a8;

    @UiThread
    public AccountManagerListActivity_ViewBinding(AccountManagerListActivity accountManagerListActivity) {
        this(accountManagerListActivity, accountManagerListActivity.getWindow().getDecorView());
    }

    @UiThread
    public AccountManagerListActivity_ViewBinding(final AccountManagerListActivity accountManagerListActivity, View view) {
        this.target = accountManagerListActivity;
        accountManagerListActivity.vRedPoint = Utils.findRequiredView(view, C5753R.C5758id.v_red_point, "field 'vRedPoint'");
        View findRequiredView = Utils.findRequiredView(view, C5753R.C5758id.ll_pay_password, "field 'mLlPayPassword' and method 'onClick'");
        accountManagerListActivity.mLlPayPassword = (LinearLayout) Utils.castView(findRequiredView, C5753R.C5758id.ll_pay_password, "field 'mLlPayPassword'", LinearLayout.class);
        this.view7f0b02a2 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                accountManagerListActivity.onClick(view2);
            }
        });
        accountManagerListActivity.mLlLauncherPassword = (LinearLayout) Utils.findRequiredViewAsType(view, C5753R.C5758id.ll_launcher_password, "field 'mLlLauncherPassword'", LinearLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, C5753R.C5758id.tv_submit, "field 'tvSubmit' and method 'onClick'");
        accountManagerListActivity.tvSubmit = (TextView) Utils.castView(findRequiredView2, C5753R.C5758id.tv_submit, "field 'tvSubmit'", TextView.class);
        this.view7f0b05a8 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                accountManagerListActivity.onClick(view2);
            }
        });
        accountManagerListActivity.vGenderRedPoint = Utils.findRequiredView(view, C5753R.C5758id.v_gender_red_point, "field 'vGenderRedPoint'");
        accountManagerListActivity.mTvGenderName = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_gender_name, "field 'mTvGenderName'", TextView.class);
        accountManagerListActivity.ivGenderBack = (ImageView) Utils.findRequiredViewAsType(view, C5753R.C5758id.iv_gender_back, "field 'ivGenderBack'", ImageView.class);
        accountManagerListActivity.ivPayPwName = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_pay_pw_name, "field 'ivPayPwName'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, C5753R.C5758id.ll_user_modify_password, "method 'onClick'");
        this.view7f0b02dd = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                accountManagerListActivity.onClick(view2);
            }
        });
        View findRequiredView4 = Utils.findRequiredView(view, C5753R.C5758id.ll_user_nick_name, "method 'onClick'");
        this.view7f0b02de = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                accountManagerListActivity.onClick(view2);
            }
        });
        View findRequiredView5 = Utils.findRequiredView(view, C5753R.C5758id.ll_gender, "method 'onClick'");
        this.view7f0b027a = findRequiredView5;
        findRequiredView5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                accountManagerListActivity.onClick(view2);
            }
        });
        View findRequiredView6 = Utils.findRequiredView(view, C5753R.C5758id.ll_user_head, "method 'onClick'");
        this.view7f0b02d8 = findRequiredView6;
        findRequiredView6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity_ViewBinding.6
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                accountManagerListActivity.onClick(view2);
            }
        });
        View findRequiredView7 = Utils.findRequiredView(view, C5753R.C5758id.ll_signature, "method 'onClick'");
        this.view7f0b02c1 = findRequiredView7;
        findRequiredView7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity_ViewBinding.7
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                accountManagerListActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        AccountManagerListActivity accountManagerListActivity = this.target;
        if (accountManagerListActivity != null) {
            this.target = null;
            accountManagerListActivity.vRedPoint = null;
            accountManagerListActivity.mLlPayPassword = null;
            accountManagerListActivity.mLlLauncherPassword = null;
            accountManagerListActivity.tvSubmit = null;
            accountManagerListActivity.vGenderRedPoint = null;
            accountManagerListActivity.mTvGenderName = null;
            accountManagerListActivity.ivGenderBack = null;
            accountManagerListActivity.ivPayPwName = null;
            this.view7f0b02a2.setOnClickListener(null);
            this.view7f0b02a2 = null;
            this.view7f0b05a8.setOnClickListener(null);
            this.view7f0b05a8 = null;
            this.view7f0b02dd.setOnClickListener(null);
            this.view7f0b02dd = null;
            this.view7f0b02de.setOnClickListener(null);
            this.view7f0b02de = null;
            this.view7f0b027a.setOnClickListener(null);
            this.view7f0b027a = null;
            this.view7f0b02d8.setOnClickListener(null);
            this.view7f0b02d8 = null;
            this.view7f0b02c1.setOnClickListener(null);
            this.view7f0b02c1 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
