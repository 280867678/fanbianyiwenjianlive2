package com.limit.cache.p343ui.fragment.mine;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.widget.C3326h;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.MyFootprintFragmentAdapter;
import com.limit.cache.p337d.C5376u;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.mine.MyFootprintFragment */
/* loaded from: classes.dex */
public final class MyFootprintFragment extends BaseFragment {

    /* renamed from: c */
    public static final C5679a f21506c = new C5679a(null);

    /* renamed from: com.limit.cache.ui.fragment.mine.MyFootprintFragment$a */
    /* loaded from: classes.dex */
    public static final class C5679a {
        private C5679a() {
        }

        public /* synthetic */ C5679a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final BaseFragment mo21380a() {
            return new MyFootprintFragment();
        }
    }

    /* renamed from: K */
    private final void m25235K() {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) requireView().findViewById(R.id.refreshLayout);
        smartRefreshLayout.mo22351J(false);
        smartRefreshLayout.mo22352K(false);
        RecyclerView recyclerView = (RecyclerView) requireView().findViewById(R.id.recyclerView);
        C5376u c5376u = C5376u.f20772a;
        Context requireContext = requireContext();
        C7234l.m30616d(requireContext, "requireContext()");
        final MyFootprintFragmentAdapter myFootprintFragmentAdapter = new MyFootprintFragmentAdapter(c5376u.mo20869d(requireContext), false);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        recyclerView.mo3835h(new C3326h(this.f13543b, 0, 20.0f, 20.0f));
        recyclerView.setAdapter(myFootprintFragmentAdapter);
        myFootprintFragmentAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.mine.b
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MyFootprintFragment.m25236L(MyFootprintFragmentAdapter.this, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public static final void m25236L(MyFootprintFragmentAdapter myFootprintFragmentAdapter, MyFootprintFragment myFootprintFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(myFootprintFragmentAdapter, "$adapter");
        C7234l.m30617e(myFootprintFragment, "this$0");
        C5376u.f20772a.mo20866a(myFootprintFragmentAdapter.getItem(i), myFootprintFragment);
    }

    /* renamed from: M */
    private final void m25237M() {
        requireView().findViewById(R.id.btnBack).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.mine.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyFootprintFragment.m25238N(MyFootprintFragment.this, view);
            }
        });
        ((TextView) requireView().findViewById(R.id.tvTitle)).setText(getString(R.string.my_footprint));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public static final void m25238N(MyFootprintFragment myFootprintFragment, View view) {
        C7234l.m30617e(myFootprintFragment, "this$0");
        myFootprintFragment.requireActivity().finish();
    }

    /* renamed from: O */
    private final void m25239O() {
        mo12192J(getView());
        m25237M();
        m25235K();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_my_footprint, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        m25239O();
    }
}
