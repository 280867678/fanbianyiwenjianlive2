package com.jude.rollviewpager;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import com.jude.rollviewpager.hintview.ColorPointHintView;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import tencent.p126db.C1513c;
import tencent.p126db.HintView;
import tencent.p126db.OnItemClickListener;
import tencent.p552r1.PagerAdapter;
import tencent.p682v7.AnimatorSetCompat;

/* loaded from: classes.dex */
public class RollPagerView extends RelativeLayout implements ViewPager.AbstractC0230j {

    /* renamed from: r */
    public static final /* synthetic */ int f2620r = 0;

    /* renamed from: a */
    public ViewPager f2621a;

    /* renamed from: b */
    public PagerAdapter f2622b;

    /* renamed from: c */
    public OnItemClickListener f2623c;

    /* renamed from: d */
    public GestureDetector f2624d;

    /* renamed from: e */
    public long f2625e;

    /* renamed from: f */
    public int f2626f;

    /* renamed from: g */
    public int f2627g;

    /* renamed from: h */
    public int f2628h;

    /* renamed from: i */
    public int f2629i;

    /* renamed from: j */
    public int f2630j;

    /* renamed from: k */
    public int f2631k;

    /* renamed from: l */
    public int f2632l;

    /* renamed from: m */
    public int f2633m;

    /* renamed from: n */
    public View f2634n;

    /* renamed from: o */
    public Timer f2635o;

    /* renamed from: p */
    public AbstractC0458d f2636p;

    /* renamed from: q */
    public HandlerC0460f f2637q;

    /* renamed from: com.jude.rollviewpager.RollPagerView$a */
    /* loaded from: classes.dex */
    public class C0455a implements AbstractC0458d {
        public C0455a(RollPagerView rollPagerView) {
        }
    }

    /* renamed from: com.jude.rollviewpager.RollPagerView$b  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationInterpolatorC0456b implements Interpolator {
        public animationInterpolatorC0456b(RollPagerView rollPagerView) {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* renamed from: com.jude.rollviewpager.RollPagerView$d */
    /* loaded from: classes.dex */
    public interface AbstractC0458d {
    }

    /* renamed from: com.jude.rollviewpager.RollPagerView$e */
    /* loaded from: classes.dex */
    public class C0459e extends DataSetObserver {
        public C0459e(C0455a aVar) {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            RollPagerView rollPagerView = RollPagerView.this;
            int i = RollPagerView.f2620r;
            rollPagerView.m11632a();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            RollPagerView rollPagerView = RollPagerView.this;
            int i = RollPagerView.f2620r;
            rollPagerView.m11632a();
        }
    }

    /* renamed from: com.jude.rollviewpager.RollPagerView$f */
    /* loaded from: classes.dex */
    public static final class HandlerC0460f extends Handler {

        /* renamed from: a */
        public WeakReference<RollPagerView> f2639a;

        public HandlerC0460f(RollPagerView rollPagerView) {
            this.f2639a = new WeakReference<>(rollPagerView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Timer timer;
            RollPagerView rollPagerView = this.f2639a.get();
            int currentItem = rollPagerView.getViewPager().getCurrentItem() + 1;
            if (currentItem >= rollPagerView.f2622b.mo4449b()) {
                currentItem = 0;
            }
            rollPagerView.getViewPager().setCurrentItem(currentItem);
            AbstractC0458d dVar = rollPagerView.f2636p;
            HintView aVar = (HintView) rollPagerView.f2634n;
            Objects.requireNonNull((C0455a) dVar);
            if (aVar != null) {
                aVar.setCurrent(currentItem);
            }
            if (rollPagerView.f2622b.mo4449b() <= 1 && (timer = rollPagerView.f2635o) != null) {
                timer.cancel();
                rollPagerView.f2635o = null;
            }
        }
    }

    /* renamed from: com.jude.rollviewpager.RollPagerView$g */
    /* loaded from: classes.dex */
    public static class C0461g extends TimerTask {

        /* renamed from: a */
        public WeakReference<RollPagerView> f2640a;

        public C0461g(RollPagerView rollPagerView) {
            this.f2640a = new WeakReference<>(rollPagerView);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            RollPagerView rollPagerView = this.f2640a.get();
            if (rollPagerView == null) {
                cancel();
            } else if (rollPagerView.isShown() && System.currentTimeMillis() - rollPagerView.f2625e > rollPagerView.f2626f) {
                rollPagerView.f2637q.sendEmptyMessage(0);
            }
        }
    }

    public RollPagerView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m11632a() {
        if (this.f2634n != null) {
            AbstractC0458d dVar = this.f2636p;
            int b = this.f2622b.mo4449b();
            int i = this.f2627g;
            HintView aVar = (HintView) this.f2634n;
            Objects.requireNonNull((C0455a) dVar);
            if (aVar != null) {
                aVar.mo9089a(b, i);
            }
            AbstractC0458d dVar2 = this.f2636p;
            int currentItem = this.f2621a.getCurrentItem();
            HintView aVar2 = (HintView) this.f2634n;
            Objects.requireNonNull((C0455a) dVar2);
            if (aVar2 != null) {
                aVar2.setCurrent(currentItem);
            }
        }
        m11630c();
    }

