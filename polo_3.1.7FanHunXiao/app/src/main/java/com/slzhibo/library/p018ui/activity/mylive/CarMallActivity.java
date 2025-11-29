package com.slzhibo.library.p018ui.activity.mylive;

import android.animation.Animator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.CarHistoryRecordEntity;
import com.slzhibo.library.p018ui.activity.mylive.CarMallActivity;
import com.slzhibo.library.p018ui.adapter.CarMallAdapter;
import com.slzhibo.library.p018ui.view.dialog.CarBuyDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerCarMall;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.headview.CarMallHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener;
import p067e.p304t.p305a.p316h.p327e.CarMallPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.ICarMallView;
import p067e.p304t.p305a.p432i.HandlerUtils;
import p067e.p304t.p305a.p432i.LogEventUtils;

/* renamed from: com.slzhibo.library.ui.activity.mylive.CarMallActivity */
/* loaded from: classes2.dex */
public class CarMallActivity extends BaseActivity<CarMallPresenter> implements ICarMallView, Handler.Callback {

    /* renamed from: n */
    public RecyclerView f5264n;

    /* renamed from: o */
    public SmartRefreshLayout f5265o;

    /* renamed from: p */
    public Handler f5266p;

    /* renamed from: q */
    public CarMallAdapter f5267q;

    /* renamed from: r */
    public CarMallHeadView f5268r;

    /* renamed from: s */
    public ArrayList<CarHistoryRecordEntity> f5269s = new ArrayList<>();

    /* renamed from: t */
    public boolean f5270t = true;

    /* renamed from: u */
    public boolean f5271u = true;

    /* renamed from: v */
    public AtomicInteger f5272v = new AtomicInteger(0);

