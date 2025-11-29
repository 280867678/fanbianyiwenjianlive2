package android.support.p014d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.ViewCompat;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* renamed from: android.support.d.c */
/* loaded from: classes.dex */
public class ChangeBounds extends Transition {

    /* renamed from: h */
    private static final String[] f680h = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: i */
    private static final Property<Drawable, PointF> f681i = new Property<Drawable, PointF>(PointF.class, "boundsOrigin") { // from class: android.support.d.c.1

        /* renamed from: a */
        private Rect f691a = new Rect();

        /* renamed from: a */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f691a);
            this.f691a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f691a);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f691a);
            return new PointF(this.f691a.left, this.f691a.top);
        }
    };

    /* renamed from: j */
    private static final Property<C0081a, PointF> f682j = new Property<C0081a, PointF>(PointF.class, "topLeft") { // from class: android.support.d.c.3
        /* renamed from: a */
        public PointF get(C0081a aVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C0081a aVar, PointF pointF) {
            aVar.m25759a(pointF);
        }
    };

    /* renamed from: k */
    private static final Property<C0081a, PointF> f683k = new Property<C0081a, PointF>(PointF.class, "bottomRight") { // from class: android.support.d.c.4
        /* renamed from: a */
        public PointF get(C0081a aVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C0081a aVar, PointF pointF) {
            aVar.m25758b(pointF);
        }
    };

    /* renamed from: l */
    private static final Property<View, PointF> f684l = new Property<View, PointF>(PointF.class, "bottomRight") { // from class: android.support.d.c.5
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            ViewUtils.m25805a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    };

    /* renamed from: m */
    private static final Property<View, PointF> f685m = new Property<View, PointF>(PointF.class, "topLeft") { // from class: android.support.d.c.6
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            ViewUtils.m25805a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    };

    /* renamed from: n */
    private static final Property<View, PointF> f686n = new Property<View, PointF>(PointF.class, "position") { // from class: android.support.d.c.7
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            ViewUtils.m25805a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    };

    /* renamed from: r */
    private static RectEvaluator f687r = new RectEvaluator();

    /* renamed from: o */
    private int[] f688o = new int[2];

    /* renamed from: p */
    private boolean f689p = false;

    /* renamed from: q */
    private boolean f690q = false;

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public String[] mo25744a() {
        return f680h;
    }

    /* renamed from: d */
    private void m25773d(TransitionValues sVar) {
        View view = sVar.f807b;
        if (ViewCompat.m23651w(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            sVar.f806a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            sVar.f806a.put("android:changeBounds:parent", sVar.f807b.getParent());
            if (this.f690q) {
                sVar.f807b.getLocationInWindow(this.f688o);
                sVar.f806a.put("android:changeBounds:windowX", Integer.valueOf(this.f688o[0]));
                sVar.f806a.put("android:changeBounds:windowY", Integer.valueOf(this.f688o[1]));
            }
            if (this.f689p) {
                sVar.f806a.put("android:changeBounds:clip", ViewCompat.m23649y(view));
            }
        }
    }

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public void mo25691a(TransitionValues sVar) {
        m25773d(sVar);
    }

    @Override // android.support.p014d.Transition
    /* renamed from: b */
    public void mo25684b(TransitionValues sVar) {
        m25773d(sVar);
    }

    /* renamed from: a */
    private boolean m25774a(View view, View view2) {
        if (!this.f690q) {
            return true;
        }
        TransitionValues b = m25725b(view, true);
        return b == null ? view == view2 : view2 == b.f807b;
    }

    @Override // android.support.p014d.Transition
    /* renamed from: a */
    public Animator mo25730a(final ViewGroup viewGroup, TransitionValues sVar, TransitionValues sVar2) {
        int i;
        final View view;
        Animator animator;
        int i2;
        Rect rect;
        ObjectAnimator objectAnimator;
        if (sVar == null || sVar2 == null) {
            return null;
        }
        Map<String, Object> map = sVar.f806a;
        Map<String, Object> map2 = sVar2.f806a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        final View view2 = sVar2.f807b;
        if (m25774a(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) sVar.f806a.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) sVar2.f806a.get("android:changeBounds:bounds");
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
            Rect rect4 = (Rect) sVar.f806a.get("android:changeBounds:clip");
            final Rect rect5 = (Rect) sVar2.f806a.get("android:changeBounds:clip");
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
            if (!this.f689p) {
                view = view2;
                ViewUtils.m25805a(view, i3, i5, i7, i9);
                if (i == 2) {
                    if (i11 == i13 && i12 == i14) {
                        animator = ObjectAnimatorUtils.m25752a(view, f686n, m25715l().mo25710a(i3, i5, i4, i6));
                    } else {
                        final C0081a aVar = new C0081a(view);
                        ObjectAnimator a = ObjectAnimatorUtils.m25752a(aVar, f682j, m25715l().mo25710a(i3, i5, i4, i6));
                        ObjectAnimator a2 = ObjectAnimatorUtils.m25752a(aVar, f683k, m25715l().mo25710a(i7, i9, i8, i10));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(a, a2);
                        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: android.support.d.c.8
                            private C0081a mViewBounds;

                            {
                                this.mViewBounds = aVar;
                            }
                        });
                        animator = animatorSet;
                    }
                } else if (i3 == i4 && i5 == i6) {
                    animator = ObjectAnimatorUtils.m25752a(view, f684l, m25715l().mo25710a(i7, i9, i8, i10));
                } else {
                    animator = ObjectAnimatorUtils.m25752a(view, f685m, m25715l().mo25710a(i3, i5, i4, i6));
                }
            } else {
                view = view2;
                ViewUtils.m25805a(view, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
                ObjectAnimator a3 = (i3 == i4 && i5 == i6) ? null : ObjectAnimatorUtils.m25752a(view, f686n, m25715l().mo25710a(i3, i5, i4, i6));
                if (rect4 == null) {
                    i2 = 0;
                    rect = new Rect(0, 0, i11, i12);
                } else {
                    i2 = 0;
                    rect = rect4;
                }
                Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
                if (!rect.equals(rect6)) {
                    ViewCompat.m23693a(view, rect);
                    RectEvaluator kVar = f687r;
                    Object[] objArr = new Object[2];
                    objArr[i2] = rect;
                    objArr[1] = rect6;
                    objectAnimator = ObjectAnimator.ofObject(view, "clipBounds", kVar, objArr);
                    objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.support.d.c.9

                        /* renamed from: h */
                        private boolean f709h;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator2) {
                            this.f709h = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            if (!this.f709h) {
                                ViewCompat.m23693a(view, rect5);
                                ViewUtils.m25805a(view, i4, i6, i8, i10);
                            }
                        }
                    });
                } else {
                    objectAnimator = null;
                }
                animator = TransitionUtils.m25666a(a3, objectAnimator);
            }
            if (view.getParent() instanceof ViewGroup) {
                final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                ViewGroupUtils.m25657a(viewGroup4, true);
                mo25694a(new TransitionListenerAdapter() { // from class: android.support.d.c.10

                    /* renamed from: a */
                    boolean f692a = false;

                    @Override // android.support.p014d.TransitionListenerAdapter, android.support.p014d.Transition.AbstractC0095c
                    /* renamed from: a */
                    public void mo25668a(Transition mVar) {
                        if (!this.f692a) {
                            ViewGroupUtils.m25657a(viewGroup4, false);
                        }
                        mVar.mo25685b(this);
                    }

                    @Override // android.support.p014d.TransitionListenerAdapter, android.support.p014d.Transition.AbstractC0095c
                    /* renamed from: b */
                    public void mo25709b(Transition mVar) {
                        ViewGroupUtils.m25657a(viewGroup4, false);
                    }

                    @Override // android.support.p014d.TransitionListenerAdapter, android.support.p014d.Transition.AbstractC0095c
                    /* renamed from: c */
                    public void mo25708c(Transition mVar) {
                        ViewGroupUtils.m25657a(viewGroup4, true);
                    }
                });
            }
            return animator;
        }
        int intValue = ((Integer) sVar.f806a.get("android:changeBounds:windowX")).intValue();
        int intValue2 = ((Integer) sVar.f806a.get("android:changeBounds:windowY")).intValue();
        int intValue3 = ((Integer) sVar2.f806a.get("android:changeBounds:windowX")).intValue();
        int intValue4 = ((Integer) sVar2.f806a.get("android:changeBounds:windowY")).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.f688o);
        Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        final BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        final float c = ViewUtils.m25801c(view2);
        ViewUtils.m25807a(view2, 0.0f);
        ViewUtils.m25808a(viewGroup).mo25662a(bitmapDrawable);
        PathMotion l = m25715l();
        int[] iArr = this.f688o;
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, PropertyValuesHolderUtils.m25749a(f681i, l.mo25710a(intValue - iArr[0], intValue2 - iArr[1], intValue3 - iArr[0], intValue4 - iArr[1])));
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: android.support.d.c.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                ViewUtils.m25808a(viewGroup).mo25661b(bitmapDrawable);
                ViewUtils.m25807a(view2, c);
            }
        });
        return ofPropertyValuesHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ChangeBounds.java */
    /* renamed from: android.support.d.c$a */
    /* loaded from: classes.dex */
    public static class C0081a {

        /* renamed from: a */
        private int f710a;

        /* renamed from: b */
        private int f711b;

        /* renamed from: c */
        private int f712c;

        /* renamed from: d */
        private int f713d;

        /* renamed from: e */
        private View f714e;

        /* renamed from: f */
        private int f715f;

        /* renamed from: g */
        private int f716g;

        C0081a(View view) {
            this.f714e = view;
        }

        /* renamed from: a */
        void m25759a(PointF pointF) {
            this.f710a = Math.round(pointF.x);
            this.f711b = Math.round(pointF.y);
            this.f715f++;
            if (this.f715f == this.f716g) {
                m25760a();
            }
        }

        /* renamed from: b */
        void m25758b(PointF pointF) {
            this.f712c = Math.round(pointF.x);
            this.f713d = Math.round(pointF.y);
            this.f716g++;
            if (this.f715f == this.f716g) {
                m25760a();
            }
        }

        /* renamed from: a */
        private void m25760a() {
            ViewUtils.m25805a(this.f714e, this.f710a, this.f711b, this.f712c, this.f713d);
            this.f715f = 0;
            this.f716g = 0;
        }
    }
}
