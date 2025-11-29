package com.seven.movie.pay.mvp.ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.pay.R;

/* loaded from: classes2.dex */
public class CashInOderActivity_ViewBinding implements Unbinder {
    private CashInOderActivity target;

    @UiThread
    public CashInOderActivity_ViewBinding(CashInOderActivity cashInOderActivity) {
        this(cashInOderActivity, cashInOderActivity.getWindow().getDecorView());
    }

    @UiThread
    public CashInOderActivity_ViewBinding(CashInOderActivity cashInOderActivity, View view) {
        this.target = cashInOderActivity;
        cashInOderActivity.tvInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_info, "field 'tvInfo'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        CashInOderActivity cashInOderActivity = this.target;
        if (cashInOderActivity != null) {
            this.target = null;
            cashInOderActivity.tvInfo = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
