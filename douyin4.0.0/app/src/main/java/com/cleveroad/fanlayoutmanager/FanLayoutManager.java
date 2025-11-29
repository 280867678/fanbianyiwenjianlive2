package com.cleveroad.fanlayoutmanager;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.cleveroad.fanlayoutmanager.FanCardScroller;
import java.util.Random;

/* loaded from: classes.dex */
public class FanLayoutManager extends RecyclerView.AbstractC0938f {

    /* renamed from: a */
    private final FanLayoutManagerSettings f14566a;

    /* renamed from: b */
    private final SparseArray<View> f14567b;

    /* renamed from: c */
    private final FanCardScroller f14568c;

    /* renamed from: d */
    private final ShiftToCenterCardScroller f14569d;

    /* renamed from: e */
    private final Random f14570e;

    /* renamed from: f */
    private SparseArray<Float> f14571f;
    @NonNull

    /* renamed from: g */
    private AnimationHelper f14572g;

    /* renamed from: h */
    private int f14573h;

    /* renamed from: i */
    private int f14574i;

    /* renamed from: j */
    private boolean f14575j;

    /* renamed from: k */
    private boolean f14576k;

    /* renamed from: l */
    private boolean f14577l;

    /* renamed from: m */
    private boolean f14578m;

    /* renamed from: n */
    private boolean f14579n;

    /* renamed from: o */
    private boolean f14580o;

    /* renamed from: p */
    private boolean f14581p;

    /* renamed from: q */
    private SavedState f14582q;

    /* renamed from: r */
    private boolean f14583r;

    /* renamed from: s */
    private boolean f14584s;

    /* renamed from: t */
    private View f14585t;

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean canScrollHorizontally() {
        return true;
    }

    public FanLayoutManager(@NonNull Context context) {
        this(context, null);
        this.f14572g = new AnimationHelperImpl();
    }

