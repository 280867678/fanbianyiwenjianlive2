package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p018ui.adapter.LiveVipAdapter;
import com.slzhibo.library.p018ui.view.dialog.VipDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.emptyview.VipEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.VipDialog */
/* loaded from: classes2.dex */
public class VipDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public RecyclerView f7548f;

    /* renamed from: g */
    public TextView f7549g;

    /* renamed from: h */
    public TextView f7550h;

    /* renamed from: i */
    public ProgressBar f7551i;

    /* renamed from: j */
    public LinearLayout f7552j;

    /* renamed from: k */
    public LinearLayout f7553k;

    /* renamed from: l */
    public long f7554l = 0;

    /* renamed from: m */
    public int f7555m = 2;

    /* renamed from: n */
    public LiveVipAdapter f7556n;

    /* renamed from: o */
    public AnchorEntity f7557o;

    /* renamed from: p */
    public OnLivePusherInfoCallback f7558p;

    /* renamed from: com.slzhibo.library.ui.view.dialog.VipDialog$a */
    /* loaded from: classes2.dex */
    public class C2739a implements Observer<List<UserEntity>> {
        public C2739a() {
        }

        /* renamed from: a */
        public void onNext(List<UserEntity> list) {
            if (list != null) {
                VipDialog.this.f7556n.setNewData(list);
                VipDialog.this.f7553k.setVisibility(list.isEmpty() ? 8 : 0);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            VipDialog.this.m14814d(false);
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            VipDialog.this.m14814d(false);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            VipDialog.this.m14814d(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.VipDialog$b */
    /* loaded from: classes2.dex */
    public class C2740b extends ServerResultFunction<List<UserEntity>> {
        public C2740b(VipDialog vipDialog) {
        }
    }

    /* renamed from: d */
    public final void m14814d(boolean z) {
        int i = 0;
        this.f7551i.setVisibility(z ? 0 : 4);
        LinearLayout linearLayout = this.f7552j;
        if (z) {
            i = 4;
        }
        linearLayout.setVisibility(i);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7557o = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.f7554l = bundle.getLong(ConstantUtils.RESULT_COUNT, 0L);
        this.f7555m = bundle.getInt(ConstantUtils.RESULT_FLAG, 2);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.74d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_vip_top;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f7556n.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.p3
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                VipDialog.this.m14818a(baseQuickAdapter, view2, i);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f7550h, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.o3
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                VipDialog.this.m14816a(obj);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f7548f = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f7549g = (TextView) view.findViewById(R$id.tv_vip_count);
        this.f7550h = (TextView) view.findViewById(R$id.tv_open);
        this.f7551i = (ProgressBar) view.findViewById(R$id.progress_wheel);
        this.f7552j = (LinearLayout) view.findViewById(R$id.ll_content_bg);
        this.f7553k = (LinearLayout) view.findViewById(R$id.ll_footer_bg);
        this.f7549g.setText(getString(R$string.fq_vip_place_count, AppUtils.formatLiveVipCount(this.f7554l)));
        this.f7550h.setText(AppUtils.isNobilityUser() ? R$string.fq_nobility_renewal_fee : R$string.fq_nobility_open);
        int i = 4;
        if (!AppUtils.isEnableNobility()) {
            this.f7550h.setVisibility(4);
        } else {
            TextView textView = this.f7550h;
            if (AppUtils.isAudienceLiveType(this.f7555m)) {
                i = 0;
            }
            textView.setVisibility(i);
        }
        m14813r();
        m14812t();
    }

    /* renamed from: r */
    public final void m14813r() {
        this.f7556n = new LiveVipAdapter(R$layout.fq_item_list_vip);
        this.f7548f.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7548f.setAdapter(this.f7556n);
        this.f7556n.bindToRecyclerView(this.f7548f);
        this.f7556n.setEmptyView(new VipEmptyView(this.mContext));
    }

    /* renamed from: t */
    public final void m14812t() {
        AnchorEntity anchorEntity = this.f7557o;
        if (anchorEntity != null) {
            ApiRetrofit.getInstance().getApiService().getVipSeatListService(new RequestParams().getVipSeatListParams(anchorEntity.liveId)).m484c(new C2740b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2739a());
        }
    }

    /* renamed from: v */
    public final void m14811v() {
        if (AppUtils.isAudienceLiveType(this.f7555m)) {
            AppUtils.toNobilityOpenActivity(this.mContext, this.f7557o);
        }
    }

    /* renamed from: a */
    public static VipDialog m14821a(AnchorEntity anchorEntity, long j, int i, OnLivePusherInfoCallback hVar) {
        Bundle bundle = new Bundle();
        VipDialog vipDialog = new VipDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putLong(ConstantUtils.RESULT_COUNT, j);
        bundle.putInt(ConstantUtils.RESULT_FLAG, i);
        vipDialog.setArguments(bundle);
        vipDialog.m14817a(hVar);
        return vipDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m14818a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        OnLivePusherInfoCallback hVar;
        UserEntity userEntity = (UserEntity) baseQuickAdapter.getItem(i);
        if (userEntity != null && (hVar = this.f7558p) != null) {
            hVar.mo4282a(userEntity);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m14816a(Object obj) {
        m14811v();
    }

    /* renamed from: a */
    public void m14817a(OnLivePusherInfoCallback hVar) {
        this.f7558p = hVar;
    }
}
