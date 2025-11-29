package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.ProgressBar;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.adapter.RankingAdapter;
import com.slzhibo.library.p018ui.view.dialog.RankingAllDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnUserCardCallback;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.RankingAllDialog */
/* loaded from: classes2.dex */
public class RankingAllDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public RecyclerView f7378f;

    /* renamed from: g */
    public ProgressBar f7379g;

    /* renamed from: h */
    public int f7380h;

    /* renamed from: i */
    public RankingAdapter f7381i;

    /* renamed from: j */
    public OnUserCardCallback f7382j;

    /* renamed from: com.slzhibo.library.ui.view.dialog.RankingAllDialog$a */
    /* loaded from: classes2.dex */
    public class C2708a implements BaseQuickAdapter.OnItemClickListener {
        public C2708a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            AnchorEntity anchorEntity;
            if (RankingAllDialog.this.f7382j != null && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i)) != null) {
                RankingAllDialog.this.f7382j.mo4233a(anchorEntity);
                if (RankingAllDialog.this.f7380h == 4) {
                    RankingAllDialog.this.dismiss();
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.RankingAllDialog$b */
    /* loaded from: classes2.dex */
    public class C2709b implements Observer<List<AnchorEntity>> {
        public C2709b() {
        }

        /* renamed from: a */
        public void onNext(List<AnchorEntity> list) {
            if (list != null) {
                RankingAllDialog.this.f7381i.m16904d(4);
                RankingAllDialog.this.f7381i.setNewData(list);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            RankingAllDialog.this.m15009d(false);
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            RankingAllDialog.this.m15009d(false);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            RankingAllDialog.this.m15009d(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.RankingAllDialog$c */
    /* loaded from: classes2.dex */
    public class C2710c extends ServerResultFunction<List<AnchorEntity>> {
        public C2710c(RankingAllDialog rankingAllDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.RankingAllDialog$d */
    /* loaded from: classes2.dex */
    public class C2711d implements Observer<List<AnchorEntity>> {
        public C2711d() {
        }

        /* renamed from: a */
        public void onNext(List<AnchorEntity> list) {
            if (list != null) {
                RankingAllDialog.this.f7381i.m16904d(5);
                RankingAllDialog.this.f7381i.setNewData(list);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            RankingAllDialog.this.m15009d(false);
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            RankingAllDialog.this.m15009d(false);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            RankingAllDialog.this.m15009d(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.RankingAllDialog$e */
    /* loaded from: classes2.dex */
    public class C2712e extends ServerResultFunction<List<AnchorEntity>> {
        public C2712e(RankingAllDialog rankingAllDialog) {
        }
    }

    /* renamed from: d */
    public final void m15009d(boolean z) {
        int i = 0;
        this.f7379g.setVisibility(z ? 0 : 4);
        RecyclerView recyclerView = this.f7378f;
        if (z) {
            i = 4;
        }
        recyclerView.setVisibility(i);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.f7670e;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_top_all;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f7381i.setOnItemClickListener(new C2708a());
        this.f7381i.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.f.b.n2
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                RankingAllDialog.this.m15013a(baseQuickAdapter, view2, i);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f7380h = getArgumentsInt("topTagValue", 4);
        this.f7378f = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f7379g = (ProgressBar) view.findViewById(R$id.progress_wheel);
        ((DefaultItemAnimator) this.f7378f.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f7378f.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7381i = new RankingAdapter(R$layout.fq_item_list_live_top_new, 4);
        this.f7378f.setAdapter(this.f7381i);
        this.f7381i.bindToRecyclerView(this.f7378f);
        this.f7381i.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
        m15008r();
    }

    /* renamed from: r */
    public final void m15008r() {
        if (this.f7380h == 4) {
            ApiRetrofit.getInstance().getApiService().getCharmTopListService(new RequestParams().getHomeTopParams("all")).m484c(new C2710c(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2709b());
        } else {
            ApiRetrofit.getInstance().getApiService().getStrengthTopListService(new RequestParams().getHomeStrengthTopParams("all")).m484c(new C2712e(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2711d());
        }
    }

    /* renamed from: a */
    public static RankingAllDialog m15016a(int i, OnUserCardCallback mVar) {
        Bundle bundle = new Bundle();
        RankingAllDialog rankingAllDialog = new RankingAllDialog();
        bundle.putInt("topTagValue", i);
        rankingAllDialog.setArguments(bundle);
        rankingAllDialog.m15012a(mVar);
        return rankingAllDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m15013a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity;
        if (view.getId() == R$id.tv_attention && this.f7382j != null && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i)) != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.userId)) {
            this.f7382j.mo4234a(view, anchorEntity);
        }
    }

    /* renamed from: a */
    public void m15012a(OnUserCardCallback mVar) {
        this.f7382j = mVar;
    }
}
