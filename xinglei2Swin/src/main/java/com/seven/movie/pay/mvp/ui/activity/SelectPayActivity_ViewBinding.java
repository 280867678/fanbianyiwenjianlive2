package com.seven.movie.pay.mvp.ui.activity;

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
import com.seven.movie.pay.R;

public class SelectPayActivity_ViewBinding implements Unbinder {
    private SelectPayActivity target;
    private View view7f0b0308;
    private View view7f0b037e;

    @UiThread
    public SelectPayActivity_ViewBinding(SelectPayActivity selectPayActivity) {
        this(selectPayActivity, selectPayActivity.getWindow().getDecorView());
    }

    @UiThread
    public SelectPayActivity_ViewBinding(final SelectPayActivity selectPayActivity, View view) {
        this.target = selectPayActivity;
        selectPayActivity.tvMoney = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_money, "field 'tvMoney'", TextView.class);
        selectPayActivity.textName = (TextView) Utils.findRequiredViewAsType(view, R.id.text_name, "field 'textName'", TextView.class);
        selectPayActivity.rvList = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_list, "field 'rvList'", RecyclerView.class);
        selectPayActivity.llEmpty = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_empty, "field 'llEmpty'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_pay, "field 'tvPay' and method 'onClick'");
        selectPayActivity.tvPay = (TextView) Utils.castView(findRequiredView, R.id.tv_pay, "field 'tvPay'", TextView.class);
        this.view7f0b037e = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                selectPayActivity.onClick(view);
            }
        });
        selectPayActivity.mLlContent = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_content, "field 'mLlContent'", LinearLayout.class);
        selectPayActivity.mRlError = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_error, "field 'mRlError'", RelativeLayout.class);
        view = Utils.findRequiredView(view, R.id.tv_btn_error, "method 'onClick'");
        this.view7f0b0308 = view;
        view.setOnClickListener(new DebouncingOnClickListener() {
            public void doClick(View view) {
                selectPayActivity.onClick(view);
            }
        });
    }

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
            this.view7f0b037e.setOnClickListener(null);
            this.view7f0b037e = null;
            this.view7f0b0308.setOnClickListener(null);
            this.view7f0b0308 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
