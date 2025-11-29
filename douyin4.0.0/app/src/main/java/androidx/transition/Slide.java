package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class Slide extends Visibility {

    /* renamed from: r */
    private static final String f8629r = "android:slide:screenPosition";

    /* renamed from: s */
    private AbstractC1155a f8636s = f8635z;

    /* renamed from: t */
    private int f8637t = 80;

    /* renamed from: a */
    private static final TimeInterpolator f8627a = new DecelerateInterpolator();

    /* renamed from: b */
    private static final TimeInterpolator f8628b = new AccelerateInterpolator();

    /* renamed from: u */
    private static final AbstractC1155a f8630u = new AbstractC1156b() { // from class: androidx.transition.Slide.1
        @Override // androidx.transition.Slide.AbstractC1155a
        /* renamed from: a */
        public float mo35639a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: v */
    private static final AbstractC1155a f8631v = new AbstractC1156b() { // from class: androidx.transition.Slide.2
        @Override // androidx.transition.Slide.AbstractC1155a
        /* renamed from: a */
        public float mo35639a(ViewGroup viewGroup, View view) {
            boolean z = true;
            if (ViewCompat.m38953p(viewGroup) != 1) {
                z = false;
            }
            if (z) {
                return view.getTranslationX() + viewGroup.getWidth();
            }
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* renamed from: w */
    private static final AbstractC1155a f8632w = new AbstractC1157c() { // from class: androidx.transition.Slide.3
        @Override // androidx.transition.Slide.AbstractC1155a
        /* renamed from: b */
        public float mo35640b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };

    /* renamed from: x */
    private static final AbstractC1155a f8633x = new AbstractC1156b() { // from class: androidx.transition.Slide.4
        @Override // androidx.transition.Slide.AbstractC1155a
        /* renamed from: a */
        public float mo35639a(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: y */
    private static final AbstractC1155a f8634y = new AbstractC1156b() { // from class: androidx.transition.Slide.5
        @Override // androidx.transition.Slide.AbstractC1155a
        /* renamed from: a */
        public float mo35639a(ViewGroup viewGroup, View view) {
            boolean z = true;
            if (ViewCompat.m38953p(viewGroup) != 1) {
                z = false;
            }
            if (z) {
                return view.getTranslationX() - viewGroup.getWidth();
            }
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* renamed from: z */
    private static final AbstractC1155a f8635z = new AbstractC1157c() { // from class: androidx.transition.Slide.6
        @Override // androidx.transition.Slide.AbstractC1155a
        /* renamed from: b */
        public float mo35640b(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface GravityFlag {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Slide$a */
    /* loaded from: classes.dex */
    public interface AbstractC1155a {
        /* renamed from: a */
        float mo35639a(ViewGroup viewGroup, View view);

        /* renamed from: b */
        float mo35640b(ViewGroup viewGroup, View view);
    }

    /* renamed from: androidx.transition.Slide$b */
    /* loaded from: classes.dex */
    private static abstract class AbstractC1156b implements AbstractC1155a {
        private AbstractC1156b() {
        }

        @Override // androidx.transition.Slide.AbstractC1155a
        /* renamed from: b */
        public float mo35640b(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    /* renamed from: androidx.transition.Slide$c */
    /* loaded from: classes.dex */
    private static abstract class AbstractC1157c implements AbstractC1155a {
        private AbstractC1157c() {
        }

        @Override // androidx.transition.Slide.AbstractC1155a
        /* renamed from: a */
        public float mo35639a(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    public Slide() {
        m35643a(80);
    }

    public Slide(int i) {
        m35643a(i);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f8837h);
        int a = TypedArrayUtils.m39584a(obtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        obtainStyledAttributes.recycle();
        m35643a(a);
    }

    /* renamed from: e */
    private void m35641e(TransitionValues xVar) {
        int[] iArr = new int[2];
        xVar.f8886b.getLocationOnScreen(iArr);
        xVar.f8885a.put(f8629r, iArr);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: a */
    public void mo17225a(@NonNull TransitionValues xVar) {
        super.mo17225a(xVar);
        m35641e(xVar);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: b */
    public void mo17224b(@NonNull TransitionValues xVar) {
        super.mo17224b(xVar);
        m35641e(xVar);
    }

    /* renamed from: a */
    public void m35643a(int i) {
        if (i == 3) {
            this.f8636s = f8630u;
        } else if (i == 5) {
            this.f8636s = f8633x;
        } else if (i == 48) {
            this.f8636s = f8632w;
        } else if (i == 80) {
            this.f8636s = f8635z;
        } else if (i == 8388611) {
            this.f8636s = f8631v;
        } else if (i == 8388613) {
            this.f8636s = f8634y;
        } else {
            throw new IllegalArgumentException("Invalid slide direction");
        }
        this.f8637t = i;
        SidePropagation pVar = new SidePropagation();
        pVar.m35411a(i);
        mo35581a(pVar);
    }

    /* renamed from: b */
    public int m35642b() {
        return this.f8637t;
    }

    @Override // androidx.transition.Visibility
    /* renamed from: a */
    public Animator mo35539a(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) xVar2.f8885a.get(f8629r);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return TranslationAnimationCreator.m35375a(view, xVar2, iArr[0], iArr[1], this.f8636s.mo35639a(viewGroup, view), this.f8636s.mo35640b(viewGroup, view), translationX, translationY, f8627a);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo35536b(ViewGroup viewGroup, View view, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar == null) {
            return null;
        }
        int[] iArr = (int[]) xVar.f8885a.get(f8629r);
        return TranslationAnimationCreator.m35375a(view, xVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f8636s.mo35639a(viewGroup, view), this.f8636s.mo35640b(viewGroup, view), f8628b);
    }
}
