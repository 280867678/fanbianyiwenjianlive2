package e.r.a.a.c;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.support.annotation.NonNull;
import android.support.v4.view.NestedScrollingChild;
import android.support.v4.view.NestedScrollingParent;
import android.support.v4.view.ViewPager;
import android.support.v4.widget.Space;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import e.r.a.a.a.e;
import e.r.a.a.a.i;
import e.r.a.a.a.k;
import e.r.a.a.f.b;
import java.util.LinkedList;

/* compiled from: RefreshContentWrapper.java */
/* loaded from: classes.dex */
public class a implements e, e.r.a.a.e.a, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: b  reason: collision with root package name */
    public View f11630b;

    /* renamed from: c  reason: collision with root package name */
    public View f11631c;

    /* renamed from: d  reason: collision with root package name */
    public View f11632d;

    /* renamed from: e  reason: collision with root package name */
    public View f11633e;

    /* renamed from: f  reason: collision with root package name */
    public View f11634f;

    /* renamed from: g  reason: collision with root package name */
    public int f11635g = 0;

    /* renamed from: h  reason: collision with root package name */
    public boolean f11636h = true;

    /* renamed from: i  reason: collision with root package name */
    public boolean f11637i = true;
    public b j = new b();

    public a(@NonNull View view) {
        this.f11632d = view;
        this.f11631c = view;
        this.f11630b = view;
    }

    public void a(View view, i iVar) {
        boolean isInEditMode = this.f11630b.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = a(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                e.r.a.a.f.a.a(view, iVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f11632d = view2;
        }
    }

    @Override // e.r.a.a.a.e
    public boolean canLoadMore() {
        return this.f11637i && this.j.canLoadMore(this.f11630b);
    }

    @Override // e.r.a.a.a.e
    public boolean canRefresh() {
        return this.f11636h && this.j.canRefresh(this.f11630b);
    }

    @Override // e.r.a.a.a.e
    @NonNull
    public View getScrollableView() {
        return this.f11632d;
    }

    @Override // e.r.a.a.a.e
    @NonNull
    public View getView() {
        return this.f11630b;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // e.r.a.a.a.e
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
            android.view.View r4 = r5.f11631c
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
            android.view.View r1 = r5.f11631c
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
            android.view.View r7 = r5.f11631c
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L_0x004d
        L_0x0048:
            android.view.View r7 = r5.f11631c
            r7.setTranslationY(r3)
        L_0x004d:
            android.view.View r7 = r5.f11633e
            if (r7 == 0) goto L_0x0059
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L_0x0059:
            android.view.View r7 = r5.f11634f
            if (r7 == 0) goto L_0x0065
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.r.a.a.c.a.moveSpinner(int, int, int):void");
    }

    @Override // e.r.a.a.a.e
    public void onActionDown(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f11630b.getLeft(), -this.f11630b.getTop());
        View view = this.f11632d;
        View view2 = this.f11630b;
        if (view != view2) {
            this.f11632d = a(view2, pointF, view);
        }
        if (this.f11632d == this.f11630b) {
            this.j.f11638a = null;
        } else {
            this.j.f11638a = pointF;
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (intValue - this.f11635g) * this.f11632d.getScaleY();
            if (this.f11632d instanceof AbsListView) {
                b.a((AbsListView) this.f11632d, (int) scaleY);
            } else {
                this.f11632d.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f11635g = intValue;
    }

    @Override // e.r.a.a.e.a
    public void onCoordinatorUpdate(boolean z, boolean z2) {
        this.f11636h = z;
        this.f11637i = z2;
    }

    @Override // e.r.a.a.a.e
    public ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int i2) {
        View view = this.f11632d;
        if (view == null || i2 == 0) {
            return null;
        }
        if ((i2 >= 0 || !b.a(view, 1)) && (i2 <= 0 || !b.a(this.f11632d, -1))) {
            return null;
        }
        this.f11635g = i2;
        return this;
    }

    @Override // e.r.a.a.a.e
    public void setEnableLoadMoreWhenContentNotFull(boolean z) {
        this.j.f11640c = z;
    }

    public View a(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && b.a(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                        linkedList.add(viewGroup.getChildAt(i2));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    public View a(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (b.a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && b.a(childAt)) {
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

    @Override // e.r.a.a.a.e
    public void a(i iVar, View view, View view2) {
        a(this.f11630b, iVar);
        if (view != null || view2 != null) {
            this.f11633e = view;
            this.f11634f = view2;
            FrameLayout frameLayout = new FrameLayout(this.f11630b.getContext());
            int indexOfChild = iVar.getRefreshLayout().getLayout().indexOfChild(this.f11630b);
            iVar.getRefreshLayout().getLayout().removeView(this.f11630b);
            frameLayout.addView(this.f11630b, 0, new ViewGroup.LayoutParams(-1, -1));
            iVar.getRefreshLayout().getLayout().addView(frameLayout, indexOfChild, this.f11630b.getLayoutParams());
            this.f11630b = frameLayout;
            if (view != null) {
                view.setTag("fixed-top");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild2 = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams.height = b.c(view);
                viewGroup.addView(new Space(this.f11630b.getContext()), indexOfChild2, layoutParams);
                frameLayout.addView(view, 1, layoutParams);
            }
            if (view2 != null) {
                view2.setTag("fixed-bottom");
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild3 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
                layoutParams2.height = b.c(view2);
                viewGroup2.addView(new Space(this.f11630b.getContext()), indexOfChild3, layoutParams2);
                layoutParams3.gravity = 80;
                frameLayout.addView(view2, 1, layoutParams3);
            }
        }
    }

    @Override // e.r.a.a.a.e
    public void a(k kVar) {
        if (kVar instanceof b) {
            this.j = (b) kVar;
        } else {
            this.j.f11639b = kVar;
        }
    }
}
