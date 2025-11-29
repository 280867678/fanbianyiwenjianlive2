package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yalantis.ucrop.C6812d;
import com.yalantis.ucrop.C6813e;
import com.yalantis.ucrop.C6816h;
import com.yalantis.ucrop.p388k.AbstractC6821c;
import com.yalantis.ucrop.p388k.AbstractC6822d;

/* loaded from: classes2.dex */
public class UCropView extends FrameLayout {

    /* renamed from: a */
    private GestureCropImageView f25770a;

    /* renamed from: b */
    private final OverlayView f25771b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yalantis.ucrop.view.UCropView$a */
    /* loaded from: classes2.dex */
    public class C6853a implements AbstractC6821c {
        C6853a() {
        }

        @Override // com.yalantis.ucrop.p388k.AbstractC6821c
        /* renamed from: a */
        public void mo24355a(float f) {
            UCropView.this.f25771b.setTargetAspectRatio(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yalantis.ucrop.view.UCropView$b */
    /* loaded from: classes2.dex */
    public class C6854b implements AbstractC6822d {
        C6854b() {
        }

        @Override // com.yalantis.ucrop.p388k.AbstractC6822d
        /* renamed from: a */
        public void mo24356a(RectF rectF) {
            UCropView.this.f25770a.setCropRect(rectF);
        }
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C6813e.f25561e, (ViewGroup) this, true);
        this.f25770a = (GestureCropImageView) findViewById(C6812d.f25532a);
        OverlayView overlayView = (OverlayView) findViewById(C6812d.f25554w);
        this.f25771b = overlayView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6816h.f25581O);
        overlayView.mo24454g(obtainStyledAttributes);
        this.f25770a.mo24436w(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        m29762c();
    }

    /* renamed from: c */
    private void m29762c() {
        this.f25770a.setCropBoundsChangeListener(new C6853a());
        this.f25771b.setOverlayViewChangeListener(new C6854b());
    }

    public GestureCropImageView getCropImageView() {
        return this.f25770a;
    }

    public OverlayView getOverlayView() {
        return this.f25771b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
