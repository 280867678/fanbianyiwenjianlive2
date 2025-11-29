package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.support.annotation.DrawableRes;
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
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.ScrollTextViewForGrade */
/* loaded from: classes2.dex */
public class ScrollTextViewForGrade extends TextSwitcher implements ViewSwitcher.ViewFactory {

    /* renamed from: b */
    public Context f8163b;

    /* renamed from: c */
    public C2846b f8164c;

    /* renamed from: d */
    public C2846b f8165d;

    /* renamed from: e */
    public float f8166e;

    /* renamed from: f */
    public CharSequence f8167f;

    /* renamed from: com.slzhibo.library.ui.view.widget.ScrollTextViewForGrade$b */
    /* loaded from: classes2.dex */
    public class C2846b extends Animation {

        /* renamed from: b */
        public final float f8168b;

        /* renamed from: c */
        public final float f8169c;

        /* renamed from: d */
        public float f8170d;

        /* renamed from: e */
        public float f8171e;

        /* renamed from: f */
        public final boolean f8172f;

        /* renamed from: g */
        public final boolean f8173g;

        /* renamed from: h */
        public Camera f8174h;

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            float f2 = this.f8170d;
            float f3 = this.f8171e;
            Camera camera = this.f8174h;
            int i = this.f8173g ? 1 : -1;
            Matrix matrix = transformation.getMatrix();
            camera.save();
            if (this.f8172f) {
                camera.translate(0.0f, i * this.f8171e * (f - 1.0f), 0.0f);
            } else {
                camera.translate(0.0f, i * this.f8171e * f, 0.0f);
            }
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f2, -f3);
            matrix.postTranslate(f2, f3);
        }

        @Override // android.view.animation.Animation
        public void initialize(int i, int i2, int i3, int i4) {
            super.initialize(i, i2, i3, i4);
            this.f8174h = new Camera();
            this.f8171e = ScrollTextViewForGrade.this.getHeight() / 2.0f;
            this.f8170d = ScrollTextViewForGrade.this.getWidth() / 2.0f;
        }

        public C2846b(float f, float f2, boolean z, boolean z2) {
            this.f8168b = f;
            this.f8169c = f2;
            this.f8172f = z;
            this.f8173g = z2;
        }
    }

    public ScrollTextViewForGrade(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14322a() {
        setFactory(this);
        this.f8164c = m14320a(-90.0f, 0.0f, true);
        this.f8165d = m14320a(0.0f, 90.0f, false);
        setInAnimation(this.f8164c);
        setOutAnimation(this.f8165d);
    }

    /* renamed from: b */
    public final void m14318b(@DrawableRes int i, TextView textView) {
        textView.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this.f8163b, i), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(this.f8163b);
        textView.setGravity(GravityCompat.START);
        textView.setCompoundDrawablePadding(ConvertUtils.m10356a(3.0f));
        textView.setPadding(ConvertUtils.m10356a(2.0f), ConvertUtils.m10356a(0.6f), ConvertUtils.m10356a(4.0f), ConvertUtils.m10356a(0.6f));
        textView.setTextSize(2, this.f8166e);
        textView.setMinWidth(ConvertUtils.m10356a(40.0f));
        textView.setGravity(16);
        textView.setSingleLine(true);
        textView.setTextColor(-1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        AppUtils.formatTvNumTypeface(getContext(), textView, "");
        return textView;
    }

    @Override // android.widget.TextSwitcher
    public void setText(CharSequence charSequence) {
        this.f8167f = charSequence;
        TextView textView = (TextView) getNextView();
        m14319a(NumberUtils.string2int(charSequence.toString()), textView);
        if (textView != null) {
            super.setText(charSequence);
        }
    }

    public ScrollTextViewForGrade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8166e = 10.0f;
        this.f8163b = context;
        m14322a();
    }

    /* renamed from: a */
    public final C2846b m14320a(float f, float f2, boolean z) {
        C2846b bVar = new C2846b(f, f2, z, true);
        bVar.setDuration(250L);
        bVar.setFillAfter(false);
        bVar.setInterpolator(new AccelerateInterpolator());
        return bVar;
    }

    /* renamed from: a */
    public void m14321a(float f) {
        removeAllViews();
        this.f8166e = f;
        setFactory(this);
        if (!TextUtils.isEmpty(this.f8167f)) {
            setText(this.f8167f);
        }
    }

    /* renamed from: a */
    public final void m14319a(int i, TextView textView) {
        textView.setBackgroundResource(AppUtils.getUserGradeBackgroundResource(true, i));
        m14318b(AppUtils.getUserGradeIconResource(false, i), textView);
    }
}
