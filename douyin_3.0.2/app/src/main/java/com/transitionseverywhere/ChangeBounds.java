package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C5817a;
import com.transitionseverywhere.utils.C5830i;
import com.transitionseverywhere.utils.C5833l;
import com.transitionseverywhere.utils.C5840n;
import com.transitionseverywhere.utils.PointFProperty;
import com.transitionseverywhere.utils.ViewOverlayUtils;
import java.util.Map;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeBounds extends Transition {

    /* renamed from: Q */
    private static final PointFProperty<Drawable> f30782Q;

    /* renamed from: R */
    private static final PointFProperty<C5751a> f30783R;

    /* renamed from: S */
    private static final PointFProperty<C5751a> f30784S;

    /* renamed from: T */
    private static final PointFProperty<View> f30785T;

    /* renamed from: U */
    private static final PointFProperty<View> f30786U;

    /* renamed from: V */
    private static final PointFProperty<View> f30787V;

    /* renamed from: W */
    private static final String f30788W = "ChangeBounds";

    /* renamed from: X */
    private static C5830i f30789X = null;

    /* renamed from: a */
    int[] f30792a;

    /* renamed from: b */
    boolean f30793b;

    /* renamed from: c */
    boolean f30794c;

    /* renamed from: d */
    private static final String f30790d = "android:changeBounds:bounds";

    /* renamed from: e */
    private static final String f30791e = "android:changeBounds:clip";

    /* renamed from: M */
    private static final String f30778M = "android:changeBounds:parent";

    /* renamed from: N */
    private static final String f30779N = "android:changeBounds:windowX";

    /* renamed from: O */
    private static final String f30780O = "android:changeBounds:windowY";

    /* renamed from: P */
    private static final String[] f30781P = {f30790d, f30791e, f30778M, f30779N, f30780O};

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f30782Q = new PointFProperty<Drawable>() { // from class: com.transitionseverywhere.ChangeBounds.1

                /* renamed from: a */
                private Rect f30795a = new Rect();

                /* renamed from: a */
                public void set(Drawable drawable, PointF pointF) {
                    drawable.copyBounds(this.f30795a);
                    this.f30795a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
                    drawable.setBounds(this.f30795a);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public PointF get(Drawable drawable) {
                    drawable.copyBounds(this.f30795a);
                    return new PointF(this.f30795a.left, this.f30795a.top);
                }
            };
            f30783R = new PointFProperty<C5751a>() { // from class: com.transitionseverywhere.ChangeBounds.2
                /* renamed from: a */
                public void set(C5751a aVar, PointF pointF) {
                    aVar.m4838a(pointF);
                }
            };
            f30784S = new PointFProperty<C5751a>() { // from class: com.transitionseverywhere.ChangeBounds.3
                /* renamed from: a */
                public void set(C5751a aVar, PointF pointF) {
                    aVar.m4837b(pointF);
                }
            };
            f30785T = new PointFProperty<View>() { // from class: com.transitionseverywhere.ChangeBounds.4
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    C5840n.m4493a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
                }
            };
            f30786U = new PointFProperty<View>() { // from class: com.transitionseverywhere.ChangeBounds.5
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    C5840n.m4493a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
                }
            };
            f30787V = new PointFProperty<View>() { // from class: com.transitionseverywhere.ChangeBounds.6
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    int round = Math.round(pointF.x);
                    int round2 = Math.round(pointF.y);
                    C5840n.m4493a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
                }
            };
            return;
        }
        f30782Q = null;
        f30783R = null;
        f30784S = null;
        f30785T = null;
        f30786U = null;
        f30787V = null;
    }

    public ChangeBounds() {
        this.f30792a = new int[2];
        this.f30793b = false;
        this.f30794c = false;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30792a = new int[2];
        this.f30793b = false;
        this.f30794c = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5761R.styleable.ChangeBounds);
        boolean z = obtainStyledAttributes.getBoolean(C5761R.styleable.ChangeBounds_resizeClip, false);
        obtainStyledAttributes.recycle();
        m4850a(z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4678a() {
        return f30781P;
    }

    /* renamed from: a */
    public void m4850a(boolean z) {
        this.f30793b = z;
    }

    /* renamed from: b */
    public boolean m4849b() {
        return this.f30793b;
    }

    /* renamed from: b */
    public void m4848b(boolean z) {
        this.f30794c = z;
    }

    /* renamed from: d */
    private void m4847d(C5811n nVar) {
        View view = nVar.f31093a;
        if (C5840n.m4487a(view, false) || view.getWidth() != 0 || view.getHeight() != 0) {
            nVar.f31094b.put(f30790d, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            nVar.f31094b.put(f30778M, nVar.f31093a.getParent());
            if (this.f30794c) {
                nVar.f31093a.getLocationInWindow(this.f30792a);
                nVar.f31094b.put(f30779N, Integer.valueOf(this.f30792a[0]));
                nVar.f31094b.put(f30780O, Integer.valueOf(this.f30792a[1]));
            }
            if (this.f30793b) {
                nVar.f31094b.put(f30791e, C5840n.m4486b(view));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        m4847d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        m4847d(nVar);
    }

    /* renamed from: a */
    private boolean m4851a(View view, View view2) {
        if (!this.f30794c) {
            return true;
        }
        C5811n d = m4768d(view, true);
        return d == null ? view == view2 : view2 == d.f31093a;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4639a(final ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        int i;
        boolean z;
        View view;
        Animator animator;
        final int i2;
        final int i3;
        Animator animator2;
        final int i4;
        int i5;
        int i6;
        ObjectAnimator objectAnimator;
        if (nVar == null || nVar2 == null) {
            return null;
        }
        if (f30789X == null) {
            f30789X = new C5830i();
        }
        Map<String, Object> map = nVar.f31094b;
        Map<String, Object> map2 = nVar2.f31094b;
        ViewGroup viewGroup2 = (ViewGroup) map.get(f30778M);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(f30778M);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        final View view2 = nVar2.f31093a;
        if (m4851a(viewGroup2, viewGroup3)) {
            Rect rect = (Rect) nVar.f31094b.get(f30790d);
            Rect rect2 = (Rect) nVar2.f31094b.get(f30790d);
            int i7 = rect.left;
            int i8 = rect2.left;
            int i9 = rect.top;
            int i10 = rect2.top;
            int i11 = rect.right;
            int i12 = rect2.right;
            int i13 = rect.bottom;
            final int i14 = rect2.bottom;
            int i15 = i11 - i7;
            int i16 = i13 - i9;
            int i17 = i12 - i8;
            int i18 = i14 - i10;
            Rect rect3 = (Rect) nVar.f31094b.get(f30791e);
            final Rect rect4 = (Rect) nVar2.f31094b.get(f30791e);
            if ((i15 == 0 || i16 == 0) && (i17 == 0 || i18 == 0)) {
                i = 0;
            } else {
                i = (i7 == i8 && i9 == i10) ? 0 : 1;
                if (!(i11 == i12 && i13 == i14)) {
                    i++;
                }
            }
            if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                i++;
            }
            if (i <= 0) {
                return null;
            }
            if (!this.f30793b || (rect3 == null && rect4 == null)) {
                C5840n.m4493a(view2, i7, i9, i11, i13);
                if (i != 2) {
                    view = view2;
                    z = true;
                    if (i7 == i8 && i9 == i10) {
                        animator = C5817a.m4561a(view, f30785T, m4753s(), i11, i13, i12, i14);
                    } else {
                        animator = C5817a.m4561a(view, f30786U, m4753s(), i7, i9, i8, i10);
                    }
                } else if (i15 == i17 && i16 == i18) {
                    view = view2;
                    z = true;
                    animator = C5817a.m4561a(view2, f30787V, m4753s(), i7, i9, i8, i10);
                } else {
                    view = view2;
                    z = true;
                    C5751a aVar = new C5751a(view);
                    Animator a = C5817a.m4561a(aVar, f30783R, m4753s(), i7, i9, i8, i10);
                    Animator a2 = C5817a.m4561a(aVar, f30784S, m4753s(), i11, i13, i12, i14);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(a, a2);
                    animatorSet.addListener(aVar);
                    animator = animatorSet;
                }
            } else {
                C5840n.m4493a(view2, i7, i9, Math.max(i15, i17) + i7, Math.max(i16, i18) + i9);
                if (i7 == i8 && i9 == i10) {
                    i5 = i15;
                    i4 = i12;
                    i3 = i10;
                    i2 = i8;
                    animator2 = null;
                } else {
                    i5 = i15;
                    i4 = i12;
                    i3 = i10;
                    i2 = i8;
                    animator2 = C5817a.m4561a(view2, f30787V, m4753s(), i7, i9, i8, i10);
                }
                if (rect3 == null) {
                    i6 = 0;
                    rect3 = new Rect(0, 0, i5, i16);
                } else {
                    i6 = 0;
                }
                Rect rect5 = rect4 == null ? new Rect(i6, i6, i17, i18) : rect4;
                if (!rect3.equals(rect5)) {
                    C5840n.m4491a(view2, rect3);
                    Property<View, Rect> property = ChangeClipBounds.f30819a;
                    C5830i iVar = f30789X;
                    Rect[] rectArr = new Rect[2];
                    rectArr[i6] = rect3;
                    rectArr[1] = rect5;
                    objectAnimator = ObjectAnimator.ofObject(view2, (Property<View, V>) property, (TypeEvaluator) iVar, (Object[]) rectArr);
                    view = view2;
                    objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.ChangeBounds.7

                        /* renamed from: h */
                        private boolean f30803h;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator3) {
                            this.f30803h = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator3) {
                            if (!this.f30803h) {
                                C5840n.m4491a(view2, rect4);
                                C5840n.m4493a(view2, i2, i3, i4, i14);
                            }
                        }
                    });
                } else {
                    view = view2;
                    objectAnimator = null;
                }
                animator = C5810m.m4591a(animator2, objectAnimator);
                z = true;
            }
            if (view.getParent() instanceof ViewGroup) {
                final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                C5833l.m4503a(viewGroup4, z);
                mo4736a(new Transition.C5780e() { // from class: com.transitionseverywhere.ChangeBounds.8

                    /* renamed from: a */
                    boolean f30804a = false;

                    @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
                    /* renamed from: a */
                    public void mo4584a(Transition transition) {
                        C5833l.m4503a(viewGroup4, false);
                        this.f30804a = true;
                    }

                    @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
                    /* renamed from: b */
                    public void mo4583b(Transition transition) {
                        if (!this.f30804a) {
                            C5833l.m4503a(viewGroup4, false);
                        }
                    }

                    @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
                    /* renamed from: c */
                    public void mo4582c(Transition transition) {
                        C5833l.m4503a(viewGroup4, false);
                    }

                    @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
                    /* renamed from: d */
                    public void mo4581d(Transition transition) {
                        C5833l.m4503a(viewGroup4, true);
                    }
                });
            }
            return animator;
        }
        viewGroup.getLocationInWindow(this.f30792a);
        int intValue = ((Integer) nVar.f31094b.get(f30779N)).intValue() - this.f30792a[0];
        int intValue2 = ((Integer) nVar.f31094b.get(f30780O)).intValue() - this.f30792a[1];
        int intValue3 = ((Integer) nVar2.f31094b.get(f30779N)).intValue() - this.f30792a[0];
        int intValue4 = ((Integer) nVar2.f31094b.get(f30780O)).intValue() - this.f30792a[1];
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        final BitmapDrawable bitmapDrawable = new BitmapDrawable(viewGroup.getContext().getResources(), createBitmap);
        bitmapDrawable.setBounds(intValue, intValue2, width + intValue, height + intValue2);
        Animator a3 = C5817a.m4561a(bitmapDrawable, f30782Q, m4753s(), intValue, intValue2, intValue3, intValue4);
        if (a3 != null) {
            final float alpha = view2.getAlpha();
            view2.setAlpha(0.0f);
            ViewOverlayUtils.m4500a(viewGroup, bitmapDrawable);
            a3.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.ChangeBounds.9
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator3) {
                    ViewOverlayUtils.m4499b(viewGroup, bitmapDrawable);
                    view2.setAlpha(alpha);
                }
            });
        }
        return a3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.ChangeBounds$a */
    /* loaded from: classes2.dex */
    public static class C5751a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private int f30812a;

        /* renamed from: b */
        private int f30813b;

        /* renamed from: c */
        private int f30814c;

        /* renamed from: d */
        private int f30815d;

        /* renamed from: e */
        private boolean f30816e;

        /* renamed from: f */
        private boolean f30817f;

        /* renamed from: g */
        private View f30818g;

        public C5751a(View view) {
            this.f30818g = view;
        }

        /* renamed from: a */
        public void m4838a(PointF pointF) {
            this.f30812a = Math.round(pointF.x);
            this.f30813b = Math.round(pointF.y);
            this.f30816e = true;
            if (this.f30817f) {
                m4839a();
            }
        }

        /* renamed from: b */
        public void m4837b(PointF pointF) {
            this.f30814c = Math.round(pointF.x);
            this.f30815d = Math.round(pointF.y);
            this.f30817f = true;
            if (this.f30816e) {
                m4839a();
            }
        }

        /* renamed from: a */
        private void m4839a() {
            C5840n.m4493a(this.f30818g, this.f30812a, this.f30813b, this.f30814c, this.f30815d);
            this.f30816e = false;
            this.f30817f = false;
        }
    }
}
