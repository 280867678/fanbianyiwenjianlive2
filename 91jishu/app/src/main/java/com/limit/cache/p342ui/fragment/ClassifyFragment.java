package com.limit.cache.p342ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.LazyFragment;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.C5323q;
import com.limit.cache.p342ui.fragment.ClassifyItemFragment;
import com.limit.cache.p342ui.page.main.MainActivity;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.C6223c;
import java.util.ArrayList;
import java.util.List;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.ClassifyFragment */
/* loaded from: classes.dex */
public final class ClassifyFragment extends LazyFragment {

    /* renamed from: f */
    public static final C5560a f23226f = new C5560a(null);

    /* renamed from: g */
    private View f23227g;

    /* renamed from: i */
    private SlidingTabLayout f23229i;

    /* renamed from: j */
    private int f23230j;

    /* renamed from: m */
    private ViewPager f23233m;

    /* renamed from: h */
    private String f23228h = "";

    /* renamed from: k */
    private final List<Fragment> f23231k = new ArrayList();

    /* renamed from: l */
    private final List<String> f23232l = new ArrayList();

    /* renamed from: com.limit.cache.ui.fragment.ClassifyFragment$a */
    /* loaded from: classes.dex */
    public static final class C5560a {
        private C5560a() {
        }

        public /* synthetic */ C5560a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final ClassifyFragment m6915a(String str, int i) {
            ClassifyFragment classifyFragment = new ClassifyFragment();
            Bundle bundle = new Bundle();
            bundle.putString("categoryId", str);
            bundle.putInt("type", i);
            classifyFragment.setArguments(bundle);
            return classifyFragment;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0144  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m6917M() {
        List<String> list;
        String string;
        String str;
        this.f23231k.clear();
        this.f23232l.clear();
        int i = this.f23230j;
        if (i == 1) {
            List<Fragment> list2 = this.f23231k;
            ClassifyItemFragment.C5561a c5561a = ClassifyItemFragment.f23234f;
            list2.add(c5561a.m6902a(1, this.f23228h, 1));
            this.f23231k.add(c5561a.m6902a(1, this.f23228h, 2));
            this.f23231k.add(LikeFragment.f23260f.m6853b(1, this.f23228h, 3));
            List<String> list3 = this.f23232l;
            String string2 = getResources().getString(R.string.type_week_view);
            C7261l.m1864d(string2, "resources.getString(R.string.type_week_view)");
            list3.add(string2);
            List<String> list4 = this.f23232l;
            String string3 = getResources().getString(R.string.type_month_view);
            C7261l.m1864d(string3, "resources.getString(R.string.type_month_view)");
            list4.add(string3);
            list = this.f23232l;
            string = getResources().getString(R.string.type_hot);
            str = "resources.getString(R.string.type_hot)";
        } else if (i != 2) {
            if (i == 3) {
                List<Fragment> list5 = this.f23231k;
                ClassifyItemFragment.C5561a c5561a2 = ClassifyItemFragment.f23234f;
                list5.add(c5561a2.m6902a(3, this.f23228h, 1));
                this.f23231k.add(c5561a2.m6902a(3, this.f23228h, 2));
                this.f23231k.add(LikeFragment.f23260f.m6853b(3, this.f23228h, 3));
                List<String> list6 = this.f23232l;
                String string4 = getResources().getString(R.string.type_week_recommend);
                C7261l.m1864d(string4, "resources.getString(R.string.type_week_recommend)");
                list6.add(string4);
                List<String> list7 = this.f23232l;
                String string5 = getResources().getString(R.string.type_month_recommend);
                C7261l.m1864d(string5, "resources.getString(R.string.type_month_recommend)");
                list7.add(string5);
                list = this.f23232l;
                string = getResources().getString(R.string.type_force_recommend);
                str = "resources.getString(R.string.type_force_recommend)";
            }
            AbstractC0557j childFragmentManager = !(getContext() instanceof MainActivity) ? getChildFragmentManager() : requireFragmentManager();
            C7261l.m1864d(childFragmentManager, "if(context is MainActivity) childFragmentManager else requireFragmentManager()");
            C5323q c5323q = new C5323q(childFragmentManager, this.f23231k, this.f23232l);
            ViewPager viewPager = this.f23233m;
            C7261l.m1865c(viewPager);
            viewPager.setAdapter(c5323q);
            ViewPager viewPager2 = this.f23233m;
            C7261l.m1865c(viewPager2);
            viewPager2.setOffscreenPageLimit(3);
            SlidingTabLayout slidingTabLayout = this.f23229i;
            C7261l.m1865c(slidingTabLayout);
            slidingTabLayout.setViewPager(this.f23233m);
        } else {
            List<Fragment> list8 = this.f23231k;
            ClassifyItemFragment.C5561a c5561a3 = ClassifyItemFragment.f23234f;
            list8.add(c5561a3.m6902a(2, this.f23228h, 1));
            this.f23231k.add(c5561a3.m6902a(2, this.f23228h, 2));
            this.f23231k.add(LikeFragment.f23260f.m6853b(2, this.f23228h, 3));
            List<String> list9 = this.f23232l;
            String string6 = getResources().getString(R.string.type_week_update);
            C7261l.m1864d(string6, "resources.getString(R.string.type_week_update)");
            list9.add(string6);
            List<String> list10 = this.f23232l;
            String string7 = getResources().getString(R.string.type_month_update);
            C7261l.m1864d(string7, "resources.getString(R.string.type_month_update)");
            list10.add(string7);
            list = this.f23232l;
            string = getResources().getString(R.string.type_likest);
            str = "resources.getString(R.string.type_likest)";
        }
        C7261l.m1864d(string, str);
        list.add(string);
        if (!(getContext() instanceof MainActivity)) {
        }
        C7261l.m1864d(childFragmentManager, "if(context is MainActivity) childFragmentManager else requireFragmentManager()");
        C5323q c5323q2 = new C5323q(childFragmentManager, this.f23231k, this.f23232l);
        ViewPager viewPager3 = this.f23233m;
        C7261l.m1865c(viewPager3);
        viewPager3.setAdapter(c5323q2);
        ViewPager viewPager22 = this.f23233m;
        C7261l.m1865c(viewPager22);
        viewPager22.setOffscreenPageLimit(3);
        SlidingTabLayout slidingTabLayout2 = this.f23229i;
        C7261l.m1865c(slidingTabLayout2);
        slidingTabLayout2.setViewPager(this.f23233m);
    }

    /* renamed from: N */
    public static final ClassifyFragment m6916N(String str, int i) {
        return f23226f.m6915a(str, i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        View view = this.f23227g;
        C7261l.m1865c(view);
        this.f23229i = (SlidingTabLayout) view.findViewById(R.id.tabs);
        View view2 = this.f23227g;
        C7261l.m1865c(view2);
        this.f23233m = (ViewPager) view2.findViewById(R.id.viewPager);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("categoryId", "");
            C7261l.m1864d(string, "argument.getString(\"categoryId\", \"\")");
            this.f23228h = string;
        }
        if (!TextUtils.isEmpty(this.f23228h)) {
            this.f23231k.clear();
            this.f23232l.clear();
            List<Fragment> list = this.f23231k;
            ClassifyItemFragment.C5561a c5561a = ClassifyItemFragment.f23234f;
            list.add(c5561a.m6902a(2, this.f23228h, 0));
            this.f23231k.add(c5561a.m6902a(1, this.f23228h, 0));
            this.f23231k.add(LikeFragment.f23260f.m6853b(3, this.f23228h, 0));
            List<String> list2 = this.f23232l;
            String string2 = ApplicationC5344b.f22811h.getResources().getString(R.string.type_newest);
            C7261l.m1864d(string2, "appContext.resources.getString(R.string.type_newest)");
            list2.add(string2);
            List<String> list3 = this.f23232l;
            String string3 = ApplicationC5344b.f22811h.getResources().getString(R.string.type_viewest);
            C7261l.m1864d(string3, "appContext.resources.getString(R.string.type_viewest)");
            list3.add(string3);
            List<String> list4 = this.f23232l;
            String string4 = ApplicationC5344b.f22811h.getResources().getString(R.string.type_likest);
            C7261l.m1864d(string4, "appContext.resources.getString(R.string.type_likest)");
            list4.add(string4);
            AbstractC0557j childFragmentManager = getChildFragmentManager();
            C7261l.m1864d(childFragmentManager, "childFragmentManager");
            C5323q c5323q = new C5323q(childFragmentManager, this.f23231k, this.f23232l);
            ViewPager viewPager = this.f23233m;
            if (viewPager == null) {
                return;
            }
            C7261l.m1865c(viewPager);
            viewPager.setAdapter(c5323q);
            ViewPager viewPager2 = this.f23233m;
            C7261l.m1865c(viewPager2);
            viewPager2.setOffscreenPageLimit(3);
            SlidingTabLayout slidingTabLayout = this.f23229i;
            C7261l.m1865c(slidingTabLayout);
            slidingTabLayout.setViewPager(this.f23233m);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.page_classify_group, viewGroup, false);
        this.f23227g = inflate;
        return inflate;
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        if (getArguments() != null) {
            int i = requireArguments().getInt("type", 2);
            this.f23230j = i;
            if (i != 1 && i != 2 && i != 3) {
                return;
            }
            m6917M();
        }
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: r */
    public void mo6491r() {
        super.mo6491r();
        ViewPager viewPager = this.f23233m;
        C7261l.m1865c(viewPager);
        if (viewPager.getCurrentItem() == 2) {
            C6223c.m5018t();
        }
    }
}
