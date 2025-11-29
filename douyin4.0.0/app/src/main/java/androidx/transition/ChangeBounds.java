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
    private boolean f8533A;

    /* renamed from: y */
    private int[] f8534y;

    /* renamed from: z */
    private boolean f8535z;

    /* renamed from: a */
    private static final String f8521a = "android:changeBounds:bounds";

    /* renamed from: b */
    private static final String f8522b = "android:changeBounds:clip";

    /* renamed from: o */
    private static final String f8523o = "android:changeBounds:parent";

    /* renamed from: p */
    private static final String f8524p = "android:changeBounds:windowX";

    /* renamed from: q */
    private static final String f8525q = "android:changeBounds:windowY";

    /* renamed from: r */
    private static final String[] f8526r = {f8521a, f8522b, f8523o, f8524p, f8525q};

    /* renamed from: s */
    private static final Property<Drawable, PointF> f8527s = new Property<Drawable, PointF>(PointF.class, "boundsOrigin") { // from class: androidx.transition.ChangeBounds.1

        /* renamed from: a */
        private Rect f8536a = new Rect();

        /* renamed from: a */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f8536a);
            this.f8536a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f8536a);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f8536a);
            return new PointF(this.f8536a.left, this.f8536a.top);
        }
    };

    /* renamed from: t */
    private static final Property<C1132a, PointF> f8528t = new Property<C1132a, PointF>(PointF.class, "topLeft") { // from class: androidx.transition.ChangeBounds.3
        /* renamed from: a */
        public PointF get(C1132a aVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C1132a aVar, PointF pointF) {
            aVar.m35686a(pointF);
        }
    };

    /* renamed from: u */
    private static final Property<C1132a, PointF> f8529u = new Property<C1132a, PointF>(PointF.class, "bottomRight") { // from class: androidx.transition.ChangeBounds.4
        /* renamed from: a */
        public PointF get(C1132a aVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C1132a aVar, PointF pointF) {
            aVar.m35685b(pointF);
        }
    };

    /* renamed from: v */
    private static final Property<View, PointF> f8530v = new Property<View, PointF>(PointF.class, "bottomRight") { // from class: androidx.transition.ChangeBounds.5
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            C1175aj.m35495a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    };

    /* renamed from: w */
    private static final Property<View, PointF> f8531w = new Property<View, PointF>(PointF.class, "topLeft") { // from class: androidx.transition.ChangeBounds.6
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            C1175aj.m35495a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    };

    /* renamed from: x */
    private static final Property<View, PointF> f8532x = new Property<View, PointF>(PointF.class, "position") { // from class: androidx.transition.ChangeBounds.7
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            C1175aj.m35495a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    };

    /* renamed from: B */
    private static RectEvaluator f8520B = new RectEvaluator();

    public ChangeBounds() {
        this.f8534y = new int[2];
        this.f8535z = false;
        this.f8533A = false;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8534y = new int[2];
        this.f8535z = false;
        this.f8533A = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f8833d);
        boolean a = TypedArrayUtils.m39583a(obtainStyledAttributes, (XmlPullParser) ((XmlResourceParser) attributeSet), "resizeClip", 0, false);
        obtainStyledAttributes.recycle();
        m35702a(a);
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public String[] mo35540a() {
        return f8526r;
    }

    /* renamed from: a */
    public void m35702a(boolean z) {
        this.f8535z = z;
    }

    /* renamed from: b */
    public boolean m35701b() {
        return this.f8535z;
    }

    /* renamed from: d */
    private void m35700d(TransitionValues xVar) {
        View view = xVar.f8886b;
        if (ViewCompat.m39035ag(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            xVar.f8885a.put(f8521a, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            xVar.f8885a.put(f8523o, xVar.f8886b.getParent());
            if (this.f8533A) {
                xVar.f8886b.getLocationInWindow(this.f8534y);
                xVar.f8885a.put(f8524p, Integer.valueOf(this.f8534y[0]));
                xVar.f8885a.put(f8525q, Integer.valueOf(this.f8534y[1]));
            }
            if (this.f8535z) {
                xVar.f8885a.put(f8522b, ViewCompat.m39032aj(view));
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo17225a(@NonNull TransitionValues xVar) {
        m35700d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo17224b(@NonNull TransitionValues xVar) {
        m35700d(xVar);
    }

    /* renamed from: a */
    private boolean m35703a(View view, View view2) {
        if (!this.f8533A) {
            return true;
        }
        TransitionValues d = m35611d(view, true);
        return d == null ? view == view2 : view2 == d.f8886b;
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo17226a(@NonNull final ViewGroup viewGroup, @Nullable TransitionValues xVar, @Nullable TransitionValues xVar2) {
        int i;
        final View view;
        Animator animator;
        int i2;
        Rect rect;
        ObjectAnimator objectAnimator;
        if (xVar == null || xVar2 == null) {
            return null;
        }
        Map<String, Object> map = xVar.f8885a;
        Map<String, Object> map2 = xVar2.f8885a;
        ViewGroup viewGroup2 = (ViewGroup) map.get(f8523o);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(f8523o);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        final View view2 = xVar2.f8886b;
        if (m35703a(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) xVar.f8885a.get(f8521a);
            Rect rect3 = (Rect) xVar2.f8885a.get(f8521a);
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
            Rect rect4 = (Rect) xVar.f8885a.get(f8522b);
            final Rect rect5 = (Rect) xVar2.f8885a.get(f8522b);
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
            if (!this.f8535z) {
                view = view2;
                C1175aj.m35495a(view, i3, i5, i7, i9);
                if (i == 2) {
                    if (i11 == i13 && i12 == i14) {
                        animator = ObjectAnimatorUtils.m35426a(view, f8532x, m35600o().mo35595a(i3, i5, i4, i6));
                    } else {
                        final C1132a aVar = new C1132a(view);
                        ObjectAnimator a = ObjectAnimatorUtils.m35426a(aVar, f8528t, m35600o().mo35595a(i3, i5, i4, i6));
                        ObjectAnimator a2 = ObjectAnimatorUtils.m35426a(aVar, f8529u, m35600o().mo35595a(i7, i9, i8, i10));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(a, a2);
                        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.8
                            private C1132a mViewBounds;

                            {
                                this.mViewBounds = aVar;
                            }
                        });
                        animator = animatorSet;
                    }
                } else if (i3 == i4 && i5 == i6) {
                    animator = ObjectAnimatorUtils.m35426a(view, f8530v, m35600o().mo35595a(i7, i9, i8, i10));
                } else {
                    animator = ObjectAnimatorUtils.m35426a(view, f8531w, m35600o().mo35595a(i3, i5, i4, i6));
                }
            } else {
                view = view2;
                C1175aj.m35495a(view, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
                ObjectAnimator a3 = (i3 == i4 && i5 == i6) ? null : ObjectAnimatorUtils.m35426a(view, f8532x, m35600o().mo35595a(i3, i5, i4, i6));
                if (rect4 == null) {
                    i2 = 0;
                    rect = new Rect(0, 0, i11, i12);
                } else {
                    i2 = 0;
                    rect = rect4;
                }
                Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
                if (!rect.equals(rect6)) {
                    ViewCompat.m39068a(view, rect);
                    RectEvaluator nVar = f8520B;
                    Object[] objArr = new Object[2];
                    objArr[i2] = rect;
                    objArr[1] = rect6;
                    objectAnimator = ObjectAnimator.ofObject(view, "clipBounds", nVar, objArr);
                    objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.9

                        /* renamed from: h */
                        private boolean f8554h;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator2) {
                            this.f8554h = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            if (!this.f8554h) {
                                ViewCompat.m39068a(view, rect5);
                                C1175aj.m35495a(view, i4, i6, i8, i10);
                            }
                        }
                    });
                } else {
                    objectAnimator = null;
                }
                animator = TransitionUtils.m35379a(a3, objectAnimator);
            }
            if (view.getParent() instanceof ViewGroup) {
                final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                C1171ad.m35520a(viewGroup4, true);
                mo35583a(new TransitionListenerAdapter() { // from class: androidx.transition.ChangeBounds.10

                    /* renamed from: a */
                    boolean f8537a = false;

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
                    /* renamed from: a */
                    public void mo35400a(@NonNull Transition transition) {
                        C1171ad.m35520a(viewGroup4, false);
                        this.f8537a = true;
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
                    /* renamed from: b */
                    public void mo6274b(@NonNull Transition transition) {
                        if (!this.f8537a) {
                            C1171ad.m35520a(viewGroup4, false);
                        }
                        transition.mo35571b(this);
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
                    /* renamed from: c */
                    public void mo35399c(@NonNull Transition transition) {
                        C1171ad.m35520a(viewGroup4, false);
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
                    /* renamed from: d */
                    public void mo35398d(@NonNull Transition transition) {
                        C1171ad.m35520a(viewGroup4, true);
                    }
                });
            }
            return animator;
        }
        int intValue = ((Integer) xVar.f8885a.get(f8524p)).intValue();
        int intValue2 = ((Integer) xVar.f8885a.get(f8525q)).intValue();
        int intValue3 = ((Integer) xVar2.f8885a.get(f8524p)).intValue();
        int intValue4 = ((Integer) xVar2.f8885a.get(f8525q)).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.f8534y);
        Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        final BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        final float c = C1175aj.m35491c(view2);
        C1175aj.m35497a(view2, 0.0f);
        C1175aj.m35498a(viewGroup).mo35501a(bitmapDrawable);
        PathMotion o = m35600o();
        int[] iArr = this.f8534y;
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, PropertyValuesHolderUtils.m35423a(f8527s, o.mo35595a(intValue - iArr[0], intValue2 - iArr[1], intValue3 - iArr[0], intValue4 - iArr[1])));
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                C1175aj.m35498a(viewGroup).mo35500b(bitmapDrawable);
                C1175aj.m35497a(view2, c);
            }
        });
        return ofPropertyValuesHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.ChangeBounds$a */
    /* loaded from: classes.dex */
    public static class C1132a {

        /* renamed from: a */
        private int f8555a;

        /* renamed from: b */
        private int f8556b;

        /* renamed from: c */
        private int f8557c;

        /* renamed from: d */
        private int f8558d;

        /* renamed from: e */
        private View f8559e;

        /* renamed from: f */
        private int f8560f;

        /* renamed from: g */
        private int f8561g;

        C1132a(View view) {
            this.f8559e = view;
        }

        /* renamed from: a */
        void m35686a(PointF pointF) {
            this.f8555a = Math.round(pointF.x);
            this.f8556b = Math.round(pointF.y);
            this.f8560f++;
            if (this.f8560f == this.f8561g) {
                m35687a();
            }
        }

        /* renamed from: b */
        void m35685b(PointF pointF) {
            this.f8557c = Math.round(pointF.x);
            this.f8558d = Math.round(pointF.y);
            this.f8561g++;
            if (this.f8560f == this.f8561g) {
                m35687a();
            }
        }

        /* renamed from: a */
        private void m35687a() {
            C1175aj.m35495a(this.f8559e, this.f8555a, this.f8556b, this.f8557c, this.f8558d);
            this.f8560f = 0;
            this.f8561g = 0;
        }
    }
}
