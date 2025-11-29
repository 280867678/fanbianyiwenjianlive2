package com.limit.cache.p343ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.LazyFragment;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.C5298q;
import com.limit.cache.p343ui.fragment.ClassifyItemFragment;
import com.limit.cache.p343ui.page.main.MainActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.C6196c;
import java.util.ArrayList;
import java.util.List;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.ClassifyFragment */
/* loaded from: classes.dex */
public final class ClassifyFragment extends LazyFragment {

    /* renamed from: f */
    public static final C5534a f21074f = new C5534a(null);

    /* renamed from: g */
    private View f21075g;

    /* renamed from: i */
    private SlidingTabLayout f21077i;

    /* renamed from: j */
    private int f21078j;

    /* renamed from: m */
    private ViewPager f21081m;

    /* renamed from: h */
    private String f21076h = "";

    /* renamed from: k */
    private final List<Fragment> f21079k = new ArrayList();

    /* renamed from: l */
    private final List<String> f21080l = new ArrayList();

    /* renamed from: com.limit.cache.ui.fragment.ClassifyFragment$a */
    /* loaded from: classes.dex */
    public static final class C5534a {
        private C5534a() {
        }

        public /* synthetic */ C5534a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final ClassifyFragment mo21202a(String str, int i) {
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
    private final void m24544M() {
        List<String> list;
        String string;
        String str;
        this.f21079k.clear();
        this.f21080l.clear();
        int i = this.f21078j;
        if (i == 1) {
            List<Fragment> list2 = this.f21079k;
            ClassifyItemFragment.C5535a c5535a = ClassifyItemFragment.f21082f;
            list2.add(c5535a.mo21206a(1, this.f21076h, 1));
            this.f21079k.add(c5535a.mo21206a(1, this.f21076h, 2));
            this.f21079k.add(LikeFragment.f21108f.mo21219b(1, this.f21076h, 3));
            List<String> list3 = this.f21080l;
            String string2 = getResources().getString(R.string.type_week_view);
            C7234l.m30616d(string2, "resources.getString(R.string.type_week_view)");
            list3.add(string2);
            List<String> list4 = this.f21080l;
            String string3 = getResources().getString(R.string.type_month_view);
            C7234l.m30616d(string3, "resources.getString(R.string.type_month_view)");
            list4.add(string3);
            list = this.f21080l;
            string = getResources().getString(R.string.type_hot);
            str = "resources.getString(R.string.type_hot)";
        } else if (i != 2) {
            if (i == 3) {
                List<Fragment> list5 = this.f21079k;
                ClassifyItemFragment.C5535a c5535a2 = ClassifyItemFragment.f21082f;
                list5.add(c5535a2.mo21206a(3, this.f21076h, 1));
                this.f21079k.add(c5535a2.mo21206a(3, this.f21076h, 2));
                this.f21079k.add(LikeFragment.f21108f.mo21219b(3, this.f21076h, 3));
                List<String> list6 = this.f21080l;
                String string4 = getResources().getString(R.string.type_week_recommend);
                C7234l.m30616d(string4, "resources.getString(R.string.type_week_recommend)");
                list6.add(string4);
                List<String> list7 = this.f21080l;
                String string5 = getResources().getString(R.string.type_month_recommend);
                C7234l.m30616d(string5, "resources.getString(R.string.type_month_recommend)");
                list7.add(string5);
                list = this.f21080l;
                string = getResources().getString(R.string.type_force_recommend);
                str = "resources.getString(R.string.type_force_recommend)";
            }
            AbstractC0546j childFragmentManager = !(getContext() instanceof MainActivity) ? getChildFragmentManager() : requireFragmentManager();
            C7234l.m30616d(childFragmentManager, "if(context is MainActivity) childFragmentManager else requireFragmentManager()");
            C5298q c5298q = new C5298q(childFragmentManager, this.f21079k, this.f21080l);
            ViewPager viewPager = this.f21081m;
            C7234l.m30615c(viewPager);
            viewPager.setAdapter(c5298q);
            ViewPager viewPager2 = this.f21081m;
            C7234l.m30615c(viewPager2);
            viewPager2.setOffscreenPageLimit(3);
            SlidingTabLayout slidingTabLayout = this.f21077i;
            C7234l.m30615c(slidingTabLayout);
            slidingTabLayout.setViewPager(this.f21081m);
        } else {
            List<Fragment> list8 = this.f21079k;
            ClassifyItemFragment.C5535a c5535a3 = ClassifyItemFragment.f21082f;
            list8.add(c5535a3.mo21206a(2, this.f21076h, 1));
            this.f21079k.add(c5535a3.mo21206a(2, this.f21076h, 2));
            this.f21079k.add(LikeFragment.f21108f.mo21219b(2, this.f21076h, 3));
            List<String> list9 = this.f21080l;
            String string6 = getResources().getString(R.string.type_week_update);
            C7234l.m30616d(string6, "resources.getString(R.string.type_week_update)");
            list9.add(string6);
            List<String> list10 = this.f21080l;
            String string7 = getResources().getString(R.string.type_month_update);
            C7234l.m30616d(string7, "resources.getString(R.string.type_month_update)");
            list10.add(string7);
            list = this.f21080l;
            string = getResources().getString(R.string.type_likest);
            str = "resources.getString(R.string.type_likest)";
        }
        C7234l.m30616d(string, str);
        list.add(string);
        if (!(getContext() instanceof MainActivity)) {
        }
        C7234l.m30616d(childFragmentManager, "if(context is MainActivity) childFragmentManager else requireFragmentManager()");
        C5298q c5298q2 = new C5298q(childFragmentManager, this.f21079k, this.f21080l);
        ViewPager viewPager3 = this.f21081m;
        C7234l.m30615c(viewPager3);
        viewPager3.setAdapter(c5298q2);
        ViewPager viewPager22 = this.f21081m;
        C7234l.m30615c(viewPager22);
        viewPager22.setOffscreenPageLimit(3);
        SlidingTabLayout slidingTabLayout2 = this.f21077i;
        C7234l.m30615c(slidingTabLayout2);
        slidingTabLayout2.setViewPager(this.f21081m);
    }

    /* renamed from: N */
    public static final ClassifyFragment m24545N(String str, int i) {
        return f21074f.mo21202a(str, i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        View view = this.f21075g;
        C7234l.m30615c(view);
        this.f21077i = (SlidingTabLayout) view.findViewById(R.id.tabs);
        View view2 = this.f21075g;
        C7234l.m30615c(view2);
        this.f21081m = (ViewPager) view2.findViewById(R.id.viewPager);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("categoryId", "");
            C7234l.m30616d(string, "argument.getString(\"categoryId\", \"\")");
            this.f21076h = string;
        }
        if (!TextUtils.isEmpty(this.f21076h)) {
            this.f21079k.clear();
            this.f21080l.clear();
            List<Fragment> list = this.f21079k;
            ClassifyItemFragment.C5535a c5535a = ClassifyItemFragment.f21082f;
            list.add(c5535a.mo21206a(2, this.f21076h, 0));
            this.f21079k.add(c5535a.mo21206a(1, this.f21076h, 0));
            this.f21079k.add(LikeFragment.f21108f.mo21219b(3, this.f21076h, 0));
            List<String> list2 = this.f21080l;
            String string2 = ApplicationC5319b.f20658h.getResources().getString(R.string.type_newest);
            C7234l.m30616d(string2, "appContext.resources.getString(R.string.type_newest)");
            list2.add(string2);
            List<String> list3 = this.f21080l;
            String string3 = ApplicationC5319b.f20658h.getResources().getString(R.string.type_viewest);
            C7234l.m30616d(string3, "appContext.resources.getString(R.string.type_viewest)");
            list3.add(string3);
            List<String> list4 = this.f21080l;
            String string4 = ApplicationC5319b.f20658h.getResources().getString(R.string.type_likest);
            C7234l.m30616d(string4, "appContext.resources.getString(R.string.type_likest)");
            list4.add(string4);
            AbstractC0546j childFragmentManager = getChildFragmentManager();
            C7234l.m30616d(childFragmentManager, "childFragmentManager");
            C5298q c5298q = new C5298q(childFragmentManager, this.f21079k, this.f21080l);
            ViewPager viewPager = this.f21081m;
            if (viewPager == null) {
                return;
            }
            C7234l.m30615c(viewPager);
            viewPager.setAdapter(c5298q);
            ViewPager viewPager2 = this.f21081m;
            C7234l.m30615c(viewPager2);
            viewPager2.setOffscreenPageLimit(3);
            SlidingTabLayout slidingTabLayout = this.f21077i;
            C7234l.m30615c(slidingTabLayout);
            slidingTabLayout.setViewPager(this.f21081m);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.page_classify_group, viewGroup, false);
        this.f21075g = inflate;
        return inflate;
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        if (getArguments() != null) {
            int i = requireArguments().getInt("type", 2);
            this.f21078j = i;
            if (i != 1 && i != 2 && i != 3) {
                return;
            }
            m24544M();
        }
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: r */
    public void mo12196r() {
        super.mo12196r();
        ViewPager viewPager = this.f21081m;
        C7234l.m30615c(viewPager);
        if (viewPager.getCurrentItem() == 2) {
            C6196c.m26997t();
        }
    }
}
