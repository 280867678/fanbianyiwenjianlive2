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
import com.transitionseverywhere.utils.C15927n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@TargetApi(14)
/* loaded from: classes5.dex */
public class Slide extends Visibility {

    /* renamed from: a */
    protected static final TimeInterpolator f49193a = new DecelerateInterpolator();

    /* renamed from: b */
    protected static final TimeInterpolator f49194b = new AccelerateInterpolator();

    /* renamed from: P */
    private static final AbstractC15847a f49187P = new AbstractC15848b() { // from class: com.transitionseverywhere.Slide.1
        @Override // com.transitionseverywhere.Slide.AbstractC15847a
        /* renamed from: a */
        public float mo25111a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: Q */
    private static final AbstractC15847a f49188Q = new AbstractC15848b() { // from class: com.transitionseverywhere.Slide.2
        @Override // com.transitionseverywhere.Slide.AbstractC15847a
        /* renamed from: a */
        public float mo25111a(ViewGroup viewGroup, View view) {
            if (C15927n.m24796g(viewGroup)) {
                return view.getTranslationX() + viewGroup.getWidth();
            }
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: R */
    private static final AbstractC15847a f49189R = new AbstractC15849c() { // from class: com.transitionseverywhere.Slide.3
        @Override // com.transitionseverywhere.Slide.AbstractC15847a
        /* renamed from: b */
        public float mo25112b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };

    /* renamed from: S */
    private static final AbstractC15847a f49190S = new AbstractC15848b() { // from class: com.transitionseverywhere.Slide.4
        @Override // com.transitionseverywhere.Slide.AbstractC15847a
        /* renamed from: a */
        public float mo25111a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: T */
    private static final AbstractC15847a f49191T = new AbstractC15848b() { // from class: com.transitionseverywhere.Slide.5
        @Override // com.transitionseverywhere.Slide.AbstractC15847a
        /* renamed from: a */
        public float mo25111a(ViewGroup viewGroup, View view) {
            if (C15927n.m24796g(viewGroup)) {
                return view.getTranslationX() - viewGroup.getWidth();
            }
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: U */
    private static final AbstractC15847a f49192U = new AbstractC15849c() { // from class: com.transitionseverywhere.Slide.6
        @Override // com.transitionseverywhere.Slide.AbstractC15847a
        /* renamed from: b */
        public float mo25112b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    /* renamed from: c */
    protected AbstractC15847a f49196c = f49192U;

    /* renamed from: O */
    private int f49195O = 80;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.transitionseverywhere.Slide$a */
    /* loaded from: classes5.dex */
    public interface AbstractC15847a {
        /* renamed from: a */
        float mo25111a(ViewGroup viewGroup, View view);

        /* renamed from: b */
        float mo25112b(ViewGroup viewGroup, View view);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.transitionseverywhere.Slide$d */
    /* loaded from: classes3.dex */
    public @interface AbstractC15850d {
    }

    /* renamed from: com.transitionseverywhere.Slide$b */
    /* loaded from: classes5.dex */
    protected static abstract class AbstractC15848b implements AbstractC15847a {
        protected AbstractC15848b() {
        }

        @Override // com.transitionseverywhere.Slide.AbstractC15847a
        /* renamed from: b */
        public float mo25112b(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    /* renamed from: com.transitionseverywhere.Slide$c */
    /* loaded from: classes5.dex */
    protected static abstract class AbstractC15849c implements AbstractC15847a {
        protected AbstractC15849c() {
        }

        @Override // com.transitionseverywhere.Slide.AbstractC15847a
        /* renamed from: a */
        public float mo25111a(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    public Slide() {
        m25114a(80);
    }

    public Slide(int i) {
        m25114a(i);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C15837R.styleable.Slide);
        int i = obtainStyledAttributes.getInt(C15837R.styleable.Slide_slideEdge, 80);
        obtainStyledAttributes.recycle();
        m25114a(i);
    }

    @SuppressLint({"RtlHardcoded"})
    /* renamed from: a */
    public void m25114a(int i) {
        if (i == 3) {
            this.f49196c = f49187P;
        } else if (i == 5) {
            this.f49196c = f49190S;
        } else if (i == 48) {
            this.f49196c = f49189R;
        } else if (i == 80) {
            this.f49196c = f49192U;
        } else if (i == 8388611) {
            this.f49196c = f49188Q;
        } else if (i == 8388613) {
            this.f49196c = f49191T;
        } else {
            throw new IllegalArgumentException("Invalid slide direction");
        }
        this.f49195O = i;
        C15884i iVar = new C15884i();
        iVar.m24944a(i);
        mo25052a(iVar);
    }

    /* renamed from: b */
    public int m25113b() {
        return this.f49195O;
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo24979a(ViewGroup viewGroup, View view, C15891n nVar, C15891n nVar2) {
        if (nVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) nVar2.f49398b.get("android:visibility:screenLocation");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return C15893p.m24904a(view, nVar2, iArr[0], iArr[1], this.f49196c.mo25111a(viewGroup, view), this.f49196c.mo25112b(viewGroup, view), translationX, translationY, f49193a, this);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo24978b(ViewGroup viewGroup, View view, C15891n nVar, C15891n nVar2) {
        if (nVar == null) {
            return null;
        }
        int[] iArr = (int[]) nVar.f49398b.get("android:visibility:screenLocation");
        return C15893p.m24904a(view, nVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f49196c.mo25111a(viewGroup, view), this.f49196c.mo25112b(viewGroup, view), f49194b, this);
    }
}
