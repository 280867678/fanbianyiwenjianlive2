package com.limit.cache.p348ui.fragment;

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
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.C5415u;
import com.limit.cache.p348ui.fragment.ClassifyItemFragment;
import com.limit.cache.p348ui.page.main.MainActivity;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.C6565c;
import java.util.ArrayList;
import java.util.List;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.ClassifyFragment */
/* loaded from: classes.dex */
public final class ClassifyFragment extends LazyFragment {

    /* renamed from: f */
    public static final C5698a f23561f = new C5698a(null);

    /* renamed from: g */
    private View f23562g;

    /* renamed from: i */
    private SlidingTabLayout f23564i;

    /* renamed from: j */
    private int f23565j;

    /* renamed from: m */
    private ViewPager f23568m;

    /* renamed from: h */
    private String f23563h = "";

    /* renamed from: k */
    private final List<Fragment> f23566k = new ArrayList();

    /* renamed from: l */
    private final List<String> f23567l = new ArrayList();

    /* renamed from: com.limit.cache.ui.fragment.ClassifyFragment$a */
    /* loaded from: classes.dex */
    public static final class C5698a {
        private C5698a() {
        }

        public /* synthetic */ C5698a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final ClassifyFragment m7591a(String str, int i) {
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
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m7593Q() {
        List<String> list;
        String string;
        String str;
        this.f23566k.clear();
        this.f23567l.clear();
        int i = this.f23565j;
        if (i == 1) {
            List<Fragment> list2 = this.f23566k;
            ClassifyItemFragment.C5699a c5699a = ClassifyItemFragment.f23569f;
            list2.add(c5699a.m7578a(1, this.f23563h, 1));
            this.f23566k.add(c5699a.m7578a(1, this.f23563h, 2));
            this.f23566k.add(LikeFragment.f23647f.m7459b(1, this.f23563h, 3));
            List<String> list3 = this.f23567l;
            String string2 = getResources().getString(R.string.type_week_view);
            C7603l.m1981d(string2, "resources.getString(R.string.type_week_view)");
            list3.add(string2);
            List<String> list4 = this.f23567l;
            String string3 = getResources().getString(R.string.type_month_view);
            C7603l.m1981d(string3, "resources.getString(R.string.type_month_view)");
            list4.add(string3);
            list = this.f23567l;
            string = getResources().getString(R.string.type_hot);
            str = "resources.getString(R.string.type_hot)";
        } else if (i != 2) {
            if (i == 3) {
                List<Fragment> list5 = this.f23566k;
                ClassifyItemFragment.C5699a c5699a2 = ClassifyItemFragment.f23569f;
                list5.add(c5699a2.m7578a(3, this.f23563h, 1));
                this.f23566k.add(c5699a2.m7578a(3, this.f23563h, 2));
                this.f23566k.add(LikeFragment.f23647f.m7459b(3, this.f23563h, 3));
                List<String> list6 = this.f23567l;
                String string4 = getResources().getString(R.string.type_week_recommend);
                C7603l.m1981d(string4, "resources.getString(R.string.type_week_recommend)");
                list6.add(string4);
                List<String> list7 = this.f23567l;
                String string5 = getResources().getString(R.string.type_month_recommend);
                C7603l.m1981d(string5, "resources.getString(R.string.type_month_recommend)");
                list7.add(string5);
                list = this.f23567l;
                string = getResources().getString(R.string.type_force_recommend);
                str = "resources.getString(R.string.type_force_recommend)";
            }
            AbstractC0557j childFragmentManager = !(getContext() instanceof MainActivity) ? getChildFragmentManager() : requireFragmentManager();
            C7603l.m1981d(childFragmentManager, "if(context is MainActivity) childFragmentManager else requireFragmentManager()");
            C5415u c5415u = new C5415u(childFragmentManager, this.f23566k, this.f23567l);
            ViewPager viewPager = this.f23568m;
            C7603l.m1982c(viewPager);
            viewPager.setAdapter(c5415u);
            ViewPager viewPager2 = this.f23568m;
            C7603l.m1982c(viewPager2);
            viewPager2.setOffscreenPageLimit(3);
            SlidingTabLayout slidingTabLayout = this.f23564i;
            C7603l.m1982c(slidingTabLayout);
            slidingTabLayout.setViewPager(this.f23568m);
        } else {
            List<Fragment> list8 = this.f23566k;
            ClassifyItemFragment.C5699a c5699a3 = ClassifyItemFragment.f23569f;
            list8.add(c5699a3.m7578a(2, this.f23563h, 1));
            this.f23566k.add(c5699a3.m7578a(2, this.f23563h, 2));
            this.f23566k.add(LikeFragment.f23647f.m7459b(2, this.f23563h, 3));
            List<String> list9 = this.f23567l;
            String string6 = getResources().getString(R.string.type_week_update);
            C7603l.m1981d(string6, "resources.getString(R.string.type_week_update)");
            list9.add(string6);
            List<String> list10 = this.f23567l;
            String string7 = getResources().getString(R.string.type_month_update);
            C7603l.m1981d(string7, "resources.getString(R.string.type_month_update)");
            list10.add(string7);
            list = this.f23567l;
            string = getResources().getString(R.string.type_likest);
            str = "resources.getString(R.string.type_likest)";
        }
        C7603l.m1981d(string, str);
        list.add(string);
        if (!(getContext() instanceof MainActivity)) {
        }
        C7603l.m1981d(childFragmentManager, "if(context is MainActivity) childFragmentManager else requireFragmentManager()");
        C5415u c5415u2 = new C5415u(childFragmentManager, this.f23566k, this.f23567l);
        ViewPager viewPager3 = this.f23568m;
        C7603l.m1982c(viewPager3);
        viewPager3.setAdapter(c5415u2);
        ViewPager viewPager22 = this.f23568m;
        C7603l.m1982c(viewPager22);
        viewPager22.setOffscreenPageLimit(3);
        SlidingTabLayout slidingTabLayout2 = this.f23564i;
        C7603l.m1982c(slidingTabLayout2);
        slidingTabLayout2.setViewPager(this.f23568m);
    }

    /* renamed from: S */
    public static final ClassifyFragment m7592S(String str, int i) {
        return f23561f.m7591a(str, i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = this.f23562g;
        C7603l.m1982c(view);
        this.f23564i = (SlidingTabLayout) view.findViewById(R.id.tabs);
        View view2 = this.f23562g;
        C7603l.m1982c(view2);
        this.f23568m = (ViewPager) view2.findViewById(R.id.viewPager);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("categoryId", "");
            C7603l.m1981d(string, "argument.getString(\"categoryId\", \"\")");
            this.f23563h = string;
        }
        if (!TextUtils.isEmpty(this.f23563h)) {
            this.f23566k.clear();
            this.f23567l.clear();
            List<Fragment> list = this.f23566k;
            ClassifyItemFragment.C5699a c5699a = ClassifyItemFragment.f23569f;
            list.add(c5699a.m7578a(2, this.f23563h, 0));
            this.f23566k.add(c5699a.m7578a(1, this.f23563h, 0));
            this.f23566k.add(LikeFragment.f23647f.m7459b(3, this.f23563h, 0));
            List<String> list2 = this.f23567l;
            String string2 = ApplicationC5437b.f23061h.getResources().getString(R.string.type_newest);
            C7603l.m1981d(string2, "appContext.resources.getString(R.string.type_newest)");
            list2.add(string2);
            List<String> list3 = this.f23567l;
            String string3 = ApplicationC5437b.f23061h.getResources().getString(R.string.type_viewest);
            C7603l.m1981d(string3, "appContext.resources.getString(R.string.type_viewest)");
            list3.add(string3);
            List<String> list4 = this.f23567l;
            String string4 = ApplicationC5437b.f23061h.getResources().getString(R.string.type_likest);
            C7603l.m1981d(string4, "appContext.resources.getString(R.string.type_likest)");
            list4.add(string4);
            AbstractC0557j childFragmentManager = getChildFragmentManager();
            C7603l.m1981d(childFragmentManager, "childFragmentManager");
            C5415u c5415u = new C5415u(childFragmentManager, this.f23566k, this.f23567l);
            ViewPager viewPager = this.f23568m;
            if (viewPager == null) {
                return;
            }
            C7603l.m1982c(viewPager);
            viewPager.setAdapter(c5415u);
            ViewPager viewPager2 = this.f23568m;
            C7603l.m1982c(viewPager2);
            viewPager2.setOffscreenPageLimit(3);
            SlidingTabLayout slidingTabLayout = this.f23564i;
            C7603l.m1982c(slidingTabLayout);
            slidingTabLayout.setViewPager(this.f23568m);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.page_classify_group, viewGroup, false);
        this.f23562g = inflate;
        return inflate;
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        if (getArguments() != null) {
            int i = requireArguments().getInt("type", 2);
            this.f23565j = i;
            if (i != 1 && i != 2 && i != 3) {
                return;
            }
            m7593Q();
        }
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: q */
    public void mo6978q() {
        super.mo6978q();
        ViewPager viewPager = this.f23568m;
        C7603l.m1982c(viewPager);
        if (viewPager.getCurrentItem() == 2) {
            C6565c.m5145t();
        }
    }
}
