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
import com.transitionseverywhere.utils.AbstractC15913h;
import com.transitionseverywhere.utils.C15897a;
import com.transitionseverywhere.utils.C15914i;
import com.transitionseverywhere.utils.C15919l;
import com.transitionseverywhere.utils.C15924m;
import com.transitionseverywhere.utils.C15927n;
import java.util.Map;

@TargetApi(14)
/* loaded from: classes5.dex */
public class ChangeBounds extends Transition {

    /* renamed from: Q */
    private static final AbstractC15913h<Drawable> f49086Q;

    /* renamed from: R */
    private static final AbstractC15913h<C15827a> f49087R;

    /* renamed from: S */
    private static final AbstractC15913h<C15827a> f49088S;

    /* renamed from: T */
    private static final AbstractC15913h<View> f49089T;

    /* renamed from: U */
    private static final AbstractC15913h<View> f49090U;

    /* renamed from: V */
    private static final AbstractC15913h<View> f49091V;

    /* renamed from: W */
    private static final String f49092W = "ChangeBounds";

    /* renamed from: X */
    private static C15914i f49093X = null;

    /* renamed from: a */
    int[] f49096a;

    /* renamed from: b */
    boolean f49097b;

    /* renamed from: c */
    boolean f49098c;

    /* renamed from: d */
    private static final String f49094d = "android:changeBounds:bounds";

    /* renamed from: e */
    private static final String f49095e = "android:changeBounds:clip";

    /* renamed from: M */
    private static final String f49082M = "android:changeBounds:parent";

    /* renamed from: N */
    private static final String f49083N = "android:changeBounds:windowX";

    /* renamed from: O */
    private static final String f49084O = "android:changeBounds:windowY";

