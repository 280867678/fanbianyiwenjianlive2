package com.slzhibo.library.p018ui.fragment;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ShowCurrentTopEvent;
import com.slzhibo.library.model.event.WeekStarAnchorEvent;
import com.slzhibo.library.p018ui.adapter.WeekStarRankingAnchorAdapter;
import com.slzhibo.library.p018ui.fragment.RankingWeekStarAnchorFragment;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.WrapContentHeightViewPager;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnUserCardCallback;
import p067e.p304t.p305a.p316h.p327e.WeekStarRankingAnchorPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IWeekStarRankingAnchorView;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.fragment.RankingWeekStarAnchorFragment */
/* loaded from: classes2.dex */
public class RankingWeekStarAnchorFragment extends BaseFragment<WeekStarRankingAnchorPresenter> implements IWeekStarRankingAnchorView {

    /* renamed from: b */
    public RecyclerView f5828b;

    /* renamed from: c */
    public LinearLayout f5829c;

    /* renamed from: d */
    public TextView f5830d;

    /* renamed from: e */
    public TextView f5831e;

    /* renamed from: f */
    public TextView f5832f;

    /* renamed from: g */
    public TextView f5833g;

    /* renamed from: h */
    public TextView f5834h;

    /* renamed from: i */
    public TextView f5835i;

    /* renamed from: j */
    public ImageView f5836j;

    /* renamed from: k */
    public ImageView f5837k;

    /* renamed from: l */
    public TextView f5838l;

    /* renamed from: m */
    public TextView f5839m;

    /* renamed from: n */
    public LinearLayout f5840n;

    /* renamed from: p */
    public WeekStarRankingAnchorAdapter f5842p;

    /* renamed from: q */
    public List<WeekStarAnchorEntity> f5843q;

    /* renamed from: r */
    public String f5844r;

    /* renamed from: s */
    public AnchorEntity f5845s;

    /* renamed from: o */
    public WrapContentHeightViewPager f5841o = null;

    /* renamed from: t */
    public boolean f5846t = false;

    /* renamed from: u */
    public boolean f5847u = true;

    /* renamed from: v */
    public String f5848v = "--";

    /* renamed from: w */
    public OnUserCardCallback f5849w = null;

