package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.p097ui.widget.AccountRefreshView;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.CashInOderNewActivity_ViewBinding */
/* loaded from: classes2.dex */
public class CashInOderNewActivity_ViewBinding implements Unbinder {
    private CashInOderNewActivity target;

    @UiThread
    public CashInOderNewActivity_ViewBinding(CashInOderNewActivity cashInOderNewActivity) {
        this(cashInOderNewActivity, cashInOderNewActivity.getWindow().getDecorView());
    }

    @UiThread
    public CashInOderNewActivity_ViewBinding(CashInOderNewActivity cashInOderNewActivity, View view) {
        this.target = cashInOderNewActivity;
        cashInOderNewActivity.arvList = (AccountRefreshView) Utils.findRequiredViewAsType(view, C5080R.C5085id.arv_list, "field 'arvList'", AccountRefreshView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        CashInOderNewActivity cashInOderNewActivity = this.target;
        if (cashInOderNewActivity != null) {
            this.target = null;
            cashInOderNewActivity.arvList = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
