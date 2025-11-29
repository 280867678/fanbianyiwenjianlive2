package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.QMInteractTaskListEntity;
import com.slzhibo.library.ui.adapter.QMTaskListUserAdapter;
import com.slzhibo.library.ui.interfaces.OnQMInteractCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class QMTaskListUserDialog extends BaseBottomDialogFragment {
    private ImageView ivDialogBg;
    private String liveId;
    private OnQMInteractCallback onQMInteractCallback;
    private QMInteractTaskEntity pendingTask;
    private SmartRefreshLayout refreshSelectedList;
    private RecyclerView rvSelectedList;
    private QMTaskListUserAdapter selectTaskListAdapter;

    public static QMTaskListUserDialog newInstance(String str, QMInteractTaskEntity qMInteractTaskEntity, OnQMInteractCallback onQMInteractCallback) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, qMInteractTaskEntity);
        str = new QMTaskListUserDialog();
        str.setArguments(bundle);
        str.setOnQMInteractCallback(onQMInteractCallback);
        return str;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.pendingTask = (QMInteractTaskEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_qm_task_user;
    }

    protected void initView(View view) {
        this.ivDialogBg = (ImageView) view.findViewById(R.id.iv_dialog_bg);
        this.rvSelectedList = (RecyclerView) view.findViewById(R.id.rv_selected_list);
        this.refreshSelectedList = (SmartRefreshLayout) view.findViewById(R.id.refresh_selected_list);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivDialogBg, R.drawable.fq_ic_qm_dialog_bg, 10, CornerType.TOP);
        initTaskListAdapter();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.refreshSelectedList.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            }

            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = QMTaskListUserDialog.this;
                refreshLayout.pageNum++;
                refreshLayout.sendTaskListRequest(false);
            }
        });
        this.selectTaskListAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (!(qMInteractTaskEntity == null || view.getId() != R.id.tv_status || QMTaskListUserDialog.this.onQMInteractCallback == null)) {
                    QMTaskListUserDialog.this.onQMInteractCallback.onSendGiftListener(QMTaskListUserDialog.this.getGiftDownloadItemEntity(qMInteractTaskEntity));
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(view.findViewById(R.id.tv_send_invitation), 500, new -$$Lambda$QMTaskListUserDialog$-mGD6q9bT2sqQp6LRfHq-KLQMXQ());
    }

    public /* synthetic */ void lambda$initListener$0$QMTaskListUserDialog(Object obj) {
        if (this.onQMInteractCallback == null) {
            return;
        }
        if (isSendInvitationTask() != null) {
            this.onQMInteractCallback.onBackQMInteractConfigListener();
        } else {
            showToast(R.string.fq_qm_start_task_wait_tips);
        }
    }

    public void onResume() {
        super.onResume();
        if (this.pendingTask != null) {
            List arrayList = new ArrayList();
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

    public OnQMInteractCallback getOnQMInteractCallback() {
        return this.onQMInteractCallback;
    }

    public void setOnQMInteractCallback(OnQMInteractCallback onQMInteractCallback) {
        this.onQMInteractCallback = onQMInteractCallback;
    }

    private void initTaskListAdapter() {
        ((DefaultItemAnimator) this.rvSelectedList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvSelectedList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.selectTaskListAdapter = new QMTaskListUserAdapter(R.layout.fq_item_list_qm_task_detail);
        this.rvSelectedList.setAdapter(this.selectTaskListAdapter);
        this.selectTaskListAdapter.bindToRecyclerView(this.rvSelectedList);
        this.selectTaskListAdapter.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    private void sendTaskListRequest(boolean z) {
        ApiRetrofit.getInstance().getApiService().userTaskListService(new RequestParams().getLiveId(this.liveId)).map(new ServerResultFunction<QMInteractTaskListEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<QMInteractTaskListEntity>(this.mContext) {
            public void onError(Throwable th) {
            }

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
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            Observable.just(this.selectTaskListAdapter.getData()).map(new -$$Lambda$QMTaskListUserDialog$U8iiU-AejaV8HPk_Tc_sQq46RKU(list)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>(this.mContext) {
                public void accept(Boolean bool) {
                    QMTaskListUserDialog.this.selectTaskListAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    static /* synthetic */ Boolean lambda$updateTaskChargeList$1(List list, List list2) throws Exception {
        for (QMInteractTaskEntity qMInteractTaskEntity : list2) {
            for (QMInteractTaskEntity qMInteractTaskEntity2 : list) {
                if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                    qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity2.chargeGiftNum;
                }
            }
        }
        return Boolean.valueOf(true);
    }

    public void completeTaskCharge(String str) {
        if (!TextUtils.isEmpty(str)) {
            Observable.just(this.selectTaskListAdapter.getData()).map(new -$$Lambda$QMTaskListUserDialog$FsGbBKZRVsFcVoEBU9Xo0JZKxkY(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
                public void accept(Boolean bool) {
                    QMTaskListUserDialog.this.selectTaskListAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    static /* synthetic */ Boolean lambda$completeTaskCharge$2(String str, List list) throws Exception {
        for (QMInteractTaskEntity qMInteractTaskEntity : list) {
            if (TextUtils.equals(qMInteractTaskEntity.taskId, str)) {
                qMInteractTaskEntity.status = ConstantUtils.QM_TASK_STATUS_103;
            }
        }
        return Boolean.valueOf(true);
    }
}
