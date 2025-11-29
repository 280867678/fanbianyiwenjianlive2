package com.slzhibo.library.p018ui.fragment;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.p018ui.adapter.RankingAdapter;
import com.slzhibo.library.p018ui.fragment.RankingFragment;
import com.slzhibo.library.p018ui.view.dialog.GiftWallDialog;
import com.slzhibo.library.p018ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.p018ui.view.dialog.RankingAllDialog;
import com.slzhibo.library.p018ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.p018ui.view.dialog.UserNobilityAvatarDialog;
import com.slzhibo.library.p018ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.headview.RankingHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback;
import p067e.p304t.p305a.p316h.p327e.RankingFragmentPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IRankingFragmentView;
import p067e.p304t.p305a.p432i.DBUtils;
import p067e.p304t.p305a.p432i.LogEventUtils;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.fragment.RankingFragment */
/* loaded from: classes2.dex */
public class RankingFragment extends BaseFragment<RankingFragmentPresenter> implements IRankingFragmentView {

    /* renamed from: b */
    public RecyclerView f5801b;

    /* renamed from: c */
    public SmartRefreshLayout f5802c;

    /* renamed from: d */
    public RelativeLayout f5803d;

    /* renamed from: e */
    public TextView f5804e;

    /* renamed from: f */
    public RankingAdapter f5805f;

    /* renamed from: g */
    public RankingHeadView f5806g;

    /* renamed from: h */
    public int f5807h;

    /* renamed from: i */
    public String f5808i;

    /* renamed from: j */
    public boolean f5809j;

    /* renamed from: k */
    public GiftWallDialog f5810k;

    /* renamed from: l */
    public UserNobilityAvatarDialog f5811l;

    /* renamed from: m */
    public UserNormalAvatarDialog f5812m;

    /* renamed from: n */
    public UserAchieveDialog f5813n;

    /* renamed from: o */
    public Bundle f5814o;

