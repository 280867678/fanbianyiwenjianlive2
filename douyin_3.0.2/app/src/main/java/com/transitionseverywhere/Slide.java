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
import com.transitionseverywhere.utils.C5840n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Slide extends Visibility {

    /* renamed from: a */
    protected static final TimeInterpolator f30889a = new DecelerateInterpolator();

    /* renamed from: b */
    protected static final TimeInterpolator f30890b = new AccelerateInterpolator();

    /* renamed from: P */
    private static final AbstractC5771a f30883P = new AbstractC5772b() { // from class: com.transitionseverywhere.Slide.1
        @Override // com.transitionseverywhere.Slide.AbstractC5771a
        /* renamed from: a */
        public float mo4794a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: Q */
    private static final AbstractC5771a f30884Q = new AbstractC5772b() { // from class: com.transitionseverywhere.Slide.2
        @Override // com.transitionseverywhere.Slide.AbstractC5771a
        /* renamed from: a */
        public float mo4794a(ViewGroup viewGroup, View view) {
            if (C5840n.m4478g(viewGroup)) {
                return view.getTranslationX() + viewGroup.getWidth();
            }
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: R */
    private static final AbstractC5771a f30885R = new AbstractC5773c() { // from class: com.transitionseverywhere.Slide.3
        @Override // com.transitionseverywhere.Slide.AbstractC5771a
        /* renamed from: b */
        public float mo4795b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };

    /* renamed from: S */
    private static final AbstractC5771a f30886S = new AbstractC5772b() { // from class: com.transitionseverywhere.Slide.4
        @Override // com.transitionseverywhere.Slide.AbstractC5771a
        /* renamed from: a */
        public float mo4794a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: T */
    private static final AbstractC5771a f30887T = new AbstractC5772b() { // from class: com.transitionseverywhere.Slide.5
        @Override // com.transitionseverywhere.Slide.AbstractC5771a
        /* renamed from: a */
        public float mo4794a(ViewGroup viewGroup, View view) {
            if (C5840n.m4478g(viewGroup)) {
                return view.getTranslationX() - viewGroup.getWidth();
            }
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: U */
    private static final AbstractC5771a f30888U = new AbstractC5773c() { // from class: com.transitionseverywhere.Slide.6
        @Override // com.transitionseverywhere.Slide.AbstractC5771a
        /* renamed from: b */
        public float mo4795b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    /* renamed from: c */
    protected AbstractC5771a f30892c = f30888U;

    /* renamed from: O */
    private int f30891O = 80;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface GravityFlag {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.transitionseverywhere.Slide$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5771a {
        /* renamed from: a */
        float mo4794a(ViewGroup viewGroup, View view);

        /* renamed from: b */
        float mo4795b(ViewGroup viewGroup, View view);
    }

    /* renamed from: com.transitionseverywhere.Slide$b */
    /* loaded from: classes2.dex */
    protected static abstract class AbstractC5772b implements AbstractC5771a {
        protected AbstractC5772b() {
        }

        @Override // com.transitionseverywhere.Slide.AbstractC5771a
        /* renamed from: b */
        public float mo4795b(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    /* renamed from: com.transitionseverywhere.Slide$c */
    /* loaded from: classes2.dex */
    protected static abstract class AbstractC5773c implements AbstractC5771a {
        protected AbstractC5773c() {
        }

        @Override // com.transitionseverywhere.Slide.AbstractC5771a
        /* renamed from: a */
        public float mo4794a(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    public Slide() {
        m4797a(80);
    }

    public Slide(int i) {
        m4797a(i);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5761R.styleable.Slide);
        int i = obtainStyledAttributes.getInt(C5761R.styleable.Slide_slideEdge, 80);
        obtainStyledAttributes.recycle();
        m4797a(i);
    }

    @SuppressLint({"RtlHardcoded"})
    /* renamed from: a */
    public void m4797a(int i) {
        if (i == 3) {
            this.f30892c = f30883P;
        } else if (i == 5) {
            this.f30892c = f30886S;
        } else if (i == 48) {
            this.f30892c = f30885R;
        } else if (i == 80) {
            this.f30892c = f30888U;
        } else if (i == 8388611) {
            this.f30892c = f30884Q;
        } else if (i == 8388613) {
            this.f30892c = f30887T;
        } else {
            throw new IllegalArgumentException("Invalid slide direction");
        }
        this.f30891O = i;
        C5804i iVar = new C5804i();
        iVar.m4626a(i);
        mo4735a(iVar);
    }

    /* renamed from: b */
    public int m4796b() {
        return this.f30891O;
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo4661a(ViewGroup viewGroup, View view, C5811n nVar, C5811n nVar2) {
        if (nVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) nVar2.f31094b.get("android:visibility:screenLocation");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return C5813p.m4586a(view, nVar2, iArr[0], iArr[1], this.f30892c.mo4794a(viewGroup, view), this.f30892c.mo4795b(viewGroup, view), translationX, translationY, f30889a, this);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo4660b(ViewGroup viewGroup, View view, C5811n nVar, C5811n nVar2) {
        if (nVar == null) {
            return null;
        }
        int[] iArr = (int[]) nVar.f31094b.get("android:visibility:screenLocation");
        return C5813p.m4586a(view, nVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f30892c.mo4794a(viewGroup, view), this.f30892c.mo4795b(viewGroup, view), f30890b, this);
    }
}
