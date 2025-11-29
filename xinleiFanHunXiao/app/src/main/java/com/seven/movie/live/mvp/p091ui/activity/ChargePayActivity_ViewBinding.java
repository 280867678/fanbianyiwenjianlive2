package com.seven.movie.live.mvp.p091ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.live.C4675R;

/* renamed from: com.seven.movie.live.mvp.ui.activity.ChargePayActivity_ViewBinding */
/* loaded from: classes13.dex */
public class ChargePayActivity_ViewBinding implements Unbinder {
    private ChargePayActivity target;
    private View view7f0b00a8;
    private View view7f0b0656;

    @UiThread
    public ChargePayActivity_ViewBinding(ChargePayActivity chargePayActivity) {
        this(chargePayActivity, chargePayActivity.getWindow().getDecorView());
    }

    @UiThread
    public ChargePayActivity_ViewBinding(final ChargePayActivity chargePayActivity, View view) {
        this.target = chargePayActivity;
        chargePayActivity.content = (NestedScrollView) Utils.findRequiredViewAsType(view, C4675R.C4680id.content, "field 'content'", NestedScrollView.class);
        chargePayActivity.rvFrame = (RecyclerView) Utils.findRequiredViewAsType(view, C4675R.C4680id.rv_frame, "field 'rvFrame'", RecyclerView.class);
        chargePayActivity.textLeft = (TextView) Utils.findRequiredViewAsType(view, C4675R.C4680id.text_left, "field 'textLeft'", TextView.class);
        chargePayActivity.textMoney = (TextView) Utils.findRequiredViewAsType(view, C4675R.C4680id.text_money, "field 'textMoney'", TextView.class);
        chargePayActivity.textAccount = (TextView) Utils.findRequiredViewAsType(view, C4675R.C4680id.text_account, "field 'textAccount'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C4675R.C4680id.text_charge, "field 'textCharge' and method 'onClick'");
        chargePayActivity.textCharge = (TextView) Utils.castView(findRequiredView, C4675R.C4680id.text_charge, "field 'textCharge'", TextView.class);
        this.view7f0b0656 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.live.mvp.ui.activity.ChargePayActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                chargePayActivity.onClick(view2);
            }
        });
        chargePayActivity.ivRedPoint = (ImageView) Utils.findRequiredViewAsType(view, C4675R.C4680id.iv_red_point, "field 'ivRedPoint'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, C4675R.C4680id.btn_record, "method 'onClick'");
        this.view7f0b00a8 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.live.mvp.ui.activity.ChargePayActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                chargePayActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ChargePayActivity chargePayActivity = this.target;
        if (chargePayActivity != null) {
            this.target = null;
            chargePayActivity.content = null;
            chargePayActivity.rvFrame = null;
            chargePayActivity.textLeft = null;
            chargePayActivity.textMoney = null;
            chargePayActivity.textAccount = null;
            chargePayActivity.textCharge = null;
            chargePayActivity.ivRedPoint = null;
            this.view7f0b0656.setOnClickListener(null);
            this.view7f0b0656 = null;
            this.view7f0b00a8.setOnClickListener(null);
            this.view7f0b00a8 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
