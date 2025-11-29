package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ReceiveGiftRecordEntity;
import com.slzhibo.library.model.ReceiveGiftRecordPageEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p018ui.adapter.GiftRecordAdapter;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.Collection;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.view.dialog.GiftRecordDialog */
/* loaded from: classes2.dex */
public class GiftRecordDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public TextView f6744f;

    /* renamed from: g */
    public TextView f6745g;

    /* renamed from: h */
    public RecyclerView f6746h;

    /* renamed from: i */
    public GiftRecordAdapter f6747i;

    /* renamed from: j */
    public SmartRefreshLayout f6748j;

    /* renamed from: k */
    public boolean f6749k;

    /* renamed from: l */
    public int f6750l;

    /* renamed from: m */
    public SimpleUserCardCallback f6751m;

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftRecordDialog$a */
    /* loaded from: classes2.dex */
    public class C2458a implements OnRefreshLoadMoreListener {
        public C2458a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            GiftRecordDialog.this.f6749k = false;
            GiftRecordDialog giftRecordDialog = GiftRecordDialog.this;
            giftRecordDialog.pageNum++;
            giftRecordDialog.m15712t();
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            GiftRecordDialog.this.f6749k = true;
            GiftRecordDialog giftRecordDialog = GiftRecordDialog.this;
            giftRecordDialog.pageNum = 1;
            giftRecordDialog.m15712t();
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftRecordDialog$b */
    /* loaded from: classes2.dex */
    public class C2459b implements BaseQuickAdapter.OnItemClickListener {
        public C2459b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            ReceiveGiftRecordEntity receiveGiftRecordEntity = (ReceiveGiftRecordEntity) baseQuickAdapter.getItem(i);
            if (receiveGiftRecordEntity != null && GiftRecordDialog.this.f6751m != null) {
                UserEntity userEntity = new UserEntity();
                userEntity.setUserId(receiveGiftRecordEntity.userId);
                userEntity.setAvatar(receiveGiftRecordEntity.avatar);
                userEntity.setName(receiveGiftRecordEntity.name);
                userEntity.setSex(receiveGiftRecordEntity.sex);
                userEntity.setExpGrade(receiveGiftRecordEntity.expGrade);
                userEntity.setGuardType(NumberUtils.string2int(receiveGiftRecordEntity.guardType));
                userEntity.setRole(receiveGiftRecordEntity.role);
                userEntity.setNobilityType(receiveGiftRecordEntity.nobilityType);
                userEntity.setUserRole(receiveGiftRecordEntity.userRole);
                GiftRecordDialog.this.f6751m.mo4232a(userEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftRecordDialog$c */
    /* loaded from: classes2.dex */
    public class C2460c extends SimpleRxObserver<ReceiveGiftRecordPageEntity> {
        public C2460c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(ReceiveGiftRecordPageEntity receiveGiftRecordPageEntity) {
            if (receiveGiftRecordPageEntity != null) {
                ReceiveGiftRecordPageEntity.GiftStatisticsEntity giftStatisticsEntity = receiveGiftRecordPageEntity.statis;
                if (giftStatisticsEntity != null) {
                    GiftRecordDialog.this.f6744f.setText(GiftRecordDialog.this.mContext.getString(R$string.fq_git_expected_profits, AppUtils.formatDisplayPrice(giftStatisticsEntity.totalPracticalPrice, false)));
                    GiftRecordDialog.this.f6745g.setText(GiftRecordDialog.this.mContext.getString(R$string.fq_git_rewards_personal, String.valueOf(giftStatisticsEntity.payMemberCount)));
                }
                HttpResultPageModel<ReceiveGiftRecordEntity> httpResultPageModel = receiveGiftRecordPageEntity.page;
                if (httpResultPageModel != null) {
                    if (GiftRecordDialog.this.f6749k) {
                        GiftRecordDialog.this.f6747i.setNewData(httpResultPageModel.dataList);
                    } else {
                        GiftRecordDialog.this.f6747i.addData((Collection) httpResultPageModel.dataList);
                    }
                    AppUtils.updateRefreshLayoutFinishStatus(GiftRecordDialog.this.f6748j, httpResultPageModel.isMorePage(), GiftRecordDialog.this.f6749k);
                }
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            if (!GiftRecordDialog.this.f6749k) {
                GiftRecordDialog.this.f6748j.finishLoadMore();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftRecordDialog$d */
    /* loaded from: classes2.dex */
    public class C2461d extends ServerResultFunction<ReceiveGiftRecordPageEntity> {
        public C2461d(GiftRecordDialog giftRecordDialog) {
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6750l = bundle.getInt(ConstantUtils.RESULT_COUNT);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.f7670e;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_layout_bottom_gift_record_view;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6748j.setOnRefreshLoadMoreListener(new C2458a());
        this.f6747i.setOnItemClickListener(new C2459b());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6748j = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f6746h = (RecyclerView) view.findViewById(R$id.rv_operate);
        this.f6744f = (TextView) view.findViewById(R$id.tv_expected_profits);
        this.f6745g = (TextView) view.findViewById(R$id.tv_rewards_personal);
        m15713r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f6749k = true;
        this.pageNum = 1;
        this.f6748j.autoRefresh();
        m15712t();
    }

    /* renamed from: r */
    public final void m15713r() {
        this.f6747i = new GiftRecordAdapter(R$layout.fq_item_list_gift_record_view);
        this.f6746h.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f6746h.setAdapter(this.f6747i);
        this.f6747i.bindToRecyclerView(this.f6746h);
        this.f6747i.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 40));
        this.f6747i.setHeaderAndEmpty(true);
    }

    /* renamed from: t */
    public final void m15712t() {
        ApiRetrofit.getInstance().getApiService().getLiveCountPageService(new RequestParams().getLiveCountPageService(this.pageNum, this.f6750l)).m484c(new C2461d(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2460c(this.mContext));
    }
}
