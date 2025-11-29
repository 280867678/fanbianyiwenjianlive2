package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.user.C5749R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.RedemptionCodeActivity_ViewBinding */
/* loaded from: classes6.dex */
public class RedemptionCodeActivity_ViewBinding implements Unbinder {
    private RedemptionCodeActivity target;
    private View view7f0b04f5;
    private View view7f0b053d;
    private View view7f0b05e7;

    @UiThread
    public RedemptionCodeActivity_ViewBinding(RedemptionCodeActivity redemptionCodeActivity) {
        this(redemptionCodeActivity, redemptionCodeActivity.getWindow().getDecorView());
    }

    @UiThread
    public RedemptionCodeActivity_ViewBinding(final RedemptionCodeActivity redemptionCodeActivity, View view) {
        this.target = redemptionCodeActivity;
        redemptionCodeActivity.etUserRedemption = (EditText) Utils.findRequiredViewAsType(view, C5749R.C5754id.et_user_redemption, "field 'etUserRedemption'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, C5749R.C5754id.tv_user_redemption, "field 'tvUserRedemption' and method 'onClick'");
        redemptionCodeActivity.tvUserRedemption = (TextView) Utils.castView(findRequiredView, C5749R.C5754id.tv_user_redemption, "field 'tvUserRedemption'", TextView.class);
        this.view7f0b05e7 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.RedemptionCodeActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                redemptionCodeActivity.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C5749R.C5754id.tv_exchange_record, "field 'tvExchangeRecord' and method 'onClick'");
        redemptionCodeActivity.tvExchangeRecord = (TextView) Utils.castView(findRequiredView2, C5749R.C5754id.tv_exchange_record, "field 'tvExchangeRecord'", TextView.class);
        this.view7f0b04f5 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.RedemptionCodeActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                redemptionCodeActivity.onClick(view2);
            }
        });
        View findRequiredView3 = Utils.findRequiredView(view, C5749R.C5754id.tv_my_code, "field 'tvMyCode' and method 'onClick'");
        redemptionCodeActivity.tvMyCode = (TextView) Utils.castView(findRequiredView3, C5749R.C5754id.tv_my_code, "field 'tvMyCode'", TextView.class);
        this.view7f0b053d = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.RedemptionCodeActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                redemptionCodeActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        RedemptionCodeActivity redemptionCodeActivity = this.target;
        if (redemptionCodeActivity != null) {
            this.target = null;
            redemptionCodeActivity.etUserRedemption = null;
            redemptionCodeActivity.tvUserRedemption = null;
            redemptionCodeActivity.tvExchangeRecord = null;
            redemptionCodeActivity.tvMyCode = null;
            this.view7f0b05e7.setOnClickListener(null);
            this.view7f0b05e7 = null;
            this.view7f0b04f5.setOnClickListener(null);
            this.view7f0b04f5 = null;
            this.view7f0b053d.setOnClickListener(null);
            this.view7f0b053d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
