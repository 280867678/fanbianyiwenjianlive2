package com.niming.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.niming.framework.C5124R;

/* loaded from: classes2.dex */
public class RightMenu extends RelativeLayout {

    /* renamed from: a */
    private Context f28847a;

    /* renamed from: b */
    private int f28848b;

    /* renamed from: c */
    private int f28849c;

    /* renamed from: d */
    private boolean f28850d;

    /* renamed from: e */
    private ImageView f28851e;

    /* renamed from: f */
    private RedDotView f28852f;

    public RightMenu(Context context) {
        this(context, null);
    }

    public RightMenu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RightMenu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28848b = 0;
        this.f28847a = context;
        m11741a(context, attributeSet);
        m11742a();
    }

    /* renamed from: a */
    private void m11741a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5124R.styleable.RightMenu);
        this.f28849c = obtainStyledAttributes.getResourceId(C5124R.styleable.RightMenu_rm_icon, 0);
        this.f28848b = obtainStyledAttributes.getInt(C5124R.styleable.RightMenu_rm_red_num, 0);
        this.f28850d = obtainStyledAttributes.getBoolean(C5124R.styleable.RightMenu_rm_show_num, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m11742a() {
        LayoutInflater.from(this.f28847a).inflate(C5124R.C5127layout.view_right_menu, this);
        this.f28851e = (ImageView) findViewById(C5124R.C5126id.iv_icon);
        this.f28852f = (RedDotView) findViewById(C5124R.C5126id.rtv_msg_tip);
        int i = this.f28849c;
        if (i != 0) {
            this.f28851e.setImageDrawable(ContextCompat.m39737a(this.f28847a, i));
        }
        if (this.f28850d) {
            RedDotView redDotView = this.f28852f;
            redDotView.setText(this.f28848b + "");
        } else {
            this.f28852f.setText("");
        }
        if (this.f28848b > 0) {
            this.f28852f.setVisibility(0);
        } else {
            this.f28852f.setVisibility(8);
        }
    }

    public void setRedNum(int i) {
        this.f28848b = i;
        m11740a(this.f28852f, i);
        if (i > 0) {
            this.f28852f.setVisibility(0);
        } else {
            this.f28852f.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m11740a(RedDotView redDotView, int i) {
        if (redDotView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) redDotView.getLayoutParams();
            DisplayMetrics displayMetrics = redDotView.getResources().getDisplayMetrics();
            redDotView.setVisibility(0);
            if (!this.f28850d) {
                redDotView.setStrokeWidth(0);
                redDotView.setText("");
                layoutParams.width = (int) (displayMetrics.density * 5.0f);
                layoutParams.height = (int) (displayMetrics.density * 5.0f);
                redDotView.setLayoutParams(layoutParams);
                return;
            }
            layoutParams.height = (int) (displayMetrics.density * 10.0f);
            if (i > 0 && i < 10) {
                layoutParams.width = (int) (displayMetrics.density * 10.0f);
                redDotView.setText(i + "");
            } else if (i <= 9 || i >= 100) {
                layoutParams.width = -2;
                redDotView.setPadding((int) (displayMetrics.density * 6.0f), 0, (int) (displayMetrics.density * 6.0f), 0);
                redDotView.setText("99+");
            } else {
                layoutParams.width = -2;
                redDotView.setPadding((int) (displayMetrics.density * 6.0f), 0, (int) (displayMetrics.density * 6.0f), 0);
                redDotView.setText(i + "");
            }
            redDotView.setLayoutParams(layoutParams);
        }
    }
}
