package com.scwang.smart.refresh.layout.wrapper;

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
import com.scwang.smart.refresh.layout.api.RefreshContent;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.kernel.C4627R;
import com.scwang.smart.refresh.layout.listener.CoordinatorLayoutListener;
import com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider;
import com.scwang.smart.refresh.layout.simple.SimpleBoundaryDecider;
import com.scwang.smart.refresh.layout.util.DesignUtil;
import com.scwang.smart.refresh.layout.util.SmartUtil;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class RefreshContentWrapper implements RefreshContent, CoordinatorLayoutListener, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public View f32892a;

    /* renamed from: b */
    public View f32893b;

    /* renamed from: c */
    public View f32894c;

    /* renamed from: d */
    public View f32895d;

    /* renamed from: e */
    public View f32896e;

    /* renamed from: f */
    public int f32897f = 0;

    /* renamed from: g */
    public boolean f32898g = true;

    /* renamed from: h */
    public boolean f32899h = true;

    /* renamed from: i */
    public SimpleBoundaryDecider f32900i = new SimpleBoundaryDecider();

    public RefreshContentWrapper(@NonNull View view) {
        this.f32894c = view;
        this.f32893b = view;
        this.f32892a = view;
    }

    /* renamed from: a */
    public void m8464a(View view, RefreshKernel refreshKernel) {
        boolean isInEditMode = this.f32892a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = m8463a(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                DesignUtil.m8482a(view, refreshKernel, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f32894c = view2;
        }
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    /* renamed from: b */
    public boolean mo8458b() {
        return this.f32898g && this.f32900i.mo8503a(this.f32892a);
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    /* renamed from: c */
    public boolean mo8457c() {
        return this.f32899h && this.f32900i.mo8502b(this.f32892a);
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    @NonNull
    public View getView() {
        return this.f32892a;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (intValue - this.f32897f) * this.f32894c.getScaleY();
            if (this.f32894c instanceof AbsListView) {
                SmartUtil.m8473a((AbsListView) this.f32894c, (int) scaleY);
            } else {
                this.f32894c.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f32897f = intValue;
    }

    @Override // com.scwang.smart.refresh.layout.listener.CoordinatorLayoutListener
    /* renamed from: a */
    public void mo8459a(boolean z, boolean z2) {
        this.f32898g = z;
        this.f32899h = z2;
    }

    /* renamed from: a */
    public View m8463a(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && SmartUtil.m8478a(view3)) {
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
    public View m8465a(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (SmartUtil.m8474a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && SmartUtil.m8478a(childAt)) {
                        return childAt;
                    } else {
                        pointF.offset(pointF2.x, pointF2.y);
                        View a = m8465a(childAt, pointF, view2);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return a;
                    }
                }
            }
        }
        return view2;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    @NonNull
    /* renamed from: a */
    public View mo8469a() {
        return this.f32894c;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo8467a(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r7 == r1) goto L21
            android.view.View r4 = r5.f32893b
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
            if (r8 == r1) goto L3f
            android.view.View r1 = r5.f32893b
            android.view.View r8 = r1.findViewById(r8)
            if (r8 == 0) goto L3f
            if (r6 >= 0) goto L34
            float r7 = (float) r6
            r8.setTranslationY(r7)
            r7 = 1
            goto L3f
        L34:
            float r0 = r8.getTranslationY()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L3f
            r8.setTranslationY(r3)
        L3f:
            if (r7 != 0) goto L48
            android.view.View r7 = r5.f32893b
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L4d
        L48:
            android.view.View r7 = r5.f32893b
            r7.setTranslationY(r3)
        L4d:
            android.view.View r7 = r5.f32895d
            if (r7 == 0) goto L59
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L59:
            android.view.View r7 = r5.f32896e
            if (r7 == 0) goto L65
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.wrapper.RefreshContentWrapper.mo8467a(int, int, int):void");
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    /* renamed from: a */
    public void mo8466a(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f32892a.getLeft(), -this.f32892a.getTop());
        View view = this.f32894c;
        View view2 = this.f32892a;
        if (view != view2) {
            this.f32894c = m8465a(view2, pointF, view);
        }
        if (this.f32894c == this.f32892a) {
            this.f32900i.f32879a = null;
        } else {
            this.f32900i.f32879a = pointF;
        }
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    /* renamed from: a */
    public void mo8462a(RefreshKernel refreshKernel, View view, View view2) {
        m8464a(this.f32892a, refreshKernel);
        if (view != null || view2 != null) {
            this.f32895d = view;
            this.f32896e = view2;
            FrameLayout frameLayout = new FrameLayout(this.f32892a.getContext());
            int indexOfChild = refreshKernel.mo8512b().getLayout().indexOfChild(this.f32892a);
            refreshKernel.mo8512b().getLayout().removeView(this.f32892a);
            frameLayout.addView(this.f32892a, 0, new ViewGroup.LayoutParams(-1, -1));
            refreshKernel.mo8512b().getLayout().addView(frameLayout, indexOfChild, this.f32892a.getLayoutParams());
            this.f32892a = frameLayout;
            if (view != null) {
                view.setTag(C4627R.C4628id.srl_tag, "fixed-top");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild2 = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams.height = SmartUtil.m8470c(view);
                viewGroup.addView(new Space(this.f32892a.getContext()), indexOfChild2, layoutParams);
                frameLayout.addView(view, 1, layoutParams);
            }
            if (view2 != null) {
                view2.setTag(C4627R.C4628id.srl_tag, "fixed-bottom");
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild3 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
                layoutParams2.height = SmartUtil.m8470c(view2);
                viewGroup2.addView(new Space(this.f32892a.getContext()), indexOfChild3, layoutParams2);
                layoutParams3.gravity = 80;
                frameLayout.addView(view2, 1, layoutParams3);
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    /* renamed from: a */
    public void mo8461a(ScrollBoundaryDecider scrollBoundaryDecider) {
        if (scrollBoundaryDecider instanceof SimpleBoundaryDecider) {
            this.f32900i = (SimpleBoundaryDecider) scrollBoundaryDecider;
        } else {
            this.f32900i.f32880b = scrollBoundaryDecider;
        }
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    /* renamed from: a */
    public void mo8460a(boolean z) {
        this.f32900i.f32881c = z;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    /* renamed from: a */
    public ValueAnimator.AnimatorUpdateListener mo8468a(int i) {
        View view = this.f32894c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !view.canScrollVertically(1)) && (i <= 0 || !this.f32894c.canScrollVertically(-1))) {
            return null;
        }
        this.f32897f = i;
        return this;
    }
}
