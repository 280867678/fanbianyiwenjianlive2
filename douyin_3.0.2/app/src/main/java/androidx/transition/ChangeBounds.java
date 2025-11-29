package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ChangeBounds extends Transition {

    /* renamed from: A */
    private boolean f7147A;

    /* renamed from: y */
    private int[] f7148y;

    /* renamed from: z */
    private boolean f7149z;

    /* renamed from: a */
    private static final String f7135a = "android:changeBounds:bounds";

    /* renamed from: b */
    private static final String f7136b = "android:changeBounds:clip";

    /* renamed from: o */
    private static final String f7137o = "android:changeBounds:parent";

    /* renamed from: p */
    private static final String f7138p = "android:changeBounds:windowX";

    /* renamed from: q */
    private static final String f7139q = "android:changeBounds:windowY";

    /* renamed from: r */
    private static final String[] f7140r = {f7135a, f7136b, f7137o, f7138p, f7139q};

    /* renamed from: s */
    private static final Property<Drawable, PointF> f7141s = new Property<Drawable, PointF>(PointF.class, "boundsOrigin") { // from class: androidx.transition.ChangeBounds.1

        /* renamed from: a */
        private Rect f7150a = new Rect();

        /* renamed from: a */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f7150a);
            this.f7150a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f7150a);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f7150a);
            return new PointF(this.f7150a.left, this.f7150a.top);
        }
    };

    /* renamed from: t */
    private static final Property<C0971a, PointF> f7142t = new Property<C0971a, PointF>(PointF.class, "topLeft") { // from class: androidx.transition.ChangeBounds.3
        /* renamed from: a */
        public PointF get(C0971a aVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C0971a aVar, PointF pointF) {
            aVar.m31700a(pointF);
        }
    };

    /* renamed from: u */
    private static final Property<C0971a, PointF> f7143u = new Property<C0971a, PointF>(PointF.class, "bottomRight") { // from class: androidx.transition.ChangeBounds.4
        /* renamed from: a */
        public PointF get(C0971a aVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C0971a aVar, PointF pointF) {
            aVar.m31699b(pointF);
        }
    };

    /* renamed from: v */
    private static final Property<View, PointF> f7144v = new Property<View, PointF>(PointF.class, "bottomRight") { // from class: androidx.transition.ChangeBounds.5
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            C1014aj.m31509a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    };

    /* renamed from: w */
    private static final Property<View, PointF> f7145w = new Property<View, PointF>(PointF.class, "topLeft") { // from class: androidx.transition.ChangeBounds.6
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            C1014aj.m31509a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    };

    /* renamed from: x */
    private static final Property<View, PointF> f7146x = new Property<View, PointF>(PointF.class, "position") { // from class: androidx.transition.ChangeBounds.7
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            C1014aj.m31509a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    };

    /* renamed from: B */
    private static RectEvaluator f7134B = new RectEvaluator();

    public ChangeBounds() {
        this.f7148y = new int[2];
        this.f7149z = false;
        this.f7147A = false;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7148y = new int[2];
        this.f7149z = false;
        this.f7147A = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f7447d);
        boolean a = TypedArrayUtils.m35793a(obtainStyledAttributes, (XmlPullParser) ((XmlResourceParser) attributeSet), "resizeClip", 0, false);
        obtainStyledAttributes.recycle();
        m31716a(a);
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public String[] mo31554a() {
        return f7140r;
    }

    /* renamed from: a */
    public void m31716a(boolean z) {
        this.f7149z = z;
    }

    /* renamed from: b */
    public boolean m31715b() {
        return this.f7149z;
    }

    /* renamed from: d */
    private void m31714d(TransitionValues xVar) {
        View view = xVar.f7500b;
        if (ViewCompat.m35274ae(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            xVar.f7499a.put(f7135a, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            xVar.f7499a.put(f7137o, xVar.f7500b.getParent());
            if (this.f7147A) {
                xVar.f7500b.getLocationInWindow(this.f7148y);
                xVar.f7499a.put(f7138p, Integer.valueOf(this.f7148y[0]));
                xVar.f7499a.put(f7139q, Integer.valueOf(this.f7148y[1]));
            }
            if (this.f7149z) {
                xVar.f7499a.put(f7136b, ViewCompat.m35271ah(view));
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(@NonNull TransitionValues xVar) {
        m31714d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo14639b(@NonNull TransitionValues xVar) {
        m31714d(xVar);
    }

    /* renamed from: a */
    private boolean m31717a(View view, View view2) {
        if (!this.f7147A) {
            return true;
        }
        TransitionValues d = m31625d(view, true);
        return d == null ? view == view2 : view2 == d.f7500b;
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo14641a(@NonNull final ViewGroup viewGroup, @Nullable TransitionValues xVar, @Nullable TransitionValues xVar2) {
        int i;
        final View view;
        Animator animator;
        int i2;
        Rect rect;
        ObjectAnimator objectAnimator;
        if (xVar == null || xVar2 == null) {
            return null;
        }
        Map<String, Object> map = xVar.f7499a;
        Map<String, Object> map2 = xVar2.f7499a;
        ViewGroup viewGroup2 = (ViewGroup) map.get(f7137o);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(f7137o);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        final View view2 = xVar2.f7500b;
        if (m31717a(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) xVar.f7499a.get(f7135a);
            Rect rect3 = (Rect) xVar2.f7499a.get(f7135a);
            int i3 = rect2.left;
            final int i4 = rect3.left;
            int i5 = rect2.top;
            final int i6 = rect3.top;
            int i7 = rect2.right;
            final int i8 = rect3.right;
            int i9 = rect2.bottom;
            final int i10 = rect3.bottom;
            int i11 = i7 - i3;
            int i12 = i9 - i5;
            int i13 = i8 - i4;
            int i14 = i10 - i6;
            Rect rect4 = (Rect) xVar.f7499a.get(f7136b);
            final Rect rect5 = (Rect) xVar2.f7499a.get(f7136b);
            if ((i11 == 0 || i12 == 0) && (i13 == 0 || i14 == 0)) {
                i = 0;
            } else {
                i = (i3 == i4 && i5 == i6) ? 0 : 1;
                if (!(i7 == i8 && i9 == i10)) {
                    i++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i++;
            }
            if (i <= 0) {
                return null;
            }
            if (!this.f7149z) {
                view = view2;
                C1014aj.m31509a(view, i3, i5, i7, i9);
                if (i == 2) {
                    if (i11 == i13 && i12 == i14) {
                        animator = ObjectAnimatorUtils.m31440a(view, f7146x, m31614o().mo31609a(i3, i5, i4, i6));
                    } else {
                        final C0971a aVar = new C0971a(view);
                        ObjectAnimator a = ObjectAnimatorUtils.m31440a(aVar, f7142t, m31614o().mo31609a(i3, i5, i4, i6));
                        ObjectAnimator a2 = ObjectAnimatorUtils.m31440a(aVar, f7143u, m31614o().mo31609a(i7, i9, i8, i10));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(a, a2);
                        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.8
                            private C0971a mViewBounds;

                            {
                                this.mViewBounds = aVar;
                            }
                        });
                        animator = animatorSet;
                    }
                } else if (i3 == i4 && i5 == i6) {
                    animator = ObjectAnimatorUtils.m31440a(view, f7144v, m31614o().mo31609a(i7, i9, i8, i10));
                } else {
                    animator = ObjectAnimatorUtils.m31440a(view, f7145w, m31614o().mo31609a(i3, i5, i4, i6));
                }
            } else {
                view = view2;
                C1014aj.m31509a(view, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
                ObjectAnimator a3 = (i3 == i4 && i5 == i6) ? null : ObjectAnimatorUtils.m31440a(view, f7146x, m31614o().mo31609a(i3, i5, i4, i6));
                if (rect4 == null) {
                    i2 = 0;
                    rect = new Rect(0, 0, i11, i12);
                } else {
                    i2 = 0;
                    rect = rect4;
                }
                Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
                if (!rect.equals(rect6)) {
                    ViewCompat.m35301a(view, rect);
                    RectEvaluator nVar = f7134B;
                    Object[] objArr = new Object[2];
                    objArr[i2] = rect;
                    objArr[1] = rect6;
                    objectAnimator = ObjectAnimator.ofObject(view, "clipBounds", nVar, objArr);
                    objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.9

                        /* renamed from: h */
                        private boolean f7168h;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator2) {
                            this.f7168h = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            if (!this.f7168h) {
                                ViewCompat.m35301a(view, rect5);
                                C1014aj.m31509a(view, i4, i6, i8, i10);
                            }
                        }
                    });
                } else {
                    objectAnimator = null;
                }
                animator = TransitionUtils.m31393a(a3, objectAnimator);
            }
            if (view.getParent() instanceof ViewGroup) {
                final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                C1010ad.m31534a(viewGroup4, true);
                mo31597a(new TransitionListenerAdapter() { // from class: androidx.transition.ChangeBounds.10

                    /* renamed from: a */
                    boolean f7151a = false;

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
                    /* renamed from: a */
                    public void mo31414a(@NonNull Transition transition) {
                        C1010ad.m31534a(viewGroup4, false);
                        this.f7151a = true;
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
                    /* renamed from: b */
                    public void mo10581b(@NonNull Transition transition) {
                        if (!this.f7151a) {
                            C1010ad.m31534a(viewGroup4, false);
                        }
                        transition.mo31585b(this);
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
                    /* renamed from: c */
                    public void mo31413c(@NonNull Transition transition) {
                        C1010ad.m31534a(viewGroup4, false);
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
                    /* renamed from: d */
                    public void mo31412d(@NonNull Transition transition) {
                        C1010ad.m31534a(viewGroup4, true);
                    }
                });
            }
            return animator;
        }
        int intValue = ((Integer) xVar.f7499a.get(f7138p)).intValue();
        int intValue2 = ((Integer) xVar.f7499a.get(f7139q)).intValue();
        int intValue3 = ((Integer) xVar2.f7499a.get(f7138p)).intValue();
        int intValue4 = ((Integer) xVar2.f7499a.get(f7139q)).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.f7148y);
        Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        final BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        final float c = C1014aj.m31505c(view2);
        C1014aj.m31511a(view2, 0.0f);
        C1014aj.m31512a(viewGroup).mo31515a(bitmapDrawable);
        PathMotion o = m31614o();
        int[] iArr = this.f7148y;
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, PropertyValuesHolderUtils.m31437a(f7141s, o.mo31609a(intValue - iArr[0], intValue2 - iArr[1], intValue3 - iArr[0], intValue4 - iArr[1])));
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                C1014aj.m31512a(viewGroup).mo31514b(bitmapDrawable);
                C1014aj.m31511a(view2, c);
            }
        });
        return ofPropertyValuesHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.ChangeBounds$a */
    /* loaded from: classes.dex */
    public static class C0971a {

        /* renamed from: a */
        private int f7169a;

        /* renamed from: b */
        private int f7170b;

        /* renamed from: c */
        private int f7171c;

        /* renamed from: d */
        private int f7172d;

        /* renamed from: e */
        private View f7173e;

        /* renamed from: f */
        private int f7174f;

        /* renamed from: g */
        private int f7175g;

        C0971a(View view) {
            this.f7173e = view;
        }

        /* renamed from: a */
        void m31700a(PointF pointF) {
            this.f7169a = Math.round(pointF.x);
            this.f7170b = Math.round(pointF.y);
            this.f7174f++;
            if (this.f7174f == this.f7175g) {
                m31701a();
            }
        }

        /* renamed from: b */
        void m31699b(PointF pointF) {
            this.f7171c = Math.round(pointF.x);
            this.f7172d = Math.round(pointF.y);
            this.f7175g++;
            if (this.f7174f == this.f7175g) {
                m31701a();
            }
        }

        /* renamed from: a */
        private void m31701a() {
            C1014aj.m31509a(this.f7173e, this.f7169a, this.f7170b, this.f7171c, this.f7172d);
            this.f7174f = 0;
            this.f7175g = 0;
        }
    }
}
