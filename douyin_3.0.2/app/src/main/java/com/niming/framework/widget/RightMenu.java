package com.niming.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.niming.framework.C4728R;

/* loaded from: classes2.dex */
public class RightMenu extends RelativeLayout {

    /* renamed from: a */
    private Context f26637a;

    /* renamed from: b */
    private int f26638b;

    /* renamed from: c */
    private int f26639c;

    /* renamed from: d */
    private boolean f26640d;

    /* renamed from: e */
    private ImageView f26641e;

    /* renamed from: f */
    private RedDotView f26642f;

    public RightMenu(Context context) {
        this(context, null);
    }

    public RightMenu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RightMenu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26638b = 0;
        this.f26637a = context;
        m9361a(context, attributeSet);
        m9362a();
    }

    /* renamed from: a */
    private void m9361a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4728R.styleable.RightMenu);
        this.f26639c = obtainStyledAttributes.getResourceId(C4728R.styleable.RightMenu_rm_icon, 0);
        this.f26638b = obtainStyledAttributes.getInt(C4728R.styleable.RightMenu_rm_red_num, 0);
        this.f26640d = obtainStyledAttributes.getBoolean(C4728R.styleable.RightMenu_rm_show_num, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m9362a() {
        LayoutInflater.from(this.f26637a).inflate(C4728R.C4731layout.view_right_menu, this);
        this.f26641e = (ImageView) findViewById(C4728R.C4730id.iv_icon);
        this.f26642f = (RedDotView) findViewById(C4728R.C4730id.rtv_msg_tip);
        int i = this.f26639c;
        if (i != 0) {
            this.f26641e.setImageDrawable(ContextCompat.m35941a(this.f26637a, i));
        }
        if (this.f26640d) {
            RedDotView redDotView = this.f26642f;
            redDotView.setText(this.f26638b + "");
        } else {
            this.f26642f.setText("");
        }
        if (this.f26638b > 0) {
            this.f26642f.setVisibility(0);
        } else {
            this.f26642f.setVisibility(8);
        }
    }

    public void setRedNum(int i) {
        this.f26638b = i;
        m9360a(this.f26642f, i);
        if (i > 0) {
            this.f26642f.setVisibility(0);
        } else {
            this.f26642f.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m9360a(RedDotView redDotView, int i) {
        if (redDotView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) redDotView.getLayoutParams();
            DisplayMetrics displayMetrics = redDotView.getResources().getDisplayMetrics();
            redDotView.setVisibility(0);
            if (!this.f26640d) {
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
