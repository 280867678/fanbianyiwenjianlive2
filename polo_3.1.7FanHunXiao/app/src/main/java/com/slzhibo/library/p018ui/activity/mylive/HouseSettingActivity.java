package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.event.BannedEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.p018ui.activity.mylive.HouseSettingActivity;
import com.slzhibo.library.p018ui.adapter.BannedSearchAdapter;
import com.slzhibo.library.p018ui.adapter.HouseAdapter;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p304t.p305a.p316h.p317a.p320c.C5073v2;
import p067e.p304t.p305a.p316h.p327e.HouseSettingPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHouseSettingView;
import p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p356d.RxTextView;
import p067e.p304t.p305a.p432i.SoftKeyboardUtils;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.mylive.HouseSettingActivity */
/* loaded from: classes2.dex */
public class HouseSettingActivity extends BaseActivity<HouseSettingPresenter> implements IHouseSettingView {

    /* renamed from: n */
    public EditText f5301n;

    /* renamed from: o */
    public TextView f5302o;

    /* renamed from: p */
    public TextView f5303p;

    /* renamed from: q */
    public RecyclerView f5304q;

    /* renamed from: r */
    public RecyclerView f5305r;

    /* renamed from: s */
    public SmartRefreshLayout f5306s;

    /* renamed from: t */
    public HouseAdapter f5307t;

    /* renamed from: u */
    public BannedSearchAdapter f5308u;

    /* renamed from: v */
    public boolean f5309v = false;

    /* renamed from: w */
    public String f5310w = "";

    /* renamed from: x */
    public AtomicInteger f5311x = new AtomicInteger(0);

    /* renamed from: com.slzhibo.library.ui.activity.mylive.HouseSettingActivity$a */
    /* loaded from: classes2.dex */
    public class C2139a implements Observer<String> {
        public C2139a() {
        }

