package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.transitionseverywhere.utils.C6912n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Slide extends Visibility {

    /* renamed from: a */
    protected static final TimeInterpolator f34522a = new DecelerateInterpolator();

    /* renamed from: b */
    protected static final TimeInterpolator f34523b = new AccelerateInterpolator();

    /* renamed from: P */
    private static final AbstractC6843a f34516P = new AbstractC6844b() { // from class: com.transitionseverywhere.Slide.1
        @Override // com.transitionseverywhere.Slide.AbstractC6843a
        /* renamed from: a */
        public float mo4710a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: Q */
    private static final AbstractC6843a f34517Q = new AbstractC6844b() { // from class: com.transitionseverywhere.Slide.2
        @Override // com.transitionseverywhere.Slide.AbstractC6843a
        /* renamed from: a */
        public float mo4710a(ViewGroup viewGroup, View view) {
            if (C6912n.m4394g(viewGroup)) {
                return view.getTranslationX() + viewGroup.getWidth();
            }
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: R */
    private static final AbstractC6843a f34518R = new AbstractC6845c() { // from class: com.transitionseverywhere.Slide.3
        @Override // com.transitionseverywhere.Slide.AbstractC6843a
        /* renamed from: b */
        public float mo4711b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };

    /* renamed from: S */
    private static final AbstractC6843a f34519S = new AbstractC6844b() { // from class: com.transitionseverywhere.Slide.4
        @Override // com.transitionseverywhere.Slide.AbstractC6843a
        /* renamed from: a */
        public float mo4710a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: T */
    private static final AbstractC6843a f34520T = new AbstractC6844b() { // from class: com.transitionseverywhere.Slide.5
        @Override // com.transitionseverywhere.Slide.AbstractC6843a
        /* renamed from: a */
        public float mo4710a(ViewGroup viewGroup, View view) {
            if (C6912n.m4394g(viewGroup)) {
                return view.getTranslationX() - viewGroup.getWidth();
            }
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: U */
    private static final AbstractC6843a f34521U = new AbstractC6845c() { // from class: com.transitionseverywhere.Slide.6
        @Override // com.transitionseverywhere.Slide.AbstractC6843a
        /* renamed from: b */
        public float mo4711b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    /* renamed from: c */
    protected AbstractC6843a f34525c = f34521U;

    /* renamed from: O */
    private int f34524O = 80;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface GravityFlag {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.transitionseverywhere.Slide$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6843a {
        /* renamed from: a */
        float mo4710a(ViewGroup viewGroup, View view);

        /* renamed from: b */
        float mo4711b(ViewGroup viewGroup, View view);
    }

    /* renamed from: com.transitionseverywhere.Slide$b */
    /* loaded from: classes2.dex */
    protected static abstract class AbstractC6844b implements AbstractC6843a {
        protected AbstractC6844b() {
        }

        @Override // com.transitionseverywhere.Slide.AbstractC6843a
        /* renamed from: b */
        public float mo4711b(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    /* renamed from: com.transitionseverywhere.Slide$c */
    /* loaded from: classes2.dex */
    protected static abstract class AbstractC6845c implements AbstractC6843a {
        protected AbstractC6845c() {
        }

        @Override // com.transitionseverywhere.Slide.AbstractC6843a
        /* renamed from: a */
        public float mo4710a(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    public Slide() {
        m4713a(80);
    }

    public Slide(int i) {
        m4713a(i);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6833R.styleable.Slide);
        int i = obtainStyledAttributes.getInt(C6833R.styleable.Slide_slideEdge, 80);
        obtainStyledAttributes.recycle();
        m4713a(i);
    }

    @SuppressLint({"RtlHardcoded"})
    /* renamed from: a */
    public void m4713a(int i) {
        if (i == 3) {
            this.f34525c = f34516P;
        } else if (i == 5) {
            this.f34525c = f34519S;
        } else if (i == 48) {
            this.f34525c = f34518R;
        } else if (i == 80) {
            this.f34525c = f34521U;
        } else if (i == 8388611) {
            this.f34525c = f34517Q;
        } else if (i == 8388613) {
            this.f34525c = f34520T;
        } else {
            throw new IllegalArgumentException("Invalid slide direction");
        }
        this.f34524O = i;
        C6876i iVar = new C6876i();
        iVar.m4542a(i);
        mo4651a(iVar);
    }

    /* renamed from: b */
    public int m4712b() {
        return this.f34524O;
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo4577a(ViewGroup viewGroup, View view, C6883n nVar, C6883n nVar2) {
        if (nVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) nVar2.f34727b.get("android:visibility:screenLocation");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return C6885p.m4502a(view, nVar2, iArr[0], iArr[1], this.f34525c.mo4710a(viewGroup, view), this.f34525c.mo4711b(viewGroup, view), translationX, translationY, f34522a, this);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo4576b(ViewGroup viewGroup, View view, C6883n nVar, C6883n nVar2) {
        if (nVar == null) {
            return null;
        }
        int[] iArr = (int[]) nVar.f34727b.get("android:visibility:screenLocation");
        return C6885p.m4502a(view, nVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f34525c.mo4710a(viewGroup, view), this.f34525c.mo4711b(viewGroup, view), f34523b, this);
    }
}
