package com.hex.wanshiwu.widgets;

import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import us.ljj.vip01.C5413R;

/* loaded from: classes2.dex */
public class ShimmerViewHelper {

    /* renamed from: a */
    public View f32431a;

    /* renamed from: b */
    public Paint f32432b;

    /* renamed from: c */
    public float f32433c;

    /* renamed from: d */
    public LinearGradient f32434d;

    /* renamed from: e */
    public Matrix f32435e;

    /* renamed from: f */
    public int f32436f;

    /* renamed from: g */
    public int f32437g;

    /* renamed from: h */
    public boolean f32438h;

    /* renamed from: i */
    public boolean f32439i;

    /* renamed from: j */
    public AnimationSetupCallback f32440j;

    /* loaded from: classes2.dex */
    public interface AnimationSetupCallback {
        /* renamed from: a */
        void mo8751a(View view);
    }

    public ShimmerViewHelper(View view, Paint paint, AttributeSet attributeSet) {
        this.f32431a = view;
        this.f32432b = paint;
        m8760a(attributeSet);
    }

    /* renamed from: a */
    public float m8763a() {
        return this.f32433c;
    }

    /* renamed from: b */
    public int m8757b() {
        return this.f32436f;
    }

    /* renamed from: c */
    public int m8755c() {
        return this.f32437g;
    }

    /* renamed from: d */
    public void m8754d() {
        if (this.f32438h) {
            if (this.f32432b.getShader() == null) {
                this.f32432b.setShader(this.f32434d);
            }
            this.f32435e.setTranslate(this.f32433c * 2.0f, 0.0f);
            this.f32434d.setLocalMatrix(this.f32435e);
            return;
        }
        this.f32432b.setShader(null);
    }

    /* renamed from: e */
    public void m8753e() {
        m8752f();
        if (!this.f32439i) {
            this.f32439i = true;
            AnimationSetupCallback animationSetupCallback = this.f32440j;
            if (animationSetupCallback != null) {
                animationSetupCallback.mo8751a(this.f32431a);
            }
        }
    }

    /* renamed from: f */
    public final void m8752f() {
        int i = this.f32436f;
        this.f32434d = new LinearGradient(-this.f32431a.getWidth(), 0.0f, 0.0f, 0.0f, new int[]{i, this.f32437g, i}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.f32432b.setShader(this.f32434d);
    }

    /* renamed from: a */
    public void m8762a(float f) {
        this.f32433c = f;
        this.f32431a.invalidate();
    }

    /* renamed from: b */
    public void m8756b(int i) {
        this.f32437g = i;
        if (this.f32439i) {
            m8752f();
        }
    }

    /* renamed from: a */
    public void m8758a(boolean z) {
        this.f32438h = z;
    }

    /* renamed from: a */
    public void m8759a(AnimationSetupCallback animationSetupCallback) {
        this.f32440j = animationSetupCallback;
    }

    /* renamed from: a */
    public void m8761a(int i) {
        this.f32436f = i;
        if (this.f32439i) {
            m8752f();
        }
    }

    /* renamed from: a */
    public final void m8760a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes;
        this.f32437g = -1;
        if (!(attributeSet == null || (obtainStyledAttributes = this.f32431a.getContext().obtainStyledAttributes(attributeSet, C5413R.styleable.ShimmerView, 0, 0)) == null)) {
            try {
                try {
                    this.f32437g = obtainStyledAttributes.getColor(0, -1);
                } catch (Exception e) {
                    Log.e("ShimmerTextView", "Error while creating the view:", e);
                }
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f32435e = new Matrix();
    }
}
