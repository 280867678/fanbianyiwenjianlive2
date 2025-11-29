package com.niming.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.content.c;
import com.niming.framework.R;

/* loaded from: classes2.dex */
public class RightMenu extends RelativeLayout {
    private Context o0;
    private int p0;
    private int q0;
    private boolean r0;
    private ImageView s0;
    private RedDotView t0;

    public RightMenu(Context context) {
        this(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RightMenu);
        this.q0 = obtainStyledAttributes.getResourceId(R.styleable.RightMenu_rm_icon, 0);
        this.p0 = obtainStyledAttributes.getInt(R.styleable.RightMenu_rm_red_num, 0);
        this.r0 = obtainStyledAttributes.getBoolean(R.styleable.RightMenu_rm_show_num, true);
        obtainStyledAttributes.recycle();
    }

    public void setRedNum(int i) {
        this.p0 = i;
        a(this.t0, i);
        if (i > 0) {
            this.t0.setVisibility(0);
        } else {
            this.t0.setVisibility(8);
        }
    }

    public RightMenu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RightMenu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p0 = 0;
        this.o0 = context;
        a(context, attributeSet);
        a();
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_right_menu, this);
        this.s0 = (ImageView) findViewById(R.id.iv_icon);
        this.t0 = (RedDotView) findViewById(R.id.rtv_msg_tip);
        int i = this.q0;
        if (i != 0) {
            this.s0.setImageDrawable(c.c(this.o0, i));
        }
        if (this.r0) {
            RedDotView redDotView = this.t0;
            redDotView.setText(this.p0 + "");
        } else {
            this.t0.setText("");
        }
        if (this.p0 > 0) {
            this.t0.setVisibility(0);
        } else {
            this.t0.setVisibility(8);
        }
    }

    public void a(RedDotView redDotView, int i) {
        if (redDotView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) redDotView.getLayoutParams();
            DisplayMetrics displayMetrics = redDotView.getResources().getDisplayMetrics();
            redDotView.setVisibility(0);
            if (!this.r0) {
                redDotView.setStrokeWidth(0);
                redDotView.setText("");
                float f = displayMetrics.density;
                layoutParams.width = (int) (f * 5.0f);
                layoutParams.height = (int) (f * 5.0f);
                redDotView.setLayoutParams(layoutParams);
                return;
            }
            float f2 = displayMetrics.density;
            layoutParams.height = (int) (f2 * 10.0f);
            if (i > 0 && i < 10) {
                layoutParams.width = (int) (f2 * 10.0f);
                redDotView.setText(i + "");
            } else if (i <= 9 || i >= 100) {
                layoutParams.width = -2;
                float f3 = displayMetrics.density;
                redDotView.setPadding((int) (f3 * 6.0f), 0, (int) (f3 * 6.0f), 0);
                redDotView.setText("99+");
            } else {
                layoutParams.width = -2;
                float f4 = displayMetrics.density;
                redDotView.setPadding((int) (f4 * 6.0f), 0, (int) (f4 * 6.0f), 0);
                redDotView.setText(i + "");
            }
            redDotView.setLayoutParams(layoutParams);
        }
    }
}
