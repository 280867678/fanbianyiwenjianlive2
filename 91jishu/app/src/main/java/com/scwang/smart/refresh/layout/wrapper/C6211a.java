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
import com.scwang.smart.refresh.layout.p351a.AbstractC6186b;
import com.scwang.smart.refresh.layout.p351a.AbstractC6189e;
import com.scwang.smart.refresh.layout.p353c.C6194a;
import com.scwang.smart.refresh.layout.p354d.AbstractC6197a;
import com.scwang.smart.refresh.layout.p354d.AbstractC6206j;
import com.scwang.smart.refresh.layout.p355e.C6207a;
import com.scwang.smart.refresh.layout.p355e.animationInterpolatorC6209b;
import com.scwang.smart.refresh.layout.simple.C6210a;
import java.util.LinkedList;
import p006b.p028g.p038l.AbstractC1138k;
import p006b.p028g.p038l.AbstractC1142o;

/* renamed from: com.scwang.smart.refresh.layout.wrapper.a */
/* loaded from: classes.dex */
public class C6211a implements AbstractC6186b, AbstractC6197a, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    protected View f25123a;

    /* renamed from: b */
    protected View f25124b;

    /* renamed from: c */
    protected View f25125c;

    /* renamed from: d */
    protected View f25126d;

    /* renamed from: e */
    protected View f25127e;

    /* renamed from: f */
    protected int f25128f = 0;

    /* renamed from: g */
    protected boolean f25129g = true;

    /* renamed from: h */
    protected boolean f25130h = true;

    /* renamed from: i */
    protected C6210a f25131i = new C6210a();

    public C6211a(View view) {
        this.f25125c = view;
        this.f25124b = view;
        this.f25123a = view;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6186b
    /* renamed from: a */
    public void mo5064a(AbstractC6206j abstractC6206j) {
        if (abstractC6206j instanceof C6210a) {
            this.f25131i = (C6210a) abstractC6206j;
        } else {
            this.f25131i.f25121b = abstractC6206j;
        }
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6186b
    /* renamed from: b */
    public boolean mo5063b() {
        return this.f25129g && this.f25131i.mo5066a(this.f25123a);
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6186b
    /* renamed from: c */
    public void mo5062c(MotionEvent motionEvent) {
        C6210a c6210a;
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f25123a.getLeft(), -this.f25123a.getTop());
        View view = this.f25125c;
        View view2 = this.f25123a;
        if (view != view2) {
            this.f25125c = m5053l(view2, pointF, view);
        }
        if (this.f25125c == this.f25123a) {
            c6210a = this.f25131i;
            pointF = null;
        } else {
            c6210a = this.f25131i;
        }
        c6210a.f25120a = pointF;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6186b
    /* renamed from: d */
    public void mo5061d(AbstractC6189e abstractC6189e, View view, View view2) {
        m5054k(this.f25123a, abstractC6189e);
        if (view == null && view2 == null) {
            return;
        }
        this.f25126d = view;
        this.f25127e = view2;
        FrameLayout frameLayout = new FrameLayout(this.f25123a.getContext());
        int indexOfChild = abstractC6189e.mo5108c().getLayout().indexOfChild(this.f25123a);
        abstractC6189e.mo5108c().getLayout().removeView(this.f25123a);
        frameLayout.addView(this.f25123a, 0, new ViewGroup.LayoutParams(-1, -1));
        abstractC6189e.mo5108c().getLayout().addView(frameLayout, indexOfChild, this.f25123a.getLayoutParams());
        this.f25123a = frameLayout;
        if (view != null) {
            view.setTag(C6194a.f25067a, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int indexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = animationInterpolatorC6209b.m5079h(view);
            viewGroup.addView(new Space(this.f25123a.getContext()), indexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 == null) {
            return;
        }
        view2.setTag(C6194a.f25067a, "fixed-bottom");
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
        int indexOfChild3 = viewGroup2.indexOfChild(view2);
        viewGroup2.removeView(view2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
        layoutParams2.height = animationInterpolatorC6209b.m5079h(view2);
        viewGroup2.addView(new Space(this.f25123a.getContext()), indexOfChild3, layoutParams2);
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
    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6186b
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5060e(int i, int i2, int i3) {
        boolean z;
        View view;
        View view2;
        View findViewById;
        View findViewById2;
        boolean z2 = true;
        if (i2 != -1 && (findViewById2 = this.f25124b.findViewById(i2)) != null) {
            if (i > 0) {
                findViewById2.setTranslationY(i);
                z = true;
                if (i3 != -1 && (findViewById = this.f25124b.findViewById(i3)) != null) {
                    if (i >= 0) {
                        findViewById.setTranslationY(i);
                        View view3 = this.f25124b;
                        if (!z2) {
                            view3.setTranslationY(i);
                        } else {
                            view3.setTranslationY(0.0f);
                        }
                        view = this.f25126d;
                        if (view != null) {
                            view.setTranslationY(Math.max(0, i));
                        }
                        view2 = this.f25127e;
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
                View view32 = this.f25124b;
                if (!z2) {
                }
                view = this.f25126d;
                if (view != null) {
                }
                view2 = this.f25127e;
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
        View view322 = this.f25124b;
        if (!z2) {
        }
        view = this.f25126d;
        if (view != null) {
        }
        view2 = this.f25127e;
        if (view2 == null) {
        }
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6186b
    /* renamed from: f */
    public void mo5059f(boolean z) {
        this.f25131i.f25122c = z;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6186b
    /* renamed from: g */
    public ValueAnimator.AnimatorUpdateListener mo5058g(int i) {
        View view = this.f25125c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !view.canScrollVertically(1)) && (i <= 0 || !this.f25125c.canScrollVertically(-1))) {
            return null;
        }
        this.f25128f = i;
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6186b
    public View getView() {
        return this.f25123a;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6186b
    /* renamed from: h */
    public boolean mo5057h() {
        return this.f25130h && this.f25131i.mo5065b(this.f25123a);
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6197a
    /* renamed from: i */
    public void mo5056i(boolean z, boolean z2) {
        this.f25129g = z;
        this.f25130h = z2;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6186b
    /* renamed from: j */
    public View mo5055j() {
        return this.f25125c;
    }

    /* renamed from: k */
    protected void m5054k(View view, AbstractC6189e abstractC6189e) {
        boolean isInEditMode = this.f25123a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof AbstractC1142o) || (view2 instanceof AbstractC1138k))) {
                break;
            }
            view = m5052m(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                C6207a.m5088a(view, abstractC6189e, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f25125c = view2;
        }
    }

    /* renamed from: l */
    protected View m5053l(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (animationInterpolatorC6209b.m5080g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && animationInterpolatorC6209b.m5082e(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View m5053l = m5053l(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return m5053l;
                }
            }
        }
        return view2;
    }

    /* renamed from: m */
    protected View m5052m(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && animationInterpolatorC6209b.m5082e(view3)) {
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
            float scaleY = (intValue - this.f25128f) * this.f25125c.getScaleY();
            View view = this.f25125c;
            if (view instanceof AbsListView) {
                animationInterpolatorC6209b.m5077j((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f25128f = intValue;
    }
}
