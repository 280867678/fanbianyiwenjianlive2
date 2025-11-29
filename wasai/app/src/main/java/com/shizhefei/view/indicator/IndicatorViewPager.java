package com.shizhefei.view.indicator;

import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentManager;
import android.support.p025v4.view.PagerAdapter;
import android.support.p025v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import com.shizhefei.view.indicator.Indicator;
import com.shizhefei.view.indicator.p399a.ScrollBar;
import com.shizhefei.view.viewpager.SViewPager;

/* renamed from: com.shizhefei.view.indicator.c */
/* loaded from: classes.dex */
public class IndicatorViewPager {

    /* renamed from: a */
    protected Indicator f17887a;

    /* renamed from: b */
    protected ViewPager f17888b;

    /* renamed from: c */
    protected AbstractC3815d f17889c;

    /* renamed from: d */
    private AbstractC3813b f17890d;

    /* renamed from: e */
    private boolean f17891e;

    /* compiled from: IndicatorViewPager.java */
    /* renamed from: com.shizhefei.view.indicator.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC3813b {
        Indicator.AbstractC3804b getIndicatorAdapter();

        PagerAdapter getPagerAdapter();
    }

    /* compiled from: IndicatorViewPager.java */
    /* renamed from: com.shizhefei.view.indicator.c$d */
    /* loaded from: classes.dex */
    public interface AbstractC3815d {
        /* renamed from: a */
        void m6413a(int i, int i2);
    }

    public IndicatorViewPager(Indicator bVar, ViewPager viewPager) {
        this(bVar, viewPager, true);
    }

    public IndicatorViewPager(Indicator bVar, ViewPager viewPager, boolean z) {
        this.f17891e = true;
        this.f17887a = bVar;
        this.f17888b = viewPager;
        bVar.setItemClickable(z);
        m6423a();
        m6418b();
    }

    /* renamed from: a */
    protected void m6423a() {
        this.f17887a.setOnItemSelectListener(new Indicator.AbstractC3806d() { // from class: com.shizhefei.view.indicator.c.1
            @Override // com.shizhefei.view.indicator.Indicator.AbstractC3806d
            /* renamed from: a */
            public void mo6417a(View view, int i, int i2) {
                if (IndicatorViewPager.this.f17888b instanceof SViewPager) {
                    IndicatorViewPager.this.f17888b.setCurrentItem(i, ((SViewPager) IndicatorViewPager.this.f17888b).m6412a());
                } else {
                    IndicatorViewPager.this.f17888b.setCurrentItem(i, IndicatorViewPager.this.f17891e);
                }
            }
        });
    }

