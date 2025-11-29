package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.d.c;
import com.yalantis.ucrop.d.d;

/* loaded from: classes2.dex */
public class UCropView extends FrameLayout {
    private GestureCropImageView o0;
    private final OverlayView p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements c {
        a() {
        }

        @Override // com.yalantis.ucrop.d.c
        public void a(float f) {
            UCropView.this.p0.setTargetAspectRatio(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements d {
        b() {
        }

        @Override // com.yalantis.ucrop.d.d
        public void a(RectF rectF) {
            UCropView.this.o0.setCropRect(rectF);
        }
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @NonNull
    public GestureCropImageView getCropImageView() {
        return this.o0;
    }

    @NonNull
    public OverlayView getOverlayView() {
        return this.p0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public UCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.ucrop_view, (ViewGroup) this, true);
        this.o0 = (GestureCropImageView) findViewById(R.id.image_view_crop);
        this.p0 = (OverlayView) findViewById(R.id.view_overlay);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ucrop_UCropView);
        this.p0.a(obtainStyledAttributes);
        this.o0.a(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        b();
    }

    private void b() {
        this.o0.setCropBoundsChangeListener(new a());
        this.p0.setOverlayViewChangeListener(new b());
    }

    public void a() {
        removeView(this.o0);
        this.o0 = new GestureCropImageView(getContext());
        b();
        this.o0.setCropRect(getOverlayView().getCropViewRect());
        addView(this.o0, 0);
    }
}
