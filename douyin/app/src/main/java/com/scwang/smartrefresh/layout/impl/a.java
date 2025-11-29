package com.scwang.smartrefresh.layout.impl;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.s;
import androidx.core.view.w;
import androidx.legacy.widget.Space;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smartrefresh.layout.b.e;
import com.scwang.smartrefresh.layout.b.i;
import com.scwang.smartrefresh.layout.b.k;
import com.scwang.smartrefresh.layout.d.c;
import com.scwang.smartrefresh.layout.d.d;
import java.util.Collections;
import java.util.LinkedList;

/* compiled from: RefreshContentWrapper.java */
/* loaded from: classes2.dex */
public class a implements e, com.scwang.smartrefresh.layout.c.a, ValueAnimator.AnimatorUpdateListener {
    protected View o0;
    protected View p0;
    protected View q0;
    protected View r0;
    protected View s0;
    protected int t0 = 0;
    protected boolean u0 = true;
    protected boolean v0 = true;
    protected b w0 = new b();

    public a(@NonNull View view) {
        this.q0 = view;
        this.p0 = view;
        this.o0 = view;
    }

    protected void a(View view, i iVar) {
        boolean isInEditMode = this.o0.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof w) || (view2 instanceof s))) {
                break;
            }
            view = a(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                c.a(view, iVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.q0 = view2;
        }
    }

    @Override // com.scwang.smartrefresh.layout.b.e
    public boolean b() {
        return this.u0 && this.w0.a(this.o0);
    }

    @Override // com.scwang.smartrefresh.layout.b.e
    public boolean c() {
        return this.v0 && this.w0.b(this.o0);
    }

    @Override // com.scwang.smartrefresh.layout.b.e
    @NonNull
    public View getView() {
        return this.o0;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            if (this.q0 instanceof AbsListView) {
                com.scwang.smartrefresh.layout.d.e.a((AbsListView) this.q0, intValue - this.t0);
            } else {
                this.q0.scrollBy(0, intValue - this.t0);
            }
        } catch (Throwable unused) {
        }
        this.t0 = intValue;
    }

    @Override // com.scwang.smartrefresh.layout.b.e
    public void b(boolean z) {
        this.w0.f9438c = z;
    }

    @Override // com.scwang.smartrefresh.layout.c.a
    public void a(boolean z, boolean z2) {
        this.u0 = z;
        this.v0 = z2;
    }

    protected View a(View view, boolean z) {
        LinkedList linkedList = new LinkedList(Collections.singletonList(view));
        View view2 = null;
        while (!linkedList.isEmpty() && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && com.scwang.smartrefresh.layout.d.e.a(view3)) {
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

    protected View a(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (d.a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && com.scwang.smartrefresh.layout.d.e.a(childAt)) {
                        return childAt;
                    } else {
                        pointF.offset(pointF2.x, pointF2.y);
                        View a2 = a(childAt, pointF, view2);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return a2;
                    }
                }
            }
        }
        return view2;
    }

    @Override // com.scwang.smartrefresh.layout.b.e
    @NonNull
    public View a() {
        return this.q0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // com.scwang.smartrefresh.layout.b.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r7 == r1) goto L_0x0021
            android.view.View r4 = r5.p0
            android.view.View r7 = r4.findViewById(r7)
            if (r7 == 0) goto L_0x0021
            if (r6 <= 0) goto L_0x0016
            float r4 = (float) r6
            r7.setTranslationY(r4)
            r7 = 1
            goto L_0x0022
        L_0x0016:
            float r4 = r7.getTranslationY()
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 <= 0) goto L_0x0021
            r7.setTranslationY(r3)
        L_0x0021:
            r7 = 0
        L_0x0022:
            if (r8 == r1) goto L_0x003f
            android.view.View r1 = r5.p0
            android.view.View r8 = r1.findViewById(r8)
            if (r8 == 0) goto L_0x003f
            if (r6 >= 0) goto L_0x0034
            float r7 = (float) r6
            r8.setTranslationY(r7)
            r7 = 1
            goto L_0x003f
        L_0x0034:
            float r0 = r8.getTranslationY()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x003f
            r8.setTranslationY(r3)
        L_0x003f:
            if (r7 != 0) goto L_0x0048
            android.view.View r7 = r5.p0
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L_0x004d
        L_0x0048:
            android.view.View r7 = r5.p0
            r7.setTranslationY(r3)
        L_0x004d:
            android.view.View r7 = r5.r0
            if (r7 == 0) goto L_0x0059
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L_0x0059:
            android.view.View r7 = r5.s0
            if (r7 == 0) goto L_0x0065
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.impl.a.a(int, int, int):void");
    }

    @Override // com.scwang.smartrefresh.layout.b.e
    public void a(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.o0.getLeft(), -this.o0.getTop());
        View view = this.q0;
        View view2 = this.o0;
        if (view != view2) {
            this.q0 = a(view2, pointF, view);
        }
        if (this.q0 == this.o0) {
            this.w0.f9436a = null;
        } else {
            this.w0.f9436a = pointF;
        }
    }

    @Override // com.scwang.smartrefresh.layout.b.e
    public void a(i iVar, View view, View view2) {
        a(this.o0, iVar);
        if (view != null || view2 != null) {
            this.r0 = view;
            this.s0 = view2;
            FrameLayout frameLayout = new FrameLayout(this.o0.getContext());
            iVar.c().getLayout().removeView(this.o0);
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            frameLayout.addView(this.o0, -1, -1);
            iVar.c().getLayout().addView(frameLayout, layoutParams);
            this.o0 = frameLayout;
            if (view != null) {
                view.setClickable(true);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams2.height = com.scwang.smartrefresh.layout.d.e.c(view);
                viewGroup.addView(new Space(this.o0.getContext()), indexOfChild, layoutParams2);
                frameLayout.addView(view);
            }
            if (view2 != null) {
                view2.setClickable(true);
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild2 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(layoutParams3);
                layoutParams3.height = com.scwang.smartrefresh.layout.d.e.c(view2);
                viewGroup2.addView(new Space(this.o0.getContext()), indexOfChild2, layoutParams3);
                layoutParams4.gravity = 80;
                frameLayout.addView(view2, layoutParams4);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.b.e
    public void a(k kVar) {
        if (kVar instanceof b) {
            this.w0 = (b) kVar;
        } else {
            this.w0.f9437b = kVar;
        }
    }

    @Override // com.scwang.smartrefresh.layout.b.e
    public ValueAnimator.AnimatorUpdateListener a(int i) {
        View view = this.q0;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !d.a(view)) && (i <= 0 || !d.b(this.q0))) {
            return null;
        }
        this.t0 = i;
        return this;
    }
}
