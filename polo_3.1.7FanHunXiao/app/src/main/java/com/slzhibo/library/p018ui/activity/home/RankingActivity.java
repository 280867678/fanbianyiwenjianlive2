package com.slzhibo.library.p018ui.activity.home;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LiveTopAttentionEvent;
import com.slzhibo.library.p018ui.activity.home.RankingActivity;
import com.slzhibo.library.p018ui.adapter.RankingAdapter;
import com.slzhibo.library.p018ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.p018ui.view.dialog.RankingAllDialog;
import com.slzhibo.library.p018ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.p018ui.view.dialog.UserNobilityAvatarDialog;
import com.slzhibo.library.p018ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.p018ui.view.headview.RankingHeadView;
import com.slzhibo.library.p018ui.view.widget.LoadingView;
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
import p067e.p304t.p305a.p316h.p327e.RankingPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IRankingView;
import p067e.p304t.p305a.p432i.DBUtils;
import p067e.p304t.p305a.p432i.LogEventUtils;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.home.RankingActivity */
/* loaded from: classes2.dex */
public class RankingActivity extends BaseActivity<RankingPresenter> implements IRankingView {

    /* renamed from: A */
    public int f4710A = 4;

    /* renamed from: B */
    public int f4711B = 1;

    /* renamed from: C */
    public SparseArray<List<AnchorEntity>> f4712C = new SparseArray<>();

    /* renamed from: n */
    public TextView f4713n;

    /* renamed from: o */
    public TextView f4714o;

    /* renamed from: p */
    public TextView f4715p;

    /* renamed from: q */
    public TextView f4716q;

    /* renamed from: r */
    public TextView f4717r;

    /* renamed from: s */
    public RecyclerView f4718s;

    /* renamed from: t */
    public SmartRefreshLayout f4719t;

    /* renamed from: u */
    public LinearLayout f4720u;

    /* renamed from: v */
    public RelativeLayout f4721v;

    /* renamed from: w */
    public LoadingView f4722w;

    /* renamed from: x */
    public LinearLayout f4723x;

    /* renamed from: y */
    public RankingAdapter f4724y;

    /* renamed from: z */
    public RankingHeadView f4725z;

