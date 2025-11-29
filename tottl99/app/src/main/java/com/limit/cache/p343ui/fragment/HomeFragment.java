package com.limit.cache.p343ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5298q;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p337d.C5379x;
import com.limit.cache.p340g.C5461e;
import com.limit.cache.p341h.C5504h;
import com.limit.cache.p343ui.fragment.home.HomeItemFragment;
import com.limit.cache.p343ui.page.main.FunctionActivity;
import com.limit.cache.p343ui.widget.DragBtnView;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p082b.p083a.p084a.p086b.C1414a;
import p063c.p089d.p090a.p093l.C1463x;
import p423f.p437x.p439c.C7234l;
import p478me.bakumon.library.view.BulletinView;

/* renamed from: com.limit.cache.ui.fragment.HomeFragment */
/* loaded from: classes.dex */
public final class HomeFragment extends BaseHomeFragment implements View.OnClickListener {

    /* renamed from: d */
    private View f21098d;

    /* renamed from: e */
    private ViewPager f21099e;

    /* renamed from: f */
    private C5298q f21100f;

    /* renamed from: g */
    private SlidingTabLayout f21101g;

    /* renamed from: h */
    private List<Category> f21102h = new ArrayList();

    /* renamed from: i */
    private List<Fragment> f21103i = new ArrayList();

    /* renamed from: j */
    private final List<String> f21104j = new ArrayList();

    /* renamed from: k */
    private ImageView f21105k;

