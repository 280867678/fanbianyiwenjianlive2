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
import com.slzhibo.library.p018ui.activity.mylive.BannedSettingActivity;
import com.slzhibo.library.p018ui.adapter.BannedAdapter;
import com.slzhibo.library.p018ui.adapter.BannedSearchAdapter;
import com.slzhibo.library.p018ui.view.dialog.confirm.MyLiveBannedDialog;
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
import p067e.p304t.p305a.p316h.p317a.p320c.C5073v2;
import p067e.p304t.p305a.p316h.p327e.BannedPresenter;
import p067e.p304t.p305a.p316h.p328f.p331b.C5694t3;
import p067e.p304t.p305a.p316h.p328f.p341g.IBannedView;
import p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p356d.RxTextView;
import p067e.p304t.p305a.p432i.SoftKeyboardUtils;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.mylive.BannedSettingActivity */
/* loaded from: classes2.dex */
public class BannedSettingActivity extends BaseActivity<BannedPresenter> implements IBannedView {

    /* renamed from: n */
    public EditText f5239n;

    /* renamed from: o */
    public TextView f5240o;

    /* renamed from: p */
    public TextView f5241p;

    /* renamed from: q */
    public RecyclerView f5242q;

    /* renamed from: r */
    public RecyclerView f5243r;

    /* renamed from: s */
    public SmartRefreshLayout f5244s;

    /* renamed from: t */
    public BannedAdapter f5245t;

    /* renamed from: u */
    public BannedSearchAdapter f5246u;

    /* renamed from: v */
    public boolean f5247v = false;

    /* renamed from: w */
    public String f5248w = "";

    /* renamed from: com.slzhibo.library.ui.activity.mylive.BannedSettingActivity$a */
    /* loaded from: classes2.dex */
    public class C2130a implements Observer<String> {
        public C2130a() {
        }

