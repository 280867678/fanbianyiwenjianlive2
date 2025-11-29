package com.cxw.comment.ext.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.cxw.comment.R$styleable;

/* loaded from: classes3.dex */
public class CustomRoundAngleImageView extends AppCompatImageView {
    public int OooO;
    public final Path OooO0Oo = new Path();
    public int OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public int OooO0oo;
    public int OooOO0;

    public CustomRoundAngleImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public final void init(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Custom_Round_Image_View);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.Custom_Round_Image_View_radius, 0);
        this.OooO0o0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.Custom_Round_Image_View_left_top_radius, 0);
        this.OooO0o = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.Custom_Round_Image_View_right_top_radius, 0);
        this.OooO0oO = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.Custom_Round_Image_View_right_bottom_radius, 0);
        this.OooO0oo = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.Custom_Round_Image_View_left_bottom_radius, 0);
        if (this.OooO0o0 == 0) {
            this.OooO0o0 = dimensionPixelOffset;
        }
        if (this.OooO0o == 0) {
            this.OooO0o = dimensionPixelOffset;
        }
        if (this.OooO0oO == 0) {
            this.OooO0oO = dimensionPixelOffset;
        }
        if (this.OooO0oo == 0) {
            this.OooO0oo = dimensionPixelOffset;
        }
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int max = Math.max(this.OooO0o0, this.OooO0oo) + Math.max(this.OooO0o, this.OooO0oO);
        int max2 = Math.max(this.OooO0o0, this.OooO0o) + Math.max(this.OooO0oo, this.OooO0oO);
        if (this.OooO >= max && this.OooOO0 > max2) {
            this.OooO0Oo.moveTo(this.OooO0o0, 0.0f);
            this.OooO0Oo.lineTo(this.OooO - this.OooO0o, 0.0f);
            Path path = this.OooO0Oo;
            int i = this.OooO;
            path.quadTo(i, 0.0f, i, this.OooO0o);
            this.OooO0Oo.lineTo(this.OooO, this.OooOO0 - this.OooO0oO);
            Path path2 = this.OooO0Oo;
            int i2 = this.OooO;
            int i3 = this.OooOO0;
            path2.quadTo(i2, i3, i2 - this.OooO0oO, i3);
            this.OooO0Oo.lineTo(this.OooO0oo, this.OooOO0);
            Path path3 = this.OooO0Oo;
            int i4 = this.OooOO0;
            path3.quadTo(0.0f, i4, 0.0f, i4 - this.OooO0oo);
            this.OooO0Oo.lineTo(0.0f, this.OooO0o0);
            this.OooO0Oo.quadTo(0.0f, 0.0f, this.OooO0o0, 0.0f);
            canvas.clipPath(this.OooO0Oo);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.OooO = getWidth();
        this.OooOO0 = getHeight();
    }
}
