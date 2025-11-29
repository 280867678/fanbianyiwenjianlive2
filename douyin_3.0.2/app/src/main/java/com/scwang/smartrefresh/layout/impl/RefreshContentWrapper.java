package com.scwang.smartrefresh.layout.impl;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.legacy.widget.Space;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smartrefresh.layout.p288a.RefreshContent;
import com.scwang.smartrefresh.layout.p288a.RefreshKernel;
import com.scwang.smartrefresh.layout.p288a.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.p289b.CoordinatorLayoutListener;
import com.scwang.smartrefresh.layout.p290c.DesignUtil;
import com.scwang.smartrefresh.layout.p290c.ScrollBoundaryUtil;
import com.scwang.smartrefresh.layout.p290c.SmartUtil;
import java.util.Collections;
import java.util.LinkedList;

/* renamed from: com.scwang.smartrefresh.layout.impl.a */
/* loaded from: classes2.dex */
public class RefreshContentWrapper implements ValueAnimator.AnimatorUpdateListener, RefreshContent, CoordinatorLayoutListener {

    /* renamed from: a */
    protected View f29924a;

    /* renamed from: b */
    protected View f29925b;

    /* renamed from: c */
    protected View f29926c;

    /* renamed from: d */
    protected View f29927d;

    /* renamed from: e */
    protected View f29928e;

    /* renamed from: f */
    protected int f29929f = 0;

    /* renamed from: g */
    protected boolean f29930g = true;

    /* renamed from: h */
    protected boolean f29931h = true;

    /* renamed from: i */
    protected ScrollBoundaryDeciderAdapter f29932i = new ScrollBoundaryDeciderAdapter();

    public RefreshContentWrapper(@NonNull View view) {
        this.f29926c = view;
        this.f29925b = view;
        this.f29924a = view;
    }

    /* renamed from: a */
    protected void m5829a(View view, RefreshKernel iVar) {
        boolean isInEditMode = this.f29924a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = m5828a(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                DesignUtil.m5881a(view, iVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f29926c = view2;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p289b.CoordinatorLayoutListener
    /* renamed from: a */
    public void mo5824a(boolean z, boolean z2) {
        this.f29930g = z;
        this.f29931h = z2;
    }

    /* renamed from: a */
    protected View m5828a(View view, boolean z) {
        LinkedList linkedList = new LinkedList(Collections.singletonList(view));
        View view2 = null;
        while (!linkedList.isEmpty() && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && SmartUtil.m5868c(view3)) {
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

    /* renamed from: a */
    protected View m5830a(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (ScrollBoundaryUtil.m5875a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && SmartUtil.m5868c(childAt)) {
                        return childAt;
                    } else {
                        pointF.offset(pointF2.x, pointF2.y);
                        View a = m5830a(childAt, pointF, view2);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return a;
                    }
                }
            }
        }
        return view2;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshContent
    @NonNull
    /* renamed from: a */
    public View mo5834a() {
        return this.f29924a;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshContent
    @NonNull
    /* renamed from: b */
    public View mo5823b() {
        return this.f29926c;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // com.scwang.smartrefresh.layout.p288a.RefreshContent
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo5832a(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r7 == r1) goto L_0x0021
            android.view.View r4 = r5.f29925b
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
            android.view.View r1 = r5.f29925b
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
            android.view.View r7 = r5.f29925b
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L_0x004d
        L_0x0048:
            android.view.View r7 = r5.f29925b
            r7.setTranslationY(r3)
        L_0x004d:
            android.view.View r7 = r5.f29927d
            if (r7 == 0) goto L_0x0059
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L_0x0059:
            android.view.View r7 = r5.f29928e
            if (r7 == 0) goto L_0x0065
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.impl.RefreshContentWrapper.mo5832a(int, int, int):void");
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshContent
    /* renamed from: c */
    public boolean mo5822c() {
        return this.f29930g && this.f29932i.mo5820a(this.f29924a);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshContent
    /* renamed from: d */
    public boolean mo5821d() {
        return this.f29931h && this.f29932i.mo5819b(this.f29924a);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshContent
    /* renamed from: a */
    public void mo5831a(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f29924a.getLeft(), -this.f29924a.getTop());
        View view = this.f29926c;
        View view2 = this.f29924a;
        if (view != view2) {
            this.f29926c = m5830a(view2, pointF, view);
        }
        if (this.f29926c == this.f29924a) {
            this.f29932i.f29933a = null;
        } else {
            this.f29932i.f29933a = pointF;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshContent
    /* renamed from: a */
    public void mo5827a(RefreshKernel iVar, View view, View view2) {
        m5829a(this.f29924a, iVar);
        if (view != null || view2 != null) {
            this.f29927d = view;
            this.f29928e = view2;
            FrameLayout frameLayout = new FrameLayout(this.f29924a.getContext());
            iVar.mo5969a().getLayout().removeView(this.f29924a);
            ViewGroup.LayoutParams layoutParams = this.f29924a.getLayoutParams();
            frameLayout.addView(this.f29924a, -1, -1);
            iVar.mo5969a().getLayout().addView(frameLayout, layoutParams);
            this.f29924a = frameLayout;
            if (view != null) {
                view.setClickable(true);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams2.height = SmartUtil.m5872a(view);
                viewGroup.addView(new Space(this.f29924a.getContext()), indexOfChild, layoutParams2);
                frameLayout.addView(view);
            }
            if (view2 != null) {
                view2.setClickable(true);
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild2 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(layoutParams3);
                layoutParams3.height = SmartUtil.m5872a(view2);
                viewGroup2.addView(new Space(this.f29924a.getContext()), indexOfChild2, layoutParams3);
                layoutParams4.gravity = 80;
                frameLayout.addView(view2, layoutParams4);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshContent
    /* renamed from: a */
    public void mo5826a(ScrollBoundaryDecider kVar) {
        if (kVar instanceof ScrollBoundaryDeciderAdapter) {
            this.f29932i = (ScrollBoundaryDeciderAdapter) kVar;
        } else {
            this.f29932i.f29934b = kVar;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshContent
    /* renamed from: a */
    public void mo5825a(boolean z) {
        this.f29932i.f29935c = z;
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshContent
    /* renamed from: a */
    public ValueAnimator.AnimatorUpdateListener mo5833a(int i) {
        View view = this.f29926c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !ScrollBoundaryUtil.m5874b(view)) && (i <= 0 || !ScrollBoundaryUtil.m5878a(this.f29926c))) {
            return null;
        }
        this.f29929f = i;
        return this;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            if (this.f29926c instanceof AbsListView) {
                SmartUtil.m5870a((AbsListView) this.f29926c, intValue - this.f29929f);
            } else {
                this.f29926c.scrollBy(0, intValue - this.f29929f);
            }
        } catch (Throwable unused) {
        }
        this.f29929f = intValue;
    }
}
