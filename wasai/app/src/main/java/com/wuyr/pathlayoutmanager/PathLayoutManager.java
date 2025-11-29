package com.wuyr.pathlayoutmanager;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import com.wuyr.pathlayoutmanager.p445a.Keyframes;
import com.wuyr.pathlayoutmanager.p445a.PosTan;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* loaded from: classes2.dex */
public class PathLayoutManager extends RecyclerView.AbstractC0658i implements RecyclerView.AbstractC0675t.AbstractC0677b {

    /* renamed from: a */
    private Keyframes f23640a;

    /* renamed from: b */
    private int f23641b;

    /* renamed from: c */
    private int f23642c;

    /* renamed from: d */
    private int f23643d;

    /* renamed from: e */
    private int f23644e;

    /* renamed from: f */
    private int f23645f;

    /* renamed from: g */
    private float f23646g;

    /* renamed from: h */
    private float f23647h;

    /* renamed from: i */
    private boolean f23648i;

    /* renamed from: j */
    private boolean f23649j;

    /* renamed from: k */
    private float f23650k;

    /* renamed from: l */
    private float[] f23651l;

    /* renamed from: m */
    private long f23652m;

    /* renamed from: n */
    private boolean f23653n;

    /* renamed from: o */
    private int f23654o;

    /* renamed from: p */
    private boolean f23655p;

    /* renamed from: q */
    private boolean f23656q;

    /* renamed from: r */
    private RepairedItemAnimator f23657r;

    /* renamed from: s */
    private RecyclerView.C0670p f23658s;

    /* renamed from: t */
    private RecyclerView.C0678u f23659t;

    /* renamed from: u */
    private ValueAnimator f23660u;

    /* renamed from: v */
    private AbstractC6174a f23661v;

    /* renamed from: w */
    private volatile boolean f23662w;

