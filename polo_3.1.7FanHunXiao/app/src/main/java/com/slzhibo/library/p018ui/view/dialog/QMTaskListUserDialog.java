package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.QMInteractTaskListEntity;
import com.slzhibo.library.p018ui.adapter.QMTaskListUserAdapter;
import com.slzhibo.library.p018ui.view.dialog.QMTaskListUserDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p067e.p304t.p305a.p312f.GiftDownLoadManager;
import p067e.p304t.p305a.p316h.p325d.OnQMInteractCallback;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p481f.p482a.Observable;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog */
/* loaded from: classes2.dex */
public class QMTaskListUserDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public ImageView f7366f;

    /* renamed from: g */
    public RecyclerView f7367g;

    /* renamed from: h */
    public SmartRefreshLayout f7368h;

    /* renamed from: i */
    public QMTaskListUserAdapter f7369i;

    /* renamed from: j */
    public String f7370j;

    /* renamed from: k */
    public OnQMInteractCallback f7371k;

    /* renamed from: l */
    public QMInteractTaskEntity f7372l;

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog$a */
    /* loaded from: classes2.dex */
    public class C2702a implements OnRefreshLoadMoreListener {
        public C2702a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            QMTaskListUserDialog qMTaskListUserDialog = QMTaskListUserDialog.this;
            qMTaskListUserDialog.pageNum++;
            qMTaskListUserDialog.m15023d(false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog$b */
    /* loaded from: classes2.dex */
    public class C2703b implements BaseQuickAdapter.OnItemChildClickListener {
        public C2703b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
            if (qMInteractTaskEntity != null && view.getId() == R$id.tv_status && QMTaskListUserDialog.this.f7371k != null) {
                QMTaskListUserDialog.this.f7371k.mo4241a(QMTaskListUserDialog.this.m15035a(qMInteractTaskEntity));
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog$c */
    /* loaded from: classes2.dex */
    public class C2704c extends SimpleRxObserver<QMInteractTaskListEntity> {
        public C2704c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(QMInteractTaskListEntity qMInteractTaskListEntity) {
            if (qMInteractTaskListEntity == null) {
                QMTaskListUserDialog.this.f7369i.setNewData(null);
            } else if (qMInteractTaskListEntity.intimateTaskList == null) {
                QMTaskListUserDialog.this.f7369i.setNewData(null);
            } else {
                QMTaskListUserDialog.this.f7369i.setNewData(qMInteractTaskListEntity.intimateTaskList);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog$d */
    /* loaded from: classes2.dex */
    public class C2705d extends ServerResultFunction<QMInteractTaskListEntity> {
        public C2705d(QMTaskListUserDialog qMTaskListUserDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog$e */
    /* loaded from: classes2.dex */
    public class C2706e extends SimpleRxObserver<Boolean> {
        public C2706e(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            QMTaskListUserDialog.this.f7369i.notifyDataSetChanged();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog$f */
    /* loaded from: classes2.dex */
    public class C2707f extends SimpleRxObserver<Boolean> {
        public C2707f() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            QMTaskListUserDialog.this.f7369i.notifyDataSetChanged();
        }
    }

    /* renamed from: d */
    public final void m15023d(boolean z) {
        ApiRetrofit.getInstance().getApiService().userTaskListService(new RequestParams().getLiveId(this.f7370j)).m484c(new C2705d(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2704c(this.mContext));
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7370j = bundle.getString(ConstantUtils.RESULT_ID);
        this.f7372l = (QMInteractTaskEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_qm_task_user;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f7368h.setOnRefreshLoadMoreListener(new C2702a());
        this.f7369i.setOnItemChildClickListener(new C2703b());
        RxViewUtils.m1121a().m1120a(view.findViewById(R$id.tv_send_invitation), 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.k2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                QMTaskListUserDialog.this.m15030a(obj);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f7366f = (ImageView) view.findViewById(R$id.iv_dialog_bg);
        this.f7367g = (RecyclerView) view.findViewById(R$id.rv_selected_list);
        this.f7368h = (SmartRefreshLayout) view.findViewById(R$id.refresh_selected_list);
        GlideUtils.loadRoundCornersImage(this.mContext, this.f7366f, R$drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.TOP);
        m15022r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f7372l != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f7372l);
            this.f7369i.setNewData(arrayList);
            return;
        }
        m15020v();
    }

    /* renamed from: r */
    public final void m15022r() {
        ((DefaultItemAnimator) this.f7367g.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f7367g.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7369i = new QMTaskListUserAdapter(R$layout.fq_item_list_qm_task_detail);
        this.f7367g.setAdapter(this.f7369i);
        this.f7369i.bindToRecyclerView(this.f7367g);
        this.f7369i.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    /* renamed from: t */
    public boolean m15021t() {
        for (QMInteractTaskEntity qMInteractTaskEntity : this.f7369i.getData()) {
            if (TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: v */
    public void m15020v() {
        this.pageNum = 1;
        m15023d(true);
    }

    /* renamed from: b */
    public void m15024b(final List<QMInteractTaskEntity> list) {
        if (list != null && !list.isEmpty()) {
            Observable.m503a(this.f7369i.getData()).m484c(new Function() { // from class: e.t.a.h.f.b.m2
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return QMTaskListUserDialog.m15027a(list, (List) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2706e(this.mContext));
        }
    }

    /* renamed from: a */
    public static QMTaskListUserDialog m15028a(String str, QMInteractTaskEntity qMInteractTaskEntity, OnQMInteractCallback lVar) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, qMInteractTaskEntity);
        QMTaskListUserDialog qMTaskListUserDialog = new QMTaskListUserDialog();
        qMTaskListUserDialog.setArguments(bundle);
        qMTaskListUserDialog.m15031a(lVar);
        return qMTaskListUserDialog;
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m15025b(String str, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) it.next();
            if (TextUtils.equals(qMInteractTaskEntity.taskId, str)) {
                qMInteractTaskEntity.status = ConstantUtils.QM_TASK_STATUS_103;
            }
        }
        return true;
    }

    /* renamed from: a */
    public /* synthetic */ void m15030a(Object obj) {
        if (this.f7371k == null) {
            return;
        }
        if (m15021t()) {
            this.f7371k.mo4242a();
        } else {
            showToast(R$string.fq_qm_start_task_wait_tips);
        }
    }

    /* renamed from: a */
    public void m15031a(OnQMInteractCallback lVar) {
        this.f7371k = lVar;
    }

    /* renamed from: a */
    public final GiftDownloadItemEntity m15035a(QMInteractTaskEntity qMInteractTaskEntity) {
        return GiftDownLoadManager.m4388g().m4394d(qMInteractTaskEntity.giftMarkId);
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m15027a(List list, List list2) throws Exception {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) it.next();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                QMInteractTaskEntity qMInteractTaskEntity2 = (QMInteractTaskEntity) it2.next();
                if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                    qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity2.chargeGiftNum;
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m15029a(final String str) {
        if (!TextUtils.isEmpty(str)) {
            Observable.m503a(this.f7369i.getData()).m484c(new Function() { // from class: e.t.a.h.f.b.l2
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return QMTaskListUserDialog.m15025b(str, (List) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2707f());
        }
    }
}
