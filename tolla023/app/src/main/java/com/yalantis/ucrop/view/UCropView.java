package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yalantis.ucrop.C7181d;
import com.yalantis.ucrop.C7182e;
import com.yalantis.ucrop.C7185h;
import com.yalantis.ucrop.p392k.AbstractC7190c;
import com.yalantis.ucrop.p392k.AbstractC7191d;

/* loaded from: classes2.dex */
public class UCropView extends FrameLayout {

    /* renamed from: a */
    private GestureCropImageView f29377a;

    /* renamed from: b */
    private final OverlayView f29378b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yalantis.ucrop.view.UCropView$a */
    /* loaded from: classes2.dex */
    public class C7222a implements AbstractC7190c {
        C7222a() {
        }

        @Override // com.yalantis.ucrop.p392k.AbstractC7190c
        /* renamed from: a */
        public void mo2714a(float f) {
            UCropView.this.f29378b.setTargetAspectRatio(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yalantis.ucrop.view.UCropView$b */
    /* loaded from: classes2.dex */
    public class C7223b implements AbstractC7191d {
        C7223b() {
        }

        @Override // com.yalantis.ucrop.p392k.AbstractC7191d
        /* renamed from: a */
        public void mo2713a(RectF rectF) {
            UCropView.this.f29377a.setCropRect(rectF);
        }
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C7182e.f29168e, (ViewGroup) this, true);
        this.f29377a = (GestureCropImageView) findViewById(C7181d.f29139a);
        OverlayView overlayView = (OverlayView) findViewById(C7181d.f29161w);
        this.f29378b = overlayView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7185h.f29188O);
        overlayView.m2740g(obtainStyledAttributes);
        this.f29377a.m2754w(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        m2715c();
    }

    /* renamed from: c */
    private void m2715c() {
        this.f29377a.setCropBoundsChangeListener(new C7222a());
        this.f29378b.setOverlayViewChangeListener(new C7223b());
    }

    public GestureCropImageView getCropImageView() {
        return this.f29377a;
    }

    public OverlayView getOverlayView() {
        return this.f29378b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