    /* renamed from: com.slzhibo.library.ui.fragment.RankingFragment$b */
    /* loaded from: classes2.dex */
    public class C2271b extends SimpleUserCardCallback {
        public C2271b() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4235a(View view) {
            AppUtils.toNobilityOpenActivity(RankingFragment.this.mContext, null);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: b */
        public void mo4229b(AnchorEntity anchorEntity) {
            super.mo4229b(anchorEntity);
            RankingFragment.this.m16734b(anchorEntity);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4231a(UserEntity userEntity, String str) {
            super.mo4231a(userEntity, str);
            UserAchieveDialog.m14963a(userEntity, str).show(RankingFragment.this.getFragmentManager());
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.RankingFragment$c */
    /* loaded from: classes2.dex */
    public class C2272c extends SimpleUserCardCallback {
        public C2272c() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4231a(UserEntity userEntity, String str) {
            super.mo4231a(userEntity, str);
            RankingFragment.this.m16742a(userEntity, str);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: b */
        public void mo4229b(AnchorEntity anchorEntity) {
            super.mo4229b(anchorEntity);
            RankingFragment.this.m16734b(anchorEntity);
        }
    }

    /* renamed from: e */
    public final void m16725e(AnchorEntity anchorEntity) {
        AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R$string.fq_live_enter_source_ranking));
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f5807h = bundle.getInt(ConstantUtils.RESULT_ID, 4);
        this.f5808i = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.f5809j = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.k0
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                RankingFragment.this.m16722t();
            }
        });
        this.f5802c.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.c.i0
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                RankingFragment.this.m16737a(refreshLayout);
            }
        });
        this.f5805f.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.c.j0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                RankingFragment.this.m16736a(baseQuickAdapter, view2, i);
            }
        });
        this.f5805f.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.m0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                RankingFragment.this.m16731b(baseQuickAdapter, view2, i);
            }
        });
        this.f5806g.setOnUserCardCallback(new C2270a());
        this.f5804e.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RankingFragment.this.m16744a(view2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5801b = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f5802c = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5803d = (RelativeLayout) view.findViewById(R$id.rl_bottom_top_bg);
        this.f5804e = (TextView) view.findViewById(R$id.tv_bottom_top);
        this.f5804e.getPaint().setFlags(8);
        this.f5804e.getPaint().setAntiAlias(true);
        m16723r();
        this.f5803d.setVisibility(this.f5809j ? 0 : 4);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isLazyLoad() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        m16727c(true);
    }

    @Override // p067e.p304t.p305a.p311e.BaseView
    public void onResultError(int i) {
    }

    /* renamed from: q */
    public final List<AnchorEntity> m16724q() {
        ArrayList arrayList = new ArrayList();
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.nickname = null;
        arrayList.add(anchorEntity);
        return arrayList;
    }

    /* renamed from: r */
    public final void m16723r() {
        ((DefaultItemAnimator) this.f5801b.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5806g = new RankingHeadView(this.mContext);
        this.f5801b.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f5805f = new RankingAdapter(R$layout.fq_item_list_live_top_new, this.f5807h);
        this.f5801b.setAdapter(this.f5805f);
        this.f5805f.bindToRecyclerView(this.f5801b);
        this.f5805f.addHeaderView(this.f5806g);
        this.f5805f.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
    }

    public final void showDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && !baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.show(getChildFragmentManager());
        }
    }

    /* renamed from: t */
    public /* synthetic */ void m16722t() {
        m16727c(true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public RankingFragmentPresenter createPresenter() {
        return new RankingFragmentPresenter(this.mContext, this);
    }

    /* renamed from: com.slzhibo.library.ui.fragment.RankingFragment$a */
    /* loaded from: classes2.dex */
    public class C2270a extends SimpleUserCardCallback {
        public C2270a() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4233a(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                if (RankingFragment.this.f5807h == 5) {
                    RankingFragment.this.m16730c(anchorEntity);
                } else {
                    RankingFragment.this.m16725e(anchorEntity);
                }
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4234a(View view, AnchorEntity anchorEntity) {
            if (AppUtils.isAttentionUser(RankingFragment.this.mContext, anchorEntity.userId) && RankingFragment.this.f5807h != 5) {
                RankingFragment.this.m16743a(anchorEntity, view);
            }
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m16731b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (this.f5807h == 5) {
            m16730c(anchorEntity);
        } else if (anchorEntity != null && !TextUtils.isEmpty(anchorEntity.nickname)) {
            m16725e(anchorEntity);
        }
    }

    /* renamed from: c */
    public final void m16727c(boolean z) {
        if (this.f5807h == 4) {
            ((RankingFragmentPresenter) this.mPresenter).m3575a(this.mStateView, this.f5808i, z, true);
        } else {
            ((RankingFragmentPresenter) this.mPresenter).m3572b(this.mStateView, this.f5808i, z, true);
        }
    }

    /* renamed from: a */
    public static RankingFragment m16745a(int i, String str, boolean z) {
        Bundle bundle = new Bundle();
        RankingFragment rankingFragment = new RankingFragment();
        bundle.putInt(ConstantUtils.RESULT_ID, i);
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        rankingFragment.setArguments(bundle);
        return rankingFragment;
    }

    /* renamed from: c */
    public final void m16730c(AnchorEntity anchorEntity) {
        if (anchorEntity.isRankHideBoolean() && !TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
            NobilityOpenTipsDialog.m15296a(13, new View.OnClickListener() { // from class: e.t.a.h.c.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RankingFragment.this.m16735b(view);
                }
            }).show(getChildFragmentManager());
        } else if (AppUtils.isNobilityUser(anchorEntity.nobilityType)) {
            if (this.f5811l == null) {
                this.f5811l = UserNobilityAvatarDialog.m14912a(anchorEntity, 2, false, false, false, new C2271b());
                this.f5811l.show(getChildFragmentManager());
                return;
            }
            this.f5814o = new Bundle();
            this.f5814o.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, false);
            this.f5814o.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
            this.f5814o.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
            this.f5814o.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
            this.f5814o.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
            this.f5811l.setArguments(this.f5814o);
            showDialogFragment(this.f5811l);
        } else if (this.f5812m == null) {
            this.f5812m = UserNormalAvatarDialog.m14866a(anchorEntity, 2, false, false, false, new C2272c());
            this.f5812m.show(getChildFragmentManager());
        } else {
            this.f5814o = new Bundle();
            this.f5814o.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, false);
            this.f5814o.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
            this.f5814o.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
            this.f5814o.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
            this.f5814o.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
            this.f5812m.setArguments(this.f5814o);
            showDialogFragment(this.f5812m);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m16735b(View view) {
        AppUtils.toNobilityOpenActivity(this.mContext, null);
    }

    /* renamed from: b */
    public final void m16734b(AnchorEntity anchorEntity) {
        if (this.f5810k == null) {
            this.f5810k = GiftWallDialog.m15706a(anchorEntity, true);
            this.f5810k.show(getChildFragmentManager());
            return;
        }
        this.f5814o = new Bundle();
        this.f5814o.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        this.f5814o.putBoolean(ConstantUtils.RESULT_FLAG, true);
        this.f5810k.setArguments(this.f5814o);
        showDialogFragment(this.f5810k);
    }

    /* renamed from: a */
    public /* synthetic */ void m16737a(RefreshLayout refreshLayout) {
        m16727c(false);
        this.f5802c.finishRefresh();
    }

    /* renamed from: a */
    public /* synthetic */ void m16736a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity;
        if (view.getId() == R$id.tv_attention && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i)) != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.userId)) {
            m16743a(anchorEntity, view);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16744a(View view) {
        RankingAllDialog.m15016a(this.f5807h, new p067e.p304t.p305a.p316h.p324c.RankingFragment(this)).show(getChildFragmentManager());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRankingFragmentView
    /* renamed from: a */
    public void mo3059a(List<AnchorEntity> list, boolean z) {
        if (list != null) {
            this.f5806g.m14478a(list, this.f5807h);
            if (list.size() == 1) {
                this.f5805f.setNewData(m16724q());
            } else if (list.size() >= 1) {
                this.f5805f.setNewData(list.subList(1, list.size()));
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRankingFragmentView
    /* renamed from: a */
    public void mo3060a() {
        EventBus.m309d().m312b(new AttentionEvent());
    }

    /* renamed from: a */
    public final void m16743a(AnchorEntity anchorEntity, View view) {
        boolean z = !AppUtils.isAttentionAnchor(anchorEntity.userId) ? 1 : 0;
        showToast(z ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
        view.setSelected(z);
        DBUtils.m1551a(anchorEntity.userId, z);
        ((RankingFragmentPresenter) this.mPresenter).m3573a(anchorEntity.userId, z ? 1 : 0);
        LogEventUtils.m1169a(anchorEntity.openId, anchorEntity.appId, getString(R$string.fq_home_hot), anchorEntity.expGrade, anchorEntity.nickname, getString(R$string.fq_live_enter_source_ranking), z, anchorEntity.liveId);
    }

    /* renamed from: a */
    public final void m16742a(UserEntity userEntity, String str) {
        if (this.f5813n == null) {
            this.f5813n = UserAchieveDialog.m14962a(userEntity, str, true);
            this.f5813n.show(getChildFragmentManager());
            return;
        }
        this.f5814o = new Bundle();
        this.f5814o.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        this.f5814o.putString(ConstantUtils.RESULT_COUNT, str);
        this.f5814o.putBoolean(ConstantUtils.RESULT_FLAG, true);
        this.f5813n.setArguments(this.f5814o);
        showDialogFragment(this.f5813n);
    }
}
