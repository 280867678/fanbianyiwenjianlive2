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
import com.scwang.smart.refresh.layout.p356a.AbstractC6528b;
import com.scwang.smart.refresh.layout.p356a.AbstractC6531e;
import com.scwang.smart.refresh.layout.p358c.C6536a;
import com.scwang.smart.refresh.layout.p359d.AbstractC6539a;
import com.scwang.smart.refresh.layout.p359d.AbstractC6548j;
import com.scwang.smart.refresh.layout.p360e.C6549a;
import com.scwang.smart.refresh.layout.p360e.animationInterpolatorC6551b;
import com.scwang.smart.refresh.layout.simple.C6552a;
import java.util.LinkedList;
import p006b.p028g.p038l.AbstractC1146k;
import p006b.p028g.p038l.AbstractC1150o;

/* renamed from: com.scwang.smart.refresh.layout.wrapper.a */
/* loaded from: classes.dex */
public class C6553a implements AbstractC6528b, AbstractC6539a, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    protected View f25881a;

    /* renamed from: b */
    protected View f25882b;

    /* renamed from: c */
    protected View f25883c;

    /* renamed from: d */
    protected View f25884d;

    /* renamed from: e */
    protected View f25885e;

    /* renamed from: f */
    protected int f25886f = 0;

    /* renamed from: g */
    protected boolean f25887g = true;

    /* renamed from: h */
    protected boolean f25888h = true;

    /* renamed from: i */
    protected C6552a f25889i = new C6552a();

    public C6553a(View view) {
        this.f25883c = view;
        this.f25882b = view;
        this.f25881a = view;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6528b
    /* renamed from: a */
    public void mo5191a(AbstractC6548j abstractC6548j) {
        if (abstractC6548j instanceof C6552a) {
            this.f25889i = (C6552a) abstractC6548j;
        } else {
            this.f25889i.f25879b = abstractC6548j;
        }
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6528b
    /* renamed from: b */
    public boolean mo5190b() {
        return this.f25887g && this.f25889i.mo5193a(this.f25881a);
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6528b
    /* renamed from: c */
    public void mo5189c(MotionEvent motionEvent) {
        C6552a c6552a;
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f25881a.getLeft(), -this.f25881a.getTop());
        View view = this.f25883c;
        View view2 = this.f25881a;
        if (view != view2) {
            this.f25883c = m5180l(view2, pointF, view);
        }
        if (this.f25883c == this.f25881a) {
            c6552a = this.f25889i;
            pointF = null;
        } else {
            c6552a = this.f25889i;
        }
        c6552a.f25878a = pointF;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6528b
    /* renamed from: d */
    public void mo5188d(AbstractC6531e abstractC6531e, View view, View view2) {
        m5181k(this.f25881a, abstractC6531e);
        if (view == null && view2 == null) {
            return;
        }
        this.f25884d = view;
        this.f25885e = view2;
        FrameLayout frameLayout = new FrameLayout(this.f25881a.getContext());
        int indexOfChild = abstractC6531e.mo5235c().getLayout().indexOfChild(this.f25881a);
        abstractC6531e.mo5235c().getLayout().removeView(this.f25881a);
        frameLayout.addView(this.f25881a, 0, new ViewGroup.LayoutParams(-1, -1));
        abstractC6531e.mo5235c().getLayout().addView(frameLayout, indexOfChild, this.f25881a.getLayoutParams());
        this.f25881a = frameLayout;
        if (view != null) {
            view.setTag(C6536a.f25825a, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int indexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = animationInterpolatorC6551b.m5206h(view);
            viewGroup.addView(new Space(this.f25881a.getContext()), indexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 == null) {
            return;
        }
        view2.setTag(C6536a.f25825a, "fixed-bottom");
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
        int indexOfChild3 = viewGroup2.indexOfChild(view2);
        viewGroup2.removeView(view2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
        layoutParams2.height = animationInterpolatorC6551b.m5206h(view2);
        viewGroup2.addView(new Space(this.f25881a.getContext()), indexOfChild3, layoutParams2);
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
    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6528b
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5187e(int i, int i2, int i3) {
        boolean z;
        View view;
        View view2;
        View findViewById;
        View findViewById2;
        boolean z2 = true;
        if (i2 != -1 && (findViewById2 = this.f25882b.findViewById(i2)) != null) {
            if (i > 0) {
                findViewById2.setTranslationY(i);
                z = true;
                if (i3 != -1 && (findViewById = this.f25882b.findViewById(i3)) != null) {
                    if (i >= 0) {
                        findViewById.setTranslationY(i);
                        View view3 = this.f25882b;
                        if (!z2) {
                            view3.setTranslationY(i);
                        } else {
                            view3.setTranslationY(0.0f);
                        }
                        view = this.f25884d;
                        if (view != null) {
                            view.setTranslationY(Math.max(0, i));
                        }
                        view2 = this.f25885e;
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
                View view32 = this.f25882b;
                if (!z2) {
                }
                view = this.f25884d;
                if (view != null) {
                }
                view2 = this.f25885e;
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
        View view322 = this.f25882b;
        if (!z2) {
        }
        view = this.f25884d;
        if (view != null) {
        }
        view2 = this.f25885e;
        if (view2 == null) {
        }
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6528b
    /* renamed from: f */
    public void mo5186f(boolean z) {
        this.f25889i.f25880c = z;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6528b
    /* renamed from: g */
    public ValueAnimator.AnimatorUpdateListener mo5185g(int i) {
        View view = this.f25883c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !view.canScrollVertically(1)) && (i <= 0 || !this.f25883c.canScrollVertically(-1))) {
            return null;
        }
        this.f25886f = i;
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6528b
    public View getView() {
        return this.f25881a;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6528b
    /* renamed from: h */
    public boolean mo5184h() {
        return this.f25888h && this.f25889i.mo5192b(this.f25881a);
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6539a
    /* renamed from: i */
    public void mo5183i(boolean z, boolean z2) {
        this.f25887g = z;
        this.f25888h = z2;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6528b
    /* renamed from: j */
    public View mo5182j() {
        return this.f25883c;
    }

    /* renamed from: k */
    protected void m5181k(View view, AbstractC6531e abstractC6531e) {
        boolean isInEditMode = this.f25881a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof AbstractC1150o) || (view2 instanceof AbstractC1146k))) {
                break;
            }
            view = m5179m(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                C6549a.m5215a(view, abstractC6531e, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f25883c = view2;
        }
    }

    /* renamed from: l */
    protected View m5180l(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (animationInterpolatorC6551b.m5207g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && animationInterpolatorC6551b.m5209e(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View m5180l = m5180l(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return m5180l;
                }
            }
        }
        return view2;
    }

    /* renamed from: m */
    protected View m5179m(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && animationInterpolatorC6551b.m5209e(view3)) {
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
            float scaleY = (intValue - this.f25886f) * this.f25883c.getScaleY();
            View view = this.f25883c;
            if (view instanceof AbsListView) {
                animationInterpolatorC6551b.m5204j((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f25886f = intValue;
    }
}
