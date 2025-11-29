package com.seven.movie.pay.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.pay.R;

public class TabView extends FrameLayout {
    private boolean isIncomeSelect;
    private OnClickListener onFriendListener;
    private OnClickListener onIncomeListener;
    private RelativeLayout rlFriend;
    private RelativeLayout rlIncome;
    private TextView tvFriend;
    private TextView tvIncome;
    private View vFriend;
    private View vInCome;

    public TabView(Context context) {
        this(context, null);
    }

    public TabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isIncomeSelect = true;
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.view_tab, null, false);
        addView(inflate);
        this.tvIncome = (TextView) inflate.findViewById(R.id.tv_income);
        this.tvFriend = (TextView) inflate.findViewById(R.id.tv_friend);
        this.vInCome = inflate.findViewById(R.id.v_income);
        this.vFriend = inflate.findViewById(R.id.v_friend);
        this.rlIncome = (RelativeLayout) inflate.findViewById(R.id.rl_income);
        this.rlFriend = (RelativeLayout) inflate.findViewById(R.id.rl_friend);
        if (this.isIncomeSelect) {
            setTvIncome(true);
            setTvFriend(true ^ this.isIncomeSelect);
        }
        this.rlIncome.setOnClickListener(new -$$Lambda$TabView$HCVaOYh85SXQSU0jk1Z1mmRD1I4());
        this.rlFriend.setOnClickListener(new -$$Lambda$TabView$Obt9Nm8GFvdnz_-Hhl7DsRX2e-o());
    }

    public /* synthetic */ void lambda$initView$0$TabView(View view) {
        if (!this.isIncomeSelect) {
            this.isIncomeSelect = true;
            setTvIncome(true);
            setTvFriend(true ^ this.isIncomeSelect);
            OnClickListener onClickListener = this.onIncomeListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public /* synthetic */ void lambda$initView$1$TabView(View view) {
        if (this.isIncomeSelect) {
            this.isIncomeSelect = false;
            setTvIncome(false);
            setTvFriend(this.isIncomeSelect ^ 1);
            OnClickListener onClickListener = this.onFriendListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public void setOnIncomeListener(OnClickListener onClickListener) {
        this.onIncomeListener = onClickListener;
    }

    public void setOnFriendListener(OnClickListener onClickListener) {
        this.onFriendListener = onClickListener;
    }

    public void setIncome() {
        if (!this.isIncomeSelect) {
            this.isIncomeSelect = true;
            setTvIncome(true);
            setTvFriend(true ^ this.isIncomeSelect);
        }
    }

    public void setFriend() {
        if (this.isIncomeSelect) {
            this.isIncomeSelect = false;
            setTvIncome(false);
            setTvFriend(this.isIncomeSelect ^ 1);
        }
    }

    public void setTvIncome(boolean z) {
        if (z) {
            this.tvIncome.setTextColor(ContextCompat.getColor(getContext(), R.color.theme));
            this.vInCome.setVisibility(0);
            return;
        }
        this.tvIncome.setTextColor(ContextCompat.getColor(getContext(), R.color.text_9f));
        this.vInCome.setVisibility(8);
    }

    public void setTvFriend(boolean z) {
        if (z) {
            this.tvFriend.setTextColor(ContextCompat.getColor(getContext(), R.color.theme));
            this.vFriend.setVisibility(0);
            return;
        }
        this.tvFriend.setTextColor(ContextCompat.getColor(getContext(), R.color.text_9f));
        this.vFriend.setVisibility(8);
    }

    public void setAimation(View view, View view2) {
        AnimationUtil.doAction(view, "translationX", view.getX(), view2.getX(), 150);
    }
}
