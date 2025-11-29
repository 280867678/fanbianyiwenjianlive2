package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.p017db.WatchRecordEntity;
import com.slzhibo.library.ui.adapter.WatchRecordAdapter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;
import p067e.slzhibo.library.ui.presenter.WatchRecordPresenter;
import p067e.slzhibo.library.ui.view.iview.IWatchRecordView;
import p067e.slzhibo.library.utils.DBUtils;
import io1.reactivex.Observable;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.activity.mylive.WatchRecordActivity */
/* loaded from: classes2.dex */
public class WatchRecordActivity extends BaseActivity<WatchRecordPresenter> implements IWatchRecordView {

    /* renamed from: n */
    public SmartRefreshLayout f5428n;

    /* renamed from: o */
    public RecyclerView f5429o;

    /* renamed from: p */
    public WatchRecordAdapter f5430p;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.WatchRecordActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2163a implements View.OnClickListener {

        /* renamed from: com.slzhibo.library.ui.activity.mylive.WatchRecordActivity$a$a */
        /* loaded from: classes2.dex */
        public class View$OnClickListenerC2164a implements View.OnClickListener {
            public View$OnClickListenerC2164a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DBUtils.m1562a(WatchRecordEntity.class);
                WatchRecordActivity.this.f5430p.m16883a();
            }
        }

        public View$OnClickListenerC2163a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (WatchRecordActivity.this.f5430p == null || WatchRecordActivity.this.f5430p.getData().size() != 0) {
                SureCancelDialog.m14655a(WatchRecordActivity.this.getString(R$string.fq_sure_clear_all_record), new View$OnClickListenerC2164a()).show(WatchRecordActivity.this.getSupportFragmentManager());
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.WatchRecordActivity$b */
    /* loaded from: classes2.dex */
    public class C2165b implements StateView.AbstractC2856e {
        public C2165b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            WatchRecordActivity watchRecordActivity = WatchRecordActivity.this;
            watchRecordActivity.f4606h = 1;
            watchRecordActivity.m17338i0();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.WatchRecordActivity$c */
    /* loaded from: classes2.dex */
    public class C2166c implements BaseQuickAdapter.OnItemChildClickListener {

        /* renamed from: com.slzhibo.library.ui.activity.mylive.WatchRecordActivity$c$a */
        /* loaded from: classes2.dex */
        public class View$OnClickListenerC2167a implements View.OnClickListener {

            /* renamed from: b */
            public final /* synthetic */ LiveEntity f5435b;

            /* renamed from: c */
            public final /* synthetic */ int f5436c;

            public View$OnClickListenerC2167a(LiveEntity liveEntity, int i) {
                this.f5435b = liveEntity;
                this.f5436c = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DBUtils.m1556a(WatchRecordEntity.class, "liveId = ?", this.f5435b.liveId);
                WatchRecordActivity.this.f5430p.remove(this.f5436c);
            }
        }

        public C2166c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            LiveEntity a = WatchRecordActivity.this.m17350a((WatchRecordEntity) baseQuickAdapter.getItem(i));
            if (view.getId() == R$id.rl_content) {
                if (a != null) {
                    AppUtils.startSLLiveActivity(WatchRecordActivity.this.f4601c, a, "2", WatchRecordActivity.this.getString(R$string.fq_live_enter_source_watch_history));
                }
            } else if (view.getId() == R$id.tv_delete) {
                SureCancelDialog.m14655a(WatchRecordActivity.this.getString(R$string.fq_sure_del_all_record), new View$OnClickListenerC2167a(a, i)).show(WatchRecordActivity.this.getSupportFragmentManager());
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.WatchRecordActivity$d */
    /* loaded from: classes2.dex */
    public class C2168d implements Observer<List<WatchRecordEntity>> {
        public C2168d() {
        }

        /* renamed from: a */
        public void onNext(List<WatchRecordEntity> list) {
            WatchRecordActivity.this.f5430p.setNewData(list);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (WatchRecordActivity.this.f4604f != null) {
                WatchRecordActivity.this.f4604f.m14292b();
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (WatchRecordActivity.this.f4604f != null) {
                WatchRecordActivity.this.f4604f.m14287d();
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (WatchRecordActivity.this.f4604f != null) {
                WatchRecordActivity.this.f4604f.m14289c();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.WatchRecordActivity$e */
    /* loaded from: classes2.dex */
    public class C2169e implements Function<Boolean, List<WatchRecordEntity>> {
        public C2169e(WatchRecordActivity watchRecordActivity) {
        }

        /* renamed from: a */
        public List<WatchRecordEntity> apply(Boolean bool) {
            return DBUtils.m1557a(WatchRecordEntity.class, "liveTime desc", "userId = ?", UserInfoManager.getInstance().getUserId());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_watch_record;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new C2165b());
        this.f5430p.setOnItemChildClickListener(new C2166c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: h0 */
    public final void m17340h0() {
        ((DefaultItemAnimator) this.f5429o.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5429o.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5429o.addItemDecoration(new RVDividerLinear(this.f4601c, R$color.fq_view_divider_color));
        this.f5430p = new WatchRecordAdapter(R$layout.fq_item_list_watch_record);
        this.f5429o.setAdapter(this.f5430p);
        this.f5430p.bindToRecyclerView(this.f5429o);
        this.f5430p.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, 39));
    }

    /* renamed from: i0 */
    public final void m17338i0() {
        Observable.m503a(true).m484c(new C2169e(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2168d());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18416a(R$string.fq_my_live_watch_record, R$string.fq_text_history_clear, new View$OnClickListenerC2163a());
        this.f5428n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f5429o = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5428n.setEnableRefresh(false);
        this.f5428n.setEnableLoadMore(false);
        m17340h0();
        m17338i0();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public WatchRecordPresenter mo17085z() {
        return new WatchRecordPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final LiveEntity m17350a(WatchRecordEntity watchRecordEntity) {
        LiveEntity liveEntity = new LiveEntity();
        if (watchRecordEntity == null) {
            return liveEntity;
        }
        liveEntity.liveId = watchRecordEntity.liveId;
        liveEntity.liveCoverUrl = watchRecordEntity.coverUrl;
        liveEntity.tag = watchRecordEntity.label;
        liveEntity.topic = watchRecordEntity.title;
        liveEntity.nickname = watchRecordEntity.anchorNickname;
        return liveEntity;
    }
}
