package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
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

    /* renamed from: K */
    public static final String[] f5929K = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: L */
    public static final Property<Drawable, PointF> f5930L = new Property<Drawable, PointF>(PointF.class, "boundsOrigin") { // from class: androidx.transition.ChangeBounds.1

        /* renamed from: a */
        public Rect f5940a = new Rect();

        /* renamed from: a */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f5940a);
            this.f5940a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f5940a);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f5940a);
            Rect rect = this.f5940a;
            return new PointF(rect.left, rect.top);
        }
    };

    /* renamed from: M */
    public static final Property<ViewBounds, PointF> f5931M = new Property<ViewBounds, PointF>(PointF.class, "topLeft") { // from class: androidx.transition.ChangeBounds.2
        /* renamed from: a */
        public PointF get(ViewBounds viewBounds) {
            return null;
        }

        /* renamed from: a */
        public void set(ViewBounds viewBounds, PointF pointF) {
            viewBounds.m36626b(pointF);
        }
    };

    /* renamed from: N */
    public static final Property<ViewBounds, PointF> f5932N = new Property<ViewBounds, PointF>(PointF.class, "bottomRight") { // from class: androidx.transition.ChangeBounds.3
        /* renamed from: a */
        public PointF get(ViewBounds viewBounds) {
            return null;
        }

        /* renamed from: a */
        public void set(ViewBounds viewBounds, PointF pointF) {
            viewBounds.m36627a(pointF);
        }
    };

    /* renamed from: O */
    public static final Property<View, PointF> f5933O = new Property<View, PointF>(PointF.class, "bottomRight") { // from class: androidx.transition.ChangeBounds.4
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            ViewUtils.m36437a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    };

    /* renamed from: P */
    public static final Property<View, PointF> f5934P = new Property<View, PointF>(PointF.class, "topLeft") { // from class: androidx.transition.ChangeBounds.5
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            ViewUtils.m36437a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    };

    /* renamed from: Q */
    public static final Property<View, PointF> f5935Q = new Property<View, PointF>(PointF.class, "position") { // from class: androidx.transition.ChangeBounds.6
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            ViewUtils.m36437a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    };

    /* renamed from: R */
    public static RectEvaluator f5936R = new RectEvaluator();

    /* renamed from: S */
    public int[] f5937S;

    /* renamed from: T */
    public boolean f5938T;

    /* renamed from: U */
    public boolean f5939U;

    public ChangeBounds() {
        this.f5937S = new int[2];
        this.f5938T = false;
        this.f5939U = false;
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        m36641d(transitionValues);
    }

    /* renamed from: b */
    public void m36642b(boolean z) {
        this.f5938T = z;
    }

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        m36641d(transitionValues);
    }

    /* renamed from: d */
    public final void m36641d(TransitionValues transitionValues) {
        View view = transitionValues.f6136b;
        if (ViewCompat.m39666K(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            transitionValues.f6135a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            transitionValues.f6135a.put("android:changeBounds:parent", transitionValues.f6136b.getParent());
            if (this.f5939U) {
                transitionValues.f6136b.getLocationInWindow(this.f5937S);
                transitionValues.f6135a.put("android:changeBounds:windowX", Integer.valueOf(this.f5937S[0]));
                transitionValues.f6135a.put("android:changeBounds:windowY", Integer.valueOf(this.f5937S[1]));
            }
            if (this.f5938T) {
                transitionValues.f6135a.put("android:changeBounds:clip", ViewCompat.m39598k(view));
            }
        }
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: p */
    public String[] mo7447p() {
        return f5929K;
    }

    /* renamed from: a */
    public final boolean m36643a(View view, View view2) {
        if (!this.f5939U) {
            return true;
        }
        TransitionValues b = m36511b(view, true);
        if (b == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == b.f6136b) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ViewBounds {

        /* renamed from: a */
        public int f5955a;

        /* renamed from: b */
        public int f5956b;

        /* renamed from: c */
        public int f5957c;

        /* renamed from: d */
        public int f5958d;

        /* renamed from: e */
        public View f5959e;

        /* renamed from: f */
        public int f5960f;

        /* renamed from: g */
        public int f5961g;

        public ViewBounds(View view) {
            this.f5959e = view;
        }

        /* renamed from: a */
        public void m36627a(PointF pointF) {
            this.f5957c = Math.round(pointF.x);
            this.f5958d = Math.round(pointF.y);
            this.f5961g++;
            if (this.f5960f == this.f5961g) {
                m36628a();
            }
        }

        /* renamed from: b */
        public void m36626b(PointF pointF) {
            this.f5955a = Math.round(pointF.x);
            this.f5956b = Math.round(pointF.y);
            this.f5960f++;
            if (this.f5960f == this.f5961g) {
                m36628a();
            }
        }

        /* renamed from: a */
        public final void m36628a() {
            ViewUtils.m36437a(this.f5959e, this.f5955a, this.f5956b, this.f5957c, this.f5958d);
            this.f5960f = 0;
            this.f5961g = 0;
        }
    }

    @SuppressLint({"RestrictedApi"})
    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5937S = new int[2];
        this.f5938T = false;
        this.f5939U = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f6062d);
        boolean a = TypedArrayUtils.m40062a(obtainStyledAttributes, (XmlPullParser) ((XmlResourceParser) attributeSet), "resizeClip", 0, false);
        obtainStyledAttributes.recycle();
        m36642b(a);
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo7451a(@NonNull final ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        int i;
        final View view;
        Animator animator;
        int i2;
        Rect rect;
        ObjectAnimator objectAnimator;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        Map<String, Object> map = transitionValues.f6135a;
        Map<String, Object> map2 = transitionValues2.f6135a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        final View view2 = transitionValues2.f6136b;
        if (m36643a(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) transitionValues.f6135a.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) transitionValues2.f6135a.get("android:changeBounds:bounds");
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
            Rect rect4 = (Rect) transitionValues.f6135a.get("android:changeBounds:clip");
            final Rect rect5 = (Rect) transitionValues2.f6135a.get("android:changeBounds:clip");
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
            if (!this.f5938T) {
                view = view2;
                ViewUtils.m36437a(view, i3, i5, i7, i9);
                if (i == 2) {
                    if (i11 == i13 && i12 == i14) {
                        animator = ObjectAnimatorUtils.m36546a(view, f5935Q, m36503h().mo19347a(i3, i5, i4, i6));
                    } else {
                        final ViewBounds viewBounds = new ViewBounds(view);
                        ObjectAnimator a = ObjectAnimatorUtils.m36546a(viewBounds, f5931M, m36503h().mo19347a(i3, i5, i4, i6));
                        ObjectAnimator a2 = ObjectAnimatorUtils.m36546a(viewBounds, f5932N, m36503h().mo19347a(i7, i9, i8, i10));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(a, a2);
                        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.7
                            public ViewBounds mViewBounds;

                            {
                                this.mViewBounds = viewBounds;
                            }
                        });
                        animator = animatorSet;
                    }
                } else if (i3 == i4 && i5 == i6) {
                    animator = ObjectAnimatorUtils.m36546a(view, f5933O, m36503h().mo19347a(i7, i9, i8, i10));
                } else {
                    animator = ObjectAnimatorUtils.m36546a(view, f5934P, m36503h().mo19347a(i3, i5, i4, i6));
                }
            } else {
                view = view2;
                ViewUtils.m36437a(view, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
                ObjectAnimator a3 = (i3 == i4 && i5 == i6) ? null : ObjectAnimatorUtils.m36546a(view, f5935Q, m36503h().mo19347a(i3, i5, i4, i6));
                if (rect4 == null) {
                    i2 = 0;
                    rect = new Rect(0, 0, i11, i12);
                } else {
                    i2 = 0;
                    rect = rect4;
                }
                Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
                if (!rect.equals(rect6)) {
                    ViewCompat.m39645a(view, rect);
                    RectEvaluator rectEvaluator = f5936R;
                    Object[] objArr = new Object[2];
                    objArr[i2] = rect;
                    objArr[1] = rect6;
                    objectAnimator = ObjectAnimator.ofObject(view, "clipBounds", rectEvaluator, objArr);
                    objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.8

                        /* renamed from: a */
                        public boolean f5946a;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator2) {
                            this.f5946a = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            if (!this.f5946a) {
                                ViewCompat.m39645a(view, rect5);
                                ViewUtils.m36437a(view, i4, i6, i8, i10);
                            }
                        }
                    });
                } else {
                    objectAnimator = null;
                }
                animator = TransitionUtils.m36465a(a3, objectAnimator);
            }
            if (view.getParent() instanceof ViewGroup) {
                final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                ViewGroupUtils.m36454b(viewGroup4, true);
                mo36481a(new TransitionListenerAdapter() { // from class: androidx.transition.ChangeBounds.9

                    /* renamed from: a */
                    public boolean f5953a = false;

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    /* renamed from: a */
                    public void mo7465a(@NonNull Transition transition) {
                        ViewGroupUtils.m36454b(viewGroup4, true);
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    /* renamed from: c */
                    public void mo7464c(@NonNull Transition transition) {
                        ViewGroupUtils.m36454b(viewGroup4, false);
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    /* renamed from: d */
                    public void mo7452d(@NonNull Transition transition) {
                        if (!this.f5953a) {
                            ViewGroupUtils.m36454b(viewGroup4, false);
                        }
                        transition.mo36476b(this);
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    /* renamed from: e */
                    public void mo19289e(@NonNull Transition transition) {
                        ViewGroupUtils.m36454b(viewGroup4, false);
                        this.f5953a = true;
                    }
                });
            }
            return animator;
        }
        int intValue = ((Integer) transitionValues.f6135a.get("android:changeBounds:windowX")).intValue();
        int intValue2 = ((Integer) transitionValues.f6135a.get("android:changeBounds:windowY")).intValue();
        int intValue3 = ((Integer) transitionValues2.f6135a.get("android:changeBounds:windowX")).intValue();
        int intValue4 = ((Integer) transitionValues2.f6135a.get("android:changeBounds:windowY")).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.f5937S);
        Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        final BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        final float c = ViewUtils.m36433c(view2);
        ViewUtils.m36439a(view2, 0.0f);
        ViewUtils.m36435b(viewGroup).mo36442a(bitmapDrawable);
        PathMotion h = m36503h();
        int[] iArr = this.f5937S;
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, PropertyValuesHolderUtils.m36542a(f5930L, h.mo19347a(intValue - iArr[0], intValue2 - iArr[1], intValue3 - iArr[0], intValue4 - iArr[1])));
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.10
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                ViewUtils.m36435b(viewGroup).mo36441b(bitmapDrawable);
                ViewUtils.m36439a(view2, c);
            }
        });
        return ofPropertyValuesHolder;
    }
}
