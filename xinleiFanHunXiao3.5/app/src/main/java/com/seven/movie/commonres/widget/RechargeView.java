package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class RechargeView extends LinearLayout {
    ImageView ivRedPoint;
    private OnRechargeListener onRechargeListener;
    private FrameLayout rlRecharge;
    private FrameLayout rlWithdraw;

    /* loaded from: classes10.dex */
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
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_recharge_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.rlRecharge = (FrameLayout) inflate.findViewById(C4053R.C4058id.rl_recharge);
        this.rlWithdraw = (FrameLayout) inflate.findViewById(C4053R.C4058id.rl_withdraw);
        this.ivRedPoint = (ImageView) inflate.findViewById(C4053R.C4058id.iv_red_point_new);
        this.rlRecharge.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.RechargeView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (RechargeView.this.onRechargeListener != null) {
                    RechargeView.this.onRechargeListener.onRecharge();
                }
            }
        });
        this.rlWithdraw.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.RechargeView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (RechargeView.this.onRechargeListener != null) {
                    RechargeView.this.onRechargeListener.onWithdraw();
                }
            }
        });
    }

    public void showRedPoint(boolean z) {
        this.ivRedPoint.setVisibility(z ? 0 : 8);
    }

    public void setOnRechargeListener(OnRechargeListener onRechargeListener) {
        this.onRechargeListener = onRechargeListener;
    }
}
