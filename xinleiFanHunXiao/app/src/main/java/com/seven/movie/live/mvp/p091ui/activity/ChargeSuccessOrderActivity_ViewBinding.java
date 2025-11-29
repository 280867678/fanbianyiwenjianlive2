package com.seven.movie.live.mvp.p091ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.live.C4675R;

/* renamed from: com.seven.movie.live.mvp.ui.activity.ChargeSuccessOrderActivity_ViewBinding */
/* loaded from: classes13.dex */
public class ChargeSuccessOrderActivity_ViewBinding implements Unbinder {
    private ChargeSuccessOrderActivity target;

    @UiThread
    public ChargeSuccessOrderActivity_ViewBinding(ChargeSuccessOrderActivity chargeSuccessOrderActivity) {
        this(chargeSuccessOrderActivity, chargeSuccessOrderActivity.getWindow().getDecorView());
    }

    @UiThread
    public ChargeSuccessOrderActivity_ViewBinding(ChargeSuccessOrderActivity chargeSuccessOrderActivity, View view) {
        this.target = chargeSuccessOrderActivity;
        chargeSuccessOrderActivity.tvOrderAll = (TextView) Utils.findRequiredViewAsType(view, C4675R.C4680id.tv_order_all, "field 'tvOrderAll'", TextView.class);
        chargeSuccessOrderActivity.tvOrderVip = (TextView) Utils.findRequiredViewAsType(view, C4675R.C4680id.tv_order_vip, "field 'tvOrderVip'", TextView.class);
        chargeSuccessOrderActivity.tvOrderLive = (TextView) Utils.findRequiredViewAsType(view, C4675R.C4680id.tv_order_live, "field 'tvOrderLive'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ChargeSuccessOrderActivity chargeSuccessOrderActivity = this.target;
        if (chargeSuccessOrderActivity != null) {
            this.target = null;
            chargeSuccessOrderActivity.tvOrderAll = null;
            chargeSuccessOrderActivity.tvOrderVip = null;
            chargeSuccessOrderActivity.tvOrderLive = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
