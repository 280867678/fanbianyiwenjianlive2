package android.support.transition;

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
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.Map;

/* loaded from: classes3.dex */
public class ChangeBounds extends Transition {

    /* renamed from: x */
    private int[] f2365x;

    /* renamed from: y */
    private boolean f2366y;

    /* renamed from: z */
    private boolean f2367z;

    /* renamed from: a */
    private static final String f2353a = "android:changeBounds:bounds";

    /* renamed from: b */
    private static final String f2354b = "android:changeBounds:clip";

    /* renamed from: n */
    private static final String f2355n = "android:changeBounds:parent";

    /* renamed from: o */
    private static final String f2356o = "android:changeBounds:windowX";

    /* renamed from: p */
    private static final String f2357p = "android:changeBounds:windowY";

    /* renamed from: q */
    private static final String[] f2358q = {f2353a, f2354b, f2355n, f2356o, f2357p};

    /* renamed from: r */
    private static final Property<Drawable, PointF> f2359r = new Property<Drawable, PointF>(PointF.class, "boundsOrigin") { // from class: android.support.transition.ChangeBounds.1

        /* renamed from: a */
        private Rect f2368a = new Rect();

        /* renamed from: a */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f2368a);
            this.f2368a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f2368a);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f2368a);
            return new PointF(this.f2368a.left, this.f2368a.top);
        }
    };

    /* renamed from: s */
    private static final Property<C0549a, PointF> f2360s = new Property<C0549a, PointF>(PointF.class, "topLeft") { // from class: android.support.transition.ChangeBounds.3
        /* renamed from: a */
        public PointF get(C0549a aVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C0549a aVar, PointF pointF) {
            aVar.m70852a(pointF);
        }
    };

    /* renamed from: t */
    private static final Property<C0549a, PointF> f2361t = new Property<C0549a, PointF>(PointF.class, "bottomRight") { // from class: android.support.transition.ChangeBounds.4
        /* renamed from: a */
        public PointF get(C0549a aVar) {
            return null;
        }

        /* renamed from: a */
        public void set(C0549a aVar, PointF pointF) {
            aVar.m70851b(pointF);
        }
    };

    /* renamed from: u */
    private static final Property<View, PointF> f2362u = new Property<View, PointF>(PointF.class, "bottomRight") { // from class: android.support.transition.ChangeBounds.5
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            C0633at.m70609a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    };

    /* renamed from: v */
    private static final Property<View, PointF> f2363v = new Property<View, PointF>(PointF.class, "topLeft") { // from class: android.support.transition.ChangeBounds.6
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            C0633at.m70609a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    };

    /* renamed from: w */
    private static final Property<View, PointF> f2364w = new Property<View, PointF>(PointF.class, C16398a.f51281O) { // from class: android.support.transition.ChangeBounds.7
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            C0633at.m70609a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    };

    /* renamed from: A */
    private static C0674y f2352A = new C0674y();

    public ChangeBounds() {
        this.f2365x = new int[2];
        this.f2366y = false;
        this.f2367z = false;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2365x = new int[2];
        this.f2366y = false;
        this.f2367z = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0598ab.f2593d);
        boolean namedBoolean = TypedArrayUtils.getNamedBoolean(obtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        obtainStyledAttributes.recycle();
        m70868a(namedBoolean);
    }

    @Override // android.support.transition.Transition
    @AbstractC0209ag
    /* renamed from: a */
    public String[] mo70681a() {
        return f2358q;
    }

    /* renamed from: a */
    public void m70868a(boolean z) {
        this.f2366y = z;
    }

    /* renamed from: b */
    public boolean m70867b() {
        return this.f2366y;
    }

    /* renamed from: d */
    private void m70866d(C0618ah ahVar) {
        View view = ahVar.f2643b;
        if (ViewCompat.isLaidOut(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            ahVar.f2642a.put(f2353a, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            ahVar.f2642a.put(f2355n, ahVar.f2643b.getParent());
            if (this.f2367z) {
                ahVar.f2643b.getLocationInWindow(this.f2365x);
                ahVar.f2642a.put(f2356o, Integer.valueOf(this.f2365x[0]));
                ahVar.f2642a.put(f2357p, Integer.valueOf(this.f2365x[1]));
            }
            if (this.f2366y) {
                ahVar.f2642a.put(f2354b, ViewCompat.getClipBounds(view));
            }
        }
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(@AbstractC0208af C0618ah ahVar) {
        m70866d(ahVar);
    }

    @Override // android.support.transition.Transition
    /* renamed from: b */
    public void mo70675b(@AbstractC0208af C0618ah ahVar) {
        m70866d(ahVar);
    }

    /* renamed from: a */
    private boolean m70869a(View view, View view2) {
        if (!this.f2367z) {
            return true;
        }
        C0618ah d = m70769d(view, true);
        if (d == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == d.f2643b) {
            return true;
        }
        return false;
    }

    @Override // android.support.transition.Transition
    @AbstractC0209ag
    /* renamed from: a */
    public Animator mo70677a(@AbstractC0208af final ViewGroup viewGroup, @AbstractC0209ag C0618ah ahVar, @AbstractC0209ag C0618ah ahVar2) {
        int i;
        final View view;
        Animator animator;
        int i2;
        Rect rect;
        ObjectAnimator objectAnimator;
        if (ahVar == null || ahVar2 == null) {
            return null;
        }
        Map<String, Object> map = ahVar.f2642a;
        Map<String, Object> map2 = ahVar2.f2642a;
        ViewGroup viewGroup2 = (ViewGroup) map.get(f2355n);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(f2355n);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        final View view2 = ahVar2.f2643b;
        if (m70869a(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) ahVar.f2642a.get(f2353a);
            Rect rect3 = (Rect) ahVar2.f2642a.get(f2353a);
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
            Rect rect4 = (Rect) ahVar.f2642a.get(f2354b);
            final Rect rect5 = (Rect) ahVar2.f2642a.get(f2354b);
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
            if (!this.f2366y) {
                view = view2;
                C0633at.m70609a(view, i3, i5, i7, i9);
                if (i == 2) {
                    if (i11 == i13 && i12 == i14) {
                        animator = C0665o.m70548a(view, f2364w, m70758o().mo70753a(i3, i5, i4, i6));
                    } else {
                        final C0549a aVar = new C0549a(view);
                        ObjectAnimator a = C0665o.m70548a(aVar, f2360s, m70758o().mo70753a(i3, i5, i4, i6));
                        ObjectAnimator a2 = C0665o.m70548a(aVar, f2361t, m70758o().mo70753a(i7, i9, i8, i10));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(a, a2);
                        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.ChangeBounds.8
                            private C0549a mViewBounds;

                            {
                                this.mViewBounds = aVar;
                            }
                        });
                        animator = animatorSet;
                    }
                } else if (i3 == i4 && i5 == i6) {
                    animator = C0665o.m70548a(view, f2362u, m70758o().mo70753a(i7, i9, i8, i10));
                } else {
                    animator = C0665o.m70548a(view, f2363v, m70758o().mo70753a(i3, i5, i4, i6));
                }
            } else {
                view = view2;
                C0633at.m70609a(view, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
                ObjectAnimator a3 = (i3 == i4 && i5 == i6) ? null : C0665o.m70548a(view, f2364w, m70758o().mo70753a(i3, i5, i4, i6));
                if (rect4 == null) {
                    i2 = 0;
                    rect = new Rect(0, 0, i11, i12);
                } else {
                    i2 = 0;
                    rect = rect4;
                }
                Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
                if (!rect.equals(rect6)) {
                    ViewCompat.setClipBounds(view, rect);
                    C0674y yVar = f2352A;
                    Object[] objArr = new Object[2];
                    objArr[i2] = rect;
                    objArr[1] = rect6;
                    objectAnimator = ObjectAnimator.ofObject(view, "clipBounds", yVar, objArr);
                    objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.ChangeBounds.9

                        /* renamed from: h */
                        private boolean f2386h;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator2) {
                            this.f2386h = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            if (!this.f2386h) {
                                ViewCompat.setClipBounds(view, rect5);
                                C0633at.m70609a(view, i4, i6, i8, i10);
                            }
                        }
                    });
                } else {
                    objectAnimator = null;
                }
                animator = C0616ag.m70630a(a3, objectAnimator);
            }
            if (view.getParent() instanceof ViewGroup) {
                final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                C0626an.m70621a(viewGroup4, true);
                mo70743a(new C0611ad() { // from class: android.support.transition.ChangeBounds.10

                    /* renamed from: a */
                    boolean f2369a = false;

                    @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
                    /* renamed from: a */
                    public void mo70650a(@AbstractC0208af Transition transition) {
                        C0626an.m70621a(viewGroup4, false);
                        this.f2369a = true;
                    }

                    @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
                    /* renamed from: b */
                    public void mo70631b(@AbstractC0208af Transition transition) {
                        if (!this.f2369a) {
                            C0626an.m70621a(viewGroup4, false);
                        }
                        transition.mo70728b(this);
                    }

                    @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
                    /* renamed from: c */
                    public void mo70649c(@AbstractC0208af Transition transition) {
                        C0626an.m70621a(viewGroup4, false);
                    }

                    @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
                    /* renamed from: d */
                    public void mo70648d(@AbstractC0208af Transition transition) {
                        C0626an.m70621a(viewGroup4, true);
                    }
                });
            }
            return animator;
        }
        int intValue = ((Integer) ahVar.f2642a.get(f2356o)).intValue();
        int intValue2 = ((Integer) ahVar.f2642a.get(f2357p)).intValue();
        int intValue3 = ((Integer) ahVar2.f2642a.get(f2356o)).intValue();
        int intValue4 = ((Integer) ahVar2.f2642a.get(f2357p)).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.f2365x);
        Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        final BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        final float c = C0633at.m70605c(view2);
        C0633at.m70611a(view2, 0.0f);
        C0633at.m70612a(viewGroup).mo70615a(bitmapDrawable);
        PathMotion o = m70758o();
        int[] iArr = this.f2365x;
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, C0670u.m70544a(f2359r, o.mo70753a(intValue - iArr[0], intValue2 - iArr[1], intValue3 - iArr[0], intValue4 - iArr[1])));
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.ChangeBounds.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                C0633at.m70612a(viewGroup).mo70614b(bitmapDrawable);
                C0633at.m70611a(view2, c);
            }
        });
        return ofPropertyValuesHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.ChangeBounds$a */
    /* loaded from: classes3.dex */
    public static class C0549a {

        /* renamed from: a */
        private int f2387a;

        /* renamed from: b */
        private int f2388b;

        /* renamed from: c */
        private int f2389c;

        /* renamed from: d */
        private int f2390d;

        /* renamed from: e */
        private View f2391e;

        /* renamed from: f */
        private int f2392f;

        /* renamed from: g */
        private int f2393g;

        C0549a(View view) {
            this.f2391e = view;
        }

        /* renamed from: a */
        void m70852a(PointF pointF) {
            this.f2387a = Math.round(pointF.x);
            this.f2388b = Math.round(pointF.y);
            this.f2392f++;
            if (this.f2392f == this.f2393g) {
                m70853a();
            }
        }

        /* renamed from: b */
        void m70851b(PointF pointF) {
            this.f2389c = Math.round(pointF.x);
            this.f2390d = Math.round(pointF.y);
            this.f2393g++;
            if (this.f2392f == this.f2393g) {
                m70853a();
            }
        }

        /* renamed from: a */
        private void m70853a() {
            C0633at.m70609a(this.f2391e, this.f2387a, this.f2388b, this.f2389c, this.f2390d);
            this.f2392f = 0;
            this.f2393g = 0;
        }
    }
}
