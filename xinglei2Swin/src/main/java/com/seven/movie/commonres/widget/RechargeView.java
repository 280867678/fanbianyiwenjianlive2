package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;

public class RechargeView extends LinearLayout {
    ImageView ivRedPoint;
    private OnRechargeListener onRechargeListener;
    private FrameLayout rlRecharge;
    private FrameLayout rlWithdraw;

    public interface OnRechargeListener {
        void onRecharge();

        void onWithdraw();
    }

    public RechargeView(Context context) {
        this(context, null);
    }

    public RechargeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RechargeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.widget_recharge_view, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -1));
        addView(inflate);
        this.rlRecharge = (FrameLayout) inflate.findViewById(R$id.rl_recharge);
        this.rlWithdraw = (FrameLayout) inflate.findViewById(R$id.rl_withdraw);
        this.ivRedPoint = (ImageView) inflate.findViewById(R$id.iv_red_point_new);
        this.rlRecharge.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (RechargeView.this.onRechargeListener != null) {
                    RechargeView.this.onRechargeListener.onRecharge();
                }
            }
        });
        this.rlWithdraw.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (RechargeView.this.onRechargeListener != null) {
                    RechargeView.this.onRechargeListener.onWithdraw();
                }
            }
        });
    }

    public void showRedPoint(boolean z) {
        this.ivRedPoint.setVisibility(z ? false : true);
    }

    public void setOnRechargeListener(OnRechargeListener onRechargeListener) {
        this.onRechargeListener = onRechargeListener;
    }
}
