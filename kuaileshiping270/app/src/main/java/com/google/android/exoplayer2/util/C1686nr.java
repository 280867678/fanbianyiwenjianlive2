package com.google.android.exoplayer2.util;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smart.refresh.layout.kernel.R$id;
import java.util.LinkedList;

/* renamed from: com.google.android.exoplayer2.util.nr */
/* loaded from: classes3.dex */
public class C1686nr implements AbstractC1829rq, AbstractC2120zq, ValueAnimator.AnimatorUpdateListener {
    public View OooO0Oo;
    public View OooO0o;
    public View OooO0o0;
    public View OooO0oO;
    public View OooO0oo;
    public int OooO = 0;
    public boolean OooOO0 = true;
    public boolean OooOO0O = true;
    public C1544jr OooOO0o = new C1544jr();

    public C1686nr(@NonNull View view) {
        this.OooO0o = view;
        this.OooO0o0 = view;
        this.OooO0Oo = view;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2120zq
    public void OooO(boolean z, boolean z2) {
        this.OooOO0 = z;
        this.OooOO0O = z2;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1829rq
    public void OooO00o(AbstractC1508ir irVar) {
        if (irVar instanceof C1544jr) {
            this.OooOO0o = (C1544jr) irVar;
        } else {
            this.OooOO0o.OooO0O0 = irVar;
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1829rq
    public boolean OooO0O0() {
        return this.OooOO0 && this.OooOO0o.OooO00o(this.OooO0Oo);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1829rq
    public void OooO0OO(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.OooO0Oo.getLeft(), -this.OooO0Oo.getTop());
        View view = this.OooO0o;
        View view2 = this.OooO0Oo;
        if (view != view2) {
            this.OooO0o = OooOO0o(view2, pointF, view);
        }
        if (this.OooO0o == this.OooO0Oo) {
            this.OooOO0o.OooO00o = null;
        } else {
            this.OooOO0o.OooO00o = pointF;
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1829rq
    public void OooO0Oo(AbstractC1937uq uqVar, View view, View view2) {
        OooOO0O(this.OooO0Oo, uqVar);
        if (view != null || view2 != null) {
            this.OooO0oO = view;
            this.OooO0oo = view2;
            FrameLayout frameLayout = new FrameLayout(this.OooO0Oo.getContext());
            int indexOfChild = uqVar.OooO0OO().getLayout().indexOfChild(this.OooO0Oo);
            uqVar.OooO0OO().getLayout().removeView(this.OooO0Oo);
            frameLayout.addView(this.OooO0Oo, 0, new ViewGroup.LayoutParams(-1, -1));
            uqVar.OooO0OO().getLayout().addView(frameLayout, indexOfChild, this.OooO0Oo.getLayoutParams());
            this.OooO0Oo = frameLayout;
            if (view != null) {
                view.setTag(R$id.srl_tag, "fixed-top");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild2 = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams.height = animationInterpolatorC1650mr.OooO0oo(view);
                viewGroup.addView(new Space(this.OooO0Oo.getContext()), indexOfChild2, layoutParams);
                frameLayout.addView(view, 1, layoutParams);
            }
            if (view2 != null) {
                view2.setTag(R$id.srl_tag, "fixed-bottom");
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild3 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
                layoutParams2.height = animationInterpolatorC1650mr.OooO0oo(view2);
                viewGroup2.addView(new Space(this.OooO0Oo.getContext()), indexOfChild3, layoutParams2);
                layoutParams3.gravity = 80;
                frameLayout.addView(view2, 1, layoutParams3);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1829rq
    public void OooO0o(boolean z) {
        this.OooOO0o.OooO0OO = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.exoplayer2.util.AbstractC1829rq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void OooO0o0(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r7 == r1) goto L21
            android.view.View r4 = r5.OooO0o0
            android.view.View r7 = r4.findViewById(r7)
            if (r7 == 0) goto L21
            if (r6 <= 0) goto L16
            float r4 = (float) r6
            r7.setTranslationY(r4)
            r7 = 1
            goto L22
        L16:
            float r4 = r7.getTranslationY()
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 <= 0) goto L21
            r7.setTranslationY(r3)
        L21:
            r7 = 0
        L22:
            if (r8 == r1) goto L3e
            android.view.View r1 = r5.OooO0o0
            android.view.View r8 = r1.findViewById(r8)
            if (r8 == 0) goto L3e
            if (r6 >= 0) goto L33
            float r7 = (float) r6
            r8.setTranslationY(r7)
            goto L3f
        L33:
            float r0 = r8.getTranslationY()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L3e
            r8.setTranslationY(r3)
        L3e:
            r0 = r7
        L3f:
            if (r0 != 0) goto L48
            android.view.View r7 = r5.OooO0o0
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L4d
        L48:
            android.view.View r7 = r5.OooO0o0
            r7.setTranslationY(r3)
        L4d:
            android.view.View r7 = r5.OooO0oO
            if (r7 == 0) goto L59
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L59:
            android.view.View r7 = r5.OooO0oo
            if (r7 == 0) goto L65
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1686nr.OooO0o0(int, int, int):void");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1829rq
    public ValueAnimator.AnimatorUpdateListener OooO0oO(int i) {
        View view = this.OooO0o;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !view.canScrollVertically(1)) && (i <= 0 || !this.OooO0o.canScrollVertically(-1))) {
            return null;
        }
        this.OooO = i;
        return this;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1829rq
    public boolean OooO0oo() {
        return this.OooOO0O && this.OooOO0o.OooO0O0(this.OooO0Oo);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1829rq
    @NonNull
    public View OooOO0() {
        return this.OooO0o;
    }

    public void OooOO0O(View view, AbstractC1937uq uqVar) {
        boolean isInEditMode = this.OooO0Oo.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = OooOOO0(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                C1614lr.OooO00o(view, uqVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.OooO0o = view2;
        }
    }

    public View OooOO0o(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (animationInterpolatorC1650mr.OooO0oO(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && animationInterpolatorC1650mr.OooO0o0(childAt)) {
                        return childAt;
                    } else {
                        pointF.offset(pointF2.x, pointF2.y);
                        View OooOO0o = OooOO0o(childAt, pointF, view2);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return OooOO0o;
                    }
                }
            }
        }
        return view2;
    }

    public View OooOOO0(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && animationInterpolatorC1650mr.OooO0o0(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        linkedList.add(viewGroup.getChildAt(i));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1829rq
    @NonNull
    public View getView() {
        return this.OooO0Oo;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (intValue - this.OooO) * this.OooO0o.getScaleY();
            if (this.OooO0o instanceof AbsListView) {
                animationInterpolatorC1650mr.OooOO0((AbsListView) this.OooO0o, (int) scaleY);
            } else {
                this.OooO0o.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.OooO = intValue;
    }
}
