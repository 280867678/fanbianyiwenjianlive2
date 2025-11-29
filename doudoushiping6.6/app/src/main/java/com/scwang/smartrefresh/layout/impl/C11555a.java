package com.scwang.smartrefresh.layout.impl;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.view.NestedScrollingChild;
import android.support.p019v4.view.NestedScrollingParent;
import android.support.p019v4.view.ViewPager;
import android.support.p019v4.widget.Space;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11531e;
import com.scwang.smartrefresh.layout.p316a.AbstractC11535i;
import com.scwang.smartrefresh.layout.p316a.AbstractC11537k;
import com.scwang.smartrefresh.layout.p317b.AbstractC11538a;
import com.scwang.smartrefresh.layout.p318c.C11545a;
import com.scwang.smartrefresh.layout.p318c.animationInterpolatorC11547b;
import java.util.LinkedList;

/* renamed from: com.scwang.smartrefresh.layout.impl.a */
/* loaded from: classes4.dex */
public class C11555a implements ValueAnimator.AnimatorUpdateListener, AbstractC11531e, AbstractC11538a {

    /* renamed from: a */
    protected View f39622a;

    /* renamed from: b */
    protected View f39623b;

    /* renamed from: c */
    protected View f39624c;

    /* renamed from: d */
    protected View f39625d;

    /* renamed from: e */
    protected View f39626e;

    /* renamed from: f */
    protected int f39627f = 0;

    /* renamed from: g */
    protected boolean f39628g = true;

    /* renamed from: h */
    protected boolean f39629h = true;

    /* renamed from: i */
    protected C11556b f39630i = new C11556b();

    public C11555a(@AbstractC0208af View view) {
        this.f39624c = view;
        this.f39623b = view;
        this.f39622a = view;
    }

    /* renamed from: a */
    protected void m33265a(View view, AbstractC11535i iVar) {
        boolean isInEditMode = this.f39622a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = m33264a(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                C11545a.m33317a(view, iVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f39624c = view2;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11538a
    /* renamed from: a */
    public void mo33260a(boolean z, boolean z2) {
        this.f39628g = z;
        this.f39629h = z2;
    }

    /* renamed from: a */
    protected View m33264a(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = linkedList;
        linkedList2.add(view);
        View view2 = null;
        while (linkedList2.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && animationInterpolatorC11547b.m33305c(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        linkedList2.add(viewGroup.getChildAt(i));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    /* renamed from: a */
    protected View m33266a(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (animationInterpolatorC11547b.m33310a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && animationInterpolatorC11547b.m33305c(childAt)) {
                        return childAt;
                    } else {
                        pointF.offset(pointF2.x, pointF2.y);
                        View a = m33266a(childAt, pointF, view2);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return a;
                    }
                }
            }
        }
        return view2;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11531e
    @AbstractC0208af
    /* renamed from: a */
    public View mo33270a() {
        return this.f39622a;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11531e
    @AbstractC0208af
    /* renamed from: b */
    public View mo33259b() {
        return this.f39624c;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11531e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo33268a(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r7 == r1) goto L21
            android.view.View r4 = r5.f39623b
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
            android.view.View r1 = r5.f39623b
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
            android.view.View r7 = r5.f39623b
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L4d
        L48:
            android.view.View r7 = r5.f39623b
            r7.setTranslationY(r3)
        L4d:
            android.view.View r7 = r5.f39625d
            if (r7 == 0) goto L59
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L59:
            android.view.View r7 = r5.f39626e
            if (r7 == 0) goto L65
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.impl.C11555a.mo33268a(int, int, int):void");
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11531e
    /* renamed from: c */
    public boolean mo33258c() {
        return this.f39628g && this.f39630i.mo33256a(this.f39622a);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11531e
    /* renamed from: d */
    public boolean mo33257d() {
        return this.f39629h && this.f39630i.mo33255b(this.f39622a);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11531e
    /* renamed from: a */
    public void mo33267a(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f39622a.getLeft(), -this.f39622a.getTop());
        View view = this.f39624c;
        View view2 = this.f39622a;
        if (view != view2) {
            this.f39624c = m33266a(view2, pointF, view);
        }
        if (this.f39624c == this.f39622a) {
            this.f39630i.f39631a = null;
        } else {
            this.f39630i.f39631a = pointF;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11531e
    /* renamed from: a */
    public void mo33263a(AbstractC11535i iVar, View view, View view2) {
        m33265a(this.f39622a, iVar);
        if (view != null || view2 != null) {
            this.f39625d = view;
            this.f39626e = view2;
            FrameLayout frameLayout = new FrameLayout(this.f39622a.getContext());
            int indexOfChild = iVar.mo33399a().getLayout().indexOfChild(this.f39622a);
            iVar.mo33399a().getLayout().removeView(this.f39622a);
            frameLayout.addView(this.f39622a, 0, new ViewGroup.LayoutParams(-1, -1));
            iVar.mo33399a().getLayout().addView(frameLayout, indexOfChild, this.f39622a.getLayoutParams());
            this.f39622a = frameLayout;
            if (view != null) {
                view.setTag("fixed-top");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild2 = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams.height = animationInterpolatorC11547b.m33314a(view);
                viewGroup.addView(new Space(this.f39622a.getContext()), indexOfChild2, layoutParams);
                frameLayout.addView(view, 1, layoutParams);
            }
            if (view2 != null) {
                view2.setTag("fixed-bottom");
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild3 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
                layoutParams2.height = animationInterpolatorC11547b.m33314a(view2);
                viewGroup2.addView(new Space(this.f39622a.getContext()), indexOfChild3, layoutParams2);
                layoutParams3.gravity = 80;
                frameLayout.addView(view2, 1, layoutParams3);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11531e
    /* renamed from: a */
    public void mo33262a(AbstractC11537k kVar) {
        if (kVar instanceof C11556b) {
            this.f39630i = (C11556b) kVar;
        } else {
            this.f39630i.f39632b = kVar;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11531e
    /* renamed from: a */
    public void mo33261a(boolean z) {
        this.f39630i.f39633c = z;
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11531e
    /* renamed from: a */
    public ValueAnimator.AnimatorUpdateListener mo33269a(int i) {
        View view = this.f39624c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !animationInterpolatorC11547b.m33306b(view, 1)) && (i <= 0 || !animationInterpolatorC11547b.m33306b(this.f39624c, -1))) {
            return null;
        }
        this.f39627f = i;
        return this;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (intValue - this.f39627f) * this.f39624c.getScaleY();
            if (this.f39624c instanceof AbsListView) {
                animationInterpolatorC11547b.m33309a((AbsListView) this.f39624c, (int) scaleY);
            } else {
                this.f39624c.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f39627f = intValue;
    }
}
