package com.google.android.exoplayer2.util;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.AbstractC1685nq;

/* renamed from: com.google.android.exoplayer2.util.nq */
/* loaded from: classes3.dex */
public abstract class AbstractC1685nq<T extends AbstractC1685nq<?>> extends AbstractC1579kr implements AbstractC1793qq {
    public ImageView OooO;
    public TextView OooO0oO;
    public ImageView OooO0oo;
    public AbstractC1937uq OooOO0;
    public AbstractC1578kq OooOO0O;
    public AbstractC1578kq OooOO0o;
    public boolean OooOOO;
    public boolean OooOOO0;
    public int OooOOOO;
    public int OooOOOo = 500;
    public int OooOOo0 = 20;
    public int OooOOo = 20;
    public int OooOOoo = 0;

    public AbstractC1685nq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooO0o0 = C2084yq.OooO0Oo;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1793qq
    public void OooO00o(@NonNull AbstractC1974vq vqVar, int i, int i2) {
        OooOOo0(vqVar, i, i2);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1793qq
    public int OooOOO0(@NonNull AbstractC1974vq vqVar, boolean z) {
        ImageView imageView = this.OooO;
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.OooOOOo;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1793qq
    public void OooOOOO(@NonNull AbstractC1937uq uqVar, int i, int i2) {
        this.OooOO0 = uqVar;
        uqVar.OooO0o0(this, this.OooOOOO);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T OooOOo() {
        return this;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1793qq
    public void OooOOo0(@NonNull AbstractC1974vq vqVar, int i, int i2) {
        ImageView imageView = this.OooO;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.OooO.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T OooOOoo(@ColorInt int i) {
        this.OooOOO0 = true;
        this.OooO0oO.setTextColor(i);
        AbstractC1578kq kqVar = this.OooOO0O;
        if (kqVar != null) {
            kqVar.OooO00o(i);
            this.OooO0oo.invalidateDrawable(this.OooOO0O);
        }
        AbstractC1578kq kqVar2 = this.OooOO0o;
        if (kqVar2 != null) {
            kqVar2.OooO00o(i);
            this.OooO.invalidateDrawable(this.OooOO0o);
        }
        OooOOo();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T OooOo00(@ColorInt int i) {
        this.OooOOO = true;
        this.OooOOOO = i;
        AbstractC1937uq uqVar = this.OooOO0;
        if (uqVar != null) {
            uqVar.OooO0o0(this, i);
        }
        OooOOo();
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.OooO0oo;
        ImageView imageView2 = this.OooO;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Drawable drawable = this.OooO.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.OooOOoo == 0) {
            this.OooOOo0 = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.OooOOo = paddingBottom;
            if (this.OooOOo0 == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = this.OooOOo0;
                if (i3 == 0) {
                    i3 = animationInterpolatorC1650mr.OooO0OO(20.0f);
                }
                this.OooOOo0 = i3;
                int i4 = this.OooOOo;
                if (i4 == 0) {
                    i4 = animationInterpolatorC1650mr.OooO0OO(20.0f);
                }
                this.OooOOo = i4;
                setPadding(paddingLeft, this.OooOOo0, paddingRight, i4);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.OooOOoo;
            if (size < i5) {
                int i6 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i6, getPaddingRight(), i6);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.OooOOo0, getPaddingRight(), this.OooOOo);
        }
        super.onMeasure(i, i2);
        if (this.OooOOoo == 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                int measuredHeight = getChildAt(i7).getMeasuredHeight();
                if (this.OooOOoo < measuredHeight) {
                    this.OooOOoo = measuredHeight;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1793qq
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.OooOOO) {
                OooOo00(iArr[0]);
                this.OooOOO = false;
            }
            if (!this.OooOOO0) {
                if (iArr.length > 1) {
                    OooOOoo(iArr[1]);
                }
                this.OooOOO0 = false;
            }
        }
    }
}
