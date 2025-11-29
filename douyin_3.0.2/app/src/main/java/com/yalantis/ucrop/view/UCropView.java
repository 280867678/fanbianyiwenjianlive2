package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.yalantis.ucrop.C5857R;
import com.yalantis.ucrop.p308a.CropBoundsChangeListener;
import com.yalantis.ucrop.p308a.OverlayViewChangeListener;

/* loaded from: classes2.dex */
public class UCropView extends FrameLayout {

    /* renamed from: a */
    private GestureCropImageView f31542a;

    /* renamed from: b */
    private final OverlayView f31543b;

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C5857R.C5860layout.ucrop_view, (ViewGroup) this, true);
        this.f31542a = (GestureCropImageView) findViewById(C5857R.C5859id.image_view_crop);
        this.f31543b = (OverlayView) findViewById(C5857R.C5859id.view_overlay);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5857R.styleable.ucrop_UCropView);
        this.f31543b.m4142a(obtainStyledAttributes);
        this.f31542a.m4163a(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        m4111b();
    }

    /* renamed from: b */
    private void m4111b() {
        this.f31542a.setCropBoundsChangeListener(new CropBoundsChangeListener() { // from class: com.yalantis.ucrop.view.UCropView.1
            @Override // com.yalantis.ucrop.p308a.CropBoundsChangeListener
            /* renamed from: a */
            public void mo4109a(float f) {
                UCropView.this.f31543b.setTargetAspectRatio(f);
            }
        });
        this.f31543b.setOverlayViewChangeListener(new OverlayViewChangeListener() { // from class: com.yalantis.ucrop.view.UCropView.2
            @Override // com.yalantis.ucrop.p308a.OverlayViewChangeListener
            /* renamed from: a */
            public void mo4108a(RectF rectF) {
                UCropView.this.f31542a.setCropRect(rectF);
            }
        });
    }

    @NonNull
    public GestureCropImageView getCropImageView() {
        return this.f31542a;
    }

    @NonNull
    public OverlayView getOverlayView() {
        return this.f31543b;
    }

    /* renamed from: a */
    public void m4113a() {
        removeView(this.f31542a);
        this.f31542a = new GestureCropImageView(getContext());
        m4111b();
        this.f31542a.setCropRect(getOverlayView().getCropViewRect());
        addView(this.f31542a, 0);
    }
}