    /* renamed from: P */
    private static final String[] f49085P = {f49094d, f49095e, f49082M, f49083N, f49084O};

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f49086Q = new AbstractC15913h<Drawable>() { // from class: com.transitionseverywhere.ChangeBounds.1

                /* renamed from: a */
                private Rect f49099a = new Rect();

                /* renamed from: a */
                public void set(Drawable drawable, PointF pointF) {
                    drawable.copyBounds(this.f49099a);
                    this.f49099a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
                    drawable.setBounds(this.f49099a);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public PointF get(Drawable drawable) {
                    drawable.copyBounds(this.f49099a);
                    return new PointF(this.f49099a.left, this.f49099a.top);
                }
            };
            f49087R = new AbstractC15913h<C15827a>() { // from class: com.transitionseverywhere.ChangeBounds.2
                /* renamed from: a */
                public void set(C15827a aVar, PointF pointF) {
                    aVar.m25155a(pointF);
                }
            };
            f49088S = new AbstractC15913h<C15827a>() { // from class: com.transitionseverywhere.ChangeBounds.3
                /* renamed from: a */
                public void set(C15827a aVar, PointF pointF) {
                    aVar.m25154b(pointF);
                }
            };
            f49089T = new AbstractC15913h<View>() { // from class: com.transitionseverywhere.ChangeBounds.4
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    C15927n.m24811a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
                }
            };
            f49090U = new AbstractC15913h<View>() { // from class: com.transitionseverywhere.ChangeBounds.5
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    C15927n.m24811a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
                }
            };
            f49091V = new AbstractC15913h<View>() { // from class: com.transitionseverywhere.ChangeBounds.6
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    int round = Math.round(pointF.x);
                    int round2 = Math.round(pointF.y);
                    C15927n.m24811a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
                }
            };
            return;
        }
        f49086Q = null;
        f49087R = null;
        f49088S = null;
        f49089T = null;
        f49090U = null;
        f49091V = null;
    }

    public ChangeBounds() {
        this.f49096a = new int[2];
        this.f49097b = false;
        this.f49098c = false;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f49096a = new int[2];
        this.f49097b = false;
        this.f49098c = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C15837R.styleable.ChangeBounds);
        boolean z = obtainStyledAttributes.getBoolean(C15837R.styleable.ChangeBounds_resizeClip, false);
        obtainStyledAttributes.recycle();
        m25167a(z);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo24996a() {
        return f49085P;
    }

    /* renamed from: a */
    public void m25167a(boolean z) {
        this.f49097b = z;
    }

    /* renamed from: b */
    public boolean m25166b() {
        return this.f49097b;
    }

    /* renamed from: b */
    public void m25165b(boolean z) {
        this.f49098c = z;
    }

    /* renamed from: d */
    private void m25164d(C15891n nVar) {
        View view = nVar.f49397a;
        if (C15927n.m24805a(view, false) || view.getWidth() != 0 || view.getHeight() != 0) {
            nVar.f49398b.put(f49094d, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            nVar.f49398b.put(f49082M, nVar.f49397a.getParent());
            if (this.f49098c) {
                nVar.f49397a.getLocationInWindow(this.f49096a);
                nVar.f49398b.put(f49083N, Integer.valueOf(this.f49096a[0]));
                nVar.f49398b.put(f49084O, Integer.valueOf(this.f49096a[1]));
            }
            if (this.f49097b) {
                nVar.f49398b.put(f49095e, C15927n.m24804b(view));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        m25164d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        m25164d(nVar);
    }

    /* renamed from: a */
    private boolean m25168a(View view, View view2) {
        if (!this.f49098c) {
            return true;
        }
        C15891n d = m25085d(view, true);
        if (d == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == d.f49397a) {
            return true;
        }
        return false;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo24957a(final ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        int i;
        boolean z;
        View view;
        Animator animator;
        int i2;
        int i3;
        Animator animator2;
        int i4;
        int i5;
        int i6;
        View view2;
        ObjectAnimator objectAnimator;
        if (nVar == null || nVar2 == null) {
            return null;
        }
        if (f49093X == null) {
            f49093X = new C15914i();
        }
        Map<String, Object> map = nVar.f49398b;
        Map<String, Object> map2 = nVar2.f49398b;
        ViewGroup viewGroup2 = (ViewGroup) map.get(f49082M);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(f49082M);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        final View view3 = nVar2.f49397a;
        if (m25168a(viewGroup2, viewGroup3)) {
            Rect rect = (Rect) nVar.f49398b.get(f49094d);
            Rect rect2 = (Rect) nVar2.f49398b.get(f49094d);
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
            Rect rect3 = (Rect) nVar.f49398b.get(f49095e);
            final Rect rect4 = (Rect) nVar2.f49398b.get(f49095e);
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
            if (!this.f49097b || (rect3 == null && rect4 == null)) {
                C15927n.m24811a(view3, i7, i9, i11, i13);
                if (i != 2) {
                    view = view3;
                    z = true;
                    if (i7 == i8 && i9 == i10) {
                        animator = C15897a.m24879a(view, f49089T, m25070s(), i11, i13, i12, i14);
                    } else {
                        animator = C15897a.m24879a(view, f49090U, m25070s(), i7, i9, i8, i10);
                    }
                } else if (i15 == i17 && i16 == i18) {
                    view = view3;
                    z = true;
                    animator = C15897a.m24879a(view3, f49091V, m25070s(), i7, i9, i8, i10);
                } else {
                    view = view3;
                    z = true;
                    C15827a aVar = new C15827a(view);
                    Animator a = C15897a.m24879a(aVar, f49087R, m25070s(), i7, i9, i8, i10);
                    Animator a2 = C15897a.m24879a(aVar, f49088S, m25070s(), i11, i13, i12, i14);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(a, a2);
                    animatorSet.addListener(aVar);
                    animator = animatorSet;
                }
            } else {
                C15927n.m24811a(view3, i7, i9, Math.max(i15, i17) + i7, Math.max(i16, i18) + i9);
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
                    animator2 = C15897a.m24879a(view3, f49091V, m25070s(), i7, i9, i8, i10);
                }
                if (rect3 == null) {
                    i6 = 0;
                    rect3 = new Rect(0, 0, i5, i16);
                } else {
                    i6 = 0;
                }
                Rect rect5 = rect4 == null ? new Rect(i6, i6, i17, i18) : rect4;
                if (!rect3.equals(rect5)) {
                    C15927n.m24809a(view3, rect3);
                    Property<View, Rect> property = ChangeClipBounds.f49123a;
                    C15914i iVar = f49093X;
                    Rect[] rectArr = new Rect[2];
                    rectArr[i6] = rect3;
                    rectArr[1] = rect5;
                    objectAnimator = ObjectAnimator.ofObject(view3, (Property<View, V>) property, (TypeEvaluator) iVar, (Object[]) rectArr);
                    final int i19 = i4;
                    final int i20 = i2;
                    final int i21 = i3;
                    view2 = view3;
                    objectAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.ChangeBounds.7

                        /* renamed from: h */
                        private boolean f49107h;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator3) {
                            this.f49107h = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator3) {
                            if (!this.f49107h) {
                                C15927n.m24809a(view3, rect4);
                                C15927n.m24811a(view3, i20, i21, i19, i14);
                            }
                        }
                    });
                } else {
                    view2 = view3;
                    objectAnimator = null;
                }
                animator = C15890m.m24909a(animator2, objectAnimator);
                view = view2;
                z = true;
            }
            if (view.getParent() instanceof ViewGroup) {
                final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                C15919l.m24821a(viewGroup4, z);
                mo25053a(new Transition.C15857e() { // from class: com.transitionseverywhere.ChangeBounds.8

                    /* renamed from: a */
                    boolean f49108a = false;

                    @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
                    /* renamed from: a */
                    public void mo24902a(Transition transition) {
                        C15919l.m24821a(viewGroup4, false);
                        this.f49108a = true;
                    }

                    @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
                    /* renamed from: b */
                    public void mo24901b(Transition transition) {
                        if (!this.f49108a) {
                            C15919l.m24821a(viewGroup4, false);
                        }
                    }

                    @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
                    /* renamed from: c */
                    public void mo24900c(Transition transition) {
                        C15919l.m24821a(viewGroup4, false);
                    }

                    @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
                    /* renamed from: d */
                    public void mo24899d(Transition transition) {
                        C15919l.m24821a(viewGroup4, true);
                    }
                });
            }
            return animator;
        }
        viewGroup.getLocationInWindow(this.f49096a);
        int intValue = ((Integer) nVar.f49398b.get(f49083N)).intValue() - this.f49096a[0];
        int intValue2 = ((Integer) nVar.f49398b.get(f49084O)).intValue() - this.f49096a[1];
        int intValue3 = ((Integer) nVar2.f49398b.get(f49083N)).intValue() - this.f49096a[0];
        int intValue4 = ((Integer) nVar2.f49398b.get(f49084O)).intValue() - this.f49096a[1];
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        int width = view3.getWidth();
        int height = view3.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        view3.draw(new Canvas(createBitmap));
        final BitmapDrawable bitmapDrawable = new BitmapDrawable(viewGroup.getContext().getResources(), createBitmap);
        bitmapDrawable.setBounds(intValue, intValue2, width + intValue, height + intValue2);
        Animator a3 = C15897a.m24879a(bitmapDrawable, f49086Q, m25070s(), intValue, intValue2, intValue3, intValue4);
        if (a3 != null) {
            final float alpha = view3.getAlpha();
            view3.setAlpha(0.0f);
            C15924m.m24818a(viewGroup, bitmapDrawable);
            a3.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.ChangeBounds.9
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator3) {
                    C15924m.m24817b(viewGroup, bitmapDrawable);
                    view3.setAlpha(alpha);
                }
            });
        }
        return a3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.ChangeBounds$a */
    /* loaded from: classes5.dex */
    public static class C15827a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private int f49116a;

        /* renamed from: b */
        private int f49117b;

        /* renamed from: c */
        private int f49118c;

        /* renamed from: d */
        private int f49119d;

        /* renamed from: e */
        private boolean f49120e;

        /* renamed from: f */
        private boolean f49121f;

        /* renamed from: g */
        private View f49122g;

        public C15827a(View view) {
            this.f49122g = view;
        }

        /* renamed from: a */
        public void m25155a(PointF pointF) {
            this.f49116a = Math.round(pointF.x);
            this.f49117b = Math.round(pointF.y);
            this.f49120e = true;
            if (this.f49121f) {
                m25156a();
            }
        }

        /* renamed from: b */
        public void m25154b(PointF pointF) {
            this.f49118c = Math.round(pointF.x);
            this.f49119d = Math.round(pointF.y);
            this.f49121f = true;
            if (this.f49120e) {
                m25156a();
            }
        }

        /* renamed from: a */
        private void m25156a() {
            C15927n.m24811a(this.f49122g, this.f49116a, this.f49117b, this.f49118c, this.f49119d);
            this.f49120e = false;
            this.f49121f = false;
        }
    }
}
