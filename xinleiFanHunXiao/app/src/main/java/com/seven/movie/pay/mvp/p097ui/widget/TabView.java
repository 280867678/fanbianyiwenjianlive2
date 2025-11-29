package com.seven.movie.pay.mvp.p097ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.widget.TabView */
/* loaded from: classes2.dex */
public class TabView extends FrameLayout {
    private boolean isIncomeSelect;
    private View.OnClickListener onFriendListener;
    private View.OnClickListener onIncomeListener;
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
        View inflate = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.view_tab, (ViewGroup) null, false);
        addView(inflate);
        this.tvIncome = (TextView) inflate.findViewById(C5080R.C5085id.tv_income);
        this.tvFriend = (TextView) inflate.findViewById(C5080R.C5085id.tv_friend);
        this.vInCome = inflate.findViewById(C5080R.C5085id.v_income);
        this.vFriend = inflate.findViewById(C5080R.C5085id.v_friend);
        this.rlIncome = (RelativeLayout) inflate.findViewById(C5080R.C5085id.rl_income);
        this.rlFriend = (RelativeLayout) inflate.findViewById(C5080R.C5085id.rl_friend);
        if (this.isIncomeSelect) {
            setTvIncome(true);
            setTvFriend(true ^ this.isIncomeSelect);
        }
        this.rlIncome.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.-$$Lambda$TabView$HCVaOYh85SXQSU0jk1Z1mmRD1I4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabView.this.lambda$initView$0$TabView(view);
            }
        });
        this.rlFriend.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.-$$Lambda$TabView$Obt9Nm8GFvdnz_-Hhl7DsRX2e-o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabView.this.lambda$initView$1$TabView(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$TabView(View view) {
        if (!this.isIncomeSelect) {
            this.isIncomeSelect = true;
            setTvIncome(true);
            setTvFriend(true ^ this.isIncomeSelect);
            View.OnClickListener onClickListener = this.onIncomeListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public /* synthetic */ void lambda$initView$1$TabView(View view) {
        if (this.isIncomeSelect) {
            this.isIncomeSelect = false;
            setTvIncome(false);
            setTvFriend(!this.isIncomeSelect);
            View.OnClickListener onClickListener = this.onFriendListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public void setOnIncomeListener(View.OnClickListener onClickListener) {
        this.onIncomeListener = onClickListener;
    }

    public void setOnFriendListener(View.OnClickListener onClickListener) {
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
            setTvFriend(!this.isIncomeSelect);
        }
    }

    public void setTvIncome(boolean z) {
        if (z) {
            this.tvIncome.setTextColor(ContextCompat.getColor(getContext(), C5080R.C5083color.theme));
            this.vInCome.setVisibility(0);
            return;
        }
        this.tvIncome.setTextColor(ContextCompat.getColor(getContext(), C5080R.C5083color.text_9f));
        this.vInCome.setVisibility(8);
    }

    public void setTvFriend(boolean z) {
        if (z) {
            this.tvFriend.setTextColor(ContextCompat.getColor(getContext(), C5080R.C5083color.theme));
            this.vFriend.setVisibility(0);
            return;
        }
        this.tvFriend.setTextColor(ContextCompat.getColor(getContext(), C5080R.C5083color.text_9f));
        this.vFriend.setVisibility(8);
    }

    public void setAimation(View view, View view2) {
        AnimationUtil.doAction(view, "translationX", view.getX(), view2.getX(), 150);
    }
}
