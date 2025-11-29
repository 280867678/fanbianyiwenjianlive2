package com.wasai.apk.banner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Handler;
import android.support.p025v4.view.PagerAdapter;
import android.support.p025v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.wasai.apk.C4605a;
import com.wasai.apk.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MZBannerView<T> extends RelativeLayout {

    /* renamed from: a */
    private CustomViewPager f21976a;

    /* renamed from: b */
    private C5573c f21977b;

    /* renamed from: c */
    private List<T> f21978c;

    /* renamed from: h */
    private C5575d f21983h;

    /* renamed from: k */
    private LinearLayout f21986k;

    /* renamed from: t */
    private ViewPager.AbstractC0467f f21995t;

    /* renamed from: u */
    private AbstractC5571a f21996u;

    /* renamed from: d */
    private boolean f21979d = true;

    /* renamed from: e */
    private int f21980e = 0;

    /* renamed from: f */
    private Handler f21981f = new Handler();

    /* renamed from: g */
    private int f21982g = 3000;

    /* renamed from: i */
    private boolean f21984i = true;

    /* renamed from: j */
    private boolean f21985j = true;

    /* renamed from: l */
    private ArrayList<ImageView> f21987l = new ArrayList<>();

    /* renamed from: m */
    private int[] f21988m = {R.drawable.indicator_normal, R.drawable.indicator_selected};

    /* renamed from: n */
    private int f21989n = 0;

    /* renamed from: o */
    private int f21990o = 0;

    /* renamed from: p */
    private int f21991p = 0;

    /* renamed from: q */
    private int f21992q = 0;

    /* renamed from: r */
    private int f21993r = 0;

    /* renamed from: s */
    private int f21994s = 1;

    /* renamed from: v */
    private boolean f21997v = true;

    /* renamed from: w */
    private final Runnable f21998w = new Runnable() { // from class: com.wasai.apk.banner.MZBannerView.1
        @Override // java.lang.Runnable
        public void run() {
            if (MZBannerView.this.f21979d) {
                MZBannerView mZBannerView = MZBannerView.this;
                mZBannerView.f21980e = mZBannerView.f21976a.getCurrentItem();
                MZBannerView.m4530c(MZBannerView.this);
                if (MZBannerView.this.f21980e == MZBannerView.this.f21977b.getCount() - 1) {
                    MZBannerView.this.f21980e = 0;
                    MZBannerView.this.f21976a.setCurrentItem(MZBannerView.this.f21980e, false);
                    MZBannerView.this.f21981f.postDelayed(this, MZBannerView.this.f21982g);
                    return;
                }
                MZBannerView.this.f21976a.setCurrentItem(MZBannerView.this.f21980e);
                MZBannerView.this.f21981f.postDelayed(this, MZBannerView.this.f21982g);
                return;
            }
            MZBannerView.this.f21981f.postDelayed(this, MZBannerView.this.f21982g);
        }
    };

    /* renamed from: com.wasai.apk.banner.MZBannerView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5571a {
        /* renamed from: a */
        void mo4086a(View view, int i);
    }

    /* renamed from: com.wasai.apk.banner.MZBannerView$b */
    /* loaded from: classes2.dex */
    public enum EnumC5572b {
        LEFT,
        CENTER,
        RIGHT
    }

    /* renamed from: c */
    static /* synthetic */ int m4530c(MZBannerView mZBannerView) {
        int i = mZBannerView.f21980e;
        mZBannerView.f21980e = i + 1;
        return i;
    }

    public MZBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4538a(context, attributeSet);
        m4531c();
    }

    /* renamed from: a */
    private void m4538a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4605a.C4606a.MZBannerView);
        this.f21984i = obtainStyledAttributes.getBoolean(7, true);
        this.f21997v = obtainStyledAttributes.getBoolean(6, true);
        this.f21985j = obtainStyledAttributes.getBoolean(0, true);
        this.f21994s = obtainStyledAttributes.getInt(1, EnumC5572b.CENTER.ordinal());
        this.f21989n = obtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.f21990o = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f21991p = obtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.f21992q = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    private void m4531c() {
        View view;
        if (this.f21984i) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.mz_banner_effect_layout, (ViewGroup) this, true);
        } else {
            view = LayoutInflater.from(getContext()).inflate(R.layout.mz_banner_normal_layout, (ViewGroup) this, true);
        }
        this.f21986k = (LinearLayout) view.findViewById(R.id.banner_indicator_container);
        this.f21976a = (CustomViewPager) view.findViewById(R.id.mzbanner_vp);
        this.f21993r = m4541a(30);
        m4525f();
        m4527e();
    }

    /* renamed from: d */
    private void m4529d() {
        if (!this.f21984i) {
            return;
        }
        if (this.f21997v) {
            CustomViewPager customViewPager = this.f21976a;
            customViewPager.setPageTransformer(true, new CoverModeTransformer(customViewPager));
            return;
        }
        this.f21976a.setPageTransformer(false, new ScaleYTransformer());
    }

    /* renamed from: e */
    private void m4527e() {
        if (this.f21994s == EnumC5572b.LEFT.ordinal()) {
            setIndicatorAlign(EnumC5572b.LEFT);
        } else if (this.f21994s == EnumC5572b.CENTER.ordinal()) {
            setIndicatorAlign(EnumC5572b.CENTER);
        } else {
            setIndicatorAlign(EnumC5572b.RIGHT);
        }
    }

    /* renamed from: f */
    private void m4525f() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            this.f21983h = new C5575d(this.f21976a.getContext());
            declaredField.set(this.f21976a, this.f21983h);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: g */
    private void m4523g() {
        this.f21986k.removeAllViews();
        this.f21987l.clear();
        for (int i = 0; i < this.f21978c.size(); i++) {
            ImageView imageView = new ImageView(getContext());
            if (this.f21994s == EnumC5572b.LEFT.ordinal()) {
                if (i == 0) {
                    imageView.setPadding((this.f21984i ? this.f21989n + this.f21993r : this.f21989n) + 6, 0, 6, 0);
                } else {
                    imageView.setPadding(6, 0, 6, 0);
                }
            } else if (this.f21994s != EnumC5572b.RIGHT.ordinal()) {
                imageView.setPadding(6, 0, 6, 0);
            } else if (i == this.f21978c.size() - 1) {
                imageView.setPadding(6, 0, (this.f21984i ? this.f21993r + this.f21990o : this.f21990o) + 6, 0);
            } else {
                imageView.setPadding(6, 0, 6, 0);
            }
            if (i == this.f21980e % this.f21978c.size()) {
                imageView.setImageResource(this.f21988m[1]);
            } else {
                imageView.setImageResource(this.f21988m[0]);
            }
            this.f21987l.add(imageView);
            this.f21986k.addView(imageView);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f21985j) {
            return super.dispatchTouchEvent(motionEvent);
        }
        switch (motionEvent.getAction()) {
            case 0:
            case 2:
            case 3:
            case 4:
                int left = this.f21976a.getLeft();
                float rawX = motionEvent.getRawX();
                if (rawX >= left && rawX < m4539a(getContext()) - left) {
                    m4533b();
                    break;
                }
                break;
            case 1:
                m4542a();
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: a */
    public static int m4539a(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: a */
    public void m4542a() {
        if (this.f21977b != null && this.f21985j) {
            m4533b();
            this.f21979d = true;
            this.f21981f.postDelayed(this.f21998w, this.f21982g);
        }
    }

    /* renamed from: b */
    public void m4533b() {
        this.f21979d = false;
        this.f21981f.removeCallbacks(this.f21998w);
    }

    public void setCanLoop(boolean z) {
        this.f21985j = z;
        if (!z) {
            m4533b();
        }
    }

    public void setDelayedTime(int i) {
        this.f21982g = i;
    }

    public void setBannerPageClickListener(AbstractC5571a aVar) {
        this.f21996u = aVar;
        C5573c cVar = this.f21977b;
        if (cVar != null) {
            cVar.m4513a(this.f21996u);
        }
    }

    public void setIndicatorVisible(boolean z) {
        if (z) {
            this.f21986k.setVisibility(0);
        } else {
            this.f21986k.setVisibility(8);
        }
    }

    public ViewPager getViewPager() {
        return this.f21976a;
    }

    /* renamed from: a */
    public void m4540a(int i, int i2) {
        int[] iArr = this.f21988m;
        iArr[0] = i;
        iArr[1] = i2;
    }

    /* renamed from: a */
    public void m4534a(List<T> list, MZHolderCreator bVar) {
        if (list != null && bVar != null) {
            this.f21978c = list;
            m4533b();
            if (list.size() < 3) {
                this.f21984i = false;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f21976a.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.f21976a.setLayoutParams(marginLayoutParams);
                setClipChildren(true);
                this.f21976a.setClipChildren(true);
            }
            m4529d();
            m4523g();
            this.f21977b = new C5573c(list, bVar, this.f21985j);
            this.f21977b.m4514a(this.f21976a);
            this.f21977b.m4513a(this.f21996u);
            this.f21976a.clearOnPageChangeListeners();
            this.f21976a.addOnPageChangeListener(new ViewPager.AbstractC0467f() { // from class: com.wasai.apk.banner.MZBannerView.2
                @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
                public void onPageScrolled(int i, float f, int i2) {
                    int size = i % MZBannerView.this.f21987l.size();
                    if (MZBannerView.this.f21995t != null) {
                        MZBannerView.this.f21995t.onPageScrolled(size, f, i2);
                    }
                }

                @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
                public void onPageSelected(int i) {
                    MZBannerView.this.f21980e = i;
                    int size = MZBannerView.this.f21980e % MZBannerView.this.f21987l.size();
                    for (int i2 = 0; i2 < MZBannerView.this.f21978c.size(); i2++) {
                        if (i2 == size) {
                            ((ImageView) MZBannerView.this.f21987l.get(i2)).setImageResource(MZBannerView.this.f21988m[1]);
                        } else {
                            ((ImageView) MZBannerView.this.f21987l.get(i2)).setImageResource(MZBannerView.this.f21988m[0]);
                        }
                    }
                    if (MZBannerView.this.f21995t != null) {
                        MZBannerView.this.f21995t.onPageSelected(size);
                    }
                }

                @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
                public void onPageScrollStateChanged(int i) {
                    switch (i) {
                        case 1:
                            MZBannerView.this.f21979d = false;
                            break;
                        case 2:
                            MZBannerView.this.f21979d = true;
                            break;
                    }
                    if (MZBannerView.this.f21995t != null) {
                        MZBannerView.this.f21995t.onPageScrollStateChanged(i);
                    }
                }
            });
        }
    }

    public void setIndicatorAlign(EnumC5572b bVar) {
        this.f21994s = bVar.ordinal();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f21986k.getLayoutParams();
        if (bVar == EnumC5572b.LEFT) {
            layoutParams.addRule(9);
        } else if (bVar == EnumC5572b.RIGHT) {
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(14);
        }
        layoutParams.setMargins(0, this.f21991p, 0, this.f21992q);
        this.f21986k.setLayoutParams(layoutParams);
    }

    public LinearLayout getIndicatorContainer() {
        return this.f21986k;
    }

    public void setDuration(int i) {
        this.f21983h.m4509a(i);
    }

    public void setUseDefaultDuration(boolean z) {
        this.f21983h.m4508a(z);
    }

    public int getDuration() {
        return this.f21983h.m4510a();
    }

    /* renamed from: com.wasai.apk.banner.MZBannerView$c */
    /* loaded from: classes2.dex */
    public static class C5573c<T> extends PagerAdapter {

        /* renamed from: a */
        private List<T> f22005a;

        /* renamed from: b */
        private MZHolderCreator f22006b;

        /* renamed from: c */
        private ViewPager f22007c;

        /* renamed from: d */
        private boolean f22008d;

        /* renamed from: e */
        private AbstractC5571a f22009e;

        /* renamed from: f */
        private final int f22010f = 500;

        @Override // android.support.p025v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public C5573c(List<T> list, MZHolderCreator bVar, boolean z) {
            if (this.f22005a == null) {
                this.f22005a = new ArrayList();
            }
            for (T t : list) {
                this.f22005a.add(t);
            }
            this.f22006b = bVar;
            this.f22008d = z;
        }

        /* renamed from: a */
        public void m4513a(AbstractC5571a aVar) {
            this.f22009e = aVar;
        }

        /* renamed from: a */
        public void m4514a(ViewPager viewPager) {
            this.f22007c = viewPager;
            this.f22007c.setAdapter(this);
            this.f22007c.getAdapter().notifyDataSetChanged();
            this.f22007c.setCurrentItem(this.f22008d ? m4517a() : 0);
        }

        /* renamed from: a */
        private int m4517a() {
            if (m4511b() == 0) {
                return 0;
            }
            int b = (m4511b() * 500) / 2;
            if (b % m4511b() == 0) {
                return b;
            }
            while (b % m4511b() != 0) {
                b++;
            }
            return b;
        }

        @Override // android.support.p025v4.view.PagerAdapter
        public int getCount() {
            return this.f22008d ? m4511b() * 500 : m4511b();
        }

        @Override // android.support.p025v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View a = m4515a(i, viewGroup);
            viewGroup.addView(a);
            return a;
        }

        @Override // android.support.p025v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // android.support.p025v4.view.PagerAdapter
        public void finishUpdate(ViewGroup viewGroup) {
            if (this.f22008d && this.f22007c.getCurrentItem() == getCount() - 1) {
                m4516a(0);
            }
        }

        /* renamed from: a */
        private void m4516a(int i) {
            try {
                this.f22007c.setCurrentItem(i, false);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }

        /* renamed from: b */
        private int m4511b() {
            List<T> list = this.f22005a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: a */
        private View m4515a(int i, ViewGroup viewGroup) {
            final int b = i % m4511b();
            MZViewHolder a = this.f22006b.mo4085a();
            if (a != null) {
                View a2 = a.mo4082a(viewGroup.getContext());
                List<T> list = this.f22005a;
                if (list != null && list.size() > 0) {
                    a.mo4080a(viewGroup.getContext(), b, this.f22005a.get(b));
                }
                a2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.banner.MZBannerView.c.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (C5573c.this.f22009e != null) {
                            C5573c.this.f22009e.mo4086a(view, b);
                        }
                    }
                });
                return a2;
            }
            throw new RuntimeException("can not return a null holder");
        }
    }

    /* renamed from: com.wasai.apk.banner.MZBannerView$d */
    /* loaded from: classes2.dex */
    public static class C5575d extends Scroller {

        /* renamed from: a */
        private int f22013a = GLMapStaticValue.ANIMATION_MOVE_TIME;

        /* renamed from: b */
        private boolean f22014b = false;

        C5575d(Context context) {
            super(context);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, this.f22013a);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            if (!this.f22014b) {
                i5 = this.f22013a;
            }
            super.startScroll(i, i2, i3, i4, i5);
        }

        /* renamed from: a */
        void m4508a(boolean z) {
            this.f22014b = z;
        }

        /* renamed from: a */
        void m4509a(int i) {
            this.f22013a = i;
        }

        /* renamed from: a */
        int m4510a() {
            return this.f22013a;
        }
    }

    /* renamed from: a */
    public static int m4541a(int i) {
        return (int) TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }
}
