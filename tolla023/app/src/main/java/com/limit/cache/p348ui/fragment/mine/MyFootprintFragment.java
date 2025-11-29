package com.limit.cache.p348ui.fragment.mine;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.widget.C3415k;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.MyFootprintFragmentAdapter;
import com.limit.cache.p341d.C5506z;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.mine.MyFootprintFragment */
/* loaded from: classes.dex */
public final class MyFootprintFragment extends BaseFragment {

    /* renamed from: c */
    public static final C5912a f24145c = new C5912a(null);

    /* renamed from: com.limit.cache.ui.fragment.mine.MyFootprintFragment$a */
    /* loaded from: classes.dex */
    public static final class C5912a {
        private C5912a() {
        }

        public /* synthetic */ C5912a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final BaseFragment m6904a() {
            return new MyFootprintFragment();
        }
    }

    /* renamed from: O */
    private final void m6911O() {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) requireView().findViewById(R.id.refreshLayout);
        smartRefreshLayout.m5268J(false);
        smartRefreshLayout.m5267K(false);
        RecyclerView recyclerView = (RecyclerView) requireView().findViewById(R.id.recyclerView);
        C5506z c5506z = C5506z.f23208a;
        Context requireContext = requireContext();
        C7603l.m1981d(requireContext, "requireContext()");
        final MyFootprintFragmentAdapter myFootprintFragmentAdapter = new MyFootprintFragmentAdapter(c5506z.m8166c(requireContext), false);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        recyclerView.m24767h(new C3415k(this.f13691b, 0, 20.0f, 20.0f));
        recyclerView.setAdapter(myFootprintFragmentAdapter);
        myFootprintFragmentAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.mine.b
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MyFootprintFragment.m6910P(MyFootprintFragmentAdapter.this, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m6910P(MyFootprintFragmentAdapter myFootprintFragmentAdapter, MyFootprintFragment myFootprintFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(myFootprintFragmentAdapter, "$adapter");
        C7603l.m1980e(myFootprintFragment, "this$0");
        C5506z.f23208a.m8168a(myFootprintFragmentAdapter.getItem(i), myFootprintFragment);
    }

    /* renamed from: Q */
    private final void m6909Q() {
        requireView().findViewById(R.id.btnBack).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.mine.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyFootprintFragment.m6908S(MyFootprintFragment.this, view);
            }
        });
        ((TextView) requireView().findViewById(R.id.tvTitle)).setText(getString(R.string.my_footprint));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m6908S(MyFootprintFragment myFootprintFragment, View view) {
        C7603l.m1980e(myFootprintFragment, "this$0");
        myFootprintFragment.requireActivity().finish();
    }

    /* renamed from: T */
    private final void m6907T() {
        m15547M(getView());
        m6909Q();
        m6911O();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_my_footprint, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m6907T();
    }
}
