package com.seven.movie.pay.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.seven.movie.pay.R;

public class AccountDetailView extends LinearLayout {
    private FrameLayout flFilter;
    private OnClickListener onFilterClickListener;
    private OnClickListener onFilterPrivateListener;
    private OnClickListener onTimeClickListener;
    private TextView tvFilter;
    private TextView tvInfo;
    private TextView tvMoney;
    private TextView tvTime;
    private TextView tvUnusedIncome;

    public AccountDetailView(Context context) {
        this(context, null);
    }

    public AccountDetailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AccountDetailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_account_head_view, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -2));
        addView(inflate);
        this.tvMoney = (TextView) inflate.findViewById(R.id.tv_money);
        this.tvTime = (TextView) inflate.findViewById(R.id.tv_time);
        this.tvFilter = (TextView) inflate.findViewById(R.id.tv_filter);
        this.tvUnusedIncome = (TextView) inflate.findViewById(R.id.tv_unused_income);
        this.tvInfo = (TextView) inflate.findViewById(R.id.tv_info);
        this.flFilter = (FrameLayout) inflate.findViewById(R.id.fl_filter);
        this.tvTime.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (AccountDetailView.this.onTimeClickListener != null) {
                    AccountDetailView.this.onTimeClickListener.onClick(view);
                }
            }
        });
        this.tvFilter.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (AccountDetailView.this.onFilterClickListener != null) {
                    AccountDetailView.this.onFilterClickListener.onClick(view);
                }
            }
        });
        this.flFilter.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (AccountDetailView.this.onFilterPrivateListener != null) {
                    AccountDetailView.this.onFilterPrivateListener.onClick(view);
                }
            }
        });
    }

    public void setMoney(String str) {
        this.tvMoney.setText(StringUtils.emptyString(str));
    }

    public void setUnUserIncome(String str) {
        this.tvUnusedIncome.setText(StringUtils.emptyString(str));
    }

    public void setMsgInfo(String str) {
        this.tvInfo.setText(StringUtils.emptyString(str));
    }

    public void setFilterText(String str) {
        this.tvFilter.setText(StringUtils.emptyString(str, "筛选"));
    }

    public void setTime(String str) {
        this.tvTime.setText(StringUtils.emptyString(str));
    }

    public void setTimeListener(OnClickListener onClickListener) {
        this.onTimeClickListener = onClickListener;
    }

    public void setOnFilterClickListener(OnClickListener onClickListener) {
        this.onFilterClickListener = onClickListener;
    }

    public void setOnFilterPrivateTimer(OnClickListener onClickListener) {
        this.onFilterPrivateListener = onClickListener;
    }
}
