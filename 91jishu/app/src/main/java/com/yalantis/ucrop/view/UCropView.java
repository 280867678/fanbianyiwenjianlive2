package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yalantis.ucrop.C6839d;
import com.yalantis.ucrop.C6840e;
import com.yalantis.ucrop.C6843h;
import com.yalantis.ucrop.p387k.AbstractC6848c;
import com.yalantis.ucrop.p387k.AbstractC6849d;

/* loaded from: classes2.dex */
public class UCropView extends FrameLayout {

    /* renamed from: a */
    private GestureCropImageView f28619a;

    /* renamed from: b */
    private final OverlayView f28620b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yalantis.ucrop.view.UCropView$a */
    /* loaded from: classes2.dex */
    public class C6880a implements AbstractC6848c {
        C6880a() {
        }

        @Override // com.yalantis.ucrop.p387k.AbstractC6848c
        /* renamed from: a */
        public void mo2585a(float f) {
            UCropView.this.f28620b.setTargetAspectRatio(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yalantis.ucrop.view.UCropView$b */
    /* loaded from: classes2.dex */
    public class C6881b implements AbstractC6849d {
        C6881b() {
        }

        @Override // com.yalantis.ucrop.p387k.AbstractC6849d
        /* renamed from: a */
        public void mo2584a(RectF rectF) {
            UCropView.this.f28619a.setCropRect(rectF);
        }
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C6840e.f28410e, (ViewGroup) this, true);
        this.f28619a = (GestureCropImageView) findViewById(C6839d.f28381a);
        OverlayView overlayView = (OverlayView) findViewById(C6839d.f28403w);
        this.f28620b = overlayView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6843h.f28430O);
        overlayView.m2611g(obtainStyledAttributes);
        this.f28619a.m2625w(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        m2586c();
    }

    /* renamed from: c */
    private void m2586c() {
        this.f28619a.setCropBoundsChangeListener(new C6880a());
        this.f28620b.setOverlayViewChangeListener(new C6881b());
    }

    public GestureCropImageView getCropImageView() {
        return this.f28619a;
    }

    public OverlayView getOverlayView() {
        return this.f28620b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