    /* renamed from: com.limit.cache.ui.fragment.HomeFragment$a */
    /* loaded from: classes.dex */
    public static final class C5539a implements ViewPager.AbstractC0811j {
        C5539a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: a */
        public void mo4844a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: c */
        public void mo4846c(int i) {
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[LOOP:0: B:4:0x000f->B:12:0x0039, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:13:0x003b A[EDGE_INSN: B:13:0x003b->B:18:0x003b ?: BREAK  , SYNTHETIC] */
        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo4847d(int i) {
            float f;
            int size = HomeFragment.this.f21104j.size() - 1;
            if (size >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    TextView textView = null;
                    SlidingTabLayout slidingTabLayout = HomeFragment.this.f21101g;
                    if (i == i2) {
                        if (slidingTabLayout != null) {
                            textView = slidingTabLayout.mo14853k(i2);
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
                            textView = slidingTabLayout.mo14853k(i2);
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
            C1463x.f6874a.mo6792i("home_ob_classify", "", (String) HomeFragment.this.f21104j.get(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0014 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:6:0x001c, B:9:0x0026, B:23:0x0014, B:25:0x0005), top: B:24:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean m24589Q(List<? extends Category> list, List<? extends Category> list2) {
        boolean z;
        int intValue;
        if (list != null) {
            try {
                if (list.size() == list2.size()) {
                    z = true;
                    Integer valueOf = list != null ? null : Integer.valueOf(list.size());
                    C7234l.m30615c(valueOf);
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
                C1414a.m7322a(e.toString());
                return false;
            }
        }
        z = false;
        if (list != null) {
        }
        C7234l.m30615c(valueOf);
        intValue = valueOf.intValue();
        if (intValue > 0) {
        }
        return z;
    }

    /* renamed from: R */
    private final void m24590R() {
        C5461e mo21199K = mo21199K();
        if (mo21199K != null) {
            mo21199K.mo21093f();
        }
        C5461e mo21199K2 = mo21199K();
        if (mo21199K2 == null) {
            return;
        }
        mo21199K2.mo21095h(true);
    }

    /* renamed from: S */
    private final void m24591S() {
        C5358m.m23901i((CardView) requireView().findViewById(R.id.cv_view_win), (BulletinView) requireView().findViewById(R.id.bulletin_view), SdkVersion.MINI_VERSION);
    }

    /* renamed from: U */
    private final void m24593U() {
        ((DragBtnView) requireView().findViewById(R$id.tv_help_fragment_home)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.m24594V(HomeFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public static final void m24594V(HomeFragment homeFragment, View view) {
        C7234l.m30617e(homeFragment, "this$0");
        if (C5354k.m23866f() == null || !C5504h.m24442b()) {
            return;
        }
        Context context = homeFragment.getContext();
        ConfigEntity m23866f = C5354k.m23866f();
        C5352i.m23840r(context, m23866f == null ? null : m23866f.getPayqq());
    }

    @Override // com.limit.cache.p343ui.fragment.BaseHomeFragment
    /* renamed from: M */
    public void mo21200M() {
        m24591S();
        m24593U();
        View view = this.f21098d;
        ImageView imageView = null;
        this.f21099e = view == null ? null : (ViewPager) view.findViewById(R.id.mViewPager);
        View view2 = this.f21098d;
        this.f21101g = view2 == null ? null : (SlidingTabLayout) view2.findViewById(R.id.homeTabs);
        List<String> list = this.f21104j;
        String string = getString(R.string.subscribe);
        C7234l.m30616d(string, "getString(R.string.subscribe)");
        list.add(string);
        List<String> list2 = this.f21104j;
        String string2 = getString(R.string.recommend);
        C7234l.m30616d(string2, "getString(R.string.recommend)");
        list2.add(string2);
        List<Fragment> list3 = this.f21103i;
        if (list3 != null) {
            list3.add(new SubscriptionFragment());
        }
        AbstractC0546j childFragmentManager = getChildFragmentManager();
        C7234l.m30616d(childFragmentManager, "childFragmentManager");
        C5298q c5298q = new C5298q(childFragmentManager, this.f21103i, this.f21104j);
        this.f21100f = c5298q;
        ViewPager viewPager = this.f21099e;
        if (viewPager != null) {
            viewPager.setAdapter(c5298q);
        }
        SlidingTabLayout slidingTabLayout = this.f21101g;
        if (slidingTabLayout != null) {
            slidingTabLayout.setViewPager(this.f21099e);
        }
        ViewPager viewPager2 = this.f21099e;
        if (viewPager2 != null) {
            viewPager2.mo4866c(new C5539a());
        }
        ViewPager viewPager3 = this.f21099e;
        if (viewPager3 != null) {
            viewPager3.setCurrentItem(1);
        }
        SlidingTabLayout slidingTabLayout2 = this.f21101g;
        if (slidingTabLayout2 != null) {
            slidingTabLayout2.setCurrentTab(1);
        }
        View view3 = this.f21098d;
        if (view3 != null) {
            imageView = (ImageView) view3.findViewById(R.id.btnFunction);
        }
        this.f21105k = imageView;
        if (imageView == null) {
            return;
        }
        imageView.setOnClickListener(this);
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        C5461e mo21199K;
        if (!(obj instanceof C5379x) || (mo21199K = mo21199K()) == null) {
            return;
        }
        mo21199K.mo21095h(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c6 A[LOOP:0: B:24:0x0061->B:32:0x00c6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8 A[EDGE_INSN: B:33:0x00c8->B:37:0x00c8 ?: BREAK  , SYNTHETIC] */
    @Override // com.limit.cache.p343ui.fragment.BaseHomeFragment, com.limit.cache.p342i.AbstractC5529a
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo21185n(List<? extends Category> list) {
        List<Fragment> list2;
        Fragment mo21202a;
        C7234l.m30617e(list, "categories");
        if (m24589Q(this.f21102h, list)) {
            return;
        }
        List<Category> list3 = this.f21102h;
        if (list3 != null) {
            list3.clear();
        }
        List<Category> list4 = this.f21102h;
        if (list4 != null) {
            list4.addAll(list);
        }
        TextView textView = null;
        if (this.f21104j.size() > 1) {
            List<String> list5 = this.f21104j;
            list5.subList(1, list5.size()).clear();
            List<Fragment> list6 = this.f21103i;
            if (list6 != null) {
                Integer valueOf = list6 == null ? null : Integer.valueOf(list6.size());
                C7234l.m30615c(valueOf);
                List<Fragment> subList = list6.subList(1, valueOf.intValue());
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
                    list2 = this.f21103i;
                    if (list2 != null) {
                        mo21202a = HomeItemFragment.f21355f.mo21312a(list.get(i).getId());
                        list2.add(mo21202a);
                    }
                    List<String> list7 = this.f21104j;
                    String title = list.get(i).getTitle();
                    C7234l.m30616d(title, "categories[i].title");
                    list7.add(title);
                    if (i2 <= size) {
                        break;
                    }
                    i = i2;
                } else {
                    list2 = this.f21103i;
                    if (list2 != null) {
                        mo21202a = ClassifyFragment.f21074f.mo21202a(list.get(i).getId() + "", 0);
                        list2.add(mo21202a);
                    }
                    List<String> list72 = this.f21104j;
                    String title2 = list.get(i).getTitle();
                    C7234l.m30616d(title2, "categories[i].title");
                    list72.add(title2);
                    if (i2 <= size) {
                    }
                }
            }
        }
        C5298q c5298q = this.f21100f;
        if (c5298q != null) {
            c5298q.mo4936l();
        }
        ViewPager viewPager = this.f21099e;
        if (viewPager != null) {
            List<Fragment> list8 = this.f21103i;
            Integer valueOf2 = list8 == null ? null : Integer.valueOf(list8.size());
            C7234l.m30615c(valueOf2);
            viewPager.setOffscreenPageLimit(valueOf2.intValue());
        }
        SlidingTabLayout slidingTabLayout = this.f21101g;
        if (slidingTabLayout != null) {
            slidingTabLayout.mo14854l();
        }
        SlidingTabLayout slidingTabLayout2 = this.f21101g;
        if (slidingTabLayout2 != null) {
            slidingTabLayout2.setCurrentTab(1);
        }
        SlidingTabLayout slidingTabLayout3 = this.f21101g;
        if (slidingTabLayout3 != null) {
            textView = slidingTabLayout3.mo14853k(1);
        }
        if (textView == null) {
            return;
        }
        textView.setTextSize(16.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        if (view.getId() == R.id.btnFunction) {
            startActivity(new Intent(getContext(), FunctionActivity.class));
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7759c.m32683c().mo26426p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
        this.f21098d = inflate;
        return inflate;
    }

    @Override // com.limit.cache.p343ui.fragment.BaseHomeFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        C7759c.m32683c().mo26427r(this);
        this.f21103i = null;
        this.f21100f = null;
        this.f21102h = null;
        super.onDestroy();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7234l.m30617e(updateUserLocalDataEvent, "e");
        C5461e mo21199K = mo21199K();
        if (mo21199K == null) {
            return;
        }
        mo21199K.mo21097l();
    }

    @Override // com.limit.cache.p343ui.fragment.BaseHomeFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.f21098d;
        mo12192J(view2 == null ? null : view2.findViewById(R.id.lltTop));
        m24590R();
    }
}
