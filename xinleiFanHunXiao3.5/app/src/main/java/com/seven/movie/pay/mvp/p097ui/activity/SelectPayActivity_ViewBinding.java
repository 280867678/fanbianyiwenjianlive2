package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.SelectPayActivity_ViewBinding */
/* loaded from: classes2.dex */
public class SelectPayActivity_ViewBinding implements Unbinder {
    private SelectPayActivity target;
    private View view7f0b030e;
    private View view7f0b0384;

    @UiThread
    public SelectPayActivity_ViewBinding(SelectPayActivity selectPayActivity) {
        this(selectPayActivity, selectPayActivity.getWindow().getDecorView());
    }

    @UiThread
    public SelectPayActivity_ViewBinding(final SelectPayActivity selectPayActivity, View view) {
        this.target = selectPayActivity;
        selectPayActivity.tvMoney = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_money, "field 'tvMoney'", TextView.class);
        selectPayActivity.textName = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.text_name, "field 'textName'", TextView.class);
        selectPayActivity.rvList = (RecyclerView) Utils.findRequiredViewAsType(view, C5080R.C5085id.rv_list, "field 'rvList'", RecyclerView.class);
        selectPayActivity.llEmpty = (LinearLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.ll_empty, "field 'llEmpty'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, C5080R.C5085id.tv_pay, "field 'tvPay' and method 'onClick'");
        selectPayActivity.tvPay = (TextView) Utils.castView(findRequiredView, C5080R.C5085id.tv_pay, "field 'tvPay'", TextView.class);
        this.view7f0b0384 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.SelectPayActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                selectPayActivity.onClick(view2);
            }
        });
        selectPayActivity.mLlContent = (LinearLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.ll_content, "field 'mLlContent'", LinearLayout.class);
        selectPayActivity.mRlError = (RelativeLayout) Utils.findRequiredViewAsType(view, C5080R.C5085id.rl_error, "field 'mRlError'", RelativeLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, C5080R.C5085id.tv_btn_error, "method 'onClick'");
        this.view7f0b030e = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.SelectPayActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                selectPayActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SelectPayActivity selectPayActivity = this.target;
        if (selectPayActivity != null) {
            this.target = null;
            selectPayActivity.tvMoney = null;
            selectPayActivity.textName = null;
            selectPayActivity.rvList = null;
            selectPayActivity.llEmpty = null;
            selectPayActivity.tvPay = null;
            selectPayActivity.mLlContent = null;
            selectPayActivity.mRlError = null;
            this.view7f0b0384.setOnClickListener(null);
            this.view7f0b0384 = null;
            this.view7f0b030e.setOnClickListener(null);
            this.view7f0b030e = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
