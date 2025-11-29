package com.slzhibo.library.p095ui.view.dialog;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p005v7.widget.DefaultItemAnimator;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.QMInteractTaskListEntity;
import com.slzhibo.library.p095ui.adapter.QMTaskListUserAdapter;
import com.slzhibo.library.p095ui.interfaces.OnQMInteractCallback;
import com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p095ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Function;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog */
public class QMTaskListUserDialog extends BaseBottomDialogFragment {
    private ImageView ivDialogBg;
    private String liveId;
    private OnQMInteractCallback onQMInteractCallback;
    private QMInteractTaskEntity pendingTask;
    private SmartRefreshLayout refreshSelectedList;
    private RecyclerView rvSelectedList;
    private QMTaskListUserAdapter selectTaskListAdapter;

    public static QMTaskListUserDialog newInstance(String str, QMInteractTaskEntity qMInteractTaskEntity, OnQMInteractCallback onQMInteractCallback2) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, qMInteractTaskEntity);
        QMTaskListUserDialog qMTaskListUserDialog = new QMTaskListUserDialog();
        qMTaskListUserDialog.setArguments(bundle);
        qMTaskListUserDialog.setOnQMInteractCallback(onQMInteractCallback2);
        return qMTaskListUserDialog;
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.pendingTask = (QMInteractTaskEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_qm_task_user;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.ivDialogBg = (ImageView) view.findViewById(R$id.iv_dialog_bg);
        this.rvSelectedList = (RecyclerView) view.findViewById(R$id.rv_selected_list);
        this.refreshSelectedList = (SmartRefreshLayout) view.findViewById(R$id.refresh_selected_list);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivDialogBg, R$drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.TOP);
        initTaskListAdapter();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.refreshSelectedList.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.QMTaskListUserDialog.C39381 */

            @Override // com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            }

            @Override // com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                QMTaskListUserDialog qMTaskListUserDialog = QMTaskListUserDialog.this;
                qMTaskListUserDialog.pageNum++;
                qMTaskListUserDialog.sendTaskListRequest(false);
            }
        });
        this.selectTaskListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.QMTaskListUserDialog.C39392 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null && view.getId() == R$id.tv_status && QMTaskListUserDialog.this.onQMInteractCallback != null) {
                    QMTaskListUserDialog.this.onQMInteractCallback.onSendGiftListener(QMTaskListUserDialog.this.getGiftDownloadItemEntity(qMInteractTaskEntity));
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(view.findViewById(R$id.tv_send_invitation), 500, new RxViewUtils.RxViewAction() {
            /* class com.slzhibo.library.p095ui.view.dialog.$$Lambda$QMTaskListUserDialog$mGD6q9bT2sqQp6LRfHqKLQMXQ */

            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                QMTaskListUserDialog.this.lambda$initListener$0$QMTaskListUserDialog(obj);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$QMTaskListUserDialog(Object obj) {
        if (this.onQMInteractCallback == null) {
            return;
        }
        if (isSendInvitationTask()) {
            this.onQMInteractCallback.onBackQMInteractConfigListener();
        } else {
            showToast(R$string.fq_qm_start_task_wait_tips);
        }
    }

    @Override // android.support.p002v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        if (this.pendingTask != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.pendingTask);
            this.selectTaskListAdapter.setNewData(arrayList);
            return;
        }
        onSendTaskListRequest();
    }

    public void onSendTaskListRequest() {
        this.pageNum = 1;
        sendTaskListRequest(true);
    }

    public void setOnQMInteractCallback(OnQMInteractCallback onQMInteractCallback2) {
        this.onQMInteractCallback = onQMInteractCallback2;
    }

    private void initTaskListAdapter() {
        ((DefaultItemAnimator) this.rvSelectedList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvSelectedList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.selectTaskListAdapter = new QMTaskListUserAdapter(R$layout.fq_item_list_qm_task_detail);
        this.rvSelectedList.setAdapter(this.selectTaskListAdapter);
        this.selectTaskListAdapter.bindToRecyclerView(this.rvSelectedList);
        this.selectTaskListAdapter.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendTaskListRequest(boolean z) {
        ApiRetrofit.getInstance().getApiService().userTaskListService(new RequestParams().getLiveId(this.liveId)).map(new ServerResultFunction<QMInteractTaskListEntity>(this) {
            /* class com.slzhibo.library.p095ui.view.dialog.QMTaskListUserDialog.C39414 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<QMInteractTaskListEntity>(this.mContext) {
            /* class com.slzhibo.library.p095ui.view.dialog.QMTaskListUserDialog.C39403 */

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
            }

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
            }

            public void accept(QMInteractTaskListEntity qMInteractTaskListEntity) {
                if (qMInteractTaskListEntity == null) {
                    QMTaskListUserDialog.this.selectTaskListAdapter.setNewData(null);
                } else if (qMInteractTaskListEntity.intimateTaskList == null) {
                    QMTaskListUserDialog.this.selectTaskListAdapter.setNewData(null);
                } else {
                    QMTaskListUserDialog.this.selectTaskListAdapter.setNewData(qMInteractTaskListEntity.intimateTaskList);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private GiftDownloadItemEntity getGiftDownloadItemEntity(QMInteractTaskEntity qMInteractTaskEntity) {
        return GiftDownLoadManager.getInstance().getLocalDownloadGiftItem(qMInteractTaskEntity.giftMarkId);
    }

    public boolean isSendInvitationTask() {
        for (QMInteractTaskEntity qMInteractTaskEntity : this.selectTaskListAdapter.getData()) {
            if (TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId())) {
                return false;
            }
        }
        return true;
    }

    public void updateTaskChargeList(List<QMInteractTaskEntity> list) {
        if (list != null && !list.isEmpty()) {
            Observable.just(this.selectTaskListAdapter.getData()).map(new Function(list) {
                /* class com.slzhibo.library.p095ui.view.dialog.$$Lambda$QMTaskListUserDialog$U8iiUAejaV8HPk_Tc_sQq46RKU */
                private final /* synthetic */ List f$0;

                {
                    this.f$0 = r1;
                }

                @Override // p114io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return QMTaskListUserDialog.lambda$updateTaskChargeList$1(this.f$0, (List) obj);
                }
            }).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>(this.mContext) {
                /* class com.slzhibo.library.p095ui.view.dialog.QMTaskListUserDialog.C39425 */

                public void accept(Boolean bool) {
                    QMTaskListUserDialog.this.selectTaskListAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    static /* synthetic */ Boolean lambda$updateTaskChargeList$1(List list, List list2) throws Exception {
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

    public void completeTaskCharge(String str) {
        if (!TextUtils.isEmpty(str)) {
            Observable.just(this.selectTaskListAdapter.getData()).map(new Function(str) {
                /* class com.slzhibo.library.p095ui.view.dialog.$$Lambda$QMTaskListUserDialog$FsGbBKZRVsFcVoEBU9Xo0JZKxkY */
                private final /* synthetic */ String f$0;

                {
                    this.f$0 = r1;
                }

                @Override // p114io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return QMTaskListUserDialog.lambda$completeTaskCharge$2(this.f$0, (List) obj);
                }
            }).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
                /* class com.slzhibo.library.p095ui.view.dialog.QMTaskListUserDialog.C39436 */

                public void accept(Boolean bool) {
                    QMTaskListUserDialog.this.selectTaskListAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    static /* synthetic */ Boolean lambda$completeTaskCharge$2(String str, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) it.next();
            if (TextUtils.equals(qMInteractTaskEntity.taskId, str)) {
                qMInteractTaskEntity.status = ConstantUtils.QM_TASK_STATUS_103;
            }
        }
        return true;
    }
}