    /* renamed from: com.slzhibo.library.ui.activity.home.RankingActivity$b */
    /* loaded from: classes2.dex */
    public class C1991b extends SimpleUserCardCallback {
        public C1991b() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4235a(View view) {
            AppUtils.toNobilityOpenActivity(RankingActivity.this.f4601c, null);
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4231a(UserEntity userEntity, String str) {
            super.mo4231a(userEntity, str);
            UserAchieveDialog.m14963a(userEntity, str).show(RankingActivity.this.getSupportFragmentManager());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.RankingActivity$c */
    /* loaded from: classes2.dex */
    public class C1992c extends SimpleUserCardCallback {
        public C1992c() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4231a(UserEntity userEntity, String str) {
            super.mo4231a(userEntity, str);
            UserAchieveDialog.m14963a(userEntity, str).show(RankingActivity.this.getSupportFragmentManager());
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: b */
        public void mo4229b(AnchorEntity anchorEntity) {
            super.mo4229b(anchorEntity);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_ranking;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4713n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.m18329a(view);
            }
        });
        this.f4714o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.m18320b(view);
            }
        });
        this.f4715p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.m18315c(view);
            }
        });
        this.f4716q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.m18312d(view);
            }
        });
        this.f4717r.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.m18308e(view);
            }
        });
        this.f4719t.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.a.a.n
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                RankingActivity.this.m18324a(refreshLayout);
            }
        });
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.a.s
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                RankingActivity.this.m18302j0();
            }
        });
        this.f4724y.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.a.r
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RankingActivity.this.m18323a(baseQuickAdapter, view, i);
            }
        });
        this.f4724y.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.a.l
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RankingActivity.this.m18317b(baseQuickAdapter, view, i);
            }
        });
        this.f4725z.setOnUserCardCallback(new C1990a());
        findViewById(R$id.tv_bottom_top).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.m18306f(view);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: R */
    public boolean mo17303R() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: U */
    public void mo17302U() {
        super.mo17302U();
        m18300k0();
        m18321a(false, false);
    }

    /* renamed from: e */
    public /* synthetic */ void m18308e(View view) {
        m18330a(3, true, false);
    }

    /* renamed from: f */
    public /* synthetic */ void m18306f(View view) {
        RankingAllDialog.m15016a(this.f4710A, new p067e.p304t.p305a.p316h.p317a.p318a.RankingActivity(this)).show(getSupportFragmentManager());
    }

    /* renamed from: g */
    public /* synthetic */ void m18305g(View view) {
        AppUtils.toNobilityOpenActivity(this.f4601c, null);
    }

    /* renamed from: h0 */
    public final String m18304h0() {
        int i = this.f4711B;
        return i != 1 ? i != 2 ? i != 3 ? ConstantUtils.TOP_DAY : ConstantUtils.TOP_WEEK : "month" : ConstantUtils.TOP_DAY;
    }

    /* renamed from: i0 */
    public final void m18303i0() {
        ((DefaultItemAnimator) this.f4718s.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f4725z = new RankingHeadView(this.f4601c);
        this.f4718s.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f4724y = new RankingAdapter(R$layout.fq_item_list_live_top_new, 4);
        this.f4718s.setAdapter(this.f4724y);
        this.f4724y.bindToRecyclerView(this.f4718s);
        this.f4724y.addHeaderView(this.f4725z);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_home_top);
        this.f4715p = (TextView) findViewById(R$id.tv_day_top);
        this.f4716q = (TextView) findViewById(R$id.tv_month_top);
        this.f4717r = (TextView) findViewById(R$id.tv_all_top);
        this.f4713n = (TextView) findViewById(R$id.tv_charm_top);
        this.f4714o = (TextView) findViewById(R$id.tv_strength_top);
        this.f4718s = (RecyclerView) findViewById(R$id.recycler_view);
        this.f4720u = (LinearLayout) findViewById(R$id.ll_empty_view);
        this.f4722w = (LoadingView) findViewById(R$id.iv_loading);
        this.f4723x = (LinearLayout) findViewById(R$id.ll_content_bg);
        TextView textView = (TextView) findViewById(R$id.tv_bottom_top);
        this.f4719t = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f4721v = (RelativeLayout) findViewById(R$id.rl_bottom_top_bg);
        textView.getPaint().setFlags(8);
        textView.getPaint().setAntiAlias(true);
        m18303i0();
        m18296n(4);
        ((RankingPresenter) this.f4602d).m3555a(this.f4722w, this.f4723x);
    }

    /* renamed from: j0 */
    public /* synthetic */ void m18302j0() {
        this.f4712C.clear();
        m18321a(true, false);
    }

    /* renamed from: k */
    public final List<AnchorEntity> m18301k(int i) {
        if (i == 1) {
            return this.f4712C.get(11);
        }
        if (i == 2) {
            return this.f4712C.get(12);
        }
        if (i != 3) {
            return new ArrayList();
        }
        return this.f4712C.get(13);
    }

    /* renamed from: k0 */
    public final void m18300k0() {
        if (this.f4710A == 4) {
            int i = this.f4711B;
            if (i == 1) {
                this.f4712C.remove(11);
            } else if (i == 2) {
                this.f4712C.remove(12);
            } else if (i == 3) {
                this.f4712C.remove(13);
            }
        } else {
            int i2 = this.f4711B;
            if (i2 == 1) {
                this.f4712C.remove(21);
            } else if (i2 == 2) {
                this.f4712C.remove(22);
            } else if (i2 == 3) {
                this.f4712C.remove(23);
            }
        }
    }

    /* renamed from: l */
    public final List<AnchorEntity> m18299l(int i) {
        if (i == 1) {
            return this.f4712C.get(21);
        }
        if (i == 2) {
            return this.f4712C.get(22);
        }
        if (i != 3) {
            return new ArrayList();
        }
        return this.f4712C.get(23);
    }

    /* renamed from: l0 */
    public final void m18298l0() {
        this.f4722w.setVisibility(4);
        this.f4723x.setVisibility(0);
        this.f4722w.m14359c();
    }

    /* renamed from: m */
    public final void m18297m(int i) {
        Drawable drawable = ContextCompat.getDrawable(this.f4601c, R$drawable.fq_shape_top_tag_red_divider);
        this.f4715p.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 1 ? drawable : null);
        this.f4716q.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 2 ? drawable : null);
        TextView textView = this.f4717r;
        if (i != 3) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
    }

    /* renamed from: n */
    public final void m18296n(int i) {
        this.f4710A = i;
        boolean z = true;
        this.f4713n.setSelected(i == 4);
        TextView textView = this.f4714o;
        if (i != 5) {
            z = false;
        }
        textView.setSelected(z);
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SparseArray<List<AnchorEntity>> sparseArray = this.f4712C;
        if (sparseArray != null) {
            sparseArray.clear();
            this.f4712C = null;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof LiveTopAttentionEvent) {
            m18300k0();
            m18321a(false, false);
        }
    }

    @Override // p067e.p304t.p305a.p311e.BaseView
    public void onResultError(int i) {
        m18298l0();
    }

    /* renamed from: c */
    public /* synthetic */ void m18315c(View view) {
        m18330a(1, true, false);
    }

    /* renamed from: d */
    public /* synthetic */ void m18312d(View view) {
        m18330a(2, true, false);
    }

    /* renamed from: e */
    public final void m18307e(AnchorEntity anchorEntity) {
        AppUtils.startSLLiveActivity(this.f4601c, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R$string.fq_live_enter_source_ranking));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public RankingPresenter mo17085z() {
        return new RankingPresenter(this.f4601c, this);
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.RankingActivity$a */
    /* loaded from: classes2.dex */
    public class C1990a extends SimpleUserCardCallback {
        public C1990a() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4233a(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                if (RankingActivity.this.f4710A == 5) {
                    RankingActivity.this.m18311d(anchorEntity);
                } else {
                    RankingActivity.this.m18307e(anchorEntity);
                }
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
        /* renamed from: a */
        public void mo4234a(View view, AnchorEntity anchorEntity) {
            if (AppUtils.isAttentionUser(RankingActivity.this.f4601c, anchorEntity.userId) && RankingActivity.this.f4710A != 5) {
                RankingActivity.this.m18328a(anchorEntity, view);
            }
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m18320b(View view) {
        m18296n(5);
        this.f4724y.m16904d(5);
        m18321a(true, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        if (r7.equals(com.slzhibo.library.utils.ConstantUtils.TOP_DAY) != false) goto L_0x0045;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m18313c(java.util.List<java.lang.String> r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 == 0) goto L_0x004f
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L_0x000a
            goto L_0x004f
        L_0x000a:
            r1 = 0
            java.lang.Object r7 = r7.get(r1)
            java.lang.String r7 = (java.lang.String) r7
            r2 = -1
            int r3 = r7.hashCode()
            r4 = 99228(0x1839c, float:1.39048E-40)
            r5 = 2
            if (r3 == r4) goto L_0x003b
            r1 = 3645428(0x379ff4, float:5.108333E-39)
            if (r3 == r1) goto L_0x0031
            r1 = 104080000(0x6342280, float:3.3879584E-35)
            if (r3 == r1) goto L_0x0027
            goto L_0x0044
        L_0x0027:
            java.lang.String r1 = "month"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L_0x0044
            r1 = 2
            goto L_0x0045
        L_0x0031:
            java.lang.String r1 = "week"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L_0x0044
            r1 = 1
            goto L_0x0045
        L_0x003b:
            java.lang.String r3 = "day"
            boolean r7 = r7.equals(r3)
            if (r7 == 0) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r1 = -1
        L_0x0045:
            if (r1 == 0) goto L_0x004f
            if (r1 == r0) goto L_0x004d
            if (r1 == r5) goto L_0x004c
            return r0
        L_0x004c:
            return r5
        L_0x004d:
            r7 = 3
            return r7
        L_0x004f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.activity.home.RankingActivity.m18313c(java.util.List):int");
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRankingView
    /* renamed from: d */
    public void mo3039d() {
        this.f4715p.setVisibility(0);
        this.f4717r.setVisibility(0);
        this.f4716q.setVisibility(0);
        m18330a(1, false, true);
    }

    /* renamed from: a */
    public /* synthetic */ void m18329a(View view) {
        m18296n(4);
        this.f4724y.m16904d(4);
        m18321a(true, false);
    }

    /* renamed from: b */
    public /* synthetic */ void m18317b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (this.f4710A == 5) {
            m18311d(anchorEntity);
        } else if (anchorEntity != null) {
            m18307e(anchorEntity);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m18324a(RefreshLayout refreshLayout) {
        m18300k0();
        m18321a(false, false);
        this.f4719t.finishRefresh();
    }

    /* renamed from: d */
    public final void m18309d(List<AnchorEntity> list) {
        if (list != null) {
            this.f4725z.m14478a(list, this.f4710A);
            if (list.size() >= 1) {
                this.f4724y.setNewData(list.subList(1, list.size()));
            }
            int i = 0;
            this.f4720u.setVisibility(list.size() == 0 ? 0 : 4);
            RecyclerView recyclerView = this.f4718s;
            if (list.size() == 0) {
                i = 4;
            }
            recyclerView.setVisibility(i);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m18323a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity;
        if (view.getId() == R$id.tv_attention && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i)) != null && AppUtils.isAttentionUser(this.f4601c, anchorEntity.userId)) {
            m18328a(anchorEntity, view);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRankingView
    /* renamed from: b */
    public void mo3040b(List<AnchorEntity> list, int i, boolean z) {
        if (z) {
            m18298l0();
        }
        if (list != null) {
            m18322a(list, i);
            m18309d(list);
        }
    }

    /* renamed from: d */
    public final void m18311d(AnchorEntity anchorEntity) {
        if (anchorEntity.isRankHideBoolean() && !TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
            NobilityOpenTipsDialog.m15296a(13, new View.OnClickListener() { // from class: e.t.a.h.a.a.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RankingActivity.this.m18305g(view);
                }
            }).show(getSupportFragmentManager());
        } else if (AppUtils.isNobilityUser(anchorEntity.nobilityType)) {
            UserNobilityAvatarDialog.m14912a(anchorEntity, 2, false, false, false, new C1991b()).show(getSupportFragmentManager());
        } else {
            UserNormalAvatarDialog.m14866a(anchorEntity, 2, false, false, false, new C1992c()).show(getSupportFragmentManager());
        }
    }

    /* renamed from: b */
    public final void m18316b(List<AnchorEntity> list, int i) {
        if (i == 1) {
            this.f4712C.put(21, list);
        } else if (i == 2) {
            this.f4712C.put(22, list);
        } else if (i == 3) {
            this.f4712C.put(23, list);
        }
    }

    /* renamed from: a */
    public final void m18330a(int i, boolean z, boolean z2) {
        this.f4711B = i;
        boolean z3 = false;
        this.f4715p.setSelected(i == 1);
        this.f4716q.setSelected(i == 2);
        TextView textView = this.f4717r;
        if (i == 3) {
            z3 = true;
        }
        textView.setSelected(z3);
        m18297m(i);
        m18321a(z, z2);
    }

    /* renamed from: a */
    public final void m18321a(boolean z, boolean z2) {
        boolean z3 = z && !z2;
        if (this.f4710A == 4) {
            List<AnchorEntity> k = m18301k(this.f4711B);
            if (k != null) {
                m18309d(k);
                return;
            }
            T t = this.f4602d;
            if (t != 0) {
                ((RankingPresenter) t).m3554a(this.f4604f, m18304h0(), this.f4711B, z3, z2);
                return;
            }
            return;
        }
        List<AnchorEntity> l = m18299l(this.f4711B);
        if (l != null) {
            m18309d(l);
            return;
        }
        T t2 = this.f4602d;
        if (t2 != 0) {
            ((RankingPresenter) t2).m3551b(this.f4604f, m18304h0(), this.f4711B, z3, z2);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRankingView
    /* renamed from: a */
    public void mo3041a(List<AnchorEntity> list, int i, boolean z) {
        if (z) {
            m18298l0();
        }
        if (list != null) {
            m18316b(list, i);
            m18309d(list);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRankingView
    /* renamed from: a */
    public void mo3043a() {
        EventBus.m309d().m312b(new AttentionEvent());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IRankingView
    /* renamed from: a */
    public void mo3042a(List<String> list) {
        if (list == null || list.isEmpty()) {
            this.f4715p.setVisibility(0);
            this.f4717r.setVisibility(0);
            this.f4716q.setVisibility(0);
            m18330a(1, false, true);
            return;
        }
        for (String str : list) {
            char c = 65535;
            switch (str.hashCode()) {
                case 96673:
                    if (str.equals("all")) {
                        c = 3;
                        break;
                    }
                    break;
                case 99228:
                    if (str.equals(ConstantUtils.TOP_DAY)) {
                        c = 0;
                        break;
                    }
                    break;
                case 3645428:
                    if (str.equals(ConstantUtils.TOP_WEEK)) {
                        c = 1;
                        break;
                    }
                    break;
                case 104080000:
                    if (str.equals("month")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                this.f4715p.setVisibility(0);
            } else if (c == 1) {
                this.f4717r.setVisibility(0);
            } else if (c == 2) {
                this.f4716q.setVisibility(0);
            } else if (c == 3) {
                this.f4721v.setVisibility(0);
            }
        }
        m18330a(m18313c(list), false, true);
    }

    /* renamed from: a */
    public final void m18322a(List<AnchorEntity> list, int i) {
        if (i == 1) {
            this.f4712C.put(11, list);
        } else if (i == 2) {
            this.f4712C.put(12, list);
        } else if (i == 3) {
            this.f4712C.put(13, list);
        }
    }

    /* renamed from: a */
    public final void m18328a(AnchorEntity anchorEntity, View view) {
        boolean z = !AppUtils.isAttentionAnchor(anchorEntity.userId) ? 1 : 0;
        m18393j(z ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
        view.setSelected(z);
        DBUtils.m1551a(anchorEntity.userId, z);
        ((RankingPresenter) this.f4602d).m3552a(anchorEntity.userId, z ? 1 : 0);
        LogEventUtils.m1169a(anchorEntity.openId, anchorEntity.appId, getString(R$string.fq_home_hot), anchorEntity.expGrade, anchorEntity.name, getString(R$string.fq_live_enter_source_ranking), z, anchorEntity.liveId);
    }
}
