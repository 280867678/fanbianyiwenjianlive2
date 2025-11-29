package com.limit.cache.p342ui.fragment.mine;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.widget.C3344h;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.MyFootprintFragmentAdapter;
import com.limit.cache.p336d.C5401u;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.mine.MyFootprintFragment */
/* loaded from: classes.dex */
public final class MyFootprintFragment extends BaseFragment {

    /* renamed from: c */
    public static final C5705a f23658c = new C5705a(null);

    /* renamed from: com.limit.cache.ui.fragment.mine.MyFootprintFragment$a */
    /* loaded from: classes.dex */
    public static final class C5705a {
        private C5705a() {
        }

        public /* synthetic */ C5705a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final BaseFragment m6416a() {
            return new MyFootprintFragment();
        }
    }

    /* renamed from: K */
    private final void m6423K() {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) requireView().findViewById(R.id.refreshLayout);
        smartRefreshLayout.m5141J(false);
        smartRefreshLayout.m5140K(false);
        RecyclerView recyclerView = (RecyclerView) requireView().findViewById(R.id.recyclerView);
        C5401u c5401u = C5401u.f22925a;
        Context requireContext = requireContext();
        C7261l.m1864d(requireContext, "requireContext()");
        final MyFootprintFragmentAdapter myFootprintFragmentAdapter = new MyFootprintFragmentAdapter(c5401u.m7380d(requireContext), false);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        recyclerView.m23733h(new C3344h(this.f13549b, 0, 20.0f, 20.0f));
        recyclerView.setAdapter(myFootprintFragmentAdapter);
        myFootprintFragmentAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.mine.b
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MyFootprintFragment.m6422L(MyFootprintFragmentAdapter.this, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public static final void m6422L(MyFootprintFragmentAdapter myFootprintFragmentAdapter, MyFootprintFragment myFootprintFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(myFootprintFragmentAdapter, "$adapter");
        C7261l.m1863e(myFootprintFragment, "this$0");
        C5401u.f22925a.m7383a(myFootprintFragmentAdapter.getItem(i), myFootprintFragment);
    }

    /* renamed from: M */
    private final void m6421M() {
        requireView().findViewById(R.id.btnBack).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.mine.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyFootprintFragment.m6420N(MyFootprintFragment.this, view);
            }
        });
        ((TextView) requireView().findViewById(R.id.tvTitle)).setText(getString(R.string.my_footprint));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public static final void m6420N(MyFootprintFragment myFootprintFragment, View view) {
        C7261l.m1863e(myFootprintFragment, "this$0");
        myFootprintFragment.requireActivity().finish();
    }

    /* renamed from: O */
    private final void m6419O() {
        m14610J(getView());
        m6421M();
        m6423K();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_my_footprint, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        m6419O();
    }
}
