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
import com.scwang.smartrefresh.layout.p317a.RefreshContent;
import com.scwang.smartrefresh.layout.p317a.RefreshKernel;
import com.scwang.smartrefresh.layout.p317a.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.p318b.CoordinatorLayoutListener;
import com.scwang.smartrefresh.layout.p319c.DesignUtil;
import com.scwang.smartrefresh.layout.p319c.ScrollBoundaryUtil;
import com.scwang.smartrefresh.layout.p319c.SmartUtil;
import java.util.Collections;
import java.util.LinkedList;

/* renamed from: com.scwang.smartrefresh.layout.impl.a */
/* loaded from: classes2.dex */
public class RefreshContentWrapper implements ValueAnimator.AnimatorUpdateListener, RefreshContent, CoordinatorLayoutListener {

    /* renamed from: a */
    protected View f33557a;

    /* renamed from: b */
    protected View f33558b;

    /* renamed from: c */
    protected View f33559c;

    /* renamed from: d */
    protected View f33560d;

    /* renamed from: e */
    protected View f33561e;

    /* renamed from: f */
    protected int f33562f = 0;

    /* renamed from: g */
    protected boolean f33563g = true;

    /* renamed from: h */
    protected boolean f33564h = true;

    /* renamed from: i */
    protected ScrollBoundaryDeciderAdapter f33565i = new ScrollBoundaryDeciderAdapter();

    public RefreshContentWrapper(@NonNull View view) {
        this.f33559c = view;
        this.f33558b = view;
        this.f33557a = view;
    }

    /* renamed from: a */
    protected void m5750a(View view, RefreshKernel iVar) {
        boolean isInEditMode = this.f33557a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = m5749a(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                DesignUtil.m5802a(view, iVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f33559c = view2;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p318b.CoordinatorLayoutListener
    /* renamed from: a */
    public void mo5745a(boolean z, boolean z2) {
        this.f33563g = z;
        this.f33564h = z2;
    }

    /* renamed from: a */
    protected View m5749a(View view, boolean z) {
        LinkedList linkedList = new LinkedList(Collections.singletonList(view));
        View view2 = null;
        while (!linkedList.isEmpty() && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && SmartUtil.m5789c(view3)) {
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
    protected View m5751a(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (ScrollBoundaryUtil.m5796a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && SmartUtil.m5789c(childAt)) {
                        return childAt;
                    } else {
                        pointF.offset(pointF2.x, pointF2.y);
                        View a = m5751a(childAt, pointF, view2);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return a;
                    }
                }
            }
        }
        return view2;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshContent
    @NonNull
    /* renamed from: a */
    public View mo5755a() {
        return this.f33557a;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshContent
    @NonNull
    /* renamed from: b */
    public View mo5744b() {
        return this.f33559c;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // com.scwang.smartrefresh.layout.p317a.RefreshContent
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo5753a(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r7 == r1) goto L_0x0021
            android.view.View r4 = r5.f33558b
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
            android.view.View r1 = r5.f33558b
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
            android.view.View r7 = r5.f33558b
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L_0x004d
        L_0x0048:
            android.view.View r7 = r5.f33558b
            r7.setTranslationY(r3)
        L_0x004d:
            android.view.View r7 = r5.f33560d
            if (r7 == 0) goto L_0x0059
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L_0x0059:
            android.view.View r7 = r5.f33561e
            if (r7 == 0) goto L_0x0065
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.impl.RefreshContentWrapper.mo5753a(int, int, int):void");
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshContent
    /* renamed from: c */
    public boolean mo5743c() {
        return this.f33563g && this.f33565i.mo5741a(this.f33557a);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshContent
    /* renamed from: d */
    public boolean mo5742d() {
        return this.f33564h && this.f33565i.mo5740b(this.f33557a);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshContent
    /* renamed from: a */
    public void mo5752a(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f33557a.getLeft(), -this.f33557a.getTop());
        View view = this.f33559c;
        View view2 = this.f33557a;
        if (view != view2) {
            this.f33559c = m5751a(view2, pointF, view);
        }
        if (this.f33559c == this.f33557a) {
            this.f33565i.f33566a = null;
        } else {
            this.f33565i.f33566a = pointF;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshContent
    /* renamed from: a */
    public void mo5748a(RefreshKernel iVar, View view, View view2) {
        m5750a(this.f33557a, iVar);
        if (view != null || view2 != null) {
            this.f33560d = view;
            this.f33561e = view2;
            FrameLayout frameLayout = new FrameLayout(this.f33557a.getContext());
            iVar.mo5890a().getLayout().removeView(this.f33557a);
            ViewGroup.LayoutParams layoutParams = this.f33557a.getLayoutParams();
            frameLayout.addView(this.f33557a, -1, -1);
            iVar.mo5890a().getLayout().addView(frameLayout, layoutParams);
            this.f33557a = frameLayout;
            if (view != null) {
                view.setClickable(true);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams2.height = SmartUtil.m5793a(view);
                viewGroup.addView(new Space(this.f33557a.getContext()), indexOfChild, layoutParams2);
                frameLayout.addView(view);
            }
            if (view2 != null) {
                view2.setClickable(true);
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild2 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(layoutParams3);
                layoutParams3.height = SmartUtil.m5793a(view2);
                viewGroup2.addView(new Space(this.f33557a.getContext()), indexOfChild2, layoutParams3);
                layoutParams4.gravity = 80;
                frameLayout.addView(view2, layoutParams4);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshContent
    /* renamed from: a */
    public void mo5747a(ScrollBoundaryDecider kVar) {
        if (kVar instanceof ScrollBoundaryDeciderAdapter) {
            this.f33565i = (ScrollBoundaryDeciderAdapter) kVar;
        } else {
            this.f33565i.f33567b = kVar;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshContent
    /* renamed from: a */
    public void mo5746a(boolean z) {
        this.f33565i.f33568c = z;
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshContent
    /* renamed from: a */
    public ValueAnimator.AnimatorUpdateListener mo5754a(int i) {
        View view = this.f33559c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !ScrollBoundaryUtil.m5795b(view)) && (i <= 0 || !ScrollBoundaryUtil.m5799a(this.f33559c))) {
            return null;
        }
        this.f33562f = i;
        return this;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            if (this.f33559c instanceof AbsListView) {
                SmartUtil.m5791a((AbsListView) this.f33559c, intValue - this.f33562f);
            } else {
                this.f33559c.scrollBy(0, intValue - this.f33562f);
            }
        } catch (Throwable unused) {
        }
        this.f33562f = intValue;
    }
}
