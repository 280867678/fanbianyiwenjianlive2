package com.seven.movie.pay.mvp.ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.CustomGridView;
import com.seven.movie.pay.R;

/* loaded from: classes2.dex */
public class WithdrawCheckActivity_ViewBinding implements Unbinder {
    private WithdrawCheckActivity target;

    @UiThread
    public WithdrawCheckActivity_ViewBinding(WithdrawCheckActivity withdrawCheckActivity) {
        this(withdrawCheckActivity, withdrawCheckActivity.getWindow().getDecorView());
    }

    @UiThread
    public WithdrawCheckActivity_ViewBinding(WithdrawCheckActivity withdrawCheckActivity, View view) {
        this.target = withdrawCheckActivity;
        withdrawCheckActivity.gvValue = (CustomGridView) Utils.findRequiredViewAsType(view, R.id.gv_value, "field 'gvValue'", CustomGridView.class);
        withdrawCheckActivity.tvBalance = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_balance, "field 'tvBalance'", TextView.class);
        withdrawCheckActivity.tvUseAmount = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_use_amount, "field 'tvUseAmount'", TextView.class);
        withdrawCheckActivity.tvNonAmount = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_non_amount, "field 'tvNonAmount'", TextView.class);
        withdrawCheckActivity.tvEmpty = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_empty, "field 'tvEmpty'", TextView.class);
        withdrawCheckActivity.tvNonUseAmount = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_non_useamount, "field 'tvNonUseAmount'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        WithdrawCheckActivity withdrawCheckActivity = this.target;
        if (withdrawCheckActivity != null) {
            this.target = null;
            withdrawCheckActivity.gvValue = null;
            withdrawCheckActivity.tvBalance = null;
            withdrawCheckActivity.tvUseAmount = null;
            withdrawCheckActivity.tvNonAmount = null;
            withdrawCheckActivity.tvEmpty = null;
            withdrawCheckActivity.tvNonUseAmount = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
