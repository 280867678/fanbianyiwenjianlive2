package com.limit.cache.p343ui.fragment;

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
import com.limit.cache.p337d.C5352i;
import com.limit.shortvideo.p348dc.ActionStatus;
import com.limit.shortvideo.p348dc.AttentionData;
import com.limit.shortvideo.p348dc.PersonFollowEvent;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.C3140c;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.FollowVideoAuthorFragment */
/* loaded from: classes.dex */
public final class FollowVideoAuthorFragment extends LazyFragment {

    /* renamed from: f */
    private FollowUpAdapter f21094f;

    /* renamed from: com.limit.cache.ui.fragment.FollowVideoAuthorFragment$a */
    /* loaded from: classes.dex */
    public static final class C5537a extends AbstractC3141d<ActionStatus> {

        /* renamed from: d */
        final /* synthetic */ AttentionData f21095d;

        /* renamed from: e */
        final /* synthetic */ FollowVideoAuthorFragment f21096e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5537a(AttentionData attentionData, FollowVideoAuthorFragment followVideoAuthorFragment, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            this.f21095d = attentionData;
            this.f21096e = followVideoAuthorFragment;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(ActionStatus actionStatus) {
            C7234l.m30617e(actionStatus, "status");
            AttentionData attentionData = this.f21095d;
            boolean z = true;
            if (actionStatus.getStatus() == 1) {
                z = false;
            }
            attentionData.setAttention(z);
            FollowUpAdapter followUpAdapter = this.f21096e.f21094f;
            if (followUpAdapter != null) {
                followUpAdapter.notifyDataSetChanged();
            }
            C7759c.m32683c().mo26425l(new PersonFollowEvent(this.f21095d.getP_id(), actionStatus.getStatus()));
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.FollowVideoAuthorFragment$b */
    /* loaded from: classes.dex */
    public static final class C5538b extends AbstractC3141d<List<? extends AttentionData>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5538b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            FollowVideoAuthorFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            super.mo10575e(str);
            View view = FollowVideoAuthorFragment.this.getView();
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22393w();
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(List<AttentionData> list) {
            C7234l.m30617e(list, "list");
            View view = FollowVideoAuthorFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22393w();
            if (list.isEmpty()) {
                FollowUpAdapter followUpAdapter = FollowVideoAuthorFragment.this.f21094f;
                if (followUpAdapter != null) {
                    View view3 = FollowVideoAuthorFragment.this.getView();
                    followUpAdapter.setEmptyView(R.layout.empty_activity_two, (ViewGroup) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
                }
                View view4 = FollowVideoAuthorFragment.this.getView();
                if (view4 != null) {
                    view2 = view4.findViewById(R$id.mRefresh);
                }
                ((SmartRefreshLayout) view2).mo22392v();
            }
            FollowUpAdapter followUpAdapter2 = FollowVideoAuthorFragment.this.f21094f;
            if (followUpAdapter2 == null) {
                return;
            }
            followUpAdapter2.setNewData(list);
        }
    }

    /* renamed from: N */
    private final void m24571N(AttentionData attentionData) {
        C3140c.m14823c().mo10592m(attentionData.getP_id()).mo24599k(C1459v.m7425g(this)).mo24598d(new C5537a(attentionData, this, requireActivity()));
    }

    /* renamed from: O */
    private final void m24572O() {
        C3140c.m14823c().mo10595p().mo24599k(C1459v.m7425g(this)).mo24598d(new C5538b(getActivity()));
    }

    /* renamed from: P */
    public static final void m24573P(FollowVideoAuthorFragment followVideoAuthorFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(followVideoAuthorFragment, "this$0");
        FollowUpAdapter followUpAdapter = followVideoAuthorFragment.f21094f;
        AttentionData item = followUpAdapter == null ? null : followUpAdapter.getItem(i);
        C7234l.m30615c(item);
        C7234l.m30616d(item, "mAdapter?.getItem(position)!!");
        followVideoAuthorFragment.m24571N(item);
    }

    /* renamed from: Q */
    public static final void m24574Q(FollowVideoAuthorFragment followVideoAuthorFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(followVideoAuthorFragment, "this$0");
        FollowUpAdapter followUpAdapter = followVideoAuthorFragment.f21094f;
        AttentionData item = followUpAdapter == null ? null : followUpAdapter.getItem(i);
        C7234l.m30615c(item);
        C7234l.m30616d(item, "mAdapter?.getItem(position)!!");
        Context requireContext = followVideoAuthorFragment.requireContext();
        C7234l.m30616d(requireContext, "requireContext()");
        C5352i.m23811M(requireContext, item.getP_id());
    }

    /* renamed from: R */
    public static final void m24575R(FollowVideoAuthorFragment followVideoAuthorFragment, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(followVideoAuthorFragment, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        followVideoAuthorFragment.m24572O();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        this.f21094f = new FollowUpAdapter();
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).setLayoutManager(new LinearLayoutManager(requireContext()));
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setAdapter(this.f21094f);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).mo22351J(true);
        FollowUpAdapter followUpAdapter = this.f21094f;
        if (followUpAdapter != null) {
            followUpAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.c
                {
                    FollowVideoAuthorFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                    FollowVideoAuthorFragment.m24573P(FollowVideoAuthorFragment.this, baseQuickAdapter, view5, i);
                }
            });
        }
        FollowUpAdapter followUpAdapter2 = this.f21094f;
        if (followUpAdapter2 != null) {
            followUpAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.d
                {
                    FollowVideoAuthorFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                    FollowVideoAuthorFragment.m24574Q(FollowVideoAuthorFragment.this, baseQuickAdapter, view5, i);
                }
            });
        }
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).mo22355N(new AbstractC6176g() { // from class: com.limit.cache.ui.fragment.b
            {
                FollowVideoAuthorFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
            /* renamed from: g */
            public final void mo20900g(AbstractC6163f abstractC6163f) {
                FollowVideoAuthorFragment.m24575R(FollowVideoAuthorFragment.this, abstractC6163f);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m24572O();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
    }
}
