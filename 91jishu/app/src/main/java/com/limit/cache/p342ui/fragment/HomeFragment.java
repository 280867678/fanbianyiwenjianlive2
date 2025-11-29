package com.limit.cache.p342ui.fragment;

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
import com.limit.cache.adapter.C5323q;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p336d.C5404x;
import com.limit.cache.p339g.C5487e;
import com.limit.cache.p340h.C5530h;
import com.limit.cache.p342ui.fragment.home.HomeItemFragment;
import com.limit.cache.p342ui.page.main.FunctionActivity;
import com.limit.cache.p342ui.widget.DragBtnView;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import me.bakumon.library.view.BulletinView;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p082b.p083a.p084a.p086b.C1432a;
import p063c.p089d.p090a.p093l.C1481x;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.HomeFragment */
/* loaded from: classes.dex */
public final class HomeFragment extends BaseHomeFragment implements View.OnClickListener {

    /* renamed from: d */
    private View f23250d;

    /* renamed from: e */
    private ViewPager f23251e;

    /* renamed from: f */
    private C5323q f23252f;

    /* renamed from: g */
    private SlidingTabLayout f23253g;

    /* renamed from: h */
    private List<Category> f23254h = new ArrayList();

    /* renamed from: i */
    private List<Fragment> f23255i = new ArrayList();

    /* renamed from: j */
    private final List<String> f23256j = new ArrayList();

    /* renamed from: k */
    private ImageView f23257k;

