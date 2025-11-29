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
public class FanLayoutManager extends RecyclerView.AbstractC0811g {

    /* renamed from: a */
    private final FanLayoutManagerSettings f12628a;

    /* renamed from: b */
    private final SparseArray<View> f12629b;

    /* renamed from: c */
    private final FanCardScroller f12630c;

    /* renamed from: d */
    private final ShiftToCenterCardScroller f12631d;

    /* renamed from: e */
    private final Random f12632e;

    /* renamed from: f */
    private SparseArray<Float> f12633f;
    @NonNull

    /* renamed from: g */
    private AnimationHelper f12634g;

    /* renamed from: h */
    private int f12635h;

    /* renamed from: i */
    private int f12636i;

    /* renamed from: j */
    private boolean f12637j;

    /* renamed from: k */
    private boolean f12638k;

    /* renamed from: l */
    private boolean f12639l;

    /* renamed from: m */
    private boolean f12640m;

    /* renamed from: n */
    private boolean f12641n;

    /* renamed from: o */
    private boolean f12642o;

    /* renamed from: p */
    private boolean f12643p;

    /* renamed from: q */
    private SavedState f12644q;

    /* renamed from: r */
    private boolean f12645r;

    /* renamed from: s */
    private boolean f12646s;

    /* renamed from: t */
    private View f12647t;

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: h */
    public boolean mo11857h() {
        return true;
    }

    public FanLayoutManager(@NonNull Context context) {
        this(context, null);
        this.f12634g = new AnimationHelperImpl();
    }

