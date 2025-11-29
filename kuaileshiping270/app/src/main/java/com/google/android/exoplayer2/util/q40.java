package com.google.android.exoplayer2.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import me.majiajie.pagerbottomtabstrip.R$id;
import me.majiajie.pagerbottomtabstrip.R$layout;
import me.majiajie.pagerbottomtabstrip.internal.RoundMessageView;

/* loaded from: classes5.dex */
public class q40 extends p40 {
    public int OooO;
    public ImageView OooO0Oo;
    public final RoundMessageView OooO0o;
    public final TextView OooO0o0;
    public Drawable OooO0oO;
    public Drawable OooO0oo;
    public int OooOO0;
    public boolean OooOO0O;

    public q40(Context context) {
        this(context, null);
    }

    public void OooO0O0(@DrawableRes int i, @DrawableRes int i2, String str) {
        this.OooO0oO = ContextCompat.getDrawable(getContext(), i);
        this.OooO0oo = ContextCompat.getDrawable(getContext(), i2);
        this.OooO0o0.setText(str);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return q40.class.getName();
    }

    @Override // com.google.android.exoplayer2.util.p40
    public String getTitle() {
        return this.OooO0o0.getText().toString();
    }

    @Override // com.google.android.exoplayer2.util.p40
    public void setChecked(boolean z) {
        if (z) {
            this.OooO0Oo.setImageDrawable(this.OooO0oo);
            this.OooO0o0.setTextColor(this.OooOO0);
        } else {
            this.OooO0Oo.setImageDrawable(this.OooO0oO);
            this.OooO0o0.setTextColor(this.OooO);
        }
        this.OooOO0O = z;
    }

    @Override // com.google.android.exoplayer2.util.p40
    public void setDefaultDrawable(Drawable drawable) {
        this.OooO0oO = drawable;
        if (!this.OooOO0O) {
            this.OooO0Oo.setImageDrawable(drawable);
        }
    }

    @Override // com.google.android.exoplayer2.util.p40
    public void setHasMessage(boolean z) {
        this.OooO0o.setHasMessage(z);
    }

    @Override // com.google.android.exoplayer2.util.p40
    public void setMessageNumber(int i) {
        this.OooO0o.setMessageNumber(i);
    }

    @Override // com.google.android.exoplayer2.util.p40
    public void setSelectedDrawable(Drawable drawable) {
        this.OooO0oo = drawable;
        if (this.OooOO0O) {
            this.OooO0Oo.setImageDrawable(drawable);
        }
    }

    public void setTextCheckedColor(@ColorInt int i) {
        this.OooOO0 = i;
    }

    public void setTextDefaultColor(@ColorInt int i) {
        this.OooO = i;
    }

    @Override // com.google.android.exoplayer2.util.p40
    public void setTitle(String str) {
        this.OooO0o0.setText(str);
    }

    public q40(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public q40(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooO = 1442840576;
        this.OooOO0 = 1442840576;
        LayoutInflater.from(context).inflate(R$layout.item_normal, (ViewGroup) this, true);
        this.OooO0Oo = (ImageView) findViewById(R$id.icon);
        this.OooO0o0 = (TextView) findViewById(R$id.title);
        this.OooO0o = (RoundMessageView) findViewById(R$id.messages);
    }
}
