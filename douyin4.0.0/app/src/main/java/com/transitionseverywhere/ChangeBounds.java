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
import com.transitionseverywhere.utils.C6889a;
import com.transitionseverywhere.utils.C6902i;
import com.transitionseverywhere.utils.C6905l;
import com.transitionseverywhere.utils.C6912n;
import com.transitionseverywhere.utils.PointFProperty;
import com.transitionseverywhere.utils.ViewOverlayUtils;
import java.util.Map;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeBounds extends Transition {

    /* renamed from: Q */
    private static final PointFProperty<Drawable> f34415Q;

    /* renamed from: R */
    private static final PointFProperty<C6823a> f34416R;

    /* renamed from: S */
    private static final PointFProperty<C6823a> f34417S;

    /* renamed from: T */
    private static final PointFProperty<View> f34418T;

    /* renamed from: U */
    private static final PointFProperty<View> f34419U;

    /* renamed from: V */
    private static final PointFProperty<View> f34420V;

    /* renamed from: W */
    private static final String f34421W = "ChangeBounds";

    /* renamed from: X */
    private static C6902i f34422X = null;

    /* renamed from: a */
    int[] f34425a;

    /* renamed from: b */
    boolean f34426b;

    /* renamed from: c */
    boolean f34427c;

    /* renamed from: d */
    private static final String f34423d = "android:changeBounds:bounds";

    /* renamed from: e */
    private static final String f34424e = "android:changeBounds:clip";

    /* renamed from: M */
    private static final String f34411M = "android:changeBounds:parent";

    /* renamed from: N */
    private static final String f34412N = "android:changeBounds:windowX";

    /* renamed from: O */
    private static final String f34413O = "android:changeBounds:windowY";

    /* renamed from: P */
    private static final String[] f34414P = {f34423d, f34424e, f34411M, f34412N, f34413O};

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f34415Q = new PointFProperty<Drawable>() { // from class: com.transitionseverywhere.ChangeBounds.1

                /* renamed from: a */
                private Rect f34428a = new Rect();

                /* renamed from: a */
                public void set(Drawable drawable, PointF pointF) {
                    drawable.copyBounds(this.f34428a);
                    this.f34428a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
                    drawable.setBounds(this.f34428a);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public PointF get(Drawable drawable) {
                    drawable.copyBounds(this.f34428a);
                    return new PointF(this.f34428a.left, this.f34428a.top);
                }
            };
            f34416R = new PointFProperty<C6823a>() { // from class: com.transitionseverywhere.ChangeBounds.2
                /* renamed from: a */
                public void set(C6823a aVar, PointF pointF) {
                    aVar.m4754a(pointF);
                }
            };
            f34417S = new PointFProperty<C6823a>() { // from class: com.transitionseverywhere.ChangeBounds.3
                /* renamed from: a */
                public void set(C6823a aVar, PointF pointF) {
                    aVar.m4753b(pointF);
                }
            };
            f34418T = new PointFProperty<View>() { // from class: com.transitionseverywhere.ChangeBounds.4
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    C6912n.m4409a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
                }
            };
            f34419U = new PointFProperty<View>() { // from class: com.transitionseverywhere.ChangeBounds.5
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    C6912n.m4409a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
                }
            };
            f34420V = new PointFProperty<View>() { // from class: com.transitionseverywhere.ChangeBounds.6
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    int round = Math.round(pointF.x);
                    int round2 = Math.round(pointF.y);
                    C6912n.m4409a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
                }
            };
            return;
        }
        f34415Q = null;
        f34416R = null;
        f34417S = null;
        f34418T = null;
        f34419U = null;
        f34420V = null;
    }

    public ChangeBounds() {
        this.f34425a = new int[2];
        this.f34426b = false;
        this.f34427c = false;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34425a = new int[2];
        this.f34426b = false;
        this.f34427c = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6833R.styleable.ChangeBounds);
        boolean z = obtainStyledAttributes.getBoolean(C6833R.styleable.ChangeBounds_resizeClip, false);
        obtainStyledAttributes.recycle();
        m4766a(z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4594a() {
        return f34414P;
    }

    /* renamed from: a */
    public void m4766a(boolean z) {
        this.f34426b = z;
    }

    /* renamed from: b */
    public boolean m4765b() {
        return this.f34426b;
    }

    /* renamed from: b */
    public void m4764b(boolean z) {
        this.f34427c = z;
    }

    /* renamed from: d */
    private void m4763d(C6883n nVar) {
        View view = nVar.f34726a;
        if (C6912n.m4403a(view, false) || view.getWidth() != 0 || view.getHeight() != 0) {
            nVar.f34727b.put(f34423d, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            nVar.f34727b.put(f34411M, nVar.f34726a.getParent());
            if (this.f34427c) {
                nVar.f34726a.getLocationInWindow(this.f34425a);
                nVar.f34727b.put(f34412N, Integer.valueOf(this.f34425a[0]));
                nVar.f34727b.put(f34413O, Integer.valueOf(this.f34425a[1]));
            }
            if (this.f34426b) {
                nVar.f34727b.put(f34424e, C6912n.m4402b(view));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        m4763d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        m4763d(nVar);
    }

    /* renamed from: a */
    private boolean m4767a(View view, View view2) {
        if (!this.f34427c) {
            return true;
        }
        C6883n d = m4684d(view, true);
        return d == null ? view == view2 : view2 == d.f34726a;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4555a(final ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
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
        if (f34422X == null) {
            f34422X = new C6902i();
        }
        Map<String, Object> map = nVar.f34727b;
        Map<String, Object> map2 = nVar2.f34727b;
        ViewGroup viewGroup2 = (ViewGroup) map.get(f34411M);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(f34411M);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        final View view2 = nVar2.f34726a;
        if (m4767a(viewGroup2, viewGroup3)) {
            Rect rect = (Rect) nVar.f34727b.get(f34423d);
            Rect rect2 = (Rect) nVar2.f34727b.get(f34423d);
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
            Rect rect3 = (Rect) nVar.f34727b.get(f34424e);
            final Rect rect4 = (Rect) nVar2.f34727b.get(f34424e);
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
            if (!this.f34426b || (rect3 == null && rect4 == null)) {
                C6912n.m4409a(view2, i7, i9, i11, i13);
                if (i != 2) {
                    view = view2;
                    z = true;
                    if (i7 == i8 && i9 == i10) {
                        animator = C6889a.m4477a(view, f34418T, m4669s(), i11, i13, i12, i14);
                    } else {
                        animator = C6889a.m4477a(view, f34419U, m4669s(), i7, i9, i8, i10);
                    }
                } else if (i15 == i17 && i16 == i18) {
                    view = view2;
                    z = true;
                    animator = C6889a.m4477a(view2, f34420V, m4669s(), i7, i9, i8, i10);
                } else {
                    view = view2;
                    z = true;
                    C6823a aVar = new C6823a(view);
                    Animator a = C6889a.m4477a(aVar, f34416R, m4669s(), i7, i9, i8, i10);
                    Animator a2 = C6889a.m4477a(aVar, f34417S, m4669s(), i11, i13, i12, i14);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(a, a2);
                    animatorSet.addListener(aVar);
                    animator = animatorSet;
                }
            } else {
                C6912n.m4409a(view2, i7, i9, Math.max(i15, i17) + i7, Math.max(i16, i18) + i9);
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
                    animator2 = C6889a.m4477a(view2, f34420V, m4669s(), i7, i9, i8, i10);
                }
                if (rect3 == null) {
                    i6 = 0;
                    rect3 = new Rect(0, 0, i5, i16);
                } else {
                    i6 = 0;
                }
                Rect rect5 = rect4 == null ? new Rect(i6, i6, i17, i18) : rect4;
                if (!rect3.equals(rect5)) {
                    C6912n.m4407a(view2, rect3);
                    Property<View, Rect> property = ChangeClipBounds.f34452a;
                    C6902i iVar = f34422X;
                    Rect[] rectArr = new Rect[2];
                    rectArr[i6] = rect3;
                    rectArr[1] = rect5;
                    objectAnimator = ObjectAnimator.ofObject(view2, (Property<View, V>) property, (TypeEvaluator) iVar, (Object[]) rectArr);
                    view = view2;
                    objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.ChangeBounds.7

                        /* renamed from: h */
                        private boolean f34436h;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator3) {
                            this.f34436h = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator3) {
                            if (!this.f34436h) {
                                C6912n.m4407a(view2, rect4);
                                C6912n.m4409a(view2, i2, i3, i4, i14);
                            }
                        }
                    });
                } else {
                    view = view2;
                    objectAnimator = null;
                }
                animator = C6882m.m4507a(animator2, objectAnimator);
                z = true;
            }
            if (view.getParent() instanceof ViewGroup) {
                final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                C6905l.m4419a(viewGroup4, z);
                mo4652a(new Transition.C6852e() { // from class: com.transitionseverywhere.ChangeBounds.8

                    /* renamed from: a */
                    boolean f34437a = false;

                    @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
                    /* renamed from: a */
                    public void mo4500a(Transition transition) {
                        C6905l.m4419a(viewGroup4, false);
                        this.f34437a = true;
                    }

                    @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
                    /* renamed from: b */
                    public void mo4499b(Transition transition) {
                        if (!this.f34437a) {
                            C6905l.m4419a(viewGroup4, false);
                        }
                    }

                    @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
                    /* renamed from: c */
                    public void mo4498c(Transition transition) {
                        C6905l.m4419a(viewGroup4, false);
                    }

                    @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
                    /* renamed from: d */
                    public void mo4497d(Transition transition) {
                        C6905l.m4419a(viewGroup4, true);
                    }
                });
            }
            return animator;
        }
        viewGroup.getLocationInWindow(this.f34425a);
        int intValue = ((Integer) nVar.f34727b.get(f34412N)).intValue() - this.f34425a[0];
        int intValue2 = ((Integer) nVar.f34727b.get(f34413O)).intValue() - this.f34425a[1];
        int intValue3 = ((Integer) nVar2.f34727b.get(f34412N)).intValue() - this.f34425a[0];
        int intValue4 = ((Integer) nVar2.f34727b.get(f34413O)).intValue() - this.f34425a[1];
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        final BitmapDrawable bitmapDrawable = new BitmapDrawable(viewGroup.getContext().getResources(), createBitmap);
        bitmapDrawable.setBounds(intValue, intValue2, width + intValue, height + intValue2);
        Animator a3 = C6889a.m4477a(bitmapDrawable, f34415Q, m4669s(), intValue, intValue2, intValue3, intValue4);
        if (a3 != null) {
            final float alpha = view2.getAlpha();
            view2.setAlpha(0.0f);
            ViewOverlayUtils.m4416a(viewGroup, bitmapDrawable);
            a3.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.ChangeBounds.9
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator3) {
                    ViewOverlayUtils.m4415b(viewGroup, bitmapDrawable);
                    view2.setAlpha(alpha);
                }
            });
        }
        return a3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.ChangeBounds$a */
    /* loaded from: classes2.dex */
    public static class C6823a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private int f34445a;

        /* renamed from: b */
        private int f34446b;

        /* renamed from: c */
        private int f34447c;

        /* renamed from: d */
        private int f34448d;

        /* renamed from: e */
        private boolean f34449e;

        /* renamed from: f */
        private boolean f34450f;

        /* renamed from: g */
        private View f34451g;

        public C6823a(View view) {
            this.f34451g = view;
        }

        /* renamed from: a */
        public void m4754a(PointF pointF) {
            this.f34445a = Math.round(pointF.x);
            this.f34446b = Math.round(pointF.y);
            this.f34449e = true;
            if (this.f34450f) {
                m4755a();
            }
        }

        /* renamed from: b */
        public void m4753b(PointF pointF) {
            this.f34447c = Math.round(pointF.x);
            this.f34448d = Math.round(pointF.y);
            this.f34450f = true;
            if (this.f34449e) {
                m4755a();
            }
        }

        /* renamed from: a */
        private void m4755a() {
            C6912n.m4409a(this.f34451g, this.f34445a, this.f34446b, this.f34447c, this.f34448d);
            this.f34449e = false;
            this.f34450f = false;
        }
    }
}
