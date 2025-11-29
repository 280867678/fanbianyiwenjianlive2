package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.RechargeHelpActivity_ViewBinding */
/* loaded from: classes2.dex */
public class RechargeHelpActivity_ViewBinding implements Unbinder {
    private RechargeHelpActivity target;

    @UiThread
    public RechargeHelpActivity_ViewBinding(RechargeHelpActivity rechargeHelpActivity) {
        this(rechargeHelpActivity, rechargeHelpActivity.getWindow().getDecorView());
    }

    @UiThread
    public RechargeHelpActivity_ViewBinding(RechargeHelpActivity rechargeHelpActivity, View view) {
        this.target = rechargeHelpActivity;
        rechargeHelpActivity.sbUserTitle = (StatusBar) Utils.findRequiredViewAsType(view, C5080R.C5085id.sb_user_title, "field 'sbUserTitle'", StatusBar.class);
        rechargeHelpActivity.tvName = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_name, "field 'tvName'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        RechargeHelpActivity rechargeHelpActivity = this.target;
        if (rechargeHelpActivity != null) {
            this.target = null;
            rechargeHelpActivity.sbUserTitle = null;
            rechargeHelpActivity.tvName = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