    /* renamed from: com.wuyr.pathlayoutmanager.PathLayoutManager$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6174a {
        /* renamed from: a */
        void m3221a(int i);
    }

    /* renamed from: a */
    private float m3252a(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0675t.AbstractC0677b
    public PointF computeScrollVectorForPosition(int i) {
        return null;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean isAutoMeasureEnabled() {
        return false;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutChildren(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        if (uVar.m22652e() == 0) {
            removeAndRecycleAllViews(pVar);
            return;
        }
        this.f23658s = pVar;
        this.f23659t = uVar;
        if (!this.f23653n) {
            m3254a();
            this.f23653n = true;
        }
        detachAndScrapAttachedViews(pVar);
        m3248a(pVar, uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onMeasure(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, int i, int i2) {
        if (this.f23640a != null) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode == Integer.MIN_VALUE) {
                i = View.MeasureSpec.makeMeasureSpec(this.f23640a.m3189a(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
            }
            if (mode2 == Integer.MIN_VALUE) {
                i2 = View.MeasureSpec.makeMeasureSpec(this.f23640a.m3187b(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
            }
        }
        super.onMeasure(pVar, uVar, i, i2);
    }

    /* renamed from: a */
    private void m3254a() {
        try {
            Field declaredField = RecyclerView.AbstractC0658i.class.getDeclaredField("mRecyclerView");
            declaredField.setAccessible(true);
            RecyclerView recyclerView = (RecyclerView) declaredField.get(this);
            if (recyclerView != null) {
                recyclerView.setOverScrollMode(2);
                recyclerView.setHorizontalScrollBarEnabled(false);
                recyclerView.setVerticalScrollBarEnabled(false);
                if (recyclerView.getItemAnimator() != this.f23657r) {
                    recyclerView.setItemAnimator(this.f23657r);
                }
            }
            this.f23658s.m22724a(this.f23654o);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m3248a(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        List<PosTan> b = m3241b();
        if (b.isEmpty() || uVar.m22652e() == 0 || this.f23640a == null) {
            removeAndRecycleAllViews(pVar);
            return;
        }
        m3247a(pVar, b);
        m3249a(pVar);
    }

    /* renamed from: a */
    private void m3247a(RecyclerView.C0670p pVar, List<PosTan> list) {
        for (PosTan bVar : list) {
            View c = pVar.m22703c(bVar.f23730b);
            addView(c);
            measureChild(c, 0, 0);
            int decoratedMeasuredWidth = ((int) bVar.x) - (getDecoratedMeasuredWidth(c) / 2);
            int decoratedMeasuredHeight = ((int) bVar.y) - (getDecoratedMeasuredHeight(c) / 2);
            layoutDecorated(c, decoratedMeasuredWidth, decoratedMeasuredHeight, decoratedMeasuredWidth + getDecoratedMeasuredWidth(c), decoratedMeasuredHeight + getDecoratedMeasuredHeight(c));
            c.setRotation(this.f23648i ? 0.0f : bVar.m3184a());
            if (this.f23651l != null) {
                float a = m3253a(bVar.f23729a);
                c.setScaleX(a);
                c.setScaleY(a);
            }
        }
    }

    /* renamed from: a */
    private float m3253a(float f) {
        float f2 = 0.0f;
        boolean z = false;
        int i = 1;
        boolean z2 = false;
        float f3 = 0.0f;
        float f4 = 1.0f;
        while (true) {
            float[] fArr = this.f23651l;
            if (i >= fArr.length || fArr[i] > f) {
                break;
            }
            f3 = fArr[i - 1];
            f4 = fArr[i];
            i += 2;
            z2 = true;
        }
        int length = this.f23651l.length - 1;
        float f5 = 1.0f;
        while (length >= 1) {
            float[] fArr2 = this.f23651l;
            if (fArr2[length] < f) {
                break;
            }
            f2 = fArr2[length - 1];
            f5 = fArr2[length];
            length -= 2;
            z = true;
        }
        if (!z2) {
            f3 = 1.0f;
        }
        if (!z) {
            f2 = 1.0f;
        }
        float a = f3 + ((f2 - f3) * m3252a(f4, f5, f));
        return m3240b(a) ? a : f3;
    }

    /* renamed from: b */
    private boolean m3240b(float f) {
        return !Float.isNaN(f) && !Float.isInfinite(f);
    }

    /* renamed from: b */
    private List<PosTan> m3241b() {
        m3222k();
        ArrayList arrayList = new ArrayList();
        int itemCount = getItemCount();
        if (m3231d()) {
            m3242a(arrayList, itemCount);
        } else {
            m3235b(arrayList, itemCount);
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m3242a(List<PosTan> list, int i) {
        int c = m3234c();
        this.f23645f = (c - this.f23644e) - 1;
        for (int i2 = this.f23645f; i2 < c; i2++) {
            int i3 = i2 % i;
            if (i3 < 0) {
                i3 = i3 == (-i) ? 0 : i3 + i;
            }
            float h = (((i2 + i) * this.f23643d) - m3225h()) / this.f23640a.m3186c();
            PosTan a = this.f23640a.m3188a(h);
            if (a != null) {
                list.add(new PosTan(a, i3, h));
            }
        }
    }

    /* renamed from: b */
    private void m3235b(List<PosTan> list, int i) {
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            } else if ((this.f23643d * i2) - m3225h() >= 0.0f) {
                this.f23645f = i2;
                break;
            } else {
                i2++;
            }
        }
        int i3 = this.f23645f + this.f23644e;
        RecyclerView.C0678u uVar = this.f23659t;
        int itemCount = uVar == null ? getItemCount() : uVar.m22652e();
        if (i3 > itemCount) {
            i3 = itemCount;
        }
        for (int i4 = this.f23645f; i4 < i3; i4++) {
            float h = ((this.f23643d * i4) - m3225h()) / this.f23640a.m3186c();
            PosTan a = this.f23640a.m3188a(h);
            if (a != null) {
                list.add(new PosTan(a, i4, h));
            }
        }
    }

    /* renamed from: c */
    private int m3234c() {
        int g = m3226g();
        int c = this.f23640a.m3186c();
        int h = (int) (m3225h() + c);
        int i = c + g;
        return (((h - g) % g) + (h > i ? h - i : 0)) / this.f23643d;
    }

    /* renamed from: a */
    private void m3249a(RecyclerView.C0670p pVar) {
        List<RecyclerView.AbstractC0681x> c = pVar.m22704c();
        for (int i = 0; i < c.size(); i++) {
            RecyclerView.AbstractC0681x xVar = c.get(i);
            removeView(xVar.itemView);
            pVar.m22712a(xVar.itemView);
        }
    }

    /* renamed from: a */
    private int m3250a(int i, int i2) {
        while (i < 0) {
            i += i2;
        }
        return i % i2;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollHorizontallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        this.f23658s = pVar;
        this.f23659t = uVar;
        m3222k();
        detachAndScrapAttachedViews(pVar);
        float f = this.f23646g;
        m3230d(i);
        m3248a(pVar, uVar);
        if (f == this.f23646g) {
            return 0;
        }
        return i;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollVerticallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        this.f23658s = pVar;
        this.f23659t = uVar;
        m3222k();
        detachAndScrapAttachedViews(pVar);
        float f = this.f23647h;
        m3233c(i);
        m3248a(pVar, uVar);
        if (f == this.f23647h) {
            return 0;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3233c(float f) {
        if (!this.f23656q || this.f23655p) {
            this.f23647h += f;
            int c = this.f23640a.m3186c();
            int g = m3226g();
            if (m3238b(c, g)) {
                float f2 = this.f23647h;
                float f3 = g;
                if (f2 > f3) {
                    this.f23647h = f2 % f3;
                    this.f23647h -= this.f23643d;
                } else if (f2 <= (-c)) {
                    this.f23647h = f2 + f3;
                    this.f23647h += this.f23643d;
                }
            } else if (m3227f()) {
                float f4 = this.f23647h;
                float f5 = -c;
                if (f4 < f5) {
                    this.f23647h = f5;
                    return;
                }
                float f6 = g;
                if (f4 > f6) {
                    this.f23647h = f6;
                }
            } else {
                int i = g - c;
                float f7 = this.f23647h;
                if (f7 < 0.0f) {
                    this.f23647h = 0.0f;
                    return;
                }
                float f8 = i;
                if (f7 <= f8) {
                    return;
                }
                if (g > c) {
                    this.f23647h = f8;
                } else {
                    this.f23647h = f7 - f;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m3230d(float f) {
        if (!this.f23656q || this.f23655p) {
            this.f23646g += f;
            int c = this.f23640a.m3186c();
            int g = m3226g();
            if (m3238b(c, g)) {
                float f2 = this.f23646g;
                float f3 = g;
                if (f2 > f3) {
                    this.f23646g = f2 % f3;
                    this.f23646g -= this.f23643d;
                } else if (f2 <= (-c)) {
                    this.f23646g = f2 + f3;
                    this.f23646g += this.f23643d;
                }
            } else if (m3227f()) {
                float f4 = this.f23646g;
                float f5 = -c;
                if (f4 < f5) {
                    this.f23646g = f5;
                    return;
                }
                float f6 = g;
                if (f4 > f6) {
                    this.f23646g = f6;
                }
            } else {
                int i = g - c;
                float f7 = this.f23646g;
                if (f7 < 0.0f) {
                    this.f23646g = 0.0f;
                    return;
                }
                float f8 = i;
                if (f7 <= f8) {
                    return;
                }
                if (g > c) {
                    this.f23646g = f8;
                } else {
                    this.f23646g = f7 - f;
                }
            }
        }
    }

    /* renamed from: d */
    private boolean m3231d() {
        m3222k();
        return m3228e() && m3226g() - this.f23640a.m3186c() > this.f23643d;
    }

    /* renamed from: b */
    private boolean m3238b(int i, int i2) {
        return m3228e() && i2 - i > this.f23643d;
    }

    /* renamed from: e */
    private boolean m3228e() {
        return this.f23641b == 2;
    }

    /* renamed from: f */
    private boolean m3227f() {
        return this.f23641b == 1;
    }

    /* renamed from: g */
    private int m3226g() {
        int itemCount = getItemCount();
        int i = this.f23643d;
        return ((itemCount * i) - i) + 1;
    }

    /* renamed from: h */
    private float m3225h() {
        return this.f23642c == 1 ? this.f23647h : this.f23646g;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean canScrollVertically() {
        return this.f23642c == 1;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean canScrollHorizontally() {
        return this.f23642c == 0;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onScrollStateChanged(int i) {
        this.f23656q = i == 2;
        switch (i) {
            case 0:
                if (this.f23649j) {
                    m3251a(m3223j());
                    return;
                }
                return;
            case 1:
                m3224i();
                return;
            default:
                return;
        }
    }

    /* renamed from: i */
    private void m3224i() {
        ValueAnimator valueAnimator = this.f23660u;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f23660u.cancel();
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void scrollToPosition(int i) {
        int itemCount = getItemCount();
        if (i > -1 && i < itemCount) {
            m3222k();
            int b = m3239b(i);
            if (canScrollVertically()) {
                m3233c(b);
            } else {
                m3230d(b);
            }
            requestLayout();
        }
    }

    /* renamed from: b */
    private int m3239b(int i) {
        float f;
        int i2;
        PosTan c = m3232c(i);
        if (c == null) {
            int itemCount = getItemCount();
            int j = m3223j();
            int i3 = 0;
            do {
                i3++;
                i2 = j + i3;
            } while (m3250a(i2, itemCount) != i);
            if (m3231d() && i3 < Math.abs(j - i)) {
                i = i2;
            }
            f = (i * this.f23643d) - m3225h();
        } else {
            f = this.f23640a.m3186c() * c.f23729a;
        }
        return (int) (f - (this.f23640a.m3186c() * this.f23650k));
    }

    /* renamed from: c */
    private PosTan m3232c(int i) {
        List<PosTan> b = m3241b();
        for (int i2 = 0; i2 < b.size(); i2++) {
            PosTan bVar = b.get(i2);
            if (bVar.f23730b == i) {
                return bVar;
            }
        }
        return null;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0678u uVar, int i) {
        m3251a(i);
    }

    /* renamed from: a */
    public void m3251a(int i) {
        if (i > -1 && i < getItemCount() && this.f23659t != null) {
            m3222k();
            m3229d(i);
        }
    }

    /* renamed from: d */
    private void m3229d(final int i) {
        m3224i();
        this.f23660u = ValueAnimator.ofFloat(0.0f, m3239b(i)).setDuration(this.f23652m);
        this.f23660u.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.wuyr.pathlayoutmanager.PathLayoutManager.1

            /* renamed from: b */
            private float f23664b;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = floatValue - this.f23664b;
                if (PathLayoutManager.this.canScrollVertically()) {
                    PathLayoutManager.this.m3233c(f);
                } else {
                    PathLayoutManager.this.m3230d(f);
                }
                PathLayoutManager.this.requestLayout();
                this.f23664b = floatValue;
            }
        });
        this.f23660u.addListener(new AnimatorListenerAdapter() { // from class: com.wuyr.pathlayoutmanager.PathLayoutManager.2

            /* renamed from: a */
            boolean f23665a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.f23665a = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!this.f23665a && PathLayoutManager.this.f23649j && PathLayoutManager.this.f23661v != null) {
                    PathLayoutManager.this.f23661v.m3221a(i);
                }
            }
        });
        this.f23660u.start();
    }

    /* renamed from: j */
    private int m3223j() {
        int i;
        List<PosTan> b = m3241b();
        if (b.size() > 1) {
            i = b.get(0).f23730b;
            float abs = Math.abs(b.get(0).f23729a - this.f23650k);
            for (PosTan bVar : b) {
                float abs2 = Math.abs(bVar.f23729a - this.f23650k);
                if (abs2 < abs) {
                    i = bVar.f23730b;
                    abs = abs2;
                }
            }
        } else {
            i = -1;
        }
        return (i >= 0 || b.isEmpty()) ? i : b.get(0).f23730b;
    }

    /* renamed from: k */
    private void m3222k() {
        if (this.f23640a == null) {
            throw new NullPointerException("Path not set!");
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C0670p pVar) {
        removeAndRecycleAllViews(pVar);
        Keyframes aVar = this.f23640a;
        if (aVar != null) {
            aVar.m3185d();
            this.f23640a = null;
        }
        this.f23651l = null;
        this.f23657r = null;
        this.f23658s = null;
        this.f23659t = null;
        m3224i();
        this.f23660u = null;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public RecyclerView.C0663j generateDefaultLayoutParams() {
        return new RecyclerView.C0663j(-2, -2);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        m3246a(recyclerView);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        m3246a(recyclerView);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        m3246a(recyclerView);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        m3246a(recyclerView);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        m3246a(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3246a(final RecyclerView recyclerView) {
        if (recyclerView.isComputingLayout()) {
            this.f23662w = true;
            recyclerView.postDelayed(new Runnable() { // from class: com.wuyr.pathlayoutmanager.PathLayoutManager.3
                @Override // java.lang.Runnable
                public void run() {
                    PathLayoutManager.this.m3246a(recyclerView);
                }
            }, 5L);
        } else if (this.f23662w) {
            this.f23662w = false;
            recyclerView.getAdapter().notifyDataSetChanged();
        }
    }
}
