package com.scwang.smart.refresh.layout.wrapper;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smart.refresh.layout.p352a.AbstractC6159b;
import com.scwang.smart.refresh.layout.p352a.AbstractC6162e;
import com.scwang.smart.refresh.layout.p354c.C6167a;
import com.scwang.smart.refresh.layout.p355d.AbstractC6170a;
import com.scwang.smart.refresh.layout.p355d.AbstractC6179j;
import com.scwang.smart.refresh.layout.p356e.C6180a;
import com.scwang.smart.refresh.layout.p356e.animationInterpolatorC6182b;
import com.scwang.smart.refresh.layout.simple.C6183a;
import java.util.LinkedList;
import p006b.p028g.p038l.AbstractC1120k;
import p006b.p028g.p038l.AbstractC1124o;

/* renamed from: com.scwang.smart.refresh.layout.wrapper.a */
/* loaded from: classes.dex */
public class C6184a implements AbstractC6159b, AbstractC6170a, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    protected View f22971a;

    /* renamed from: b */
    protected View f22972b;

    /* renamed from: c */
    protected View f22973c;

    /* renamed from: d */
    protected View f22974d;

    /* renamed from: e */
    protected View f22975e;

    /* renamed from: f */
    protected int f22976f = 0;

    /* renamed from: g */
    protected boolean f22977g = true;

    /* renamed from: h */
    protected boolean f22978h = true;

    /* renamed from: i */
    protected C6183a f22979i = new C6183a();

    public C6184a(View view) {
        this.f22973c = view;
        this.f22972b = view;
        this.f22971a = view;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6159b
    /* renamed from: a */
    public void mo22418a(AbstractC6179j abstractC6179j) {
        if (abstractC6179j instanceof C6183a) {
            this.f22979i = (C6183a) abstractC6179j;
        } else {
            this.f22979i.f22969b = abstractC6179j;
        }
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6159b
    /* renamed from: b */
    public boolean mo22419b() {
        return this.f22977g && this.f22979i.mo22444a(this.f22971a);
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6159b
    /* renamed from: c */
    public void mo22420c(MotionEvent motionEvent) {
        C6183a c6183a;
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f22971a.getLeft(), -this.f22971a.getTop());
        View view = this.f22973c;
        View view2 = this.f22971a;
        if (view != view2) {
            this.f22973c = mo22449l(view2, pointF, view);
        }
        if (this.f22973c == this.f22971a) {
            c6183a = this.f22979i;
            pointF = null;
        } else {
            c6183a = this.f22979i;
        }
        c6183a.f22968a = pointF;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6159b
    /* renamed from: d */
    public void mo22421d(AbstractC6162e abstractC6162e, View view, View view2) {
        mo22448k(this.f22971a, abstractC6162e);
        if (view == null && view2 == null) {
            return;
        }
        this.f22974d = view;
        this.f22975e = view2;
        FrameLayout frameLayout = new FrameLayout(this.f22971a.getContext());
        int indexOfChild = abstractC6162e.mo22414c().getLayout().indexOfChild(this.f22971a);
        abstractC6162e.mo22414c().getLayout().removeView(this.f22971a);
        frameLayout.addView(this.f22971a, 0, new ViewGroup.LayoutParams(-1, -1));
        abstractC6162e.mo22414c().getLayout().addView(frameLayout, indexOfChild, this.f22971a.getLayoutParams());
        this.f22971a = frameLayout;
        if (view != null) {
            view.setTag(C6167a.f22915a, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int indexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = animationInterpolatorC6182b.m26908h(view);
            viewGroup.addView(new Space(this.f22971a.getContext()), indexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 == null) {
            return;
        }
        view2.setTag(C6167a.f22915a, "fixed-bottom");
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
        int indexOfChild3 = viewGroup2.indexOfChild(view2);
        viewGroup2.removeView(view2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
        layoutParams2.height = animationInterpolatorC6182b.m26908h(view2);
        viewGroup2.addView(new Space(this.f22971a.getContext()), indexOfChild3, layoutParams2);
        layoutParams3.gravity = 80;
        frameLayout.addView(view2, 1, layoutParams3);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6159b
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo22422e(int i, int i2, int i3) {
        boolean z;
        View view;
        View view2;
        View findViewById;
        View findViewById2;
        boolean z2 = true;
        if (i2 != -1 && (findViewById2 = this.f22972b.findViewById(i2)) != null) {
            if (i > 0) {
                findViewById2.setTranslationY(i);
                z = true;
                if (i3 != -1 && (findViewById = this.f22972b.findViewById(i3)) != null) {
                    if (i >= 0) {
                        findViewById.setTranslationY(i);
                        View view3 = this.f22972b;
                        if (!z2) {
                            view3.setTranslationY(i);
                        } else {
                            view3.setTranslationY(0.0f);
                        }
                        view = this.f22974d;
                        if (view != null) {
                            view.setTranslationY(Math.max(0, i));
                        }
                        view2 = this.f22975e;
                        if (view2 == null) {
                            return;
                        }
                        view2.setTranslationY(Math.min(0, i));
                        return;
                    } else if (findViewById.getTranslationY() < 0.0f) {
                        findViewById.setTranslationY(0.0f);
                    }
                }
                z2 = z;
                View view32 = this.f22972b;
                if (!z2) {
                }
                view = this.f22974d;
                if (view != null) {
                }
                view2 = this.f22975e;
                if (view2 == null) {
                }
            } else if (findViewById2.getTranslationY() > 0.0f) {
                findViewById2.setTranslationY(0.0f);
            }
        }
        z = false;
        if (i3 != -1) {
            if (i >= 0) {
            }
        }
        z2 = z;
        View view322 = this.f22972b;
        if (!z2) {
        }
        view = this.f22974d;
        if (view != null) {
        }
        view2 = this.f22975e;
        if (view2 == null) {
        }
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6159b
    /* renamed from: f */
    public void mo22423f(boolean z) {
        this.f22979i.f22970c = z;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6159b
    /* renamed from: g */
    public ValueAnimator.AnimatorUpdateListener mo22424g(int i) {
        View view = this.f22973c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !view.canScrollVertically(1)) && (i <= 0 || !this.f22973c.canScrollVertically(-1))) {
            return null;
        }
        this.f22976f = i;
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6159b
    public View getView() {
        return this.f22971a;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6159b
    /* renamed from: h */
    public boolean mo22426h() {
        return this.f22978h && this.f22979i.mo22445b(this.f22971a);
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6170a
    /* renamed from: i */
    public void mo22432i(boolean z, boolean z2) {
        this.f22977g = z;
        this.f22978h = z2;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6159b
    /* renamed from: j */
    public View mo22427j() {
        return this.f22973c;
    }

    /* renamed from: k */
    protected void mo22448k(View view, AbstractC6162e abstractC6162e) {
        boolean isInEditMode = this.f22971a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof AbstractC1124o) || (view2 instanceof AbstractC1120k))) {
                break;
            }
            view = mo22450m(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                C6180a.m26899a(view, abstractC6162e, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f22973c = view2;
        }
    }

    /* renamed from: l */
    protected View mo22449l(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (animationInterpolatorC6182b.m26907g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && animationInterpolatorC6182b.m26905e(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View mo22449l = mo22449l(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return mo22449l;
                }
            }
        }
        return view2;
    }

    /* renamed from: m */
    protected View mo22450m(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && animationInterpolatorC6182b.m26905e(view3)) {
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

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (intValue - this.f22976f) * this.f22973c.getScaleY();
            View view = this.f22973c;
            if (view instanceof AbsListView) {
                animationInterpolatorC6182b.m26910j((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f22976f = intValue;
    }
}
