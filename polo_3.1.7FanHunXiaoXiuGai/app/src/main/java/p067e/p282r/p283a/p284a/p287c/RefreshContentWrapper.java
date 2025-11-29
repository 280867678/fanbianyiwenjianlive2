package p067e.p282r.p283a.p284a.p287c;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.support.annotation.NonNull;
import android.support.p001v4.view.NestedScrollingChild;
import android.support.p001v4.view.NestedScrollingParent;
import android.support.p001v4.view.ViewPager;
import android.support.p001v4.widget.Space;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import java.util.LinkedList;
import p067e.p282r.p283a.p284a.p285a.RefreshContent;
import p067e.p282r.p283a.p284a.p285a.RefreshKernel;
import p067e.p282r.p283a.p284a.p285a.ScrollBoundaryDecider;
import p067e.p282r.p283a.p284a.p289e.CoordinatorLayoutListener;
import p067e.p282r.p283a.p284a.p290f.DesignUtil;
import p067e.p282r.p283a.p284a.p290f.SmartUtil;

/* renamed from: e.r.a.a.c.a */
/* loaded from: classes.dex */
public class RefreshContentWrapper implements RefreshContent, CoordinatorLayoutListener, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: b */
    public View f17384b;

    /* renamed from: c */
    public View f17385c;

    /* renamed from: d */
    public View f17386d;

    /* renamed from: e */
    public View f17387e;

    /* renamed from: f */
    public View f17388f;

    /* renamed from: g */
    public int f17389g = 0;

    /* renamed from: h */
    public boolean f17390h = true;

    /* renamed from: i */
    public boolean f17391i = true;

    /* renamed from: j */
    public ScrollBoundaryDeciderAdapter f17392j = new ScrollBoundaryDeciderAdapter();

    public RefreshContentWrapper(@NonNull View view) {
        this.f17386d = view;
        this.f17385c = view;
        this.f17384b = view;
    }

    /* renamed from: a */
    public void m4735a(View view, RefreshKernel iVar) {
        boolean isInEditMode = this.f17384b.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = m4734a(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                DesignUtil.m4719a(view, iVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f17386d = view2;
        }
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshContent
    public boolean canLoadMore() {
        return this.f17391i && this.f17392j.canLoadMore(this.f17384b);
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshContent
    public boolean canRefresh() {
        return this.f17390h && this.f17392j.canRefresh(this.f17384b);
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshContent
    @NonNull
    public View getScrollableView() {
        return this.f17386d;
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshContent
    @NonNull
    public View getView() {
        return this.f17384b;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // p067e.p282r.p283a.p284a.p285a.RefreshContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void moveSpinner(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r7 == r1) goto L_0x0021
            android.view.View r4 = r5.f17385c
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
            android.view.View r1 = r5.f17385c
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
            android.view.View r7 = r5.f17385c
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L_0x004d
        L_0x0048:
            android.view.View r7 = r5.f17385c
            r7.setTranslationY(r3)
        L_0x004d:
            android.view.View r7 = r5.f17387e
            if (r7 == 0) goto L_0x0059
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L_0x0059:
            android.view.View r7 = r5.f17388f
            if (r7 == 0) goto L_0x0065
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p282r.p283a.p284a.p287c.RefreshContentWrapper.moveSpinner(int, int, int):void");
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshContent
    public void onActionDown(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f17384b.getLeft(), -this.f17384b.getTop());
        View view = this.f17386d;
        View view2 = this.f17384b;
        if (view != view2) {
            this.f17386d = m4736a(view2, pointF, view);
        }
        if (this.f17386d == this.f17384b) {
            this.f17392j.f17393a = null;
        } else {
            this.f17392j.f17393a = pointF;
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (intValue - this.f17389g) * this.f17386d.getScaleY();
            if (this.f17386d instanceof AbsListView) {
                SmartUtil.m4711a((AbsListView) this.f17386d, (int) scaleY);
            } else {
                this.f17386d.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f17389g = intValue;
    }

    @Override // p067e.p282r.p283a.p284a.p289e.CoordinatorLayoutListener
    public void onCoordinatorUpdate(boolean z, boolean z2) {
        this.f17390h = z;
        this.f17391i = z2;
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshContent
    public ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int i) {
        View view = this.f17386d;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !SmartUtil.m4715a(view, 1)) && (i <= 0 || !SmartUtil.m4715a(this.f17386d, -1))) {
            return null;
        }
        this.f17389g = i;
        return this;
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshContent
    public void setEnableLoadMoreWhenContentNotFull(boolean z) {
        this.f17392j.f17395c = z;
    }

    /* renamed from: a */
    public View m4734a(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && SmartUtil.m4716a(view3)) {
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
    public View m4736a(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (SmartUtil.m4712a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && SmartUtil.m4716a(childAt)) {
                        return childAt;
                    } else {
                        pointF.offset(pointF2.x, pointF2.y);
                        View a = m4736a(childAt, pointF, view2);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return a;
                    }
                }
            }
        }
        return view2;
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshContent
    /* renamed from: a */
    public void mo4733a(RefreshKernel iVar, View view, View view2) {
        m4735a(this.f17384b, iVar);
        if (view != null || view2 != null) {
            this.f17387e = view;
            this.f17388f = view2;
            FrameLayout frameLayout = new FrameLayout(this.f17384b.getContext());
            int indexOfChild = iVar.getRefreshLayout().getLayout().indexOfChild(this.f17384b);
            iVar.getRefreshLayout().getLayout().removeView(this.f17384b);
            frameLayout.addView(this.f17384b, 0, new ViewGroup.LayoutParams(-1, -1));
            iVar.getRefreshLayout().getLayout().addView(frameLayout, indexOfChild, this.f17384b.getLayoutParams());
            this.f17384b = frameLayout;
            if (view != null) {
                view.setTag("fixed-top");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild2 = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams.height = SmartUtil.m4707c(view);
                viewGroup.addView(new Space(this.f17384b.getContext()), indexOfChild2, layoutParams);
                frameLayout.addView(view, 1, layoutParams);
            }
            if (view2 != null) {
                view2.setTag("fixed-bottom");
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild3 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
                layoutParams2.height = SmartUtil.m4707c(view2);
                viewGroup2.addView(new Space(this.f17384b.getContext()), indexOfChild3, layoutParams2);
                layoutParams3.gravity = 80;
                frameLayout.addView(view2, 1, layoutParams3);
            }
        }
    }

    @Override // p067e.p282r.p283a.p284a.p285a.RefreshContent
    /* renamed from: a */
    public void mo4732a(ScrollBoundaryDecider kVar) {
        if (kVar instanceof ScrollBoundaryDeciderAdapter) {
            this.f17392j = (ScrollBoundaryDeciderAdapter) kVar;
        } else {
            this.f17392j.f17394b = kVar;
        }
    }
}