    /* renamed from: com.limit.cache.ui.fragment.HomeFragment$a */
    /* loaded from: classes.dex */
    public static final class C5565a implements ViewPager.AbstractC0828j {
        C5565a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: a */
        public void mo4875a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: c */
        public void mo4874c(int i) {
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[LOOP:0: B:4:0x000f->B:12:0x0039, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:13:0x003b A[EDGE_INSN: B:13:0x003b->B:18:0x003b ?: BREAK  , SYNTHETIC] */
        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo4873d(int i) {
            float f;
            int size = HomeFragment.this.f23256j.size() - 1;
            if (size >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    TextView textView = null;
                    SlidingTabLayout slidingTabLayout = HomeFragment.this.f23253g;
                    if (i == i2) {
                        if (slidingTabLayout != null) {
                            textView = slidingTabLayout.m12411k(i2);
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
                            textView = slidingTabLayout.m12411k(i2);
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
            C1481x.f6880a.m20600i("home_ob_classify", "", (String) HomeFragment.this.f23256j.get(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0014 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:6:0x001c, B:9:0x0026, B:23:0x0014, B:25:0x0005), top: B:24:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean m6886Q(List<? extends Category> list, List<? extends Category> list2) {
        boolean z;
        int intValue;
        if (list != null) {
            try {
                if (list.size() == list2.size()) {
                    z = true;
                    Integer valueOf = list != null ? null : Integer.valueOf(list.size());
                    C7261l.m1865c(valueOf);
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
                C1432a.m20712a(e.toString());
                return false;
            }
        }
        z = false;
        if (list != null) {
        }
        C7261l.m1865c(valueOf);
        intValue = valueOf.intValue();
        if (intValue > 0) {
        }
        return z;
    }

    /* renamed from: R */
    private final void m6885R() {
        C5487e m6921K = m6921K();
        if (m6921K != null) {
            m6921K.m7092f();
        }
        C5487e m6921K2 = m6921K();
        if (m6921K2 == null) {
            return;
        }
        m6921K2.m7090h(true);
    }

    /* renamed from: S */
    private final void m6884S() {
        C5383m.m7434i((CardView) requireView().findViewById(R.id.cv_view_win), (BulletinView) requireView().findViewById(R.id.bulletin_view), SdkVersion.MINI_VERSION);
    }

    /* renamed from: U */
    private final void m6882U() {
        ((DragBtnView) requireView().findViewById(R$id.tv_help_fragment_home)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeFragment.m6881V(HomeFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public static final void m6881V(HomeFragment homeFragment, View view) {
        C7261l.m1863e(homeFragment, "this$0");
        if (C5379k.m7464f() == null || !C5530h.m6999b()) {
            return;
        }
        Context context = homeFragment.getContext();
        ConfigEntity m7464f = C5379k.m7464f();
        C5377i.m7496r(context, m7464f == null ? null : m7464f.getPayqq());
    }

    @Override // com.limit.cache.p342ui.fragment.BaseHomeFragment
    /* renamed from: M */
    public void mo6889M() {
        m6884S();
        m6882U();
        View view = this.f23250d;
        ImageView imageView = null;
        this.f23251e = view == null ? null : (ViewPager) view.findViewById(R.id.mViewPager);
        View view2 = this.f23250d;
        this.f23253g = view2 == null ? null : (SlidingTabLayout) view2.findViewById(R.id.homeTabs);
        List<String> list = this.f23256j;
        String string = getString(R.string.subscribe);
        C7261l.m1864d(string, "getString(R.string.subscribe)");
        list.add(string);
        List<String> list2 = this.f23256j;
        String string2 = getString(R.string.recommend);
        C7261l.m1864d(string2, "getString(R.string.recommend)");
        list2.add(string2);
        List<Fragment> list3 = this.f23255i;
        if (list3 != null) {
            list3.add(new SubscriptionFragment());
        }
        AbstractC0557j childFragmentManager = getChildFragmentManager();
        C7261l.m1864d(childFragmentManager, "childFragmentManager");
        C5323q c5323q = new C5323q(childFragmentManager, this.f23255i, this.f23256j);
        this.f23252f = c5323q;
        ViewPager viewPager = this.f23251e;
        if (viewPager != null) {
            viewPager.setAdapter(c5323q);
        }
        SlidingTabLayout slidingTabLayout = this.f23253g;
        if (slidingTabLayout != null) {
            slidingTabLayout.setViewPager(this.f23251e);
        }
        ViewPager viewPager2 = this.f23251e;
        if (viewPager2 != null) {
            viewPager2.m22871c(new C5565a());
        }
        ViewPager viewPager3 = this.f23251e;
        if (viewPager3 != null) {
            viewPager3.setCurrentItem(1);
        }
        SlidingTabLayout slidingTabLayout2 = this.f23253g;
        if (slidingTabLayout2 != null) {
            slidingTabLayout2.setCurrentTab(1);
        }
        View view3 = this.f23250d;
        if (view3 != null) {
            imageView = (ImageView) view3.findViewById(R.id.btnFunction);
        }
        this.f23257k = imageView;
        if (imageView == null) {
            return;
        }
        imageView.setOnClickListener(this);
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        C5487e m6921K;
        if (!(obj instanceof C5404x) || (m6921K = m6921K()) == null) {
            return;
        }
        m6921K.m7090h(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c6 A[LOOP:0: B:24:0x0061->B:32:0x00c6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8 A[EDGE_INSN: B:33:0x00c8->B:37:0x00c8 ?: BREAK  , SYNTHETIC] */
    @Override // com.limit.cache.p342ui.fragment.BaseHomeFragment, com.limit.cache.p341i.AbstractC5555a
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6880n(List<? extends Category> list) {
        List<Fragment> list2;
        Fragment m6915a;
        C7261l.m1863e(list, "categories");
        if (m6886Q(this.f23254h, list)) {
            return;
        }
        List<Category> list3 = this.f23254h;
        if (list3 != null) {
            list3.clear();
        }
        List<Category> list4 = this.f23254h;
        if (list4 != null) {
            list4.addAll(list);
        }
        TextView textView = null;
        if (this.f23256j.size() > 1) {
            List<String> list5 = this.f23256j;
            list5.subList(1, list5.size()).clear();
            List<Fragment> list6 = this.f23255i;
            if (list6 != null) {
                Integer valueOf = list6 == null ? null : Integer.valueOf(list6.size());
                C7261l.m1865c(valueOf);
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
                    list2 = this.f23255i;
                    if (list2 != null) {
                        m6915a = HomeItemFragment.f23507f.m6540a(list.get(i).getId());
                        list2.add(m6915a);
                    }
                    List<String> list7 = this.f23256j;
                    String title = list.get(i).getTitle();
                    C7261l.m1864d(title, "categories[i].title");
                    list7.add(title);
                    if (i2 <= size) {
                        break;
                    }
                    i = i2;
                } else {
                    list2 = this.f23255i;
                    if (list2 != null) {
                        m6915a = ClassifyFragment.f23226f.m6915a(list.get(i).getId() + "", 0);
                        list2.add(m6915a);
                    }
                    List<String> list72 = this.f23256j;
                    String title2 = list.get(i).getTitle();
                    C7261l.m1864d(title2, "categories[i].title");
                    list72.add(title2);
                    if (i2 <= size) {
                    }
                }
            }
        }
        C5323q c5323q = this.f23252f;
        if (c5323q != null) {
            c5323q.m22836l();
        }
        ViewPager viewPager = this.f23251e;
        if (viewPager != null) {
            List<Fragment> list8 = this.f23255i;
            Integer valueOf2 = list8 == null ? null : Integer.valueOf(list8.size());
            C7261l.m1865c(valueOf2);
            viewPager.setOffscreenPageLimit(valueOf2.intValue());
        }
        SlidingTabLayout slidingTabLayout = this.f23253g;
        if (slidingTabLayout != null) {
            slidingTabLayout.m12410l();
        }
        SlidingTabLayout slidingTabLayout2 = this.f23253g;
        if (slidingTabLayout2 != null) {
            slidingTabLayout2.setCurrentTab(1);
        }
        SlidingTabLayout slidingTabLayout3 = this.f23253g;
        if (slidingTabLayout3 != null) {
            textView = slidingTabLayout3.m12411k(1);
        }
        if (textView == null) {
            return;
        }
        textView.setTextSize(16.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        if (view.getId() == R.id.btnFunction) {
            startActivity(new Intent(getContext(), FunctionActivity.class));
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7786c.m177c().m164p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
        this.f23250d = inflate;
        return inflate;
    }

    @Override // com.limit.cache.p342ui.fragment.BaseHomeFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        C7786c.m177c().m162r(this);
        this.f23255i = null;
        this.f23252f = null;
        this.f23254h = null;
        super.onDestroy();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7261l.m1863e(updateUserLocalDataEvent, "e");
        C5487e m6921K = m6921K();
        if (m6921K == null) {
            return;
        }
        m6921K.m7086l();
    }

    @Override // com.limit.cache.p342ui.fragment.BaseHomeFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.f23250d;
        m14610J(view2 == null ? null : view2.findViewById(R.id.lltTop));
        m6885R();
    }
}
