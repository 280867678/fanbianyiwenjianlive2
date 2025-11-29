package com.scwang.smartrefresh.layout.p394c;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.support.p025v4.view.NestedScrollingChild;
import android.support.p025v4.view.NestedScrollingParent;
import android.support.p025v4.view.ViewPager;
import android.support.p025v4.widget.Space;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshContent;
import com.scwang.smartrefresh.layout.p392a.RefreshKernel;
import com.scwang.smartrefresh.layout.p392a.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.p396e.CoordinatorLayoutListener;
import com.scwang.smartrefresh.layout.p397f.DesignUtil;
import com.scwang.smartrefresh.layout.p397f.ScrollBoundaryUtil;
import com.scwang.smartrefresh.layout.p397f.SmartUtil;
import java.util.Collections;
import java.util.LinkedList;

/* renamed from: com.scwang.smartrefresh.layout.c.a */
/* loaded from: classes.dex */
public class RefreshContentWrapper implements ValueAnimator.AnimatorUpdateListener, RefreshContent, CoordinatorLayoutListener {

    /* renamed from: a */
    protected View f17726a;

    /* renamed from: b */
    protected View f17727b;

    /* renamed from: c */
    protected View f17728c;

    /* renamed from: d */
    protected View f17729d;

    /* renamed from: e */
    protected View f17730e;

    /* renamed from: f */
    protected int f17731f = 0;

    /* renamed from: g */
    protected boolean f17732g = true;

    /* renamed from: h */
    protected boolean f17733h = true;

    /* renamed from: i */
    protected ScrollBoundaryDeciderAdapter f17734i = new ScrollBoundaryDeciderAdapter();

    public RefreshContentWrapper(View view) {
        this.f17728c = view;
        this.f17727b = view;
        this.f17726a = view;
    }

    /* renamed from: a */
    protected void m6513a(View view, RefreshKernel hVar) {
        boolean isInEditMode = this.f17726a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = m6512a(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                DesignUtil.m6487a(view, hVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f17728c = view2;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p396e.CoordinatorLayoutListener
    /* renamed from: a */
    public void mo6499a(boolean z, boolean z2) {
        this.f17732g = z;
        this.f17733h = z2;
    }

    /* renamed from: a */
    protected View m6512a(View view, boolean z) {
        LinkedList linkedList = new LinkedList(Collections.singletonList(view));
        View view2 = null;
        while (!linkedList.isEmpty() && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && SmartUtil.m6475c(view3)) {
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
    protected View m6514a(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (ScrollBoundaryUtil.m6481a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && SmartUtil.m6475c(childAt)) {
                        return childAt;
                    } else {
                        pointF.offset(pointF2.x, pointF2.y);
                        View a = m6514a(childAt, pointF, view2);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return a;
                    }
                }
            }
        }
        return view2;
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshContent
    /* renamed from: a */
    public View mo6518a() {
        return this.f17726a;
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshContent
    /* renamed from: b */
    public View mo6508b() {
        return this.f17728c;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // com.scwang.smartrefresh.layout.p392a.RefreshContent
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6516a(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r7 == r1) goto L_0x0021
            android.view.View r4 = r5.f17727b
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
            android.view.View r1 = r5.f17727b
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
            android.view.View r7 = r5.f17727b
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L_0x004d
        L_0x0048:
            android.view.View r7 = r5.f17727b
            r7.setTranslationY(r3)
        L_0x004d:
            android.view.View r7 = r5.f17729d
            if (r7 == 0) goto L_0x0059
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L_0x0059:
            android.view.View r7 = r5.f17730e
            if (r7 == 0) goto L_0x0065
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.p394c.RefreshContentWrapper.mo6516a(int, int, int):void");
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshContent
    /* renamed from: c */
    public boolean mo6507c() {
        return this.f17732g && this.f17734i.mo6505a(this.f17726a);
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshContent
    /* renamed from: d */
    public boolean mo6506d() {
        return this.f17733h && this.f17734i.mo6504b(this.f17726a);
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshContent
    /* renamed from: a */
    public void mo6515a(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f17726a.getLeft(), -this.f17726a.getTop());
        View view = this.f17728c;
        View view2 = this.f17726a;
        if (view != view2) {
            this.f17728c = m6514a(view2, pointF, view);
        }
        if (this.f17728c == this.f17726a) {
            this.f17734i.f17735a = null;
        } else {
            this.f17734i.f17735a = pointF;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshContent
    /* renamed from: a */
    public void mo6511a(RefreshKernel hVar, View view, View view2) {
        m6513a(this.f17726a, hVar);
        if (view != null || view2 != null) {
            this.f17729d = view;
            this.f17730e = view2;
            FrameLayout frameLayout = new FrameLayout(this.f17726a.getContext());
            hVar.mo6536a().getLayout().removeView(this.f17726a);
            ViewGroup.LayoutParams layoutParams = this.f17726a.getLayoutParams();
            frameLayout.addView(this.f17726a, -1, -1);
            hVar.mo6536a().getLayout().addView(frameLayout, layoutParams);
            this.f17726a = frameLayout;
            if (view != null) {
                view.setClickable(true);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams2.height = SmartUtil.m6479a(view);
                viewGroup.addView(new Space(this.f17726a.getContext()), indexOfChild, layoutParams2);
                frameLayout.addView(view);
            }
            if (view2 != null) {
                view2.setClickable(true);
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild2 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(layoutParams3);
                layoutParams3.height = SmartUtil.m6479a(view2);
                viewGroup2.addView(new Space(this.f17726a.getContext()), indexOfChild2, layoutParams3);
                layoutParams4.gravity = 80;
                frameLayout.addView(view2, layoutParams4);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshContent
    /* renamed from: a */
    public void mo6510a(ScrollBoundaryDecider jVar) {
        if (jVar instanceof ScrollBoundaryDeciderAdapter) {
            this.f17734i = (ScrollBoundaryDeciderAdapter) jVar;
        } else {
            this.f17734i.f17736b = jVar;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshContent
    /* renamed from: a */
    public void mo6509a(boolean z) {
        this.f17734i.f17737c = z;
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshContent
    /* renamed from: a */
    public ValueAnimator.AnimatorUpdateListener mo6517a(int i) {
        View view = this.f17728c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !ScrollBoundaryUtil.m6480b(view)) && (i <= 0 || !ScrollBoundaryUtil.m6484a(this.f17728c))) {
            return null;
        }
        this.f17731f = i;
        return this;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            if (this.f17728c instanceof AbsListView) {
                SmartUtil.m6477a((AbsListView) this.f17728c, intValue - this.f17731f);
            } else {
                this.f17728c.scrollBy(0, intValue - this.f17731f);
            }
        } catch (Throwable unused) {
        }
        this.f17731f = intValue;
    }
}