    /* renamed from: com.slzhibo.library.ui.activity.mylive.CarMallActivity$a */
    /* loaded from: classes2.dex */
    public class C2134a implements OnRefreshLoadMoreListener {
        public C2134a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            CarMallActivity carMallActivity = CarMallActivity.this;
            carMallActivity.f4606h++;
            carMallActivity.m17538a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            CarMallActivity carMallActivity = CarMallActivity.this;
            carMallActivity.f4606h = 1;
            carMallActivity.m17538a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.CarMallActivity$b */
    /* loaded from: classes2.dex */
    public class C2135b extends SimpleAnimatorListener {
        public C2135b() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            CarMallActivity.this.f5270t = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CarMallActivity.this.f5270t = true;
            if (CarMallActivity.this.f5269s.isEmpty()) {
                CarMallActivity.this.f5268r.setVisibility(8);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            CarMallActivity.this.f5270t = false;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_car_mall;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.a0
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                CarMallActivity.this.m17532j0();
            }
        });
        this.f5265o.setOnRefreshLoadMoreListener(new C2134a());
        this.f5268r.setCarNoticeAnimListener(new C2135b());
        this.f5267q.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.c.b0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CarMallActivity.this.m17539a(baseQuickAdapter, view, i);
            }
        });
        this.f5267q.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.c.c0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CarMallActivity.this.m17535b(baseQuickAdapter, view, i);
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
        m17538a(false, true);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ICarMallView
    /* renamed from: f */
    public void mo3090f(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ICarMallView
    /* renamed from: g */
    public void mo3089g(List<CarHistoryRecordEntity> list) {
        ArrayList<CarHistoryRecordEntity> arrayList = this.f5269s;
        if (arrayList == null) {
            this.f5269s = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        this.f5269s.addAll(list);
        if (this.f5266p.hasMessages(10004) || list.isEmpty()) {
            this.f5268r.setVisibility(8);
        } else {
            this.f5266p.sendEmptyMessage(10004);
        }
    }

    /* renamed from: h0 */
    public final void m17534h0() {
        Handler handler;
        if (this.f5270t) {
            this.f5270t = false;
            if (this.f5272v.get() == this.f5269s.size()) {
                this.f5272v.set(0);
            }
            int i = this.f5272v.get();
            if (i < this.f5269s.size()) {
                final CarHistoryRecordEntity carHistoryRecordEntity = this.f5269s.get(i);
                this.f5272v.incrementAndGet();
                if (carHistoryRecordEntity != null) {
                    runOnUiThread(new Runnable() { // from class: e.t.a.h.a.c.e0
                        @Override // java.lang.Runnable
                        public final void run() {
                            CarMallActivity.this.m17543a(carHistoryRecordEntity);
                        }
                    });
                }
            } else {
                return;
            }
        }
        ArrayList<CarHistoryRecordEntity> arrayList = this.f5269s;
        if (arrayList != null && !arrayList.isEmpty() && (handler = this.f5266p) != null) {
            handler.sendEmptyMessage(10004);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 10004) {
            return true;
        }
        m17534h0();
        return true;
    }

    /* renamed from: i0 */
    public final void m17533i0() {
        this.f5267q = new CarMallAdapter(R$layout.fq_item_list_car_mall);
        this.f5268r = new CarMallHeadView(this.f4601c);
        ((DefaultItemAnimator) this.f5264n.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5264n.setLayoutManager(new GridLayoutManager(this.f4601c, 2));
        this.f5264n.addItemDecoration(new RVDividerCarMall(this.f4601c, 17170445, true));
        this.f5264n.setAdapter(this.f5267q);
        this.f5267q.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, 41));
        this.f5267q.addHeaderView(this.f5268r);
        this.f5267q.bindToRecyclerView(this.f5264n);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5271u = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        this.f5264n = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5265o = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f5266p = HandlerUtils.m1195b().m1196a(CarMallActivity.class.getName(), this);
        if (this.f5271u) {
            m18401d(getString(R$string.fq_my_live_car_mall));
        } else {
            m18408a(getString(R$string.fq_my_live_car_mall), getString(R$string.fq_my_live_my_garage), new View.OnClickListener() { // from class: e.t.a.h.a.c.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CarMallActivity.this.m17544a(view);
                }
            });
        }
        m17533i0();
        ((CarMallPresenter) this.f4602d).m3670i();
        ((CarMallPresenter) this.f4602d).m3677a(this.f4604f, this.f4606h, true, true);
    }

    /* renamed from: j0 */
    public /* synthetic */ void m17532j0() {
        this.f4606h = 1;
        m17538a(true, true);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ICarMallView
    /* renamed from: m */
    public void mo3088m() {
        this.f5268r.setVisibility(8);
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HandlerUtils.m1195b().m1197a();
        ArrayList<CarHistoryRecordEntity> arrayList = this.f5269s;
        if (arrayList != null) {
            arrayList.clear();
        }
        CarMallHeadView carMallHeadView = this.f5268r;
        if (carMallHeadView != null) {
            carMallHeadView.m14558a();
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17535b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        final CarEntity carEntity = (CarEntity) baseQuickAdapter.getItem(i);
        if (view.getId() == R$id.tv_money && carEntity != null) {
            if (!carEntity.isPublicCar()) {
                m18393j(R$string.fq_private_car_buy_tips);
            } else {
                CarBuyDialog.m15911a(carEntity, new CarBuyDialog.AbstractC2420h() { // from class: e.t.a.h.a.c.d0
                    @Override // com.slzhibo.library.p018ui.view.dialog.CarBuyDialog.AbstractC2420h
                    /* renamed from: a */
                    public final void mo4308a(String str, String str2) {
                        CarMallActivity.this.m17537b(carEntity, str, str2);
                    }
                }).show(getSupportFragmentManager());
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public CarMallPresenter mo17085z() {
        return new CarMallPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m17544a(View view) {
        m18410a(MyCarActivity.class);
    }

    /* renamed from: a */
    public /* synthetic */ void m17539a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CarEntity carEntity = (CarEntity) baseQuickAdapter.getItem(i);
        if (carEntity != null) {
            Intent intent = new Intent(this.f4601c, CarMallDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ITEM, carEntity);
            startActivity(intent);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17537b(CarEntity carEntity, String str, String str2) {
        ((CarMallPresenter) this.f4602d).m3678a(carEntity, str, str2);
    }

    /* renamed from: a */
    public final void m17538a(boolean z, boolean z2) {
        ((CarMallPresenter) this.f4602d).m3677a(this.f4604f, this.f4606h, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ICarMallView
    /* renamed from: a */
    public void mo3093a(CarEntity carEntity, String str, String str2) {
        m18393j(R$string.fq_purchase_succeeded);
        LogEventUtils.m1170a(carEntity.f4632id, getString(carEntity.isPrivatePermission() ? R$string.fq_private_car : R$string.fq_public_car), str, carEntity.name, str2, UserInfoManager.getInstance().getExpGrade());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ICarMallView
    /* renamed from: a */
    public void mo3092a(List<CarEntity> list, boolean z, boolean z2) {
        this.f5267q.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.f5265o, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ICarMallView
    /* renamed from: a */
    public void mo3091a(boolean z) {
        if (!z) {
            this.f5265o.finishLoadMore();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17543a(CarHistoryRecordEntity carHistoryRecordEntity) {
        this.f5268r.setVisibility(0);
        this.f5268r.setCarNoticeNoticeAnim(carHistoryRecordEntity.getUserName(), carHistoryRecordEntity.getPostTime(), carHistoryRecordEntity.getCarName(), 9000L);
    }
}
