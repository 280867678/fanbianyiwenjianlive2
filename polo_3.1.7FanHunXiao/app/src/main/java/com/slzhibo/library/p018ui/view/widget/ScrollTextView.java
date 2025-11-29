package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.GravityCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.slzhibo.library.R$color;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.ScrollTextView */
/* loaded from: classes2.dex */
public class ScrollTextView extends TextSwitcher implements ViewSwitcher.ViewFactory {

    /* renamed from: b */
    public Context f8150b;

    /* renamed from: c */
    public C2844b f8151c;

    /* renamed from: d */
    public C2844b f8152d;

    /* renamed from: e */
    public float f8153e;

    /* renamed from: f */
    public CharSequence f8154f;

    /* renamed from: com.slzhibo.library.ui.view.widget.ScrollTextView$b */
    /* loaded from: classes2.dex */
    public class C2844b extends Animation {

        /* renamed from: b */
        public final float f8155b;

        /* renamed from: c */
        public final float f8156c;

        /* renamed from: d */
        public float f8157d;

        /* renamed from: e */
        public float f8158e;

        /* renamed from: f */
        public final boolean f8159f;

        /* renamed from: g */
        public final boolean f8160g;

        /* renamed from: h */
        public Camera f8161h;

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            float f2 = this.f8157d;
            float f3 = this.f8158e;
            Camera camera = this.f8161h;
            int i = this.f8160g ? 1 : -1;
            Matrix matrix = transformation.getMatrix();
            camera.save();
            if (this.f8159f) {
                camera.translate(0.0f, i * this.f8158e * (f - 1.0f), 0.0f);
            } else {
                camera.translate(0.0f, i * this.f8158e * f, 0.0f);
            }
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f2, -f3);
            matrix.postTranslate(f2, f3);
        }

        @Override // android.view.animation.Animation
        public void initialize(int i, int i2, int i3, int i4) {
            super.initialize(i, i2, i3, i4);
            this.f8161h = new Camera();
            this.f8158e = ScrollTextView.this.getHeight() / 2.0f;
            this.f8157d = ScrollTextView.this.getWidth() / 2.0f;
        }

        public C2844b(float f, float f2, boolean z, boolean z2) {
            this.f8155b = f;
            this.f8156c = f2;
            this.f8159f = z;
            this.f8160g = z2;
        }
    }

    public ScrollTextView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14325a() {
        setFactory(this);
        this.f8151c = m14323a(-90.0f, 0.0f, true);
        this.f8152d = m14323a(0.0f, 90.0f, false);
        setInAnimation(this.f8151c);
        setOutAnimation(this.f8152d);
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(this.f8150b);
        textView.setGravity(GravityCompat.START);
        textView.setPadding(ConvertUtils.m10356a(5.0f), ConvertUtils.m10356a(5.0f), ConvertUtils.m10356a(5.0f), ConvertUtils.m10356a(5.0f));
        textView.setTextSize(2, this.f8153e);
        textView.setGravity(16);
        textView.setSingleLine(true);
        textView.setTextColor(-1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setShadowLayer(4.0f, 0.0f, 5.0f, ContextCompat.getColor(this.f8150b, R$color.fq_text_shadow_color));
        return textView;
    }

    @Override // android.widget.TextSwitcher
    public void setText(CharSequence charSequence) {
        this.f8154f = charSequence;
        super.setText(charSequence);
    }

    public ScrollTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8153e = 12.0f;
        this.f8150b = context;
        m14325a();
    }

    /* renamed from: a */
    public final C2844b m14323a(float f, float f2, boolean z) {
        C2844b bVar = new C2844b(f, f2, z, true);
        bVar.setDuration(250L);
        bVar.setFillAfter(false);
        bVar.setInterpolator(new AccelerateInterpolator());
        return bVar;
    }

    /* renamed from: a */
    public void m14324a(float f) {
        removeAllViews();
        this.f8153e = f;
        setFactory(this);
        if (!TextUtils.isEmpty(this.f8154f)) {
            setText(this.f8154f);
        }
    }
}
