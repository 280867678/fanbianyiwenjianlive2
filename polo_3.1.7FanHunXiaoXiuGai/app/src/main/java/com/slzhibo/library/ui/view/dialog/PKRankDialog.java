package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.PKRankingAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.headview.PKRankHeadView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.p325d.OnUserCardCallback;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.PKRankDialog */
/* loaded from: classes2.dex */
public class PKRankDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public TextView f7097f;

    /* renamed from: g */
    public TextView f7098g;

    /* renamed from: h */
    public RecyclerView f7099h;

    /* renamed from: i */
    public PKRankHeadView f7100i;

    /* renamed from: j */
    public PKRankingAdapter f7101j;

    /* renamed from: k */
    public String f7102k;

    /* renamed from: l */
    public OnUserCardCallback f7103l;

    /* renamed from: com.slzhibo.library.ui.view.dialog.PKRankDialog$a */
    /* loaded from: classes2.dex */
    public class C2585a implements BaseQuickAdapter.OnItemClickListener {
        public C2585a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
            if (anchorEntity != null && PKRankDialog.this.f7103l != null) {
                PKRankDialog.this.f7103l.mo4233a(anchorEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PKRankDialog$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2586b implements View.OnClickListener {
        public View$OnClickListenerC2586b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PKRankDialog.this.m15281v();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PKRankDialog$c */
    /* loaded from: classes2.dex */
    public class C2587c extends SimpleRxObserver<List<AnchorEntity>> {
        public C2587c(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            PKRankDialog.this.f7097f.setVisibility(4);
            PKRankDialog.this.f7098g.setVisibility(0);
            PKRankDialog.this.f7099h.setVisibility(4);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            PKRankDialog.this.f7097f.setVisibility(0);
            PKRankDialog.this.f7098g.setVisibility(4);
            PKRankDialog.this.f7099h.setVisibility(4);
        }

        public void accept(List<AnchorEntity> list) {
            PKRankDialog.this.f7097f.setVisibility(4);
            PKRankDialog.this.f7098g.setVisibility(4);
            PKRankDialog.this.f7099h.setVisibility(0);
            PKRankDialog.this.f7100i.m14485a(list);
            if (list.size() > 3) {
                PKRankDialog.this.f7101j.setNewData(list.subList(3, list.size()));
            } else {
                PKRankDialog.this.f7101j.setNewData(PKRankDialog.this.m15283r());
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PKRankDialog$d */
    /* loaded from: classes2.dex */
    public class C2588d extends ServerResultFunction<List<AnchorEntity>> {
        public C2588d(PKRankDialog pKRankDialog) {
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7102k = bundle.getString(ConstantUtils.RESULT_ID);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.6d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_pk_rank;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f7100i.setOnUserCardCallback(this.f7103l);
        this.f7101j.setOnItemClickListener(new C2585a());
        this.f7098g.setOnClickListener(new View$OnClickListenerC2586b());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f7097f = (TextView) view.findViewById(R$id.tv_loading);
        this.f7098g = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.f7099h = (RecyclerView) view.findViewById(R$id.recycler_view_ranking);
        m15282t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m15281v();
    }

    /* renamed from: r */
    public final List<AnchorEntity> m15283r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        return arrayList;
    }

    /* renamed from: t */
    public final void m15282t() {
        this.f7100i = new PKRankHeadView(this.mContext);
        this.f7101j = new PKRankingAdapter(R$layout.fq_item_list_pk_rank);
        this.f7099h.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7099h.setAdapter(this.f7101j);
        this.f7101j.bindToRecyclerView(this.f7099h);
        this.f7101j.addHeaderView(this.f7100i);
    }

    /* renamed from: v */
    public final void m15281v() {
        ApiRetrofit.getInstance().getApiService().getPKRankListService(new RequestParams().getLiveId(this.f7102k)).m484c(new C2588d(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2587c(this.mContext));
    }

    /* renamed from: a */
    public static PKRankDialog m15291a(String str, OnUserCardCallback mVar) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        PKRankDialog pKRankDialog = new PKRankDialog();
        pKRankDialog.setArguments(bundle);
        pKRankDialog.m15292a(mVar);
        return pKRankDialog;
    }

    /* renamed from: a */
    public void m15292a(OnUserCardCallback mVar) {
        this.f7103l = mVar;
    }
}