    /* renamed from: b */
    public final void m11631b(HintView aVar) {
        View view = this.f2634n;
        if (view != null) {
            removeView(view);
        }
        if (aVar != null) {
            View view2 = (View) aVar;
            this.f2634n = view2;
            addView(view2);
            this.f2634n.setPadding(this.f2630j, this.f2631k, this.f2632l, this.f2633m);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            this.f2634n.setLayoutParams(layoutParams);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(this.f2628h);
            gradientDrawable.setAlpha(this.f2629i);
            this.f2634n.setBackgroundDrawable(gradientDrawable);
            AbstractC0458d dVar = this.f2636p;
            PagerAdapter aVar2 = this.f2622b;
            int b = aVar2 == null ? 0 : aVar2.mo4449b();
            int i = this.f2627g;
            HintView aVar3 = (HintView) this.f2634n;
            Objects.requireNonNull((C0455a) dVar);
            if (aVar3 != null) {
                aVar3.mo9089a(b, i);
            }
        }
    }

    /* renamed from: c */
    public final void m11630c() {
        PagerAdapter aVar;
        if (this.f2626f > 0 && (aVar = this.f2622b) != null && aVar.mo4449b() > 1) {
            Timer timer = this.f2635o;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = new Timer();
            this.f2635o = timer2;
            C0461g gVar = new C0461g(this);
            int i = this.f2626f;
            timer2.schedule(gVar, i, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f2625e = System.currentTimeMillis();
        this.f2624d.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public ViewPager getViewPager() {
        return this.f2621a;
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0230j
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0230j
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0230j
    public void onPageSelected(int i) {
        AbstractC0458d dVar = this.f2636p;
        HintView aVar = (HintView) this.f2634n;
        Objects.requireNonNull((C0455a) dVar);
        if (aVar != null) {
            aVar.setCurrent(i);
        }
    }

    public void setAdapter(PagerAdapter aVar) {
        aVar.mo4445f(new C0459e(null));
        this.f2621a.setAdapter(aVar);
        ViewPager viewPager = this.f2621a;
        if (viewPager.f1254e0 == null) {
            viewPager.f1254e0 = new ArrayList();
        }
        viewPager.f1254e0.add(this);
        this.f2622b = aVar;
        m11632a();
    }

    public void setAnimationDurtion(int i) {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("j");
            declaredField.setAccessible(true);
            declaredField.set(this.f2621a, new C0457c(getContext(), new animationInterpolatorC0456b(this), i));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
    }

    public void setHintAlpha(int i) {
        this.f2629i = i;
        m11631b((HintView) this.f2634n);
    }

    public void setHintView(HintView aVar) {
        View view = this.f2634n;
        if (view != null) {
            removeView(view);
        }
        this.f2634n = (View) aVar;
        if (aVar != null && (aVar instanceof View)) {
            m11631b(aVar);
        }
    }

    public void setHintViewDelegate(AbstractC0458d dVar) {
        this.f2636p = dVar;
    }

    public void setOnItemClickListener(OnItemClickListener bVar) {
        this.f2623c = bVar;
    }

    public void setPlayDelay(int i) {
        this.f2626f = i;
        m11630c();
    }

    public RollPagerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RollPagerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2636p = new C0455a(this);
        this.f2637q = new HandlerC0460f(this);
        ViewPager viewPager = this.f2621a;
        if (viewPager != null) {
            removeView(viewPager);
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C1513c.f7500a);
        this.f2627g = obtainStyledAttributes.getInteger(2, 1);
        this.f2626f = obtainStyledAttributes.getInt(8, 0);
        this.f2628h = obtainStyledAttributes.getColor(1, -16777216);
        this.f2629i = obtainStyledAttributes.getInt(0, 0);
        this.f2630j = (int) obtainStyledAttributes.getDimension(5, 0.0f);
        this.f2632l = (int) obtainStyledAttributes.getDimension(6, 0.0f);
        this.f2631k = (int) obtainStyledAttributes.getDimension(7, 0.0f);
        this.f2633m = (int) obtainStyledAttributes.getDimension(4, AnimatorSetCompat.m2310w(getContext(), 4.0f));
        ViewPager viewPager2 = new ViewPager(getContext());
        this.f2621a = viewPager2;
        viewPager2.setId(R.id.viewpager_inner);
        this.f2621a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.f2621a);
        obtainStyledAttributes.recycle();
        m11631b(new ColorPointHintView(getContext(), Color.parseColor("#E3AC42"), Color.parseColor("#88ffffff")));
        this.f2624d = new GestureDetector(getContext(), new tencent.p126db.RollPagerView(this));
    }

    /* renamed from: com.jude.rollviewpager.RollPagerView$c */
    /* loaded from: classes.dex */
    public class C0457c extends Scroller {

        /* renamed from: a */
        public final /* synthetic */ int f2638a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0457c(Context context, Interpolator interpolator, int i) {
            super(context, interpolator);
            this.f2638a = i;
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            int i6;
            long currentTimeMillis = System.currentTimeMillis();
            RollPagerView rollPagerView = RollPagerView.this;
            if (currentTimeMillis - rollPagerView.f2625e > rollPagerView.f2626f) {
                i6 = this.f2638a;
            } else {
                i6 = i5 / 2;
            }
            super.startScroll(i, i2, i3, i4, i6);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, this.f2638a);
        }
    }
}
