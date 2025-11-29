package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.adapter.DedicateTopAdapter;
import com.slzhibo.library.p018ui.view.dialog.DedicateTopAllDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.DedicateTopAllDialog */
/* loaded from: classes2.dex */
public class DedicateTopAllDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public RecyclerView f6658f;

    /* renamed from: g */
    public ProgressBar f6659g;

    /* renamed from: h */
    public DedicateTopAdapter f6660h;

    /* renamed from: i */
    public AnchorEntity f6661i;

    /* renamed from: j */
    public String f6662j;

    /* renamed from: k */
    public int f6663k = 2;

    /* renamed from: l */
    public OnLivePusherInfoCallback f6664l;

    /* renamed from: com.slzhibo.library.ui.view.dialog.DedicateTopAllDialog$a */
    /* loaded from: classes2.dex */
    public class C2440a implements Observer<List<AnchorEntity>> {
        public C2440a() {
        }

        /* renamed from: a */
        public void onNext(List<AnchorEntity> list) {
            if (list != null) {
                DedicateTopAllDialog.this.f6660h.setNewData(list);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            DedicateTopAllDialog.this.m15833d(false);
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            DedicateTopAllDialog.this.m15833d(false);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            DedicateTopAllDialog.this.m15833d(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.DedicateTopAllDialog$b */
    /* loaded from: classes2.dex */
    public class C2441b extends ServerResultFunction<List<AnchorEntity>> {
        public C2441b(DedicateTopAllDialog dedicateTopAllDialog) {
        }
    }

    /* renamed from: d */
    public final void m15833d(boolean z) {
        int i = 0;
        this.f6659g.setVisibility(z ? 0 : 4);
        RecyclerView recyclerView = this.f6658f;
        if (z) {
            i = 4;
        }
        recyclerView.setVisibility(i);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6663k = getArgumentsInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        this.f6661i = (AnchorEntity) bundle.getParcelable("anchorId_key");
        AnchorEntity anchorEntity = this.f6661i;
        this.f6662j = anchorEntity != null ? anchorEntity.userId : "";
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
        return R$layout.fq_dialog_dedicate_top_all;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6660h.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.i
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                DedicateTopAllDialog.this.m15836a(baseQuickAdapter, view2, i);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6658f = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f6659g = (ProgressBar) view.findViewById(R$id.progress_wheel);
        this.f6658f.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f6660h = new DedicateTopAdapter(R$layout.fq_item_list_dedicate_top_live, true);
        this.f6658f.setAdapter(this.f6660h);
        this.f6660h.bindToRecyclerView(this.f6658f);
        this.f6660h.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 38));
        m15834a(this.f6662j);
    }

    /* renamed from: a */
    public static DedicateTopAllDialog m15840a(int i, AnchorEntity anchorEntity, OnLivePusherInfoCallback hVar) {
        Bundle bundle = new Bundle();
        DedicateTopAllDialog dedicateTopAllDialog = new DedicateTopAllDialog();
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, i);
        bundle.putParcelable("anchorId_key", anchorEntity);
        dedicateTopAllDialog.setArguments(bundle);
        dedicateTopAllDialog.m15835a(hVar);
        return dedicateTopAllDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m15836a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null) {
            if (!anchorEntity.isRankHideBoolean() || TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                OnLivePusherInfoCallback hVar = this.f6664l;
                if (hVar != null) {
                    hVar.mo4282a(AppUtils.formatUserEntity(anchorEntity));
                    return;
                }
                return;
            }
            NobilityOpenTipsDialog.m15296a(13, new View.OnClickListener() { // from class: e.t.a.h.f.b.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DedicateTopAllDialog.this.m15839a(view2);
                }
            }).show(getChildFragmentManager());
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m15839a(View view) {
        OnLivePusherInfoCallback hVar;
        if (!AppUtils.isAnchorLiveType(this.f6663k) && (hVar = this.f6664l) != null) {
            hVar.mo4285a();
        }
    }

    /* renamed from: a */
    public final void m15834a(String str) {
        ApiRetrofit.getInstance().getApiService().getDedicateTopListService(new RequestParams().getContributionListParams("all", str)).m484c(new C2441b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2440a());
    }

    /* renamed from: a */
    public void m15835a(OnLivePusherInfoCallback hVar) {
        this.f6664l = hVar;
    }
}
