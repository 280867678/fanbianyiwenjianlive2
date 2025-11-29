package com.slzhibo.library.p018ui.view.widget.bgabanner;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p001v4.view.PagerAdapter;
import android.support.p001v4.view.ViewPager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.p018ui.view.custom.HdLotteryWindowView;
import com.slzhibo.library.p018ui.view.widget.QMNoticeWindow;
import com.slzhibo.library.p018ui.view.widget.bgabanner.BGAViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils */
/* loaded from: classes2.dex */
public class TopBannerUtils implements BGAViewPager.AbstractC2874a, ViewPager.OnPageChangeListener {

    /* renamed from: b */
    public Context f8379b;

    /* renamed from: c */
    public BGAViewPager f8380c;

    /* renamed from: d */
    public HdLotteryWindowView f8381d;

    /* renamed from: e */
    public QMNoticeWindow f8382e;

    /* renamed from: f */
    public List<View> f8383f = new ArrayList();

    /* renamed from: g */
    public int f8384g = 5000;

    /* renamed from: h */
    public RunnableC2877c f8385h;

    /* renamed from: i */
    public int f8386i;

    /* renamed from: j */
    public float f8387j;

    /* renamed from: k */
    public AbstractC2878d f8388k;

    /* renamed from: l */
    public QMInteractTaskEntity f8389l;

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2875a implements View.OnClickListener {
        public View$OnClickListenerC2875a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TopBannerUtils.this.f8388k != null) {
                TopBannerUtils.this.f8388k.onClick(view);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2876b implements View.OnClickListener {
        public View$OnClickListenerC2876b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TopBannerUtils.this.f8388k != null) {
                TopBannerUtils.this.f8388k.onClick(view);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils$c */
    /* loaded from: classes2.dex */
    public static class RunnableC2877c implements Runnable {

        /* renamed from: b */
        public final WeakReference<TopBannerUtils> f8392b;

        public /* synthetic */ RunnableC2877c(TopBannerUtils topBannerUtils, View$OnClickListenerC2875a aVar) {
            this(topBannerUtils);
        }

        @Override // java.lang.Runnable
        public void run() {
            TopBannerUtils topBannerUtils = this.f8392b.get();
            if (topBannerUtils != null) {
                topBannerUtils.m14172l();
                topBannerUtils.m14170n();
            }
        }

        public RunnableC2877c(TopBannerUtils topBannerUtils) {
            this.f8392b = new WeakReference<>(topBannerUtils);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils$d */
    /* loaded from: classes2.dex */
    public interface AbstractC2878d {
        /* renamed from: a */
        void mo14168a(View view);

        void onClick(View view);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils$e */
    /* loaded from: classes2.dex */
    public static class C2879e extends PagerAdapter {

        /* renamed from: a */
        public List<View> f8393a;

        public C2879e(List<View> list) {
            this.f8393a = list;
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public int getCount() {
            if (this.f8393a.size() > 1) {
                return Integer.MAX_VALUE;
            }
            return this.f8393a.size();
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }

        @Override // android.support.p001v4.view.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            View view = this.f8393a.get(i % this.f8393a.size());
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view == obj;
        }
    }

    public TopBannerUtils(BGAViewPager bGAViewPager, Context context) {
        this.f8379b = context;
        this.f8380c = bGAViewPager;
        m14179e();
    }

    /* renamed from: d */
    public void m14180d() {
        QMNoticeWindow qMNoticeWindow = this.f8382e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.m14336a();
        }
    }

    /* renamed from: e */
    public final void m14179e() {
        this.f8380c.setPageChangeDuration(800);
        this.f8380c.addOnPageChangeListener(this);
        this.f8380c.setAutoPlayDelegate(this);
        this.f8380c.setAdapter(new C2879e(this.f8383f));
        this.f8385h = new RunnableC2877c(this, null);
    }

    /* renamed from: f */
    public boolean m14178f() {
        List<View> list = this.f8383f;
        return list == null || list.isEmpty();
    }

    /* renamed from: g */
    public void m14177g() {
        HdLotteryWindowView hdLotteryWindowView = this.f8381d;
        if (hdLotteryWindowView != null) {
            this.f8383f.remove(hdLotteryWindowView);
            this.f8381d = null;
            this.f8380c.setAdapter(new C2879e(this.f8383f));
            m14192a();
        }
    }

    /* renamed from: h */
    public void m14176h() {
        HdLotteryWindowView hdLotteryWindowView = this.f8381d;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.m16509c();
        }
    }

    /* renamed from: i */
    public void m14175i() {
        m14169o();
        this.f8383f.clear();
        this.f8380c.setAdapter(null);
        HdLotteryWindowView hdLotteryWindowView = this.f8381d;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.m16507d();
            this.f8381d = null;
        }
        QMNoticeWindow qMNoticeWindow = this.f8382e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.m14332c();
            this.f8389l = null;
            this.f8382e = null;
        }
    }

    /* renamed from: j */
    public void m14174j() {
        HdLotteryWindowView hdLotteryWindowView = this.f8381d;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.m16507d();
            this.f8383f.remove(this.f8381d);
            this.f8381d = null;
            this.f8380c.setAdapter(new C2879e(this.f8383f));
            m14192a();
        }
    }

