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
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.jude.rollviewpager.adapter.LoopPagerAdapter;
import com.jude.rollviewpager.hintview.ColorPointHintView;
import com.tencent.smtt.sdk.WebView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public class RollPagerView extends RelativeLayout implements ViewPager.OnPageChangeListener {

    /* renamed from: a */
    public ViewPager f32479a;

    /* renamed from: b */
    public PagerAdapter f32480b;

    /* renamed from: c */
    public OnItemClickListener f32481c;

    /* renamed from: d */
    public GestureDetector f32482d;

    /* renamed from: e */
    public long f32483e;

    /* renamed from: f */
    public int f32484f;

    /* renamed from: g */
    public int f32485g;

    /* renamed from: h */
    public int f32486h;

    /* renamed from: i */
    public int f32487i;

    /* renamed from: j */
    public int f32488j;

    /* renamed from: k */
    public int f32489k;

    /* renamed from: l */
    public int f32490l;

    /* renamed from: m */
    public int f32491m;

    /* renamed from: n */
    public View f32492n;

    /* renamed from: o */
    public Timer f32493o;

    /* renamed from: p */
    public HintViewDelegate f32494p;

    /* renamed from: q */
    public TimeTaskHandler f32495q;

    /* loaded from: classes2.dex */
    public interface HintViewDelegate {
        /* renamed from: a */
        void mo8670a(int i, int i2, HintView hintView);

        /* renamed from: a */
        void mo8669a(int i, HintView hintView);
    }

    /* loaded from: classes2.dex */
    private class JPagerObserver extends DataSetObserver {
        public JPagerObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            RollPagerView.this.m8696a();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            RollPagerView.this.m8696a();
        }
    }

    /* loaded from: classes2.dex */
    private static final class TimeTaskHandler extends Handler {

        /* renamed from: a */
        public WeakReference<RollPagerView> f32497a;

        public TimeTaskHandler(RollPagerView rollPagerView) {
            this.f32497a = new WeakReference<>(rollPagerView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            RollPagerView rollPagerView = this.f32497a.get();
            int currentItem = rollPagerView.getViewPager().getCurrentItem() + 1;
            if (currentItem >= rollPagerView.f32480b.mo8677a()) {
                currentItem = 0;
            }
            rollPagerView.getViewPager().setCurrentItem(currentItem);
            rollPagerView.f32494p.mo8669a(currentItem, (HintView) rollPagerView.f32492n);
            if (rollPagerView.f32480b.mo8677a() <= 1) {
                rollPagerView.m8686e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class WeakTimerTask extends TimerTask {

        /* renamed from: a */
        public WeakReference<RollPagerView> f32498a;

        public WeakTimerTask(RollPagerView rollPagerView) {
            this.f32498a = new WeakReference<>(rollPagerView);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            RollPagerView rollPagerView = this.f32498a.get();
            if (rollPagerView == null) {
                cancel();
            } else if (rollPagerView.isShown() && System.currentTimeMillis() - rollPagerView.f32483e > rollPagerView.f32484f) {
                rollPagerView.f32495q.sendEmptyMessage(0);
            }
        }
    }

    public RollPagerView(Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /* renamed from: a */
    public void mo3499a(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /* renamed from: a */
    public void mo3498a(int i, float f, int i2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f32483e = System.currentTimeMillis();
        this.f32482d.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public ViewPager getViewPager() {
        return this.f32479a;
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        pagerAdapter.mo8676a((DataSetObserver) new JPagerObserver());
        this.f32479a.setAdapter(pagerAdapter);
        this.f32479a.m36247a((ViewPager.OnPageChangeListener) this);
        this.f32480b = pagerAdapter;
        m8696a();
    }

    public void setAnimationDurtion(final int i) {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("n");
            declaredField.setAccessible(true);
            declaredField.set(this.f32479a, new Scroller(getContext(), new Interpolator() { // from class: com.jude.rollviewpager.RollPagerView.3
                @Override // android.animation.TimeInterpolator
                public float getInterpolation(float f) {
                    float f2 = f - 1.0f;
                    return (f2 * f2 * f2 * f2 * f2) + 1.0f;
                }
            }) { // from class: com.jude.rollviewpager.RollPagerView.4
                @Override // android.widget.Scroller
                public void startScroll(int i2, int i3, int i4, int i5, int i6) {
                    int i7;
                    if (System.currentTimeMillis() - RollPagerView.this.f32483e > RollPagerView.this.f32484f) {
                        i7 = i;
                    } else {
                        i7 = i6 / 2;
                    }
                    super.startScroll(i2, i3, i4, i5, i7);
                }

                @Override // android.widget.Scroller
                public void startScroll(int i2, int i3, int i4, int i5) {
                    super.startScroll(i2, i3, i4, i5, i);
                }
            });
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
    }

    public void setHintAlpha(int i) {
        this.f32487i = i;
        m8694a((HintView) this.f32492n);
    }

    public void setHintView(HintView hintView) {
        View view = this.f32492n;
        if (view != null) {
            removeView(view);
        }
        this.f32492n = (View) hintView;
        if (hintView != null && (hintView instanceof View)) {
            m8694a(hintView);
        }
    }

    public void setHintViewDelegate(HintViewDelegate hintViewDelegate) {
        this.f32494p = hintViewDelegate;
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.f32481c = onItemClickListener;
    }

    public void setPlayDelay(int i) {
        this.f32484f = i;
        m8688d();
    }

    public RollPagerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m8695a(AttributeSet attributeSet) {
        ViewPager viewPager = this.f32479a;
        if (viewPager != null) {
            removeView(viewPager);
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4370R.styleable.RollViewPager);
        this.f32485g = obtainStyledAttributes.getInteger(C4370R.styleable.RollViewPager_rollviewpager_hint_gravity, 1);
        this.f32484f = obtainStyledAttributes.getInt(C4370R.styleable.RollViewPager_rollviewpager_play_delay, 0);
        this.f32486h = obtainStyledAttributes.getColor(C4370R.styleable.RollViewPager_rollviewpager_hint_color, WebView.NIGHT_MODE_COLOR);
        this.f32487i = obtainStyledAttributes.getInt(C4370R.styleable.RollViewPager_rollviewpager_hint_alpha, 0);
        this.f32488j = (int) obtainStyledAttributes.getDimension(C4370R.styleable.RollViewPager_rollviewpager_hint_paddingLeft, 0.0f);
        this.f32490l = (int) obtainStyledAttributes.getDimension(C4370R.styleable.RollViewPager_rollviewpager_hint_paddingRight, 0.0f);
        this.f32489k = (int) obtainStyledAttributes.getDimension(C4370R.styleable.RollViewPager_rollviewpager_hint_paddingTop, 0.0f);
        this.f32491m = (int) obtainStyledAttributes.getDimension(C4370R.styleable.RollViewPager_rollviewpager_hint_paddingBottom, Util.m8679a(getContext(), 4.0f));
        this.f32479a = new ViewPager(getContext());
        this.f32479a.setId(C4370R.C4371id.viewpager_inner);
        this.f32479a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.f32479a);
        obtainStyledAttributes.recycle();
        m8694a(new ColorPointHintView(getContext(), Color.parseColor("#E3AC42"), Color.parseColor("#88ffffff")));
        this.f32482d = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.jude.rollviewpager.RollPagerView.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                if (RollPagerView.this.f32481c != null) {
                    if (RollPagerView.this.f32480b instanceof LoopPagerAdapter) {
                        RollPagerView.this.f32481c.mo8697a(RollPagerView.this.f32479a.getCurrentItem() % ((LoopPagerAdapter) RollPagerView.this.f32480b).m8674c());
                    } else {
                        RollPagerView.this.f32481c.mo8697a(RollPagerView.this.f32479a.getCurrentItem());
                    }
                }
                return super.onSingleTapUp(motionEvent);
            }
        });
    }

    /* renamed from: b */
    public final void m8692b() {
        addView(this.f32492n);
        this.f32492n.setPadding(this.f32488j, this.f32489k, this.f32490l, this.f32491m);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        this.f32492n.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.f32486h);
        gradientDrawable.setAlpha(this.f32487i);
        this.f32492n.setBackgroundDrawable(gradientDrawable);
        HintViewDelegate hintViewDelegate = this.f32494p;
        PagerAdapter pagerAdapter = this.f32480b;
        hintViewDelegate.mo8670a(pagerAdapter == null ? 0 : pagerAdapter.mo8677a(), this.f32485g, (HintView) this.f32492n);
    }

    /* renamed from: c */
    public void m8690c() {
        m8686e();
    }

    /* renamed from: d */
    public final void m8688d() {
        PagerAdapter pagerAdapter;
        if (this.f32484f > 0 && (pagerAdapter = this.f32480b) != null && pagerAdapter.mo8677a() > 1) {
            Timer timer = this.f32493o;
            if (timer != null) {
                timer.cancel();
            }
            this.f32493o = new Timer();
            Timer timer2 = this.f32493o;
            WeakTimerTask weakTimerTask = new WeakTimerTask(this);
            int i = this.f32484f;
            timer2.schedule(weakTimerTask, i, i);
        }
    }

    /* renamed from: e */
    public final void m8686e() {
        Timer timer = this.f32493o;
        if (timer != null) {
            timer.cancel();
            this.f32493o = null;
        }
    }

    public RollPagerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32494p = new HintViewDelegate() { // from class: com.jude.rollviewpager.RollPagerView.1
            @Override // com.jude.rollviewpager.RollPagerView.HintViewDelegate
            /* renamed from: a */
            public void mo8669a(int i2, HintView hintView) {
                if (hintView != null) {
                    hintView.setCurrent(i2);
                }
            }

            @Override // com.jude.rollviewpager.RollPagerView.HintViewDelegate
            /* renamed from: a */
            public void mo8670a(int i2, int i3, HintView hintView) {
                if (hintView != null) {
                    hintView.mo8657a(i2, i3);
                }
            }
        };
        this.f32495q = new TimeTaskHandler(this);
        m8695a(attributeSet);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /* renamed from: b */
    public void mo3497b(int i) {
        this.f32494p.mo8669a(i, (HintView) this.f32492n);
    }

    /* renamed from: a */
    public final void m8694a(HintView hintView) {
        View view = this.f32492n;
        if (view != null) {
            removeView(view);
        }
        if (hintView != null && (hintView instanceof HintView)) {
            this.f32492n = (View) hintView;
            m8692b();
        }
    }

    /* renamed from: a */
    public final void m8696a() {
        if (this.f32492n != null) {
            this.f32494p.mo8670a(this.f32480b.mo8677a(), this.f32485g, (HintView) this.f32492n);
            this.f32494p.mo8669a(this.f32479a.getCurrentItem(), (HintView) this.f32492n);
        }
        m8688d();
    }
}
