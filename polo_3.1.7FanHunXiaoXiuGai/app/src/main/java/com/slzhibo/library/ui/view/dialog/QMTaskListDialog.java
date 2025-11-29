package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.QMTaskListAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.ui.p325d.OnQMInteractCallback;
import io1.reactivex.Observable;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.Consumer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog */
/* loaded from: classes2.dex */
public class QMTaskListDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public ImageView f7327f;

    /* renamed from: g */
    public TextView f7328g;

    /* renamed from: h */
    public TextView f7329h;

    /* renamed from: i */
    public RecyclerView f7330i;

    /* renamed from: j */
    public RecyclerView f7331j;

    /* renamed from: k */
    public ImageView f7332k;

    /* renamed from: l */
    public SmartRefreshLayout f7333l;

    /* renamed from: m */
    public View f7334m;

    /* renamed from: n */
    public QMTaskListAdapter f7335n;

    /* renamed from: o */
    public QMTaskListAdapter f7336o;

    /* renamed from: p */
    public String f7337p;

    /* renamed from: q */
    public OnQMInteractCallback f7338q;

    /* renamed from: r */
    public SureCancelDialog f7339r;

    /* renamed from: s */
    public Disposable f7340s;

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$a */
    /* loaded from: classes2.dex */
    public class C2683a extends ServerResultFunction<HttpResultPageModel<QMInteractTaskEntity>> {
        public C2683a(QMTaskListDialog qMTaskListDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$c */
    /* loaded from: classes2.dex */
    public class C2685c extends ServerResultFunction<Object> {
        public C2685c(QMTaskListDialog qMTaskListDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$d */
    /* loaded from: classes2.dex */
    public class C2686d extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ String f7347b;

        /* renamed from: c */
        public final /* synthetic */ ResultCallBack f7348c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2686d(Context context, String str, ResultCallBack resultCallBack) {
            super(context);
            this.f7347b = str;
            this.f7348c = resultCallBack;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (TextUtils.equals(this.f7347b, ConstantUtils.QM_TASK_STATUS_204)) {
                QMTaskListDialog.this.dismiss();
            }
            ResultCallBack resultCallBack = this.f7348c;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(obj);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            ResultCallBack resultCallBack = this.f7348c;
            if (resultCallBack != null) {
                resultCallBack.onError(i, str);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$e */
    /* loaded from: classes2.dex */
    public class C2687e extends ServerResultFunction<Object> {
        public C2687e(QMTaskListDialog qMTaskListDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$f */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2688f implements View.OnClickListener {
        public View$OnClickListenerC2688f(QMTaskListDialog qMTaskListDialog) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$g */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2689g implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ QMInteractTaskEntity f7350b;

        public View$OnClickListenerC2689g(QMInteractTaskEntity qMInteractTaskEntity) {
            this.f7350b = qMInteractTaskEntity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMTaskListDialog.this.m15054a(this.f7350b.f4645id, ConstantUtils.QM_TASK_STATUS_204);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$h */
    /* loaded from: classes2.dex */
    public class C2690h implements Consumer<Long> {

        /* renamed from: b */
        public final /* synthetic */ String f7352b;

        /* renamed from: c */
        public final /* synthetic */ String f7353c;

        /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$h$a */
        /* loaded from: classes2.dex */
        public class C2691a implements ResultCallBack<Object> {

            /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$h$a$a */
            /* loaded from: classes2.dex */
            public class C2692a implements ResultCallBack<Object> {
                public C2692a() {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    QMTaskListDialog.this.m15044e(true);
                }
            }

            public C2691a() {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                C2690h hVar = C2690h.this;
                QMTaskListDialog.this.m15053a(hVar.f7352b, ConstantUtils.QM_TASK_STATUS_202, new C2692a());
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
            }
        }

        public C2690h(String str, String str2) {
            this.f7352b = str;
            this.f7353c = str2;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (QMTaskListDialog.this.f7340s != null) {
                QMTaskListDialog.this.m15053a(this.f7352b, this.f7353c, new C2691a());
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$i */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2693i implements View.OnClickListener {
        public View$OnClickListenerC2693i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (QMTaskListDialog.this.f7338q != null) {
                QMTaskListDialog.this.f7338q.mo4242a();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$j */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2694j implements View.OnClickListener {
        public View$OnClickListenerC2694j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!QMTaskListDialog.this.f7328g.isSelected()) {
                QMTaskListDialog.this.m15046d(true);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$k */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2695k implements View.OnClickListener {
        public View$OnClickListenerC2695k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!QMTaskListDialog.this.f7329h.isSelected()) {
                QMTaskListDialog.this.m15046d(false);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$l */
    /* loaded from: classes2.dex */
    public class C2696l implements OnRefreshLoadMoreListener {
        public C2696l() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            QMTaskListDialog qMTaskListDialog = QMTaskListDialog.this;
            qMTaskListDialog.pageNum++;
            qMTaskListDialog.m15044e(false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            QMTaskListDialog.this.m15044e(true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$m */
    /* loaded from: classes2.dex */
    public class C2697m implements BaseQuickAdapter.OnItemChildClickListener {
        public C2697m() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            int id = view.getId();
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
            if (qMInteractTaskEntity != null) {
                if (id == R$id.tv_refuse) {
                    QMTaskListDialog.this.m15052a(false, ConstantUtils.QM_TASK_STATUS_202, i, baseQuickAdapter, qMInteractTaskEntity);
                } else if (id == R$id.tv_accept) {
                    QMTaskListDialog.this.m15052a(true, ConstantUtils.QM_TASK_STATUS_203, i, baseQuickAdapter, qMInteractTaskEntity);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$n */
    /* loaded from: classes2.dex */
    public class C2698n implements BaseQuickAdapter.OnItemChildClickListener {
        public C2698n() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            String str;
            int id = view.getId();
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
            if (qMInteractTaskEntity != null && id == R$id.tv_status) {
                if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_203)) {
                    str = ConstantUtils.QM_TASK_STATUS_204;
                } else if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_204)) {
                    str = ConstantUtils.QM_TASK_STATUS_205;
                } else if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103)) {
                    str = ConstantUtils.QM_TASK_STATUS_104;
                } else {
                    str = TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101) ? ConstantUtils.QM_TASK_STATUS_102 : "";
                }
                QMTaskListDialog.this.m15052a(false, str, i, baseQuickAdapter, qMInteractTaskEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$o */
    /* loaded from: classes2.dex */
    public class C2699o extends SimpleRxObserver<List<QMInteractTaskEntity>> {
        public C2699o(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }

        public void accept(List<QMInteractTaskEntity> list) {
            if (list != null) {
                QMTaskListDialog.this.f7336o.setNewData(list);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$p */
    /* loaded from: classes2.dex */
    public class C2700p extends ServerResultFunction<List<QMInteractTaskEntity>> {
        public C2700p(QMTaskListDialog qMTaskListDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$q */
    /* loaded from: classes2.dex */
    public class C2701q extends SimpleRxObserver<HttpResultPageModel<QMInteractTaskEntity>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f7364b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2701q(Context context, boolean z) {
            super(context);
            this.f7364b = z;
        }

        /* renamed from: a */
        public void accept(HttpResultPageModel<QMInteractTaskEntity> httpResultPageModel) {
            if (httpResultPageModel != null && httpResultPageModel.dataList != null) {
                if (this.f7364b) {
                    QMTaskListDialog.this.f7335n.replaceData(httpResultPageModel.dataList);
                } else {
                    QMTaskListDialog.this.f7335n.addData((Collection) httpResultPageModel.dataList);
                }
                AppUtils.updateRefreshLayoutFinishStatus(QMTaskListDialog.this.f7333l, httpResultPageModel.isMorePage(), this.f7364b);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            if (!this.f7364b) {
                QMTaskListDialog.this.f7333l.finishLoadMore();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: a */
    public final boolean m15062a(int i) {
        return i == 200074 || i == 200006 || i == 200073 || i == 200503;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, android.support.p001v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        dismissDialogFragment(this.f7339r);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7337p = bundle.getString(ConstantUtils.RESULT_ID);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_qm_task;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f7332k.setOnClickListener(new View$OnClickListenerC2693i());
        this.f7328g.setOnClickListener(new View$OnClickListenerC2694j());
        this.f7329h.setOnClickListener(new View$OnClickListenerC2695k());
        this.f7333l.setOnRefreshLoadMoreListener(new C2696l());
        this.f7335n.setOnItemChildClickListener(new C2697m());
        this.f7336o.setOnItemChildClickListener(new C2698n());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f7327f = (ImageView) view.findViewById(R$id.iv_dialog_bg);
        this.f7328g = (TextView) view.findViewById(R$id.tv_selected);
        this.f7329h = (TextView) view.findViewById(R$id.tv_accepted);
        this.f7330i = (RecyclerView) view.findViewById(R$id.rv_selected_list);
        this.f7331j = (RecyclerView) view.findViewById(R$id.rv_accepted_list);
        this.f7332k = (ImageView) view.findViewById(R$id.iv_add);
        this.f7333l = (SmartRefreshLayout) view.findViewById(R$id.refresh_selected_list);
        this.f7334m = view.findViewById(R$id.rl_selected_list_bg);
        GlideUtils.loadRoundCornersImage(this.mContext, this.f7327f, R$drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.TOP);
        m15040t();
        m15041r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m15046d(true);
    }

    /* renamed from: r */
    public final void m15041r() {
        ((DefaultItemAnimator) this.f7331j.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f7331j.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7336o = new QMTaskListAdapter(R$layout.fq_item_list_qm_task_detail);
        this.f7331j.setAdapter(this.f7336o);
        this.f7336o.bindToRecyclerView(this.f7331j);
        this.f7336o.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    /* renamed from: t */
    public final void m15040t() {
        ((DefaultItemAnimator) this.f7330i.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f7330i.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7335n = new QMTaskListAdapter(R$layout.fq_item_list_qm_task_detail);
        this.f7330i.setAdapter(this.f7335n);
        this.f7335n.bindToRecyclerView(this.f7330i);
        this.f7335n.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    /* renamed from: v */
    public final void m15039v() {
        ApiRetrofit.getInstance().getApiService().anchorAcceptedTaskListService(new RequestParams().getIntimateTaskListParams(this.f7337p, "2")).m484c(new C2700p(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2699o(this.mContext));
    }

    /* renamed from: w */
    public final void m15038w() {
        Disposable bVar = this.f7340s;
        if (bVar != null && !bVar.isDisposed()) {
            this.f7340s.dispose();
            this.f7340s = null;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$b */
    /* loaded from: classes2.dex */
    public class C2684b extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ boolean f7341b;

        /* renamed from: c */
        public final /* synthetic */ BaseQuickAdapter f7342c;

        /* renamed from: d */
        public final /* synthetic */ String f7343d;

        /* renamed from: e */
        public final /* synthetic */ QMInteractTaskEntity f7344e;

        /* renamed from: f */
        public final /* synthetic */ int f7345f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2684b(Context context, boolean z, BaseQuickAdapter baseQuickAdapter, String str, QMInteractTaskEntity qMInteractTaskEntity, int i) {
            super(context);
            this.f7341b = z;
            this.f7342c = baseQuickAdapter;
            this.f7343d = str;
            this.f7344e = qMInteractTaskEntity;
            this.f7345f = i;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
            if (r8.equals(com.slzhibo.library.utils.ConstantUtils.QM_TASK_STATUS_202) != false) goto L_0x0038;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
            if (r8.equals(com.slzhibo.library.utils.ConstantUtils.QM_TASK_STATUS_102) != false) goto L_0x0081;
         */
        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void accept(java.lang.Object r8) {
            /*
                r7 = this;
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.this
                r8.dismissLoadingDialog()
                com.slzhibo.library.utils.adapter.BaseQuickAdapter r8 = r7.f7342c
                boolean r8 = r8 instanceof com.slzhibo.library.p018ui.adapter.QMTaskListAdapter
                if (r8 == 0) goto L_0x00b2
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.this
                android.widget.TextView r8 = com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.m15051b(r8)
                boolean r8 = r8.isSelected()
                r0 = 0
                r1 = -1
                r2 = 1
                if (r8 == 0) goto L_0x004d
                java.lang.String r8 = r7.f7343d
                int r3 = r8.hashCode()
                switch(r3) {
                    case 49588: goto L_0x002e;
                    case 49589: goto L_0x0024;
                    default: goto L_0x0023;
                }
            L_0x0023:
                goto L_0x0037
            L_0x0024:
                java.lang.String r0 = "203"
                boolean r8 = r8.equals(r0)
                if (r8 == 0) goto L_0x0037
                r0 = 1
                goto L_0x0038
            L_0x002e:
                java.lang.String r3 = "202"
                boolean r8 = r8.equals(r3)
                if (r8 == 0) goto L_0x0037
                goto L_0x0038
            L_0x0037:
                r0 = -1
            L_0x0038:
                if (r0 == 0) goto L_0x00b2
                if (r0 == r2) goto L_0x003e
                goto L_0x00b2
            L_0x003e:
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.this
                int r0 = com.slzhibo.library.R$string.fq_qm_task_accept_success_tips
                r8.showToast(r0)
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.this
                com.slzhibo.library.model.QMInteractTaskEntity r0 = r7.f7344e
                com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.m15058a(r8, r0)
                goto L_0x00b2
            L_0x004d:
                java.lang.String r8 = r7.f7343d
                int r3 = r8.hashCode()
                java.lang.String r4 = "204"
                r5 = 3
                r6 = 2
                switch(r3) {
                    case 48627: goto L_0x0077;
                    case 48629: goto L_0x006d;
                    case 49590: goto L_0x0065;
                    case 49591: goto L_0x005b;
                    default: goto L_0x005a;
                }
            L_0x005a:
                goto L_0x0080
            L_0x005b:
                java.lang.String r0 = "205"
                boolean r8 = r8.equals(r0)
                if (r8 == 0) goto L_0x0080
                r0 = 2
                goto L_0x0081
            L_0x0065:
                boolean r8 = r8.equals(r4)
                if (r8 == 0) goto L_0x0080
                r0 = 3
                goto L_0x0081
            L_0x006d:
                java.lang.String r0 = "104"
                boolean r8 = r8.equals(r0)
                if (r8 == 0) goto L_0x0080
                r0 = 1
                goto L_0x0081
            L_0x0077:
                java.lang.String r3 = "102"
                boolean r8 = r8.equals(r3)
                if (r8 == 0) goto L_0x0080
                goto L_0x0081
            L_0x0080:
                r0 = -1
            L_0x0081:
                if (r0 == 0) goto L_0x00b2
                if (r0 == r2) goto L_0x009b
                if (r0 == r6) goto L_0x009b
                if (r0 == r5) goto L_0x008a
                goto L_0x00b2
            L_0x008a:
                com.slzhibo.library.model.QMInteractTaskEntity r8 = r7.f7344e
                r8.status = r4
                com.slzhibo.library.utils.adapter.BaseQuickAdapter r0 = r7.f7342c
                int r1 = r7.f7345f
                r0.setData(r1, r8)
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.this
                r8.dismiss()
                goto L_0x00b2
            L_0x009b:
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.this
                e.t.a.h.d.l r8 = com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.m15060a(r8)
                if (r8 == 0) goto L_0x00b2
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.this
                e.t.a.h.d.l r8 = com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.m15060a(r8)
                com.slzhibo.library.model.QMInteractTaskEntity r0 = r7.f7344e
                java.lang.String r0 = r0.f4645id
                java.lang.String r1 = r7.f7343d
                r8.mo4239a(r0, r1)
            L_0x00b2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.dialog.QMTaskListDialog.C2684b.accept(java.lang.Object):void");
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            QMTaskListDialog.this.dismissLoadingDialog();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            if (this.f7341b) {
                QMTaskListDialog.this.showLoadingDialog(true);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            QMTaskListDialog.this.dismissLoadingDialog();
            if (TextUtils.equals(this.f7343d, ConstantUtils.QM_TASK_STATUS_203) && QMTaskListDialog.this.m15062a(i)) {
                QMInteractTaskEntity qMInteractTaskEntity = this.f7344e;
                qMInteractTaskEntity.isStartTask = true;
                this.f7342c.setData(this.f7345f, qMInteractTaskEntity);
                QMTaskListDialog.this.m15049b(this.f7344e.f4645id, this.f7343d);
            }
            if (i == 200158 || i == 200159) {
                QMTaskListDialog.this.m15044e(true);
            }
        }
    }

    /* renamed from: d */
    public final void m15046d(boolean z) {
        this.f7328g.setTextColor(ContextCompat.getColor(this.mContext, z ? R$color.fq_qm_primary : R$color.fq_qm_primary_light_2));
        int i = 0;
        this.f7328g.setBackgroundResource(z ? R$drawable.fq_qm_primary_btn_light : 0);
        this.f7329h.setTextColor(ContextCompat.getColor(this.mContext, !z ? R$color.fq_qm_primary : R$color.fq_qm_primary_light_2));
        this.f7329h.setBackgroundResource(!z ? R$drawable.fq_qm_primary_btn_light : 0);
        this.f7334m.setVisibility(z ? 0 : 4);
        this.f7331j.setVisibility(!z ? 0 : 4);
        this.f7328g.setSelected(z);
        this.f7329h.setSelected(!z);
        ImageView imageView = this.f7332k;
        if (z) {
            i = 4;
        }
        imageView.setVisibility(i);
        if (z) {
            m15044e(true);
        } else {
            m15039v();
        }
    }

    /* renamed from: e */
    public final void m15044e(boolean z) {
        if (z) {
            this.pageNum = 1;
        }
        m15038w();
        ApiRetrofit.getInstance().getApiService().anchorSelectTaskListService(new RequestParams().getIntimateTaskListParams(this.pageNum, this.f7337p, "1")).m484c(new C2683a(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2701q(this.mContext, z));
    }

    /* renamed from: b */
    public final void m15049b(String str, String str2) {
        this.f7340s = Observable.m477e(10L, TimeUnit.SECONDS).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C2690h(str, str2));
    }

    /* renamed from: a */
    public final void m15052a(boolean z, String str, int i, BaseQuickAdapter baseQuickAdapter, QMInteractTaskEntity qMInteractTaskEntity) {
        if (!TextUtils.isEmpty(str)) {
            ApiRetrofit.getInstance().getApiService().statusUpdateService(new RequestParams().getTaskStatusUpdateParams(qMInteractTaskEntity.f4645id, str)).m484c(new C2685c(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2684b(this.mContext, z, baseQuickAdapter, str, qMInteractTaskEntity, i));
        }
    }

    /* renamed from: a */
    public void m15054a(String str, String str2) {
        m15053a(str, str2, (ResultCallBack<Object>) null);
    }

    /* renamed from: a */
    public void m15053a(String str, String str2, ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().statusUpdateService(new RequestParams().getTaskStatusUpdateParams(str, str2)).m484c(new C2687e(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2686d(this.mContext, str2, resultCallBack));
    }

    /* renamed from: a */
    public final void m15061a(QMInteractTaskEntity qMInteractTaskEntity) {
        this.f7339r = SureCancelDialog.m14651a(this.mContext.getString(R$string.fq_qm_task_start_tips, qMInteractTaskEntity.putName), qMInteractTaskEntity.taskName, this.mContext.getString(R$string.fq_qm_task_later_play_tips), this.mContext.getString(R$string.fq_qm_task_start_play_tips), R$color.fq_colorRed, new View$OnClickListenerC2688f(this), new View$OnClickListenerC2689g(qMInteractTaskEntity));
        this.f7339r.show(getChildFragmentManager());
    }
}
