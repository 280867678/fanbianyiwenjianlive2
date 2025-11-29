package com.one.cucumber.main;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentStatePagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.tablayout.p170a.AbstractC5152b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.CloseSmallVideoPlayingEvent;
import com.one.cucumber.entity.event.IsAttentionPageEvent;
import com.one.cucumber.entity.event.RefreshAttentionRedPointEvent;
import com.one.cucumber.entity.event.RefreshUploadVideoDataEvent;
import com.one.cucumber.entity.event.RefreshVideoList;
import com.one.cucumber.entity.main.ChannelBean;
import com.one.cucumber.entity.main.RedPointBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.main.channel.ChannelActivity;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p276a.AbstractC8623b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p286f.C8964d;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.p292ui.video.SmallVideoActivity;
import com.one.cucumber.p292ui.video.UploadVideoFragment;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.zhihu.matisse.internal.p455a.C17393g;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class HomeFragment extends BaseFragment implements AbstractC8623b {

    /* renamed from: b */
    private static final int f30351b = 2;

    /* renamed from: a */
    public ViewPager f30352a;

    /* renamed from: c */
    private SlidingTabLayout f30353c;

    /* renamed from: e */
    private ArrayList<String> f30355e;

    /* renamed from: f */
    private List<ChannelBean> f30356f;

    /* renamed from: g */
    private C9163a f30357g;

    /* renamed from: h */
    private AbsFeatureFragment f30358h;

    /* renamed from: i */
    private View f30359i;

    /* renamed from: k */
    private ArrayList<String> f30361k;

    /* renamed from: l */
    private boolean f30362l;

    /* renamed from: m */
    private Gloading.Holder f30363m;

    /* renamed from: n */
    private ChannelBean f30364n;

    /* renamed from: o */
    private long f30365o;

    /* renamed from: p */
    private ImageView f30366p;

    /* renamed from: q */
    private LinearLayout f30367q;

    /* renamed from: r */
    private float f30368r;

    /* renamed from: s */
    private float f30369s;

    /* renamed from: t */
    private Fragment f30370t;

    /* renamed from: d */
    private ArrayList<Fragment> f30354d = new ArrayList<>();

    /* renamed from: j */
    private int f30360j = 1;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_home;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_classify, C8607R.C8610id.tv_upload, C8607R.C8610id.tv_filter, C8607R.C8610id.rl_top_search);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30359i = findViewById(C8607R.C8610id.fake_status_bar);
        this.f30353c = (SlidingTabLayout) findViewById(C8607R.C8610id.st_main_tab);
        this.f30352a = (ViewPager) findViewById(C8607R.C8610id.vp_content);
        this.f30366p = (ImageView) findViewById(C8607R.C8610id.tv_filter);
        this.f30367q = (LinearLayout) findViewById(C8607R.C8610id.ll_top);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.iv_classify) {
            C8932e.m41311a("首页", C9025c.C9089w.C9099j.f30057a, C9025c.C9089w.C9099j.f30059c);
            ChannelActivity.m40719a(getContext(), this.f30361k);
        } else if (id == C8607R.C8610id.rl_top_search) {
            C8967c.m41225a(C8987b.C8990b.C8991a.f29662b);
            C8932e.m41311a("首页", C9025c.C9089w.C9099j.f30057a, C9025c.C9089w.C9099j.f30063g);
            SearchActivity.m38174a(getActivity());
        } else if (id == C8607R.C8610id.tv_upload) {
            C8932e.m41311a("首页", C9025c.C9089w.C9099j.f30057a, C9025c.C9089w.C9099j.f30064h, C9025c.C9089w.C9099j.f30065i);
            C8967c.m41225a(C8987b.C8990b.C8991a.f29661a);
            C10680c.m36343a((Activity) getActivity(), (Fragment) this);
        } else if (id == C8607R.C8610id.tv_filter) {
            Bundle bundle = new Bundle();
            bundle.putInt("moduleId", this.f30364n.getId());
            bundle.putString("title", this.f30364n.getName());
            Intent intent = this.f30364n.getShowType() == 2 ? new Intent(this.mContext, SmallVideoActivity.class) : new Intent(this.mContext, TabClassifyActivity.class);
            intent.putExtras(bundle);
            this.mContext.startActivity(intent);
            C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30028b, "全部");
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(getContext(), intent, i, i2);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f30368r = C17393g.m18450d(this.mContext, getResources().getDimension(C8607R.dimen.sp_14));
        this.f30369s = C17393g.m18450d(this.mContext, getResources().getDimension(C8607R.dimen.sp_18));
    }

    /* renamed from: a */
    private void m41018a(String str, Fragment fragment) {
        m41017a(str, fragment, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m41005f() {
        m41018a(getString(C8607R.string.attention), new UploadVideoFragment());
        this.f30358h = new FeatureFragment();
        this.f30370t = this.f30358h;
        m41018a(getString(C8607R.string.feature), this.f30358h);
    }

    /* renamed from: a */
    private void m41017a(String str, Fragment fragment, boolean z) {
        if (z) {
            if (this.f30361k == null) {
                this.f30361k = new ArrayList<>();
            }
            if (!this.f30361k.contains(str)) {
                this.f30361k.add(str);
                this.f30355e.add(str);
                this.f30354d.add(fragment);
            }
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onViewStateRestored(@AbstractC0209ag Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            this.f30360j = bundle.getInt("currentPosition", 1);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onSaveInstanceState(@AbstractC0208af Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("currentPosition", this.f30360j);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: a */
    private void m41029a(Context context) {
        int statusBarHeight = CommonUtil.getStatusBarHeight(context);
        C10624ag.m36658b("setFakeStatusBarHeight statusBarHeight = " + statusBarHeight);
        ViewGroup.LayoutParams layoutParams = this.f30359i.getLayoutParams();
        layoutParams.height = statusBarHeight;
        this.f30359i.setLayoutParams(layoutParams);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m41029a(getActivity());
        this.f30356f = new ArrayList();
        this.f30362l = C10633an.m36595a().m36568e("manualMode");
        this.f30363m = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.main.-$$Lambda$AHbY-6A2zn3TaA4AFT_8mPLq350
            @Override // java.lang.Runnable
            public final void run() {
                HomeFragment.this.m41013b();
            }
        });
        this.f30361k = new ArrayList<>();
        this.f30355e = new ArrayList<>();
        this.f30354d = new ArrayList<>();
        m41013b();
        C8961a.m41243a().m41238c(C8964d.f29583a);
        return this.f30363m.getWrapper();
    }

    public void onEventMainThread(C9236c cVar) {
        if (System.currentTimeMillis() - this.f30365o < 1000) {
            this.f30365o = System.currentTimeMillis();
            return;
        }
        this.f30365o = System.currentTimeMillis();
        m41015a(cVar.f30691a.subList(this.f30361k.size(), cVar.f30691a.size()));
    }

    public void onEventMainThread(C9235b bVar) {
        ChannelBean channelBean = bVar.f30690e;
        if (channelBean != null) {
            if (bVar.f30688c == 1001 || channelBean.getId() < 0) {
                this.f30353c.setCurrentTab(-(channelBean.getId() + 1));
            } else if (m41030a(channelBean.getId(), channelBean.getChannelType(), channelBean.getParentModule()) == 0) {
                Bundle bundle = new Bundle();
                bundle.putInt("moduleId", channelBean.getParentModule());
                bundle.putInt("classifyId", channelBean.getId());
                bundle.putString("title", channelBean.getName());
                Intent intent = new Intent(this.mContext, TabClassifyActivity.class);
                intent.putExtras(bundle);
                this.mContext.startActivity(intent);
            } else {
                this.f30353c.setCurrentTab(m41030a(channelBean.getId(), channelBean.getChannelType(), channelBean.getParentModule()));
            }
        } else if (bVar.f30688c == 1002) {
            this.f30353c.setCurrentTab(bVar.f30689d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41015a(List<ChannelBean> list) {
        this.f30356f = list;
        this.f30355e.clear();
        this.f30354d.clear();
        this.f30361k.clear();
        this.f30352a.setAdapter(null);
        m41011c();
    }

    /* renamed from: com.one.cucumber.main.HomeFragment$a */
    /* loaded from: classes4.dex */
    private class C9163a extends FragmentStatePagerAdapter {
        public C9163a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return HomeFragment.this.f30354d.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return (CharSequence) HomeFragment.this.f30355e.get(i);
        }

        @Override // android.support.p019v4.app.FragmentStatePagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) HomeFragment.this.f30354d.get(i);
        }
    }

    /* renamed from: a */
    private int m41030a(int i, int i2, int i3) {
        for (int i4 = 0; i4 < this.f30356f.size(); i4++) {
            if (this.f30356f.get(i4).getId() == i && this.f30356f.get(i4).getChannelType() == i2 && this.f30356f.get(i4).getParentModule() == i3) {
                return i4;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public void m41013b() {
        this.f30363m.showLoading();
        C8940b.m41306a(this.f30362l ? C8915i.f29216bf : C8915i.f29217bg, ChannelBean.class).m41254a(4).m41253a(new RequestCallback<ChannelBean>() { // from class: com.one.cucumber.main.HomeFragment.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ChannelBean> baseModel2, boolean z) {
                HomeFragment.this.f30363m.showLoadSuccess();
                if (z) {
                    HomeFragment.this.m41015a(baseModel2.dataList);
                } else if (HomeFragment.this.f30354d.size() <= 0) {
                    HomeFragment.this.m41015a(baseModel2.dataList);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                HomeFragment.this.f30363m.showLoadFailed();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                HomeFragment.this.hideWaitingDialog();
            }
        });
    }

    /* renamed from: c */
    public void m41011c() {
        this.f30352a.postDelayed(new Runnable() { // from class: com.one.cucumber.main.HomeFragment.2
            @Override // java.lang.Runnable
            public void run() {
                HomeFragment.this.f30363m.showLoadSuccess();
                HomeFragment.this.m41005f();
                for (int i = 0; i < HomeFragment.this.f30361k.size(); i++) {
                    ChannelBean channelBean = new ChannelBean();
                    channelBean.setName((String) HomeFragment.this.f30361k.get(i));
                    HomeFragment.this.f30356f.add(0, channelBean);
                }
                for (int size = HomeFragment.this.f30361k.size(); size < HomeFragment.this.f30356f.size(); size++) {
                    ChannelBean channelBean2 = (ChannelBean) HomeFragment.this.f30356f.get(size);
                    if (channelBean2 != null) {
                        HomeFragment.this.f30355e.add(channelBean2.getName());
                        if (channelBean2.getChannelType() == 1) {
                            HomeFragment.this.f30354d.add(TabChannelFragment.m40879a(channelBean2.getId(), (String) HomeFragment.this.f30355e.get(size), channelBean2.getShowType()));
                        } else if (channelBean2.getChannelType() == 2) {
                            HomeFragment.this.f30354d.add(TabClassifyFragment.m40851a(channelBean2.getId()));
                        }
                    }
                }
                HomeFragment homeFragment = HomeFragment.this;
                homeFragment.f30357g = new C9163a(homeFragment.getChildFragmentManager());
                HomeFragment.this.f30352a.setAdapter(HomeFragment.this.f30357g);
                HomeFragment.this.f30352a.setOffscreenPageLimit(HomeFragment.this.f30357g.getCount());
                HomeFragment.this.f30353c.setViewPager(HomeFragment.this.f30352a);
                for (int size2 = HomeFragment.this.f30361k.size(); size2 < HomeFragment.this.f30356f.size(); size2++) {
                    if (((ChannelBean) HomeFragment.this.f30356f.get(size2)).isHot() == 1) {
                        HomeFragment.this.f30353c.m40893b(size2);
                    }
                }
                if (HomeFragment.this.f30360j > HomeFragment.this.f30356f.size() - 1) {
                    HomeFragment.this.f30360j = 1;
                } else if ((HomeFragment.this.f30364n == null && HomeFragment.this.f30360j == 0) || (HomeFragment.this.f30364n != null && !HomeFragment.this.f30364n.equals(HomeFragment.this.f30356f.get(HomeFragment.this.f30360j)))) {
                    TextView a = HomeFragment.this.f30353c.m40901a(HomeFragment.this.f30360j);
                    a.setTextColor(HomeFragment.this.getResources().getColor(C8607R.color.desc));
                    a.setTextSize(HomeFragment.this.f30368r);
                    HomeFragment.this.f30360j = 0;
                }
                HomeFragment.this.f30353c.setCurrentTab(HomeFragment.this.f30360j);
                TextView a2 = HomeFragment.this.f30353c.m40901a(HomeFragment.this.f30360j);
                a2.setTextColor(HomeFragment.this.getResources().getColor(C8607R.color.dd_theme));
                a2.setTextSize(HomeFragment.this.f30369s);
                HomeFragment homeFragment2 = HomeFragment.this;
                homeFragment2.f30364n = (ChannelBean) homeFragment2.f30356f.get(HomeFragment.this.f30360j);
                if (HomeFragment.this.f30360j == 0) {
                    C8932e.m41311a("首页", C9025c.C9089w.C9099j.f30057a, "频道", HomeFragment.this.f30364n.getName());
                }
                HomeFragment.this.f30353c.setIndicatorCornerRadius(5.0f);
                HomeFragment.this.f30353c.setOnTabSelectListener(new AbstractC5152b() { // from class: com.one.cucumber.main.HomeFragment.2.1
                    @Override // com.flyco.tablayout.p170a.AbstractC5152b
                    /* renamed from: b */
                    public void mo35516b(int i2) {
                    }

                    @Override // com.flyco.tablayout.p170a.AbstractC5152b
                    /* renamed from: a */
                    public void mo35517a(int i2) {
                        HomeFragment.this.f30353c.m40901a(HomeFragment.this.f30360j).setTextSize(HomeFragment.this.f30369s);
                        EventBus.getDefault().post(new CloseSmallVideoPlayingEvent(true));
                    }
                });
                HomeFragment.this.f30352a.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.main.HomeFragment.2.2
                    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                    public void onPageScrollStateChanged(int i2) {
                    }

                    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                    public void onPageScrolled(int i2, float f, int i3) {
                    }

                    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                    public void onPageSelected(int i2) {
                        if (HomeFragment.this.f30356f != null && i2 < HomeFragment.this.f30356f.size()) {
                            HomeFragment.this.f30353c.m40901a(i2).setTextSize(HomeFragment.this.f30369s);
                            if (HomeFragment.this.f30360j != i2) {
                                HomeFragment.this.f30353c.m40901a(HomeFragment.this.f30360j).setTextSize(HomeFragment.this.f30368r);
                            }
                            if (HomeFragment.this.f30364n.getChannelType() != 1 && ((ChannelBean) HomeFragment.this.f30356f.get(i2)).getChannelType() == 1) {
                                HomeFragment.this.m41014a(true);
                            } else if (HomeFragment.this.f30364n.getChannelType() == 1 && ((ChannelBean) HomeFragment.this.f30356f.get(i2)).getChannelType() != 1) {
                                HomeFragment.this.m41014a(false);
                            }
                            HomeFragment.this.f30360j = i2;
                            HomeFragment.this.f30364n = (ChannelBean) HomeFragment.this.f30356f.get(HomeFragment.this.f30360j);
                            HomeFragment.this.f30370t = (Fragment) HomeFragment.this.f30354d.get(HomeFragment.this.f30360j);
                            C8932e.m41311a("首页", C9025c.C9089w.C9099j.f30057a, "频道", (String) HomeFragment.this.f30355e.get(i2));
                            if (i2 == 0) {
                                EventBus.getDefault().post(new IsAttentionPageEvent(true));
                                EventBus.getDefault().post(new RefreshUploadVideoDataEvent(2));
                                HomeFragment.this.f30353c.m40887d(0);
                                return;
                            }
                            EventBus.getDefault().post(new IsAttentionPageEvent(false));
                            EventBus.getDefault().post(new RefreshVideoList(true));
                        }
                    }
                });
                UserInfoBean l = C10633an.m36595a().m36558l();
                if (l != null && l.getUserCls() == 2) {
                    HomeFragment.this.m41003g();
                }
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41014a(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f30366p.getLayoutParams();
        int right = (int) ((this.f30366p.getRight() - this.f30366p.getLeft()) + C17393g.m18456b(this.mContext, marginLayoutParams.leftMargin) + C17393g.m18456b(this.mContext, marginLayoutParams.rightMargin));
        ValueAnimator ofInt = z ? ValueAnimator.ofInt(0, right) : ValueAnimator.ofInt(right, 0);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.main.HomeFragment.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                HomeFragment homeFragment = HomeFragment.this;
                homeFragment.m41028a(homeFragment.f30367q, 0, 0, ((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                HomeFragment.this.f30367q.requestLayout();
            }
        });
        ofInt.setDuration(500L);
        ofInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41028a(View view, int i, int i2, int i3, int i4) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMargins(i, i2, i3, i4);
            view.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m41003g() {
        C8940b.m41306a(C8915i.f29210bZ, RedPointBean.class).m41253a(new RequestCallback<RedPointBean>() { // from class: com.one.cucumber.main.HomeFragment.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<RedPointBean> baseModel2, boolean z) {
                HomeFragment.this.m41016a(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41016a(ArrayList<RedPointBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            if (arrayList.get(0).getRedPointState() == 1) {
                this.f30353c.m40890c(0);
                C10633an.m36595a().m36584a(C8911g.f29029aL, 1);
                return;
            }
            this.f30353c.m40887d(0);
        }
    }

    public void onEventMainThread(RefreshUploadVideoDataEvent refreshUploadVideoDataEvent) {
        if (refreshUploadVideoDataEvent != null) {
            this.f30353c.m40887d(0);
        }
    }

    public void onEventMainThread(RefreshAttentionRedPointEvent refreshAttentionRedPointEvent) {
        if (refreshAttentionRedPointEvent != null && refreshAttentionRedPointEvent.show) {
            this.f30353c.m40890c(0);
        }
    }

    /* renamed from: d */
    public AbsFeatureFragment m41009d() {
        return this.f30358h;
    }

    @Override // com.one.cucumber.p276a.AbstractC8623b
    /* renamed from: a */
    public void mo37239a() {
        Fragment fragment = this.f30370t;
        if (fragment instanceof AbstractC8623b) {
            ((AbstractC8623b) fragment).mo37239a();
        }
    }

    /* renamed from: e */
    public void m41007e() {
        ViewPager viewPager = this.f30352a;
        if (viewPager != null) {
            viewPager.setCurrentItem(2);
            AbsFeatureFragment absFeatureFragment = this.f30358h;
            if (absFeatureFragment != null) {
                absFeatureFragment.mo40977b();
            }
        }
    }
}