    public FanLayoutManager(@NonNull Context context, @Nullable FanLayoutManagerSettings fVar) {
        this.f12629b = new SparseArray<>();
        this.f12632e = new Random();
        this.f12633f = new SparseArray<>();
        this.f12635h = -1;
        this.f12636i = -1;
        this.f12637j = false;
        this.f12638k = false;
        this.f12639l = false;
        this.f12640m = false;
        this.f12641n = false;
        this.f12642o = false;
        this.f12643p = false;
        this.f12645r = false;
        this.f12646s = false;
        this.f12647t = null;
        this.f12628a = fVar == null ? FanLayoutManagerSettings.m24092a(context).m24086a() : fVar;
        this.f12634g = new AnimationHelperImpl();
        this.f12630c = new FanCardScroller(context);
        this.f12630c.m24097a(new FanCardScroller.AbstractC2018a() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.1
            @Override // com.cleveroad.fanlayoutmanager.FanCardScroller.AbstractC2018a
            /* renamed from: a */
            public void mo24094a(int i, int i2) {
                FanLayoutManager.this.m24155a(i, i2);
            }
        });
        this.f12631d = new ShiftToCenterCardScroller(context);
    }

    /* renamed from: b */
    public void m24141b() {
        this.f12644q = new SavedState();
        this.f12644q.f12667a = m24110r();
        SavedState savedState = this.f12644q;
        savedState.f12669c = this.f12645r;
        savedState.f12668b = this.f12646s;
        savedState.f12670d = this.f12633f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: g */
    public Parcelable mo11859g() {
        m24141b();
        return this.f12644q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11908a(Parcelable parcelable) {
        if (parcelable != null && (parcelable instanceof SavedState)) {
            this.f12644q = (SavedState) parcelable;
            this.f12636i = this.f12644q.f12667a;
            this.f12635h = this.f12644q.f12669c ? this.f12636i : -1;
            this.f12645r = this.f12644q.f12669c;
            this.f12646s = this.f12644q.f12668b;
            this.f12633f = this.f12644q.f12670d;
        }
    }

    /* renamed from: c */
    public int m24133c() {
        return this.f12635h;
    }

    /* renamed from: f */
    public boolean m24122f() {
        return this.f12641n;
    }

    @Deprecated
    /* renamed from: a */
    void m24142a(@Nullable AnimationHelper aVar) {
        if (aVar == null) {
            aVar = new AnimationHelperImpl();
        }
        this.f12634g = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public RecyclerView.LayoutParams mo6856a() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public void mo7748c(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        this.f12647t = m24111q();
        if (mo28462U() == 0) {
            mo28459a(mVar);
            return;
        }
        mo28459a(mVar);
        m24127d(mVar);
    }

    /* renamed from: d */
    private void m24127d(RecyclerView.C0822m mVar) {
        this.f12629b.clear();
        int G = m32825G();
        for (int i = 0; i < G; i++) {
            View j = m32732j(i);
            this.f12629b.put(m32746e(j), j);
        }
        for (int i2 = 0; i2 < this.f12629b.size(); i2++) {
            m32735h(this.f12629b.valueAt(i2));
        }
        View view = this.f12647t;
        int e = view == null ? 0 : m32746e(view);
        View view2 = this.f12647t;
        int J = view2 == null ? (int) ((m32822J() / 2.0f) - (this.f12628a.m24088e() / 2.0f)) : m32726o(view2);
        int i3 = this.f12636i;
        if (i3 != -1) {
            m24154a(i3, J, mVar);
        } else {
            m24154a(e, J, mVar);
        }
        if (m32825G() != 0) {
            this.f12647t = m24111q();
        }
        for (int i4 = 0; i4 < this.f12629b.size(); i4++) {
            mVar.m32693a(this.f12629b.valueAt(i4));
        }
        m24115m();
    }

    /* renamed from: c */
    private void m24132c(View view, int i, int i2) {
        Rect rect = new Rect();
        m32765b(view, rect);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        view.measure(m24139b(i, layoutParams.leftMargin + rect.left, layoutParams.rightMargin + rect.right), m24139b(i2, layoutParams.topMargin + rect.top, layoutParams.bottomMargin + rect.bottom));
    }

    /* renamed from: b */
    private int m24139b(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - i2) - i3, mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public int mo7754a(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        this.f12636i = -1;
        this.f12644q = null;
        if (i == -1) {
            int a = m24156a(i);
            mo32503k(-a);
            m24127d(mVar);
            return a;
        }
        int i2 = this.f12635h;
        if (i2 != -1 && !this.f12638k && !this.f12640m && !this.f12639l && !this.f12637j) {
            m24140b(i2);
        }
        if (this.f12640m || this.f12638k || this.f12643p) {
            return 0;
        }
        int a2 = m24156a(i);
        mo32503k(-a2);
        m24127d(mVar);
        return a2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24152a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, int i, int i2) {
        int i3;
        int mode = View.MeasureSpec.getMode(i2);
        long f = this.f12628a.m24087f() * this.f12634g.mo24106a();
        long e = this.f12628a.m24088e() * this.f12634g.mo24106a();
        if (mode == 1073741824) {
            i3 = View.MeasureSpec.getSize(i2);
        } else {
            i3 = (int) Math.sqrt((f * f) + (e * e));
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        m24115m();
        super.mo24152a(mVar, rVar, i, makeMeasureSpec);
    }

    /* renamed from: a */
    private int m24156a(int i) {
        int i2;
        int G = m32825G();
        if (G == 0) {
            return 0;
        }
        int U = mo28462U();
        View j = m32732j(0);
        View j2 = m32732j(G - 1);
        for (int i3 = 0; i3 < m32825G(); i3++) {
            View j3 = m32732j(i3);
            if (m32726o(j) > m32726o(j3)) {
                j = j3;
            }
            if (m32724q(j2) < m32724q(j3)) {
                j2 = j3;
            }
        }
        if (m32724q(j2) > m32822J()) {
            i2 = m32724q(j2);
        } else {
            i2 = m32822J() - (m32726o(j) < 0 ? m32726o(j) : 0);
        }
        if (i2 < m32822J()) {
            return 0;
        }
        if (i < 0) {
            return m32746e(j) > 0 ? i : Math.max((m32726o(j) - (m32822J() / 2)) + (m32728m(j) / 2), i);
        }
        if (i > 0) {
            return m32746e(j2) < U + (-1) ? i : Math.min(((m32724q(j2) + (m32822J() / 2)) - (m32728m(j2) / 2)) - m32822J(), i);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m24115m() {
        float J = m32822J() / 2;
        double J2 = m32822J() * 2;
        double d = J2 * J2;
        int G = m32825G();
        for (int i = 0; i < G; i++) {
            View j = m32732j(i);
            double d2 = 0.0d;
            float width = j.getWidth() / 2;
            j.setPivotX(width);
            j.setPivotY(j.getHeight());
            if (this.f12628a.m24090c()) {
                double o = (J - m32726o(j)) - width;
                double sqrt = J2 - Math.sqrt(d - (o * o));
                j.setTranslationY((float) sqrt);
                d2 = Math.signum(o) * (Math.toDegrees(Math.asin((J2 - sqrt) / J2)) - 90.0d);
            }
            int e = m32746e(j);
            Float f = this.f12633f.get(e);
            if (f == null) {
                f = Float.valueOf(m24114n());
                this.f12633f.put(e, f);
            }
            j.setRotation((float) (d2 + ((this.f12635h != e || !this.f12641n) ? f.floatValue() : 0.0f)));
        }
    }

    /* renamed from: n */
    private float m24114n() {
        return ((this.f12632e.nextFloat() * this.f12628a.m24089d()) * 2.0f) - this.f12628a.m24089d();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m24154a(int r21, int r22, androidx.recyclerview.widget.RecyclerView.C0822m r23) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cleveroad.fanlayoutmanager.FanLayoutManager.m24154a(int, int, androidx.recyclerview.widget.RecyclerView$m):void");
    }

    /* renamed from: a */
    public void m24150a(@Nullable RecyclerView recyclerView, int i) {
        if (!this.f12640m && !this.f12638k && !this.f12643p && !this.f12639l && !this.f12637j && !this.f12642o && recyclerView != null) {
            int i2 = this.f12635h;
            if (i2 == -1 || i2 == i) {
                mo11900a(recyclerView, (RecyclerView.C0829r) null, i);
            } else {
                m24136b(recyclerView, i2, i, 0);
            }
        }
    }

    /* renamed from: j */
    public boolean m24118j() {
        return this.f12635h != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24155a(int i, int i2) {
        int i3 = this.f12635h;
        if (i3 == i) {
            m24140b(i3);
            return;
        }
        View view = null;
        int G = m32825G();
        for (int i4 = 0; i4 < G; i4++) {
            View j = m32732j(i4);
            if (i == m32746e(j)) {
                view = j;
            }
        }
        if (view != null) {
            this.f12635h = i;
            this.f12645r = true;
            this.f12637j = true;
            this.f12634g.mo24103a(view, i2 * 3, (Animator.AnimatorListener) new SimpleAnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.2
                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    FanLayoutManager.this.f12638k = true;
                    FanLayoutManager.this.f12637j = false;
                    FanLayoutManager fanLayoutManager = FanLayoutManager.this;
                    FanLayoutManager.this.f12634g.mo24100a(ViewAnimationInfoGenerator.m24072a(FanLayoutManager.this.f12628a.m24088e() / 2, true, fanLayoutManager, fanLayoutManager.f12635h, false), 0, FanLayoutManager.this, null, new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.2.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            FanLayoutManager.this.m24115m();
                        }
                    });
                }

                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    FanLayoutManager.this.f12638k = false;
                }

                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    FanLayoutManager.this.f12638k = false;
                }
            });
        }
    }

    /* renamed from: k */
    public void m24117k() {
        m24140b(this.f12635h);
    }

    /* renamed from: b */
    private void m24140b(int i) {
        m24136b((RecyclerView) null, i, -1, 0);
    }

    /* renamed from: b */
    private void m24136b(final RecyclerView recyclerView, final int i, final int i2, final int i3) {
        if (i != -1) {
            if (this.f12641n) {
                m24138b(new SimpleAnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.3
                    @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        FanLayoutManager.this.m24130c(recyclerView, i, i2, i3);
                    }
                });
            } else {
                m24130c(recyclerView, i, i2, i3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m24130c(final RecyclerView recyclerView, final int i, final int i2, int i3) {
        this.f12639l = true;
        int G = m32825G();
        View view = null;
        for (int i4 = 0; i4 < G; i4++) {
            View j = m32732j(i4);
            if (i == m32746e(j)) {
                view = j;
            }
        }
        this.f12635h = -1;
        this.f12645r = false;
        if (view == null) {
            this.f12635h = -1;
        } else {
            this.f12634g.mo24099b(view, i3, new SimpleAnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.4
                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    FanLayoutManager.this.f12640m = true;
                    FanLayoutManager.this.f12639l = false;
                    FanLayoutManager.this.f12634g.mo24100a(ViewAnimationInfoGenerator.m24072a(FanLayoutManager.this.f12628a.m24088e() / 2, false, FanLayoutManager.this, i, false), 0, FanLayoutManager.this, null, new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.4.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            FanLayoutManager.this.m24115m();
                        }
                    });
                }

                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    int i5;
                    FanLayoutManager.this.f12640m = false;
                    RecyclerView recyclerView2 = recyclerView;
                    if (recyclerView2 != null && (i5 = i2) != -1) {
                        FanLayoutManager.this.mo11900a(recyclerView2, (RecyclerView.C0829r) null, i5);
                    }
                }

                @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    int i5;
                    FanLayoutManager.this.f12640m = false;
                    RecyclerView recyclerView2 = recyclerView;
                    if (recyclerView2 != null && (i5 = i2) != -1) {
                        FanLayoutManager.this.mo11900a(recyclerView2, (RecyclerView.C0829r) null, i5);
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: m */
    public void mo7746m(int i) {
        super.mo7746m(i);
        if (i == 0) {
            m24113o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m24113o() {
        View q = m24111q();
        if (q != null) {
            this.f12631d.m32648c(m32746e(q));
            m32779a(this.f12631d);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: e */
    public void mo11864e(int i) {
        this.f12636i = i;
        m32717y();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11900a(RecyclerView recyclerView, RecyclerView.C0829r rVar, int i) {
        if (i < mo28462U()) {
            this.f12630c.m32648c(i);
            m32779a(this.f12630c);
        }
    }

    /* renamed from: a */
    public void m24153a(final Animator.AnimatorListener animatorListener) {
        if (!(this.f12635h == -1 || this.f12638k || this.f12640m || this.f12642o || this.f12639l || this.f12637j || this.f12643p || this.f12641n)) {
            View view = null;
            int G = m32825G();
            for (int i = 0; i < G; i++) {
                View j = m32732j(i);
                if (this.f12635h == m32746e(j)) {
                    view = j;
                }
            }
            if (view != null) {
                this.f12634g.mo24102a(view, new Animator.AnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.5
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
                        FanLayoutManager.this.f12641n = true;
                        FanLayoutManager.this.f12642o = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationCancel(animator);
                        }
                        FanLayoutManager.this.f12641n = true;
                        FanLayoutManager.this.f12642o = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationRepeat(animator);
                        }
                    }
                });
                this.f12642o = true;
            }
        }
    }

    /* renamed from: b */
    public void m24138b(final Animator.AnimatorListener animatorListener) {
        if (!(this.f12635h == -1 || this.f12638k || this.f12640m || this.f12642o || this.f12639l || this.f12637j || this.f12643p || !this.f12641n)) {
            View view = null;
            int G = m32825G();
            for (int i = 0; i < G; i++) {
                View j = m32732j(i);
                if (this.f12635h == m32746e(j)) {
                    view = j;
                }
            }
            Float f = this.f12633f.get(this.f12635h);
            if (f == null) {
                f = Float.valueOf(m24114n());
                this.f12633f.put(this.f12635h, f);
            }
            if (view != null) {
                this.f12642o = true;
                this.f12634g.mo24104a(view, f.floatValue(), new Animator.AnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.6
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
                        FanLayoutManager.this.f12641n = false;
                        FanLayoutManager.this.f12642o = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationCancel(animator);
                        }
                        FanLayoutManager.this.f12641n = false;
                        FanLayoutManager.this.f12642o = false;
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

    /* renamed from: l */
    public void m24116l() {
        if (!this.f12638k && !this.f12637j && !this.f12640m && !this.f12639l && !this.f12642o && !this.f12643p) {
            this.f12643p = true;
            m24112p();
        }
    }

    /* renamed from: p */
    private void m24112p() {
        boolean z = !this.f12646s;
        this.f12646s = z;
        this.f12634g.mo24100a(ViewAnimationInfoGenerator.m24072a(this.f12628a.m24088e() / 2, z, this, m24110r(), true), 0, this, new SimpleAnimatorListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.7
            @Override // com.cleveroad.fanlayoutmanager.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                FanLayoutManager fanLayoutManager = FanLayoutManager.this;
                fanLayoutManager.f12643p = !fanLayoutManager.f12643p;
                FanLayoutManager.this.m24113o();
            }
        }, new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.FanLayoutManager.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                FanLayoutManager.this.m24115m();
            }
        });
    }

    @Nullable
    /* renamed from: q */
    private View m24111q() {
        float J = m32822J() / 2.0f;
        float e = this.f12628a.m24088e() / 2.0f;
        int G = m32825G();
        View view = null;
        int i = 0;
        for (int i2 = 0; i2 < G; i2++) {
            View j = m32732j(i2);
            int o = (int) (m32726o(j) + e);
            if (view == null || Math.abs(i) > Math.abs(J - o)) {
                i = (int) (J - o);
                view = j;
            }
        }
        return view;
    }

    /* renamed from: r */
    private int m24110r() {
        View view = this.f12647t;
        if (view == null) {
            return -1;
        }
        return m32746e(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24151a(RecyclerView recyclerView) {
        super.mo24151a(recyclerView);
        recyclerView.m32907j();
        m24141b();
        if (mo28462U() <= this.f12635h) {
            this.f12635h = -1;
            this.f12644q.f12669c = false;
            this.f12645r = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24149a(RecyclerView recyclerView, int i, int i2) {
        super.mo24149a(recyclerView, i, i2);
        recyclerView.m32907j();
        m24141b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public void mo24131c(RecyclerView recyclerView, int i, int i2) {
        super.mo24131c(recyclerView, i, i2);
        recyclerView.m32907j();
        m24141b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24147a(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.mo24147a(recyclerView, i, i2, obj);
        recyclerView.m32907j();
        m24141b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public void mo24137b(RecyclerView recyclerView, int i, int i2) {
        super.mo24137b(recyclerView, i, i2);
        recyclerView.m32907j();
        m24141b();
        int i3 = this.f12635h;
        if (i3 >= i && i3 < i + i2) {
            this.f12635h = -1;
            this.f12644q.f12669c = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24148a(RecyclerView recyclerView, int i, int i2, int i3) {
        super.mo24148a(recyclerView, i, i2, i3);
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
        int f12667a;

        /* renamed from: b */
        boolean f12668b;

        /* renamed from: c */
        boolean f12669c;

        /* renamed from: d */
        SparseArray<Float> f12670d;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
            this.f12667a = -1;
        }

        SavedState(Parcel parcel) {
            this.f12667a = -1;
            this.f12667a = parcel.readInt();
            boolean z = false;
            this.f12668b = parcel.readInt() == 1;
            this.f12669c = parcel.readInt() == 1 ? true : z;
            this.f12670d = parcel.readSparseArray(SparseArray.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f12667a = -1;
            this.f12667a = savedState.f12667a;
            this.f12668b = savedState.f12668b;
            this.f12669c = savedState.f12669c;
            this.f12670d = savedState.f12670d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f12667a);
            parcel.writeInt(this.f12668b ? 1 : 0);
            parcel.writeInt(this.f12669c ? 1 : 0);
            parcel.writeSparseArray(this.f12670d);
        }
    }
}
