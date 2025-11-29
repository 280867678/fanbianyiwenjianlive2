package com.limit.cache.p348ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5415u;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.p341d.C5466c0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p345g.C5612g;
import com.limit.cache.p346h.C5671m;
import com.limit.cache.p348ui.fragment.home.HomeItemFragment;
import com.limit.cache.p348ui.page.main.FunctionActivity;
import com.limit.cache.p348ui.widget.DragBtnView;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import me.bakumon.library.view.BulletinView;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p082b.p083a.p084a.p086b.C1440a;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.HomeFragment */
/* loaded from: classes.dex */
public final class HomeFragment extends BaseHomeFragment implements View.OnClickListener {

    /* renamed from: d */
    private View f23637d;

    /* renamed from: e */
    private ViewPager f23638e;

    /* renamed from: f */
    private C5415u f23639f;

    /* renamed from: g */
    private SlidingTabLayout f23640g;

    /* renamed from: h */
    private List<Category> f23641h = new ArrayList();

    /* renamed from: i */
    private List<Fragment> f23642i = new ArrayList();

    /* renamed from: j */
    private final List<String> f23643j = new ArrayList();

    /* renamed from: k */
    private ImageView f23644k;

    /* renamed from: com.limit.cache.ui.fragment.HomeFragment$a */
    /* loaded from: classes.dex */
    public static final class C5725a implements ViewPager.AbstractC0835j {
        C5725a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[LOOP:0: B:4:0x000f->B:12:0x0039, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:13:0x003b A[EDGE_INSN: B:13:0x003b->B:18:0x003b ?: BREAK  , SYNTHETIC] */
        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo5000d(int i) {
            float f;
            int size = HomeFragment.this.f23643j.size() - 1;
            if (size >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    TextView textView = null;
                    SlidingTabLayout slidingTabLayout = HomeFragment.this.f23640g;
                    if (i == i2) {
                        if (slidingTabLayout != null) {
                            textView = slidingTabLayout.m13322k(i2);
                        }
                        if (textView != null) {
                            f = 16.0f;
                            textView.setTextSize(f);
                        }
                        if (i3 <= size) {
                            break;
                        }
                        i2 = i3;
                    } else {
                        if (slidingTabLayout != null) {
                            textView = slidingTabLayout.m13322k(i2);
                        }
                        if (textView != null) {
                            f = 14.0f;
                            textView.setTextSize(f);
                        }
                        if (i3 <= size) {
                        }
                    }
                }
            }
            C1498z.f6887a.m21612i("home_ob_classify", "", (String) HomeFragment.this.f23643j.get(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0014 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:6:0x001c, B:9:0x0026, B:23:0x0014, B:25:0x0005), top: B:24:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean m7492V(List<? extends Category> list, List<? extends Category> list2) {
        boolean z;
        int intValue;
        if (list != null) {
            try {
                if (list.size() == list2.size()) {
                    z = true;
                    Integer valueOf = list != null ? null : Integer.valueOf(list.size());
                    C7603l.m1982c(valueOf);
                    intValue = valueOf.intValue();
                    if (intValue > 0) {
                        int i = 0;
                        while (true) {
                            int i2 = i + 1;
                            if (list.get(i).getId() != list2.get(i).getId()) {
                                return false;
                            }
                            if (i2 >= intValue) {
                                break;
                            }
                            i = i2;
                        }
                    }
                    return z;
                }
            } catch (Exception e) {
                C1440a.m21757a(e.toString());
                return false;
            }
        }
        z = false;
        if (list != null) {
        }
        C7603l.m1982c(valueOf);
        intValue = valueOf.intValue();
        if (intValue > 0) {
        }
        return z;
    }

    /* renamed from: W */
    private final void m7491W() {
        C5612g m7596O = m7596O();
        if (m7596O != null) {
            m7596O.m7787g();
        }
        C5612g m7596O2 = m7596O();
        if (m7596O2 == null) {
            return;
        }
        m7596O2.m7785i(true);
    }

    /* renamed from: X */
    private final void m7490X() {
        C5484n.m8226i((CardView) requireView().findViewById(R.id.cv_view_win), (BulletinView) requireView().findViewById(R.id.bulletin_view), SdkVersion.MINI_VERSION);
    }

    /* renamed from: Z */
    private final void m7488Z() {
        ((DragBtnView) requireView().findViewById(R$id.tv_help_fragment_home)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.m7487a0(HomeFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public static final void m7487a0(HomeFragment homeFragment, View view) {
        C7603l.m1980e(homeFragment, "this$0");
        if (C5479l.m8256f() == null || !C5671m.m7667b()) {
            return;
        }
        Context context = homeFragment.getContext();
        ConfigEntity m8256f = C5479l.m8256f();
        C5477j.m8291v(context, m8256f == null ? null : m8256f.getPayqq());
    }

    @Override // com.limit.cache.p348ui.fragment.BaseHomeFragment
    /* renamed from: Q */
    public void mo7495Q() {
        m7490X();
        m7488Z();
        View view = this.f23637d;
        ImageView imageView = null;
        this.f23638e = view == null ? null : (ViewPager) view.findViewById(R.id.mViewPager);
        View view2 = this.f23637d;
        this.f23640g = view2 == null ? null : (SlidingTabLayout) view2.findViewById(R.id.homeTabs);
        List<String> list = this.f23643j;
        String string = getString(R.string.recommend);
        C7603l.m1981d(string, "getString(R.string.recommend)");
        list.add(string);
        AbstractC0557j childFragmentManager = getChildFragmentManager();
        C7603l.m1981d(childFragmentManager, "childFragmentManager");
        C5415u c5415u = new C5415u(childFragmentManager, this.f23642i, this.f23643j);
        this.f23639f = c5415u;
        ViewPager viewPager = this.f23638e;
        if (viewPager != null) {
            viewPager.setAdapter(c5415u);
        }
        SlidingTabLayout slidingTabLayout = this.f23640g;
        if (slidingTabLayout != null) {
            slidingTabLayout.setViewPager(this.f23638e);
        }
        ViewPager viewPager2 = this.f23638e;
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener(new C5725a());
        }
        ViewPager viewPager3 = this.f23638e;
        if (viewPager3 != null) {
            viewPager3.setCurrentItem(0);
        }
        SlidingTabLayout slidingTabLayout2 = this.f23640g;
        if (slidingTabLayout2 != null) {
            slidingTabLayout2.setCurrentTab(0);
        }
        View view3 = this.f23637d;
        if (view3 != null) {
            imageView = (ImageView) view3.findViewById(R.id.btnFunction);
        }
        this.f23644k = imageView;
        if (imageView == null) {
            return;
        }
        imageView.setOnClickListener(this);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        C5612g m7596O;
        if (!(obj instanceof C5466c0) || (m7596O = m7596O()) == null) {
            return;
        }
        m7596O.m7785i(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5 A[LOOP:0: B:24:0x0060->B:32:0x00c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7 A[EDGE_INSN: B:33:0x00c7->B:37:0x00c7 ?: BREAK  , SYNTHETIC] */
    @Override // com.limit.cache.p348ui.fragment.BaseHomeFragment, com.limit.cache.p347i.AbstractC5693c
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo7486j(List<? extends Category> list) {
        List<Fragment> list2;
        Fragment m7591a;
        C7603l.m1980e(list, "categories");
        if (m7492V(this.f23641h, list)) {
            return;
        }
        List<Category> list3 = this.f23641h;
        if (list3 != null) {
            list3.clear();
        }
        List<Category> list4 = this.f23641h;
        if (list4 != null) {
            list4.addAll(list);
        }
        TextView textView = null;
        if (this.f23643j.size() > 0) {
            List<String> list5 = this.f23643j;
            list5.subList(0, list5.size()).clear();
            List<Fragment> list6 = this.f23642i;
            if (list6 != null) {
                Integer valueOf = list6 == null ? null : Integer.valueOf(list6.size());
                C7603l.m1982c(valueOf);
                List<Fragment> subList = list6.subList(0, valueOf.intValue());
                if (subList != null) {
                    subList.clear();
                }
            }
        }
        int size = list.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (list.get(i).getType() == 2) {
                    list2 = this.f23642i;
                    if (list2 != null) {
                        m7591a = HomeItemFragment.f23977f.m7029a(list.get(i).getId());
                        list2.add(m7591a);
                    }
                    List<String> list7 = this.f23643j;
                    String title = list.get(i).getTitle();
                    C7603l.m1981d(title, "categories[i].title");
                    list7.add(title);
                    if (i2 <= size) {
                        break;
                    }
                    i = i2;
                } else {
                    list2 = this.f23642i;
                    if (list2 != null) {
                        m7591a = ClassifyFragment.f23561f.m7591a(list.get(i).getId() + "", 0);
                        list2.add(m7591a);
                    }
                    List<String> list72 = this.f23643j;
                    String title2 = list.get(i).getTitle();
                    C7603l.m1981d(title2, "categories[i].title");
                    list72.add(title2);
                    if (i2 <= size) {
                    }
                }
            }
        }
        C5415u c5415u = this.f23639f;
        if (c5415u != null) {
            c5415u.m23881l();
        }
        ViewPager viewPager = this.f23638e;
        if (viewPager != null) {
            List<Fragment> list8 = this.f23642i;
            Integer valueOf2 = list8 == null ? null : Integer.valueOf(list8.size());
            C7603l.m1982c(valueOf2);
            viewPager.setOffscreenPageLimit(valueOf2.intValue());
        }
        SlidingTabLayout slidingTabLayout = this.f23640g;
        if (slidingTabLayout != null) {
            slidingTabLayout.m13321l();
        }
        SlidingTabLayout slidingTabLayout2 = this.f23640g;
        if (slidingTabLayout2 != null) {
            slidingTabLayout2.setCurrentTab(0);
        }
        SlidingTabLayout slidingTabLayout3 = this.f23640g;
        if (slidingTabLayout3 != null) {
            textView = slidingTabLayout3.m13322k(0);
        }
        if (textView == null) {
            return;
        }
        textView.setTextSize(16.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        if (view.getId() == R.id.btnFunction) {
            startActivity(new Intent(getContext(), FunctionActivity.class));
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C8162c.m177c().m164p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
        this.f23637d = inflate;
        return inflate;
    }

    @Override // com.limit.cache.p348ui.fragment.BaseHomeFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        C8162c.m177c().m162r(this);
        this.f23642i = null;
        this.f23639f = null;
        this.f23641h = null;
        super.onDestroy();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7603l.m1980e(updateUserLocalDataEvent, "e");
        C5612g m7596O = m7596O();
        if (m7596O == null) {
            return;
        }
        m7596O.m7780n();
    }

    @Override // com.limit.cache.p348ui.fragment.BaseHomeFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.f23637d;
        m15547M(view2 == null ? null : view2.findViewById(R.id.lltTop));
        m7491W();
    }
}