    /* renamed from: b */
    protected void m6418b() {
        this.f17888b.addOnPageChangeListener(new ViewPager.AbstractC0467f() { // from class: com.shizhefei.view.indicator.c.2
            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageSelected(int i) {
                IndicatorViewPager.this.f17887a.mo6431a(i, true);
                if (IndicatorViewPager.this.f17889c != null) {
                    IndicatorViewPager.this.f17889c.m6413a(IndicatorViewPager.this.f17887a.getPreSelectItem(), i);
                }
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrolled(int i, float f, int i2) {
                IndicatorViewPager.this.f17887a.mo6432a(i, f, i2);
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrollStateChanged(int i) {
                IndicatorViewPager.this.f17887a.mo6433a(i);
            }
        });
    }

    /* renamed from: a */
    public void m6420a(AbstractC3813b bVar) {
        this.f17890d = bVar;
        this.f17888b.setAdapter(bVar.getPagerAdapter());
        this.f17887a.setAdapter(bVar.getIndicatorAdapter());
    }

    /* renamed from: a */
    public void m6421a(ScrollBar bVar) {
        this.f17887a.setScrollBar(bVar);
    }

    /* renamed from: a */
    public void m6422a(int i) {
        this.f17888b.setOffscreenPageLimit(i);
    }

    /* compiled from: IndicatorViewPager.java */
    /* renamed from: com.shizhefei.view.indicator.c$c */
    /* loaded from: classes.dex */
    static abstract class AbstractC3814c implements AbstractC3813b {
        abstract int getCount();

        abstract int getRealPosition(int i);

        abstract void setLoop(boolean z);

        AbstractC3814c() {
        }
    }

    /* compiled from: IndicatorViewPager.java */
    /* renamed from: com.shizhefei.view.indicator.c$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3810a extends AbstractC3814c {
        private Indicator.AbstractC3804b indicatorAdapter = new Indicator.AbstractC3804b() { // from class: com.shizhefei.view.indicator.c.a.2
            @Override // com.shizhefei.view.indicator.Indicator.AbstractC3804b
            /* renamed from: a */
            public View mo6414a(int i, View view, ViewGroup viewGroup) {
                return AbstractC3810a.this.getViewForTab(i, view, viewGroup);
            }

            @Override // com.shizhefei.view.indicator.Indicator.AbstractC3804b
            /* renamed from: a */
            public int mo6415a() {
                return AbstractC3810a.this.getCount();
            }
        };
        private boolean loop;
        private FragmentListPageAdapter pagerAdapter;

        public abstract int getCount();

        public abstract Fragment getFragmentForPage(int i);

        public int getItemPosition(Object obj) {
            return -1;
        }

        public float getPageRatio(int i) {
            return 1.0f;
        }

        public abstract View getViewForTab(int i, View view, ViewGroup viewGroup);

        @Override // com.shizhefei.view.indicator.IndicatorViewPager.AbstractC3814c
        int getRealPosition(int i) {
            return i % getCount();
        }

        @Override // com.shizhefei.view.indicator.IndicatorViewPager.AbstractC3814c
        void setLoop(boolean z) {
            this.loop = z;
            this.indicatorAdapter.m6427a(z);
        }

        public AbstractC3810a(FragmentManager jVar) {
            this.pagerAdapter = new FragmentListPageAdapter(jVar) { // from class: com.shizhefei.view.indicator.c.a.1
                @Override // android.support.p025v4.view.PagerAdapter
                public int getCount() {
                    if (AbstractC3810a.this.getCount() == 0) {
                        return 0;
                    }
                    if (AbstractC3810a.this.loop) {
                        return 2147483547;
                    }
                    return AbstractC3810a.this.getCount();
                }

                @Override // com.shizhefei.view.indicator.FragmentListPageAdapter
                /* renamed from: a */
                public Fragment mo6416a(int i) {
                    AbstractC3810a aVar = AbstractC3810a.this;
                    return aVar.getFragmentForPage(aVar.getRealPosition(i));
                }

                @Override // android.support.p025v4.view.PagerAdapter
                public float getPageWidth(int i) {
                    AbstractC3810a aVar = AbstractC3810a.this;
                    return aVar.getPageRatio(aVar.getRealPosition(i));
                }

                @Override // android.support.p025v4.view.PagerAdapter
                public int getItemPosition(Object obj) {
                    return AbstractC3810a.this.getItemPosition(obj);
                }
            };
        }

        public Fragment getExitFragment(int i) {
            return this.pagerAdapter.m6439b(i);
        }

        public Fragment getCurrentFragment() {
            return this.pagerAdapter.m6440a();
        }

        public void notifyDataSetChanged() {
            this.indicatorAdapter.m6426b();
            this.pagerAdapter.notifyDataSetChanged();
        }

        @Override // com.shizhefei.view.indicator.IndicatorViewPager.AbstractC3813b
        public PagerAdapter getPagerAdapter() {
            return this.pagerAdapter;
        }

        @Override // com.shizhefei.view.indicator.IndicatorViewPager.AbstractC3813b
        public Indicator.AbstractC3804b getIndicatorAdapter() {
            return this.indicatorAdapter;
        }
    }
}