        /* renamed from: a */
        public void onNext(String str) {
            if (!TextUtils.isEmpty(str)) {
                BannedSettingActivity.this.f5243r.setVisibility(0);
                BannedSettingActivity.this.f5242q.setVisibility(4);
                BannedSettingActivity.this.f5246u.setNewData(BannedSettingActivity.this.m17562j(str));
                return;
            }
            BannedSettingActivity.this.f5243r.setVisibility(4);
            BannedSettingActivity.this.f5242q.setVisibility(0);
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
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.t
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                BannedSettingActivity.this.m17561j0();
            }
        });
        this.f5244s.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: e.t.a.h.a.c.q
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                BannedSettingActivity.this.m17571a(refreshLayout);
            }
        });
        RxTextView.m2837a(this.f5239n).m484c(C5073v2.f17964b).m528a(300L, TimeUnit.MILLISECONDS).m489b(AndroidSchedulers.m453a()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2130a());
        this.f5245t.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.c.u
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BannedSettingActivity.this.m17570a(baseQuickAdapter, view, i);
            }
        });
        this.f5246u.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.c.r
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BannedSettingActivity.this.m17566b(baseQuickAdapter, view, i);
            }
        });
        this.f5240o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannedSettingActivity.this.m17576a(view);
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
        m17569a(false, true);
    }

    /* renamed from: h0 */
    public final void m17564h0() {
        ((DefaultItemAnimator) this.f5242q.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5242q.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5242q.addItemDecoration(new RVDividerLinear(this.f4601c, R$color.fq_view_divider_color));
        this.f5245t = new BannedAdapter(R$layout.fq_item_list_banned_setting);
        this.f5242q.setAdapter(this.f5245t);
        this.f5245t.bindToRecyclerView(this.f5242q);
        this.f5245t.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, 36));
    }

    /* renamed from: i0 */
    public final void m17563i0() {
        this.f5243r.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5243r.addItemDecoration(new RVDividerLinear(this.f4601c, R$color.fq_view_divider_color));
        this.f5246u = new BannedSearchAdapter(R$layout.fq_item_list_search_setting);
        this.f5243r.setAdapter(this.f5246u);
        this.f5246u.bindToRecyclerView(this.f5243r);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        int i = 0;
        this.f5247v = getIntent().getBooleanExtra(ConstantUtils.SEARCH_RESULT, false);
        m18409a(getString(R$string.fq_my_live_banned_setting), R$drawable.fq_ic_search_gray_dark, new View.OnClickListener() { // from class: e.t.a.h.a.c.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannedSettingActivity.this.m17568b(view);
            }
        });
        this.f5239n = (EditText) findViewById(R$id.et_search);
        this.f5240o = (TextView) findViewById(R$id.tv_cancel);
        this.f5241p = (TextView) findViewById(R$id.tv_current_count);
        this.f5242q = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5243r = (RecyclerView) findViewById(R$id.recycler_search);
        this.f5244s = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f5244s.setEnableLoadMore(!this.f5247v);
        this.f5239n.setHint(R$string.fq_my_live_banned_search_hint);
        int i2 = 8;
        findViewById(R$id.tb_prepare_title_bar).setVisibility(this.f5247v ? 8 : 0);
        findViewById(R$id.ll_search_bg).setVisibility(this.f5247v ? 0 : 8);
        TextView textView = this.f5241p;
        if (!this.f5247v) {
            i2 = 0;
        }
        textView.setVisibility(i2);
        RecyclerView recyclerView = this.f5243r;
        if (!this.f5247v) {
            i = 4;
        }
        recyclerView.setVisibility(i);
        findViewById(R$id.rl_content).setBackgroundColor(ContextCompat.getColor(this.f4601c, this.f5247v ? R$color.fq_colorWhite : 17170445));
        m17564h0();
        m17563i0();
        boolean z = this.f5247v;
        if (z) {
            this.f4604f.m14292b();
        } else {
            ((BannedPresenter) this.f4602d).m3729a(this.f4604f, z, this.f5248w, this.f4606h, true, false);
        }
    }

    /* renamed from: j */
    public final List<MenuEntity> m17562j(String str) {
        ArrayList arrayList = new ArrayList();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.setMenuTitle(str);
        arrayList.add(menuEntity);
        return arrayList;
    }

    /* renamed from: j0 */
    public /* synthetic */ void m17561j0() {
        this.f4606h = 1;
        m17569a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof BannedEvent) && !this.f5247v) {
            this.f4606h = 1;
            ((BannedPresenter) this.f4602d).m3729a(this.f4604f, false, this.f5248w, this.f4606h, true, true);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17568b(View view) {
        Intent intent = new Intent(this.f4601c, BannedSettingActivity.class);
        intent.putExtra(ConstantUtils.SEARCH_RESULT, true);
        startActivity(intent);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public BannedPresenter mo17085z() {
        return new BannedPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final void m17569a(boolean z, boolean z2) {
        ((BannedPresenter) this.f4602d).m3729a(this.f4604f, this.f5247v, this.f5248w, this.f4606h, z, z2);
    }

    /* renamed from: a */
    public /* synthetic */ void m17571a(RefreshLayout refreshLayout) {
        this.f4606h++;
        m17569a(false, false);
    }

    /* renamed from: b */
    public /* synthetic */ void m17566b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        SoftKeyboardUtils.m1634a(this.f4600b);
        this.f5243r.setVisibility(8);
        MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
        if (menuEntity != null) {
            this.f5248w = menuEntity.getMenuTitle();
            ((BannedPresenter) this.f4602d).m3730a(this.f4604f, menuEntity.getMenuTitle(), true);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17570a(final BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        final BannedEntity bannedEntity = (BannedEntity) baseQuickAdapter.getItem(i);
        if (bannedEntity == null || view.getId() != R$id.tv_banned) {
            return;
        }
        if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), bannedEntity.userId)) {
            m18393j(R$string.fq_dont_setting_bannd_yourself);
        } else if (bannedEntity.isBanned()) {
            MyLiveBannedDialog.m14664a(bannedEntity.name, new View.OnClickListener() { // from class: e.t.a.h.a.c.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BannedSettingActivity.this.m17574a(bannedEntity, baseQuickAdapter, i, view2);
                }
            }).show(getSupportFragmentManager());
        } else {
            C5694t3.m3434a(this.f4601c, new C5694t3.AbstractC5704j() { // from class: e.t.a.h.a.c.v
                @Override // p067e.p304t.p305a.p316h.p328f.p331b.C5694t3.AbstractC5704j
                /* renamed from: a */
                public final void mo3417a(long j) {
                    BannedSettingActivity.this.m17575a(bannedEntity, baseQuickAdapter, i, j);
                }
            });
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IBannedView
    /* renamed from: b */
    public void mo3111b(List<BannedEntity> list) {
        if (list != null) {
            this.f5239n.setText("");
            this.f5245t.setNewData(list);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IBannedView
    /* renamed from: b */
    public void mo3112b(int i, BannedEntity bannedEntity) {
        if (!this.f5247v && !bannedEntity.isBanned()) {
            this.f5245t.remove(i);
            this.f5241p.setVisibility(this.f5245t.getData().size() > 0 ? 0 : 4);
            this.f5241p.setText(getString(R$string.fq_my_live_current_banned_personal, new Object[]{Integer.valueOf(this.f5245t.getData().size())}));
        }
        if (this.f5247v) {
            EventBus.m309d().m320a(new BannedEvent());
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17574a(BannedEntity bannedEntity, BaseQuickAdapter baseQuickAdapter, int i, View view) {
        bannedEntity.banPostStatus = bannedEntity.isBanned() ? "0" : "1";
        baseQuickAdapter.setData(i, bannedEntity);
        ((BannedPresenter) this.f4602d).m3727a(bannedEntity.userId, bannedEntity.isBanned() ? 1 : 2, bannedEntity.duration, i, bannedEntity);
    }

    /* renamed from: a */
    public /* synthetic */ void m17575a(BannedEntity bannedEntity, BaseQuickAdapter baseQuickAdapter, int i, long j) {
        bannedEntity.banPostStatus = bannedEntity.isBanned() ? "0" : "1";
        bannedEntity.duration = String.valueOf(j);
        baseQuickAdapter.setData(i, bannedEntity);
        ((BannedPresenter) this.f4602d).m3727a(bannedEntity.userId, bannedEntity.isBanned() ? 1 : 2, String.valueOf(j), i, bannedEntity);
    }

    /* renamed from: a */
    public /* synthetic */ void m17576a(View view) {
        SoftKeyboardUtils.m1634a(this.f4600b);
        onBackPressed();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IBannedView
    /* renamed from: a */
    public void mo3113a(int i, List<BannedEntity> list, boolean z, boolean z2) {
        this.f5241p.setVisibility(i > 0 ? 0 : 4);
        this.f5241p.setText(getString(R$string.fq_my_live_current_banned_personal, new Object[]{Integer.valueOf(i)}));
        if (z2) {
            this.f5245t.setNewData(list);
        } else {
            this.f5245t.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5244s, z, z2);
    }
}