    /* renamed from: k */
    public void m14173k() {
        QMNoticeWindow qMNoticeWindow = this.f8382e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.m14332c();
            this.f8383f.remove(this.f8382e);
            this.f8382e = null;
            this.f8389l = null;
            this.f8380c.setAdapter(new C2879e(this.f8383f));
            m14192a();
        }
    }

    /* renamed from: l */
    public final void m14172l() {
        BGAViewPager bGAViewPager = this.f8380c;
        bGAViewPager.setCurrentItem(bGAViewPager.getCurrentItem() + 1);
    }

    /* renamed from: m */
    public void m14171m() {
        QMNoticeWindow qMNoticeWindow = this.f8382e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.m14331d();
        }
    }

    /* renamed from: n */
    public final void m14170n() {
        m14169o();
        if (this.f8383f.size() > 1) {
            this.f8380c.postDelayed(this.f8385h, this.f8384g);
        }
    }

    /* renamed from: o */
    public final void m14169o() {
        RunnableC2877c cVar = this.f8385h;
        if (cVar != null) {
            this.f8380c.removeCallbacks(cVar);
        }
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        this.f8386i = i;
        this.f8387j = f;
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
    }

    /* renamed from: a */
    public void m14187a(AbstractC2878d dVar) {
        this.f8388k = dVar;
    }

    /* renamed from: b */
    public QMInteractTaskEntity m14184b() {
        return this.f8389l;
    }

    /* renamed from: c */
    public boolean m14182c() {
        QMNoticeWindow qMNoticeWindow = this.f8382e;
        return qMNoticeWindow != null && this.f8383f.contains(qMNoticeWindow);
    }

    /* renamed from: a */
    public void m14185a(boolean z, String str, long j) {
        HdLotteryWindowView hdLotteryWindowView = this.f8381d;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.m16512a(z, j);
            return;
        }
        this.f8381d = new HdLotteryWindowView(this.f8379b);
        this.f8381d.setOnHdLotteryCallback(this.f8388k);
        this.f8381d.m16512a(z, j);
        this.f8381d.setOnClickListener(new View$OnClickListenerC2875a());
        this.f8383f.add(this.f8381d);
        this.f8380c.setAdapter(new C2879e(this.f8383f));
        m14192a();
    }

    /* renamed from: a */
    public final void m14192a() {
        if (this.f8383f.size() > 1) {
            m14170n();
            this.f8380c.setCurrentItem(this.f8383f.size() - 1);
        } else if (this.f8383f.size() == 0) {
            m14169o();
        } else {
            m14169o();
            this.f8380c.setCurrentItem(0);
        }
    }

    /* renamed from: a */
    public void m14188a(QMInteractTaskEntity qMInteractTaskEntity) {
        this.f8389l = qMInteractTaskEntity;
        QMNoticeWindow qMNoticeWindow = this.f8382e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.m14334a(this.f8389l);
            return;
        }
        this.f8382e = new QMNoticeWindow(this.f8379b);
        this.f8382e.m14334a(this.f8389l);
        this.f8382e.setOnClickListener(new View$OnClickListenerC2876b());
        this.f8383f.add(this.f8382e);
        this.f8380c.setAdapter(new C2879e(this.f8383f));
        m14192a();
    }

    /* renamed from: a */
    public void m14190a(int i) {
        QMNoticeWindow qMNoticeWindow = this.f8382e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.setProgressValue(i);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.BGAViewPager.AbstractC2874a
    /* renamed from: a */
    public void mo14191a(float f) {
        BGAViewPager bGAViewPager = this.f8380c;
        if (bGAViewPager == null) {
            return;
        }
        if (this.f8386i < bGAViewPager.getCurrentItem()) {
            if (f > 400.0f || (this.f8387j < 0.7f && f > -400.0f)) {
                this.f8380c.setBannerCurrentItemInternal(this.f8386i, true);
            } else {
                this.f8380c.setBannerCurrentItemInternal(this.f8386i + 1, true);
            }
        } else if (this.f8386i != this.f8380c.getCurrentItem()) {
            this.f8380c.setBannerCurrentItemInternal(this.f8386i, true);
        } else if (f < -400.0f || (this.f8387j > 0.3f && f < 400.0f)) {
            this.f8380c.setBannerCurrentItemInternal(this.f8386i + 1, true);
        } else {
            this.f8380c.setBannerCurrentItemInternal(this.f8386i, true);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.BGAViewPager.AbstractC2874a
    /* renamed from: a */
    public void mo14189a(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            m14170n();
        } else {
            m14169o();
        }
    }
}