        /* renamed from: a */
        public void onNext(String str) {
            if (!TextUtils.isEmpty(str)) {
                HouseSettingActivity.this.f5305r.setVisibility(0);
                HouseSettingActivity.this.f5304q.setVisibility(4);
                HouseSettingActivity.this.f5308u.setNewData(HouseSettingActivity.this.m17481j(str));
                return;
            }
            HouseSettingActivity.this.f5305r.setVisibility(4);
            HouseSettingActivity.this.f5304q.setVisibility(0);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_banned_setting;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.v0
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                HouseSettingActivity.this.m17480j0();
            }
        });
        this.f5306s.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: e.t.a.h.a.c.u0
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                HouseSettingActivity.this.m17490a(refreshLayout);
            }
        });
        RxTextView.m2837a(this.f5301n).m484c(C5073v2.f17964b).m528a(300L, TimeUnit.MILLISECONDS).m489b(AndroidSchedulers.m453a()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2139a());
        this.f5307t.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.c.y0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HouseSettingActivity.this.m17489a(baseQuickAdapter, view, i);
            }
        });
        this.f5308u.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.c.t0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HouseSettingActivity.this.m17485b(baseQuickAdapter, view, i);
            }
        });
        this.f5302o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HouseSettingActivity.this.m17494a(view);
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
        m17488a(false, true);
    }

    /* renamed from: h0 */
    public final void m17483h0() {
        ((DefaultItemAnimator) this.f5304q.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5304q.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5304q.addItemDecoration(new RVDividerLinear(this.f4601c, R$color.fq_view_divider_color));
        this.f5307t = new HouseAdapter(R$layout.fq_item_list_house_setting, this.f5309v);
        this.f5304q.setAdapter(this.f5307t);
        this.f5307t.bindToRecyclerView(this.f5304q);
        this.f5307t.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, 35));
    }

    /* renamed from: i0 */
    public final void m17482i0() {
        this.f5305r.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5305r.addItemDecoration(new RVDividerLinear(this.f4601c, R$color.fq_view_divider_color));
        this.f5308u = new BannedSearchAdapter(R$layout.fq_item_list_search_setting);
        this.f5305r.setAdapter(this.f5308u);
        this.f5308u.bindToRecyclerView(this.f5305r);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        int i = 0;
        this.f5309v = getIntent().getBooleanExtra(ConstantUtils.SEARCH_RESULT, false);
        m18409a(getString(R$string.fq_my_live_house_setting), R$drawable.fq_ic_search_gray_dark, new View.OnClickListener() { // from class: e.t.a.h.a.c.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HouseSettingActivity.this.m17487b(view);
            }
        });
        this.f5301n = (EditText) findViewById(R$id.et_search);
        this.f5302o = (TextView) findViewById(R$id.tv_cancel);
        this.f5303p = (TextView) findViewById(R$id.tv_current_count);
        this.f5304q = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5305r = (RecyclerView) findViewById(R$id.recycler_search);
        this.f5306s = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f5306s.setEnableLoadMore(!this.f5309v);
        this.f5301n.setHint(R$string.fq_my_live_house_manager_search_hint);
        int i2 = 8;
        findViewById(R$id.tb_prepare_title_bar).setVisibility(this.f5309v ? 8 : 0);
        this.f5303p.setVisibility(this.f5309v ? 8 : 0);
        View findViewById = findViewById(R$id.ll_search_bg);
        if (this.f5309v) {
            i2 = 0;
        }
        findViewById.setVisibility(i2);
        RecyclerView recyclerView = this.f5305r;
        if (!this.f5309v) {
            i = 4;
        }
        recyclerView.setVisibility(i);
        findViewById(R$id.rl_content).setBackgroundColor(ContextCompat.getColor(this.f4601c, this.f5309v ? R$color.fq_colorWhite : 17170445));
        m17483h0();
        m17482i0();
        boolean z = this.f5309v;
        if (z) {
            this.f4604f.m14292b();
        } else {
            ((HouseSettingPresenter) this.f4602d).m3944a(this.f4604f, z, this.f5310w, this.f4606h, true, false);
        }
    }

    /* renamed from: j */
    public final List<MenuEntity> m17481j(String str) {
        ArrayList arrayList = new ArrayList();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.setMenuTitle(str);
        arrayList.add(menuEntity);
        return arrayList;
    }

    /* renamed from: j0 */
    public /* synthetic */ void m17480j0() {
        this.f4606h = 1;
        m17488a(true, true);
    }

    /* renamed from: k */
    public final void m17479k(int i) {
        if (i > 200) {
            i = 200;
        }
        this.f5303p.setVisibility(i > 0 ? 0 : 4);
        this.f5303p.setText(getString(R$string.fq_my_live_current_house_personal, new Object[]{Integer.valueOf(i), 200}));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof BannedEvent) && !this.f5309v) {
            this.f4606h = 1;
            ((HouseSettingPresenter) this.f4602d).m3944a(this.f4604f, false, this.f5310w, this.f4606h, true, true);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17487b(View view) {
        Intent intent = new Intent(this.f4601c, HouseSettingActivity.class);
        intent.putExtra(ConstantUtils.SEARCH_RESULT, true);
        startActivity(intent);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public HouseSettingPresenter mo17085z() {
        return new HouseSettingPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final void m17488a(boolean z, boolean z2) {
        ((HouseSettingPresenter) this.f4602d).m3944a(this.f4604f, this.f5309v, this.f5310w, this.f4606h, z, z2);
    }

    /* renamed from: a */
    public /* synthetic */ void m17490a(RefreshLayout refreshLayout) {
        this.f4606h++;
        m17488a(false, false);
    }

    /* renamed from: b */
    public /* synthetic */ void m17485b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        SoftKeyboardUtils.m1634a(this.f4600b);
        this.f5305r.setVisibility(8);
        MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
        this.f5310w = menuEntity != null ? menuEntity.getMenuTitle() : "";
        ((HouseSettingPresenter) this.f4602d).m3945a(this.f4604f, this.f5310w, true);
    }

    /* renamed from: a */
    public /* synthetic */ void m17489a(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        final BannedEntity bannedEntity = (BannedEntity) baseQuickAdapter.getItem(i);
        if (bannedEntity == null || view.getId() != R$id.tv_banned) {
            return;
        }
        if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), bannedEntity.userId)) {
            m18393j(R$string.fq_dont_setting_house_manager_yourself);
        } else if (bannedEntity.isHouseManager()) {
            SureCancelDialog.m14655a(getString(R$string.fq_sure_cancel_house_manager), new View.OnClickListener() { // from class: e.t.a.h.a.c.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HouseSettingActivity.this.m17493a(bannedEntity, i, view2);
                }
            }).show(getSupportFragmentManager());
        } else {
            ((HouseSettingPresenter) this.f4602d).m3942a(bannedEntity.userId, bannedEntity.isHouseManager() ? 2 : 1, i, bannedEntity);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHouseSettingView
    /* renamed from: b */
    public void mo2961b(List<BannedEntity> list) {
        if (list != null) {
            this.f5301n.setText("");
            this.f5307t.setNewData(list);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17493a(BannedEntity bannedEntity, int i, View view) {
        ((HouseSettingPresenter) this.f4602d).m3942a(bannedEntity.userId, bannedEntity.isHouseManager() ? 2 : 1, i, bannedEntity);
    }

    /* renamed from: a */
    public /* synthetic */ void m17494a(View view) {
        SoftKeyboardUtils.m1634a(this.f4600b);
        onBackPressed();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHouseSettingView
    /* renamed from: a */
    public void mo2962a(int i, List<BannedEntity> list, boolean z, boolean z2) {
        this.f5311x.set(i);
        m17479k(i);
        if (z2) {
            this.f5307t.setNewData(list);
        } else {
            this.f5307t.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5306s, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHouseSettingView
    /* renamed from: a */
    public void mo2963a(int i, BannedEntity bannedEntity) {
        bannedEntity.managerStatus = bannedEntity.isHouseManager() ? "0" : "1";
        this.f5307t.setData(i, bannedEntity);
        m18393j(bannedEntity.isHouseManager() ? R$string.fq_setting_house_manager_suc : R$string.fq_cancel_house_manager_suc);
        if (!this.f5309v && !bannedEntity.isHouseManager()) {
            this.f5307t.remove(i);
            this.f5311x.decrementAndGet();
            m17479k(this.f5311x.get());
        }
        if (this.f5309v) {
            EventBus.m309d().m320a(new BannedEvent());
        }
    }
}
