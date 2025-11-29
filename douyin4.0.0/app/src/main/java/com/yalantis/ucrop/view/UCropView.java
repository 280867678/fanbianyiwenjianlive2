package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.yalantis.ucrop.C6927R;
import com.yalantis.ucrop.p337a.CropBoundsChangeListener;
import com.yalantis.ucrop.p337a.OverlayViewChangeListener;

/* loaded from: classes2.dex */
public class UCropView extends FrameLayout {

    /* renamed from: a */
    private GestureCropImageView f35168a;

    /* renamed from: b */
    private final OverlayView f35169b;

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C6927R.C6930layout.ucrop_view, (ViewGroup) this, true);
        this.f35168a = (GestureCropImageView) findViewById(C6927R.C6929id.image_view_crop);
        this.f35169b = (OverlayView) findViewById(C6927R.C6929id.view_overlay);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6927R.styleable.ucrop_UCropView);
        this.f35169b.m4069a(obtainStyledAttributes);
        this.f35168a.m4090a(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        m4038b();
    }

    /* renamed from: b */
    private void m4038b() {
        this.f35168a.setCropBoundsChangeListener(new CropBoundsChangeListener() { // from class: com.yalantis.ucrop.view.UCropView.1
            @Override // com.yalantis.ucrop.p337a.CropBoundsChangeListener
            /* renamed from: a */
            public void mo4036a(float f) {
                UCropView.this.f35169b.setTargetAspectRatio(f);
            }
        });
        this.f35169b.setOverlayViewChangeListener(new OverlayViewChangeListener() { // from class: com.yalantis.ucrop.view.UCropView.2
            @Override // com.yalantis.ucrop.p337a.OverlayViewChangeListener
            /* renamed from: a */
            public void mo4035a(RectF rectF) {
                UCropView.this.f35168a.setCropRect(rectF);
            }
        });
    }

    @NonNull
    public GestureCropImageView getCropImageView() {
        return this.f35168a;
    }

    @NonNull
    public OverlayView getOverlayView() {
        return this.f35169b;
    }

    /* renamed from: a */
    public void m4040a() {
        removeView(this.f35168a);
        this.f35168a = new GestureCropImageView(getContext());
        m4038b();
        this.f35168a.setCropRect(getOverlayView().getCropViewRect());
        addView(this.f35168a, 0);
    }
}