    /* renamed from: com.slzhibo.library.ui.fragment.RankingWeekStarAnchorFragment$a */
    /* loaded from: classes2.dex */
    public class C2275a implements BaseQuickAdapter.OnItemClickListener {
        public C2275a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            WeekStarAnchorEntity weekStarAnchorEntity = (WeekStarAnchorEntity) baseQuickAdapter.getItem(i);
            if (weekStarAnchorEntity != null) {
                if (RankingWeekStarAnchorFragment.this.f5847u) {
                    LiveEntity formatLiveEntity = AppUtils.formatLiveEntity(weekStarAnchorEntity);
                    if (formatLiveEntity != null && !TextUtils.isEmpty(formatLiveEntity.liveId)) {
                        AppUtils.startSLLiveActivity(RankingWeekStarAnchorFragment.this.mContext, formatLiveEntity, "2", RankingWeekStarAnchorFragment.this.getString(R$string.fq_live_enter_source_week_star_ranking));
                        return;
                    }
                    return;
                }
                RankingWeekStarAnchorFragment.this.m16699f(weekStarAnchorEntity);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWeekStarRankingAnchorView
    /* renamed from: U */
    public void mo3138U() {
        m16700e(null);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWeekStarRankingAnchorView
    /* renamed from: a */
    public void mo3135a(boolean z) {
    }

    /* renamed from: c */
    public final UserEntity m16702c(WeekStarAnchorEntity weekStarAnchorEntity) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(weekStarAnchorEntity.userId);
        userEntity.setAvatar(weekStarAnchorEntity.avatar);
        userEntity.setName(weekStarAnchorEntity.name);
        userEntity.setSex(weekStarAnchorEntity.sex);
        userEntity.setExpGrade(weekStarAnchorEntity.expGrade);
        userEntity.setGuardType(NumberUtils.string2int(weekStarAnchorEntity.guardType));
        userEntity.setRole(weekStarAnchorEntity.role);
        userEntity.setNobilityType(weekStarAnchorEntity.nobilityType);
        userEntity.setLiveId(weekStarAnchorEntity.liveId);
        userEntity.setOpenId(weekStarAnchorEntity.openId);
        userEntity.setAppId(weekStarAnchorEntity.appId);
        userEntity.setLiveStatus(weekStarAnchorEntity.isLiving);
        userEntity.isRankHide = weekStarAnchorEntity.isRankHide;
        return userEntity;
    }

    /* renamed from: d */
    public final String m16701d(WeekStarAnchorEntity weekStarAnchorEntity) {
        return this.f5846t ? this.mContext.getString(R$string.fq_week_star_send, weekStarAnchorEntity.giftNum) : this.mContext.getString(R$string.fq_week_star_receive, weekStarAnchorEntity.anchorStarGiftNum);
    }

    /* renamed from: e */
    public final void m16700e(WeekStarAnchorEntity weekStarAnchorEntity) {
        int i = 8;
        if (this.f5846t && AppUtils.isVisitor()) {
            this.f5830d.setText(this.f5848v);
            this.f5831e.setText(R$string.fq_not_login_user);
            this.f5833g.setText(R$string.fq_not_ranking);
            this.f5832f.setVisibility(8);
            this.f5834h.setVisibility(8);
            this.f5837k.setVisibility(8);
            GlideUtils.loadAvatar(this.mContext, this.f5836j, R$drawable.fq_ic_placeholder_avatar_white);
        } else if (weekStarAnchorEntity != null) {
            String a = m16714a(weekStarAnchorEntity.rank);
            boolean equals = TextUtils.equals(a, this.f5848v);
            this.f5830d.setText(a);
            if (!equals) {
                this.f5831e.setText(AppUtils.formatUserNickName(this.f5846t ? weekStarAnchorEntity.name : weekStarAnchorEntity.anchorName));
                this.f5832f.setText(AppUtils.formatUserNickName(weekStarAnchorEntity.name));
                this.f5833g.setText(equals ? getString(R$string.fq_not_ranking) : m16701d(weekStarAnchorEntity));
                int i2 = 0;
                this.f5834h.setText(this.mContext.getString(R$string.fq_week_star_assists, weekStarAnchorEntity.userStarGiftNum));
                this.f5832f.setVisibility((this.f5846t || equals) ? 8 : 0);
                TextView textView = this.f5834h;
                if (!this.f5846t && !equals) {
                    i = 0;
                }
                textView.setVisibility(i);
                ImageView imageView = this.f5837k;
                if (!AppUtils.isLiving(weekStarAnchorEntity.liveStatus)) {
                    i2 = 4;
                }
                imageView.setVisibility(i2);
                GlideUtils.loadAvatar(this.mContext, this.f5836j, weekStarAnchorEntity.avatar);
                GlideUtils.loadLivingGif(this.mContext, this.f5837k);
            } else if (this.f5846t) {
                m16696t();
            } else {
                m16697r();
            }
        } else if (this.f5846t) {
            m16696t();
        } else {
            m16697r();
        }
    }

    /* renamed from: f */
    public final void m16699f(WeekStarAnchorEntity weekStarAnchorEntity) {
        if (this.f5849w != null) {
            if (!this.f5846t) {
                AnchorEntity b = m16704b(weekStarAnchorEntity);
                if (b != null && !TextUtils.isEmpty(b.liveId)) {
                    this.f5849w.mo4233a(b);
                }
            } else if (AppUtils.isLiving(weekStarAnchorEntity.liveStatus)) {
                AnchorEntity b2 = m16704b(weekStarAnchorEntity);
                if (b2 != null && !TextUtils.isEmpty(b2.liveId)) {
                    this.f5849w.mo4233a(b2);
                }
            } else {
                if (TextUtils.equals(weekStarAnchorEntity.role, "1")) {
                    weekStarAnchorEntity.role = "2";
                }
                this.f5849w.mo4232a(m16702c(weekStarAnchorEntity));
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f5844r = bundle.getString(ConstantUtils.RESULT_ID);
        this.f5845s = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        boolean z = false;
        this.f5846t = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        if (this.f5849w == null) {
            z = true;
        }
        this.f5847u = z;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking_week_star_anchor;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f5842p.setOnItemClickListener(new C2275a());
        this.f5835i.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RankingWeekStarAnchorFragment.this.m16713a(view2);
            }
        });
        this.f5839m.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RankingWeekStarAnchorFragment.this.m16705b(view2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        WrapContentHeightViewPager wrapContentHeightViewPager;
        if (this.f5847u && (wrapContentHeightViewPager = this.f5841o) != null) {
            wrapContentHeightViewPager.setViewForPosition(view, getArguments().getInt(ConstantUtils.RESULT_COUNT, 0));
        }
        this.f5828b = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f5829c = (LinearLayout) view.findViewById(R$id.ll_bottom_bg);
        this.f5830d = (TextView) view.findViewById(R$id.tv_index);
        this.f5831e = (TextView) view.findViewById(R$id.tv_ranking_anchor);
        this.f5832f = (TextView) view.findViewById(R$id.tv_ranking_user);
        this.f5833g = (TextView) view.findViewById(R$id.tv_receive_count);
        this.f5834h = (TextView) view.findViewById(R$id.tv_contribution_count);
        this.f5835i = (TextView) view.findViewById(R$id.tv_current_top_10);
        this.f5836j = (ImageView) view.findViewById(R$id.iv_ranking_avatar);
        this.f5837k = (ImageView) view.findViewById(R$id.iv_ranking_live);
        this.f5838l = (TextView) view.findViewById(R$id.tv_loading);
        this.f5839m = (TextView) view.findViewById(R$id.tv_fail);
        this.f5840n = (LinearLayout) view.findViewById(R$id.ll_content_view);
        m16698q();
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
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof ShowCurrentTopEvent) {
            if (this.f5843q != null) {
                this.f5835i.setVisibility(8);
                this.f5842p.setNewData(this.f5843q);
            }
        } else if ((baseEvent instanceof WeekStarAnchorEvent) && !TextUtils.isEmpty(this.f5844r) && TextUtils.equals(this.f5844r, ((WeekStarAnchorEvent) baseEvent).markId)) {
            m16706a(true, false);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        if (TextUtils.isEmpty(this.f5844r)) {
            ((WeekStarRankingAnchorPresenter) this.mPresenter).m3813a(this.f5840n, this.f5838l, this.f5839m, true, true);
            return;
        }
        m16706a(true, true);
        if (!this.f5847u) {
            AnchorEntity anchorEntity = this.f5845s;
            ((WeekStarRankingAnchorPresenter) this.mPresenter).m3810a(this.f5846t, this.f5844r, anchorEntity == null ? "" : anchorEntity.userId);
        }
    }

    /* renamed from: q */
    public final void m16698q() {
        this.f5828b.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f5842p = new WeekStarRankingAnchorAdapter(R$layout.fq_item_list_week_star_ranking, this.f5846t);
        this.f5828b.setAdapter(this.f5842p);
        this.f5842p.bindToRecyclerView(this.f5828b);
        this.f5842p.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
    }

    /* renamed from: r */
    public final void m16697r() {
        if (this.f5845s != null) {
            this.f5830d.setText(m16714a(-1));
            this.f5831e.setText(AppUtils.formatUserNickName(this.f5845s.nickname));
            this.f5833g.setText(R$string.fq_not_ranking);
            this.f5832f.setVisibility(8);
            this.f5834h.setVisibility(8);
            this.f5837k.setVisibility(8);
            GlideUtils.loadAvatar(this.mContext, this.f5836j, this.f5845s.avatar);
        }
    }

    /* renamed from: t */
    public final void m16696t() {
        this.f5830d.setText(m16714a(-1));
        this.f5831e.setText(AppUtils.formatUserNickName(UserInfoManager.getInstance().getUserNickname()));
        this.f5833g.setText(R$string.fq_not_ranking);
        this.f5832f.setVisibility(8);
        this.f5834h.setVisibility(8);
        this.f5837k.setVisibility(8);
        GlideUtils.loadAvatar(this.mContext, this.f5836j, UserInfoManager.getInstance().getAvatar());
    }

    /* renamed from: b */
    public /* synthetic */ void m16705b(View view) {
        m16706a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public WeekStarRankingAnchorPresenter createPresenter() {
        return new WeekStarRankingAnchorPresenter(this.mContext, this);
    }

    /* renamed from: a */
    public static RankingWeekStarAnchorFragment m16707a(String str, boolean z, int i, WrapContentHeightViewPager wrapContentHeightViewPager) {
        Bundle bundle = new Bundle();
        RankingWeekStarAnchorFragment rankingWeekStarAnchorFragment = new RankingWeekStarAnchorFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putInt(ConstantUtils.RESULT_COUNT, i);
        rankingWeekStarAnchorFragment.setArguments(bundle);
        rankingWeekStarAnchorFragment.m16709a(wrapContentHeightViewPager);
        return rankingWeekStarAnchorFragment;
    }

    /* renamed from: b */
    public final AnchorEntity m16704b(WeekStarAnchorEntity weekStarAnchorEntity) {
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.liveId = weekStarAnchorEntity.liveId;
        anchorEntity.userId = weekStarAnchorEntity.anchorId;
        anchorEntity.avatar = weekStarAnchorEntity.avatar;
        anchorEntity.sex = weekStarAnchorEntity.sex;
        anchorEntity.nickname = weekStarAnchorEntity.anchorName;
        anchorEntity.expGrade = weekStarAnchorEntity.expGrade;
        return anchorEntity;
    }

    /* renamed from: a */
    public static RankingWeekStarAnchorFragment m16712a(AnchorEntity anchorEntity, String str, boolean z, OnUserCardCallback mVar) {
        Bundle bundle = new Bundle();
        RankingWeekStarAnchorFragment rankingWeekStarAnchorFragment = new RankingWeekStarAnchorFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        rankingWeekStarAnchorFragment.setArguments(bundle);
        rankingWeekStarAnchorFragment.m16708a(mVar);
        return rankingWeekStarAnchorFragment;
    }

    /* renamed from: a */
    public /* synthetic */ void m16713a(View view) {
        this.f5835i.setVisibility(8);
        SysConfigInfoManager.getInstance().setEnableShowCurrentTop10(true);
        EventBus.m309d().m320a(new ShowCurrentTopEvent());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWeekStarRankingAnchorView
    /* renamed from: a */
    public void mo3136a(List<WeekStarAnchorEntity> list, boolean z) {
        if (list != null) {
            int i = 0;
            if (this.f5849w != null) {
                this.f5842p.setNewData(list);
            } else if (SysConfigInfoManager.getInstance().isEnableShowCurrentTop10()) {
                this.f5835i.setVisibility(8);
                this.f5842p.setNewData(list);
            } else if (list.size() > 5) {
                this.f5843q = list;
                this.f5835i.setVisibility(0);
                this.f5842p.setNewData(list.subList(0, 5));
            } else {
                this.f5835i.setVisibility(8);
                this.f5842p.setNewData(list);
            }
            LinearLayout linearLayout = this.f5829c;
            if (this.f5847u || TextUtils.isEmpty(this.f5844r) || list.isEmpty()) {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWeekStarRankingAnchorView
    /* renamed from: a */
    public void mo3137a(WeekStarAnchorEntity weekStarAnchorEntity) {
        m16700e(weekStarAnchorEntity);
    }

    /* renamed from: a */
    public final void m16706a(boolean z, boolean z2) {
        ((WeekStarRankingAnchorPresenter) this.mPresenter).m3808a(this.f5847u, this.f5846t, this.f5844r, this.f5840n, this.f5838l, this.f5839m, z, z2);
    }

    /* renamed from: a */
    public void m16708a(OnUserCardCallback mVar) {
        this.f5849w = mVar;
    }

    /* renamed from: a */
    public void m16709a(WrapContentHeightViewPager wrapContentHeightViewPager) {
        this.f5841o = wrapContentHeightViewPager;
    }

    /* renamed from: a */
    public final String m16714a(int i) {
        if (i <= 0) {
            return this.f5848v;
        }
        return i > 99 ? "99+" : String.valueOf(i);
    }
}
