package com.limit.cache.p342ui.fragment;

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
import com.limit.cache.p336d.C5377i;
import com.limit.shortvideo.p347dc.ActionStatus;
import com.limit.shortvideo.p347dc.AttentionData;
import com.limit.shortvideo.p347dc.PersonFollowEvent;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.C3158c;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.FollowVideoAuthorFragment */
/* loaded from: classes.dex */
public final class FollowVideoAuthorFragment extends LazyFragment {

    /* renamed from: f */
    private FollowUpAdapter f23246f;

    /* renamed from: com.limit.cache.ui.fragment.FollowVideoAuthorFragment$a */
    /* loaded from: classes.dex */
    public static final class C5563a extends AbstractC3159d<ActionStatus> {

        /* renamed from: d */
        final /* synthetic */ AttentionData f23247d;

        /* renamed from: e */
        final /* synthetic */ FollowVideoAuthorFragment f23248e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5563a(AttentionData attentionData, FollowVideoAuthorFragment followVideoAuthorFragment, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            this.f23247d = attentionData;
            this.f23248e = followVideoAuthorFragment;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(ActionStatus actionStatus) {
            C7261l.m1863e(actionStatus, "status");
            AttentionData attentionData = this.f23247d;
            boolean z = true;
            if (actionStatus.getStatus() == 1) {
                z = false;
            }
            attentionData.setAttention(z);
            FollowUpAdapter followUpAdapter = this.f23248e.f23246f;
            if (followUpAdapter != null) {
                followUpAdapter.notifyDataSetChanged();
            }
            C7786c.m177c().m168l(new PersonFollowEvent(this.f23247d.getP_id(), actionStatus.getStatus()));
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.FollowVideoAuthorFragment$b */
    /* loaded from: classes.dex */
    public static final class C5564b extends AbstractC3159d<List<? extends AttentionData>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5564b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            FollowVideoAuthorFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            super.mo5438e(str);
            View view = FollowVideoAuthorFragment.this.getView();
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(List<AttentionData> list) {
            C7261l.m1863e(list, "list");
            View view = FollowVideoAuthorFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
            if (list.isEmpty()) {
                FollowUpAdapter followUpAdapter = FollowVideoAuthorFragment.this.f23246f;
                if (followUpAdapter != null) {
                    View view3 = FollowVideoAuthorFragment.this.getView();
                    followUpAdapter.setEmptyView(R.layout.empty_activity_two, (ViewGroup) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
                }
                View view4 = FollowVideoAuthorFragment.this.getView();
                if (view4 != null) {
                    view2 = view4.findViewById(R$id.mRefresh);
                }
                ((SmartRefreshLayout) view2).m5116v();
            }
            FollowUpAdapter followUpAdapter2 = FollowVideoAuthorFragment.this.f23246f;
            if (followUpAdapter2 == null) {
                return;
            }
            followUpAdapter2.setNewData(list);
        }
    }

    /* renamed from: N */
    private final void m6899N(AttentionData attentionData) {
        C3158c.m14947c().m14930m(attentionData.getP_id()).m2454k(C1477v.m20620g(this)).mo2376d(new C5563a(attentionData, this, requireActivity()));
    }

    /* renamed from: O */
    private final void m6898O() {
        C3158c.m14947c().m14927p().m2454k(C1477v.m20620g(this)).mo2376d(new C5564b(getActivity()));
    }

    /* renamed from: P */
    public static final void m6897P(FollowVideoAuthorFragment followVideoAuthorFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(followVideoAuthorFragment, "this$0");
        FollowUpAdapter followUpAdapter = followVideoAuthorFragment.f23246f;
        AttentionData item = followUpAdapter == null ? null : followUpAdapter.getItem(i);
        C7261l.m1865c(item);
        C7261l.m1864d(item, "mAdapter?.getItem(position)!!");
        followVideoAuthorFragment.m6899N(item);
    }

    /* renamed from: Q */
    public static final void m6896Q(FollowVideoAuthorFragment followVideoAuthorFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(followVideoAuthorFragment, "this$0");
        FollowUpAdapter followUpAdapter = followVideoAuthorFragment.f23246f;
        AttentionData item = followUpAdapter == null ? null : followUpAdapter.getItem(i);
        C7261l.m1865c(item);
        C7261l.m1864d(item, "mAdapter?.getItem(position)!!");
        Context requireContext = followVideoAuthorFragment.requireContext();
        C7261l.m1864d(requireContext, "requireContext()");
        C5377i.m7525M(requireContext, item.getP_id());
    }

    /* renamed from: R */
    public static final void m6895R(FollowVideoAuthorFragment followVideoAuthorFragment, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(followVideoAuthorFragment, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        followVideoAuthorFragment.m6898O();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        this.f23246f = new FollowUpAdapter();
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).setLayoutManager(new LinearLayoutManager(requireContext()));
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setAdapter(this.f23246f);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5141J(true);
        FollowUpAdapter followUpAdapter = this.f23246f;
        if (followUpAdapter != null) {
            followUpAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.c
                {
                    FollowVideoAuthorFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                    FollowVideoAuthorFragment.m6897P(FollowVideoAuthorFragment.this, baseQuickAdapter, view5, i);
                }
            });
        }
        FollowUpAdapter followUpAdapter2 = this.f23246f;
        if (followUpAdapter2 != null) {
            followUpAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.d
                {
                    FollowVideoAuthorFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                    FollowVideoAuthorFragment.m6896Q(FollowVideoAuthorFragment.this, baseQuickAdapter, view5, i);
                }
            });
        }
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).m5137N(new AbstractC6203g() { // from class: com.limit.cache.ui.fragment.b
            {
                FollowVideoAuthorFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
            /* renamed from: g */
            public final void mo5089g(AbstractC6190f abstractC6190f) {
                FollowVideoAuthorFragment.m6895R(FollowVideoAuthorFragment.this, abstractC6190f);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6898O();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
    }
}
