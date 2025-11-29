package com.one.cucumber.widget.component;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class ChangeRefreshView extends LinearLayout {

    /* renamed from: a */
    private ImageView f37728a;

    /* renamed from: b */
    private TextView f37729b;

    /* renamed from: c */
    private Animation f37730c;

    public ChangeRefreshView(Context context) {
        super(context);
        m34992b();
    }

    public ChangeRefreshView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m34992b();
    }

    /* renamed from: b */
    private void m34992b() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.component_change_refresh_view, (ViewGroup) this, true);
        this.f37728a = (ImageView) findViewById(C8607R.C8610id.iv_change);
        this.f37729b = (TextView) findViewById(C8607R.C8610id.tv_action);
    }

    /* renamed from: a */
    public void m34993a() {
        ImageView imageView = this.f37728a;
        if (imageView != null) {
            imageView.startAnimation(getRotateAnimation());
        }
    }

    private Animation getRotateAnimation() {
        if (this.f37730c == null) {
            this.f37730c = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.f37730c.setInterpolator(new LinearInterpolator());
            this.f37730c.setDuration(500L);
            this.f37730c.setRepeatCount(0);
            this.f37730c.setFillAfter(false);
        }
        return this.f37730c;
    }

    public void setDarkModeStyle() {
        TextView textView = this.f37729b;
        if (textView != null) {
            textView.setTextColor(-1);
        }
    }
}