    public FanLayoutManager(@NonNull Context context, @Nullable FanLayoutManagerSettings fVar) {
        this.f14567b = new SparseArray<>();
        this.f14570e = new Random();
        this.f14571f = new SparseArray<>();
        this.f14573h = -1;
        this.f14574i = -1;
        this.f14575j = false;
        this.f14576k = false;
        this.f14577l = false;
        this.f14578m = false;
        this.f14579n = false;
        this.f14580o = false;
        this.f14581p = false;
        this.f14583r = false;
        this.f14584s = false;
        this.f14585t = null;
        this.f14566a = fVar == null ? FanLayoutManagerSettings.m26772a(context).m26766a() : fVar;
        this.f14572g = new AnimationHelperImpl();
        this.f14568c = new FanCardScroller(context);
        this.f14568c.m26775a(new FanCardScroller.AbstractC2366a() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.1
            @Override // com.cleveroad.fanlayoutmanager.FanCardScroller.AbstractC2366a
            /* renamed from: a */
            public void mo26774a(int i, int i2) {
                FanLayoutManager.this.m26825a(i, i2);
            }
        });
        this.f14569d = new ShiftToCenterCardScroller(context);
    }

    /* renamed from: a */
    public void m26827a() {
        this.f14582q = new SavedState();
        this.f14582q.f14605a = m26788l();
        SavedState savedState = this.f14582q;
        savedState.f14607c = this.f14583r;
        savedState.f14606b = this.f14584s;
        savedState.f14608d = this.f14571f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public Parcelable onSaveInstanceState() {
        m26827a();
        return this.f14582q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable != null && (parcelable instanceof SavedState)) {
            this.f14582q = (SavedState) parcelable;
            this.f14574i = this.f14582q.f14605a;
            this.f14573h = this.f14582q.f14607c ? this.f14574i : -1;
            this.f14583r = this.f14582q.f14607c;
            this.f14584s = this.f14582q.f14606b;
            this.f14571f = this.f14582q.f14608d;
        }
    }

    /* renamed from: b */
    public int m26812b() {
        return this.f14573h;
    }

    /* renamed from: c */
    public boolean m26806c() {
        return this.f14579n;
    }

    @Deprecated
    /* renamed from: a */
    void m26813a(@Nullable AnimationHelper aVar) {
        if (aVar == null) {
            aVar = new AnimationHelperImpl();
        }
        this.f14572g = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutChildren(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        this.f14585t = m26789k();
        if (getItemCount() == 0) {
            detachAndScrapAttachedViews(lVar);
            return;
        }
        detachAndScrapAttachedViews(lVar);
        m26820a(lVar);
    }

    /* renamed from: a */
    private void m26820a(RecyclerView.C0949l lVar) {
        this.f14567b.clear();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            this.f14567b.put(getPosition(childAt), childAt);
        }
        for (int i2 = 0; i2 < this.f14567b.size(); i2++) {
            detachView(this.f14567b.valueAt(i2));
        }
        View view = this.f14585t;
        int position = view == null ? 0 : getPosition(view);
        View view2 = this.f14585t;
        int width = view2 == null ? (int) ((getWidth() / 2.0f) - (this.f14566a.m26768e() / 2.0f)) : getDecoratedLeft(view2);
        int i3 = this.f14574i;
        if (i3 != -1) {
            m26823a(i3, width, lVar);
        } else {
            m26823a(position, width, lVar);
        }
        if (getChildCount() != 0) {
            this.f14585t = m26789k();
        }
        for (int i4 = 0; i4 < this.f14567b.size(); i4++) {
            lVar.m36689a(this.f14567b.valueAt(i4));
        }
        m26794g();
    }

    /* renamed from: a */
    private void m26821a(View view, int i, int i2) {
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        view.measure(m26824a(i, layoutParams.leftMargin + rect.left, layoutParams.rightMargin + rect.right), m26824a(i2, layoutParams.topMargin + rect.top, layoutParams.bottomMargin + rect.bottom));
    }

    /* renamed from: a */
    private int m26824a(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - i2) - i3, mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollHorizontallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        this.f14574i = -1;
        this.f14582q = null;
        if (i == -1) {
            int a = m26826a(i);
            offsetChildrenHorizontal(-a);
            m26820a(lVar);
            return a;
        }
        int i2 = this.f14573h;
        if (i2 != -1 && !this.f14576k && !this.f14578m && !this.f14577l && !this.f14575j) {
            m26811b(i2);
        }
        if (this.f14578m || this.f14576k || this.f14581p) {
            return 0;
        }
        int a2 = m26826a(i);
        offsetChildrenHorizontal(-a2);
        m26820a(lVar);
        return a2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onMeasure(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, int i, int i2) {
        int i3;
        int mode = View.MeasureSpec.getMode(i2);
        long f = this.f14566a.m26767f() * this.f14572g.mo26784a();
        long e = this.f14566a.m26768e() * this.f14572g.mo26784a();
        if (mode == 1073741824) {
            i3 = View.MeasureSpec.getSize(i2);
        } else {
            i3 = (int) Math.sqrt((f * f) + (e * e));
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        m26794g();
        super.onMeasure(lVar, qVar, i, makeMeasureSpec);
    }

    /* renamed from: a */
    private int m26826a(int i) {
        int i2;
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        int itemCount = getItemCount();
        View childAt = getChildAt(0);
        View childAt2 = getChildAt(childCount - 1);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt3 = getChildAt(i3);
            if (getDecoratedLeft(childAt) > getDecoratedLeft(childAt3)) {
                childAt = childAt3;
            }
            if (getDecoratedRight(childAt2) < getDecoratedRight(childAt3)) {
                childAt2 = childAt3;
            }
        }
        if (getDecoratedRight(childAt2) > getWidth()) {
            i2 = getDecoratedRight(childAt2);
        } else {
            i2 = getWidth() - (getDecoratedLeft(childAt) < 0 ? getDecoratedLeft(childAt) : 0);
        }
        if (i2 < getWidth()) {
            return 0;
        }
        if (i < 0) {
            return getPosition(childAt) > 0 ? i : Math.max((getDecoratedLeft(childAt) - (getWidth() / 2)) + (getDecoratedMeasuredWidth(childAt) / 2), i);
        }
        if (i > 0) {
            return getPosition(childAt2) < itemCount + (-1) ? i : Math.min(((getDecoratedRight(childAt2) + (getWidth() / 2)) - (getDecoratedMeasuredWidth(childAt2) / 2)) - getWidth(), i);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m26794g() {
        float width = getWidth() / 2;
        double width2 = getWidth() * 2;
        double d = width2 * width2;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            double d2 = 0.0d;
            float width3 = childAt.getWidth() / 2;
            childAt.setPivotX(width3);
            childAt.setPivotY(childAt.getHeight());
            if (this.f14566a.m26770c()) {
                double decoratedLeft = (width - getDecoratedLeft(childAt)) - width3;
                double sqrt = width2 - Math.sqrt(d - (decoratedLeft * decoratedLeft));
                childAt.setTranslationY((float) sqrt);
                d2 = Math.signum(decoratedLeft) * (Math.toDegrees(Math.asin((width2 - sqrt) / width2)) - 90.0d);
            }
            int position = getPosition(childAt);
            Float f = this.f14571f.get(position);
            if (f == null) {
                f = Float.valueOf(m26792h());
                this.f14571f.put(position, f);
            }
            childAt.setRotation((float) (d2 + ((this.f14573h != position || !this.f14579n) ? f.floatValue() : 0.0f)));
        }
    }

    /* renamed from: h */
    private float m26792h() {
        return ((this.f14570e.nextFloat() * this.f14566a.m26769d()) * 2.0f) - this.f14566a.m26769d();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m26823a(int r21, int r22, androidx.recyclerview.widget.RecyclerView.C0949l r23) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cleveroad.fanlayoutmanager.FanLayoutManager.m26823a(int, int, androidx.recyclerview.widget.RecyclerView$l):void");
    }

    /* renamed from: a */
    public void m26819a(@Nullable RecyclerView recyclerView, int i) {
        if (!this.f14578m && !this.f14576k && !this.f14581p && !this.f14577l && !this.f14575j && !this.f14580o && recyclerView != null) {
            int i2 = this.f14573h;
            if (i2 == -1 || i2 == i) {
                smoothScrollToPosition(recyclerView, null, i);
            } else {
                m26818a(recyclerView, i2, i, 0);
            }
        }
    }

    /* renamed from: d */
    public boolean m26803d() {
        return this.f14573h != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26825a(int i, int i2) {
        int i3 = this.f14573h;
        if (i3 == i) {
            m26811b(i3);
            return;
        }
        View view = null;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (i == getPosition(childAt)) {
                view = childAt;
            }
        }
        if (view != null) {
            this.f14573h = i;
            this.f14583r = true;
            this.f14575j = true;
            this.f14572g.mo26781a(view, i2 * 3, (Animator.AnimatorListener) new SimpleAnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.2
                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    FanLayoutManager.this.f14576k = true;
                    FanLayoutManager.this.f14575j = false;
                    FanLayoutManager fanLayoutManager = FanLayoutManager.this;
                    FanLayoutManager.this.f14572g.mo26778a(ViewAnimationInfoGenerator.m26755a(FanLayoutManager.this.f14566a.m26768e() / 2, true, fanLayoutManager, fanLayoutManager.f14573h, false), 0, FanLayoutManager.this, null, new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.2.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            FanLayoutManager.this.m26794g();
                        }
                    });
                }

                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    FanLayoutManager.this.f14576k = false;
                }

                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    FanLayoutManager.this.f14576k = false;
                }
            });
        }
    }

    /* renamed from: e */
    public void m26800e() {
        m26811b(this.f14573h);
    }

    /* renamed from: b */
    private void m26811b(int i) {
        m26818a(null, i, -1, 0);
    }

    /* renamed from: a */
    private void m26818a(final RecyclerView recyclerView, final int i, final int i2, final int i3) {
        if (i != -1) {
            if (this.f14579n) {
                m26810b(new SimpleAnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.3
                    @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        FanLayoutManager.this.m26809b(recyclerView, i, i2, i3);
                    }
                });
            } else {
                m26809b(recyclerView, i, i2, i3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m26809b(final RecyclerView recyclerView, final int i, final int i2, int i3) {
        this.f14577l = true;
        int childCount = getChildCount();
        View view = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (i == getPosition(childAt)) {
                view = childAt;
            }
        }
        this.f14573h = -1;
        this.f14583r = false;
        if (view == null) {
            this.f14573h = -1;
        } else {
            this.f14572g.mo26777b(view, i3, new SimpleAnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.4
                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    FanLayoutManager.this.f14578m = true;
                    FanLayoutManager.this.f14577l = false;
                    FanLayoutManager.this.f14572g.mo26778a(ViewAnimationInfoGenerator.m26755a(FanLayoutManager.this.f14566a.m26768e() / 2, false, FanLayoutManager.this, i, false), 0, FanLayoutManager.this, null, new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.4.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            FanLayoutManager.this.m26794g();
                        }
                    });
                }

                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    int i5;
                    FanLayoutManager.this.f14578m = false;
                    RecyclerView recyclerView2 = recyclerView;
                    if (recyclerView2 != null && (i5 = i2) != -1) {
                        FanLayoutManager.this.smoothScrollToPosition(recyclerView2, null, i5);
                    }
                }

                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    int i5;
                    FanLayoutManager.this.f14578m = false;
                    RecyclerView recyclerView2 = recyclerView;
                    if (recyclerView2 != null && (i5 = i2) != -1) {
                        FanLayoutManager.this.smoothScrollToPosition(recyclerView2, null, i5);
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 0) {
            m26791i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m26791i() {
        View k = m26789k();
        if (k != null) {
            this.f14569d.setTargetPosition(getPosition(k));
            startSmoothScroll(this.f14569d);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void scrollToPosition(int i) {
        this.f14574i = i;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0956q qVar, int i) {
        if (i < getItemCount()) {
            this.f14568c.setTargetPosition(i);
            startSmoothScroll(this.f14568c);
        }
    }

    /* renamed from: a */
    public void m26822a(final Animator.AnimatorListener animatorListener) {
        if (!(this.f14573h == -1 || this.f14576k || this.f14578m || this.f14580o || this.f14577l || this.f14575j || this.f14581p || this.f14579n)) {
            View view = null;
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (this.f14573h == getPosition(childAt)) {
                    view = childAt;
                }
            }
            if (view != null) {
                this.f14572g.mo26780a(view, new Animator.AnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.5
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationStart(animator);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationEnd(animator);
                        }
                        FanLayoutManager.this.f14579n = true;
                        FanLayoutManager.this.f14580o = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationCancel(animator);
                        }
                        FanLayoutManager.this.f14579n = true;
                        FanLayoutManager.this.f14580o = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationRepeat(animator);
                        }
                    }
                });
                this.f14580o = true;
            }
        }
    }

    /* renamed from: b */
    public void m26810b(final Animator.AnimatorListener animatorListener) {
        if (!(this.f14573h == -1 || this.f14576k || this.f14578m || this.f14580o || this.f14577l || this.f14575j || this.f14581p || !this.f14579n)) {
            View view = null;
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (this.f14573h == getPosition(childAt)) {
                    view = childAt;
                }
            }
            Float f = this.f14571f.get(this.f14573h);
            if (f == null) {
                f = Float.valueOf(m26792h());
                this.f14571f.put(this.f14573h, f);
            }
            if (view != null) {
                this.f14580o = true;
                this.f14572g.mo26782a(view, f.floatValue(), new Animator.AnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.6
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationStart(animator);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationEnd(animator);
                        }
                        FanLayoutManager.this.f14579n = false;
                        FanLayoutManager.this.f14580o = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationCancel(animator);
                        }
                        FanLayoutManager.this.f14579n = false;
                        FanLayoutManager.this.f14580o = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationRepeat(animator);
                        }
                    }
                });
            }
        }
    }

    /* renamed from: f */
    public void m26797f() {
        if (!this.f14576k && !this.f14575j && !this.f14578m && !this.f14577l && !this.f14580o && !this.f14581p) {
            this.f14581p = true;
            m26790j();
        }
    }

    /* renamed from: j */
    private void m26790j() {
        boolean z = !this.f14584s;
        this.f14584s = z;
        this.f14572g.mo26778a(ViewAnimationInfoGenerator.m26755a(this.f14566a.m26768e() / 2, z, this, m26788l(), true), 0, this, new SimpleAnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.7
            @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                FanLayoutManager fanLayoutManager = FanLayoutManager.this;
                fanLayoutManager.f14581p = !fanLayoutManager.f14581p;
                FanLayoutManager.this.m26791i();
            }
        }, new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                FanLayoutManager.this.m26794g();
            }
        });
    }

    @Nullable
    /* renamed from: k */
    private View m26789k() {
        float width = getWidth() / 2.0f;
        float e = this.f14566a.m26768e() / 2.0f;
        int childCount = getChildCount();
        View view = null;
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int decoratedLeft = (int) (getDecoratedLeft(childAt) + e);
            if (view == null || Math.abs(i) > Math.abs(width - decoratedLeft)) {
                i = (int) (width - decoratedLeft);
                view = childAt;
            }
        }
        return view;
    }

    /* renamed from: l */
    private int m26788l() {
        View view = this.f14585t;
        if (view == null) {
            return -1;
        }
        return getPosition(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsChanged(RecyclerView recyclerView) {
        super.onItemsChanged(recyclerView);
        recyclerView.stopScroll();
        m26827a();
        if (getItemCount() <= this.f14573h) {
            this.f14573h = -1;
            this.f14582q.f14607c = false;
            this.f14583r = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        recyclerView.stopScroll();
        m26827a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        recyclerView.stopScroll();
        m26827a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        recyclerView.stopScroll();
        m26827a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        recyclerView.stopScroll();
        m26827a();
        int i3 = this.f14573h;
        if (i3 >= i && i3 < i + i2) {
            this.f14573h = -1;
            this.f14582q.f14607c = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f14605a;

        /* renamed from: b */
        boolean f14606b;

        /* renamed from: c */
        boolean f14607c;

        /* renamed from: d */
        SparseArray<Float> f14608d;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
            this.f14605a = -1;
        }

        SavedState(Parcel parcel) {
            this.f14605a = -1;
            this.f14605a = parcel.readInt();
            boolean z = false;
            this.f14606b = parcel.readInt() == 1;
            this.f14607c = parcel.readInt() == 1 ? true : z;
            this.f14608d = parcel.readSparseArray(SparseArray.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f14605a = -1;
            this.f14605a = savedState.f14605a;
            this.f14606b = savedState.f14606b;
            this.f14607c = savedState.f14607c;
            this.f14608d = savedState.f14608d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f14605a);
            parcel.writeInt(this.f14606b ? 1 : 0);
            parcel.writeInt(this.f14607c ? 1 : 0);
            parcel.writeSparseArray(this.f14608d);
        }
    }
}
