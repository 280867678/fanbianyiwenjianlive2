package com.limit.cache.p348ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.R$id;
import com.limit.cache.adapter.FollowUpAdapter;
import com.limit.cache.p341d.C5477j;
import com.limit.shortvideo.p352dc.ActionStatus;
import com.limit.shortvideo.p352dc.AttentionData;
import com.limit.shortvideo.p352dc.PersonFollowEvent;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.FollowVideoAuthorFragment */
/* loaded from: classes.dex */
public final class FollowVideoAuthorFragment extends LazyFragment {

    /* renamed from: f */
    private FollowUpAdapter f23610f;

    /* renamed from: com.limit.cache.ui.fragment.FollowVideoAuthorFragment$a */
    /* loaded from: classes.dex */
    public static final class C5712a extends AbstractC3183d<ActionStatus> {

        /* renamed from: d */
        final /* synthetic */ AttentionData f23611d;

        /* renamed from: e */
        final /* synthetic */ FollowVideoAuthorFragment f23612e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5712a(AttentionData attentionData, FollowVideoAuthorFragment followVideoAuthorFragment, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            this.f23611d = attentionData;
            this.f23612e = followVideoAuthorFragment;
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(ActionStatus actionStatus) {
            C7603l.m1980e(actionStatus, "status");
            AttentionData attentionData = this.f23611d;
            boolean z = true;
            if (actionStatus.getStatus() == 1) {
                z = false;
            }
            attentionData.setAttention(z);
            FollowUpAdapter followUpAdapter = this.f23612e.f23610f;
            if (followUpAdapter != null) {
                followUpAdapter.notifyDataSetChanged();
            }
            C8162c.m177c().m168l(new PersonFollowEvent(this.f23611d.getP_id(), actionStatus.getStatus()));
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.FollowVideoAuthorFragment$b */
    /* loaded from: classes.dex */
    public static final class C5713b extends AbstractC3183d<List<? extends AttentionData>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5713b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            FollowVideoAuthorFragment.this = r1;
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            super.mo5613e(str);
            View view = FollowVideoAuthorFragment.this.getView();
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(List<AttentionData> list) {
            C7603l.m1980e(list, "list");
            View view = FollowVideoAuthorFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            if (list.isEmpty()) {
                FollowUpAdapter followUpAdapter = FollowVideoAuthorFragment.this.f23610f;
                if (followUpAdapter != null) {
                    View view3 = FollowVideoAuthorFragment.this.getView();
                    followUpAdapter.setEmptyView(R.layout.empty_activity_two, (ViewGroup) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
                }
                View view4 = FollowVideoAuthorFragment.this.getView();
                if (view4 != null) {
                    view2 = view4.findViewById(R$id.mRefresh);
                }
                ((SmartRefreshLayout) view2).m5243v();
            }
            FollowUpAdapter followUpAdapter2 = FollowVideoAuthorFragment.this.f23610f;
            if (followUpAdapter2 == null) {
                return;
            }
            followUpAdapter2.setNewData(list);
        }
    }

    /* renamed from: S */
    private final void m7542S(AttentionData attentionData) {
        C3182c.m15947d().m15920s(attentionData.getP_id()).m2583k(C1493w.m21633g(this)).mo2505d(new C5712a(attentionData, this, requireActivity()));
    }

    /* renamed from: T */
    private final void m7541T() {
        C3182c.m15947d().m15916w().m2583k(C1493w.m21633g(this)).mo2505d(new C5713b(getActivity()));
    }

    /* renamed from: U */
    public static final void m7540U(FollowVideoAuthorFragment followVideoAuthorFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(followVideoAuthorFragment, "this$0");
        FollowUpAdapter followUpAdapter = followVideoAuthorFragment.f23610f;
        AttentionData item = followUpAdapter == null ? null : followUpAdapter.getItem(i);
        C7603l.m1982c(item);
        C7603l.m1981d(item, "mAdapter?.getItem(position)!!");
        followVideoAuthorFragment.m7542S(item);
    }

    /* renamed from: V */
    public static final void m7539V(FollowVideoAuthorFragment followVideoAuthorFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(followVideoAuthorFragment, "this$0");
        FollowUpAdapter followUpAdapter = followVideoAuthorFragment.f23610f;
        AttentionData item = followUpAdapter == null ? null : followUpAdapter.getItem(i);
        C7603l.m1982c(item);
        C7603l.m1981d(item, "mAdapter?.getItem(position)!!");
        Context requireContext = followVideoAuthorFragment.requireContext();
        C7603l.m1981d(requireContext, "requireContext()");
        C5477j.m8324S(requireContext, item.getP_id());
    }

    /* renamed from: W */
    public static final void m7538W(FollowVideoAuthorFragment followVideoAuthorFragment, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(followVideoAuthorFragment, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        followVideoAuthorFragment.m7541T();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        this.f23610f = new FollowUpAdapter();
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).setLayoutManager(new LinearLayoutManager(requireContext()));
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setAdapter(this.f23610f);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5268J(true);
        FollowUpAdapter followUpAdapter = this.f23610f;
        if (followUpAdapter != null) {
            followUpAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.e
                {
                    FollowVideoAuthorFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                    FollowVideoAuthorFragment.m7540U(FollowVideoAuthorFragment.this, baseQuickAdapter, view5, i);
                }
            });
        }
        FollowUpAdapter followUpAdapter2 = this.f23610f;
        if (followUpAdapter2 != null) {
            followUpAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.f
                {
                    FollowVideoAuthorFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                    FollowVideoAuthorFragment.m7539V(FollowVideoAuthorFragment.this, baseQuickAdapter, view5, i);
                }
            });
        }
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.fragment.d
            {
                FollowVideoAuthorFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                FollowVideoAuthorFragment.m7538W(FollowVideoAuthorFragment.this, abstractC6532f);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7541T();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
    }
}
