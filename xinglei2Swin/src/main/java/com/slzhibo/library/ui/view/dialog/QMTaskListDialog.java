package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.QMTaskListAdapter;
import com.slzhibo.library.ui.interfaces.OnQMInteractCallback;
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
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class QMTaskListDialog extends BaseBottomDialogFragment {
    private QMTaskListAdapter acceptTaskListAdapter;
    private ImageView ivAdd;
    private ImageView ivDialogBg;
    private String liveId;
    private OnQMInteractCallback onQMInteractCallback;
    private SureCancelDialog qmTaskStartPlayAnimDialog;
    private SmartRefreshLayout refreshSelectedList;
    private View rlSelectedListBg;
    private RecyclerView rvAcceptedList;
    private RecyclerView rvSelectedList;
    private QMTaskListAdapter selectTaskListAdapter;
    private Disposable timerDisposable;
    private TextView tvAccepted;
    private TextView tvSelected;

    private boolean isStartTimer(int i) {
        if (!(i == 200074 || i == 200006 || i == 200073)) {
            if (i != 200503) {
                return false;
            }
        }
        return true;
    }

    public static QMTaskListDialog newInstance(String str, OnQMInteractCallback onQMInteractCallback) {
        Bundle bundle = new Bundle();
        Fragment qMTaskListDialog = new QMTaskListDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        qMTaskListDialog.setOnQMInteractCallback(onQMInteractCallback);
        qMTaskListDialog.setArguments(bundle);
        return qMTaskListDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_qm_task;
    }

    protected void initView(View view) {
        this.ivDialogBg = (ImageView) view.findViewById(R.id.iv_dialog_bg);
        this.tvSelected = (TextView) view.findViewById(R.id.tv_selected);
        this.tvAccepted = (TextView) view.findViewById(R.id.tv_accepted);
        this.rvSelectedList = (RecyclerView) view.findViewById(R.id.rv_selected_list);
        this.rvAcceptedList = (RecyclerView) view.findViewById(R.id.rv_accepted_list);
        this.ivAdd = (ImageView) view.findViewById(R.id.iv_add);
        this.refreshSelectedList = (SmartRefreshLayout) view.findViewById(R.id.refresh_selected_list);
        this.rlSelectedListBg = view.findViewById(R.id.rl_selected_list_bg);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivDialogBg, R.drawable.fq_ic_qm_dialog_bg, 10, CornerType.TOP);
        initSelectedTaskListAdapter();
        initAcceptTaskListAdapter();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.ivAdd.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (QMTaskListDialog.this.onQMInteractCallback != null) {
                    QMTaskListDialog.this.onQMInteractCallback.onBackQMInteractConfigListener();
                }
            }
        });
        this.tvSelected.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (QMTaskListDialog.this.tvSelected.isSelected() == null) {
                    QMTaskListDialog.this.changeTaskTabView(true);
                }
            }
        });
        this.tvAccepted.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (QMTaskListDialog.this.tvAccepted.isSelected() == null) {
                    QMTaskListDialog.this.changeTaskTabView(false);
                }
            }
        });
        this.refreshSelectedList.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = QMTaskListDialog.this;
                refreshLayout.pageNum++;
                refreshLayout.sendSelectedTaskListRequest(false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                QMTaskListDialog.this.sendSelectedTaskListRequest(true);
                refreshLayout.finishRefresh();
            }
        });
        this.selectTaskListAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                view = view.getId();
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    if (view == R.id.tv_refuse) {
                        QMTaskListDialog.this.sendTaskStatusUpdateRequest(false, ConstantUtils.QM_TASK_STATUS_202, i, baseQuickAdapter, qMInteractTaskEntity);
                    } else if (view == R.id.tv_accept) {
                        QMTaskListDialog.this.sendTaskStatusUpdateRequest(true, ConstantUtils.QM_TASK_STATUS_203, i, baseQuickAdapter, qMInteractTaskEntity);
                    }
                }
            }
        });
        this.acceptTaskListAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                view = view.getId();
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null && view == R.id.tv_status) {
                    String str;
                    view = TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_203);
                    CharSequence charSequence = ConstantUtils.QM_TASK_STATUS_204;
                    if (view != null) {
                        str = charSequence;
                    } else {
                        view = TextUtils.equals(qMInteractTaskEntity.status, charSequence) != null ? ConstantUtils.QM_TASK_STATUS_205 : TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103) != null ? ConstantUtils.QM_TASK_STATUS_104 : TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101) != null ? ConstantUtils.QM_TASK_STATUS_102 : "";
                        str = view;
                    }
                    QMTaskListDialog.this.sendTaskStatusUpdateRequest(false, str, i, baseQuickAdapter, qMInteractTaskEntity);
                }
            }
        });
    }

    public void onResume() {
        super.onResume();
        changeTaskTabView(true);
    }

    public void dismiss() {
        super.dismiss();
        dismissDialogFragment(this.qmTaskStartPlayAnimDialog);
    }

    public OnQMInteractCallback getOnQMInteractCallback() {
        return this.onQMInteractCallback;
    }

    public void setOnQMInteractCallback(OnQMInteractCallback onQMInteractCallback) {
        this.onQMInteractCallback = onQMInteractCallback;
    }

    public void sendTaskListRequest() {
        if (this.tvSelected.isSelected()) {
            sendSelectedTaskListRequest(true);
        }
        if (this.tvAccepted.isSelected()) {
            sendAcceptTaskListRequest();
        }
    }

    private void changeTaskTabView(boolean z) {
        this.tvSelected.setTextColor(ContextCompat.getColor(this.mContext, z ? R.color.fq_qm_primary : R.color.fq_qm_primary_light_2));
        int i = 0;
        this.tvSelected.setBackgroundResource(z ? R.drawable.fq_qm_primary_btn_light : 0);
        this.tvAccepted.setTextColor(ContextCompat.getColor(this.mContext, !z ? R.color.fq_qm_primary : R.color.fq_qm_primary_light_2));
        this.tvAccepted.setBackgroundResource(!z ? R.drawable.fq_qm_primary_btn_light : 0);
        this.rlSelectedListBg.setVisibility(z ? 0 : 4);
        this.rvAcceptedList.setVisibility(!z ? 0 : 4);
        this.tvSelected.setSelected(z);
        this.tvAccepted.setSelected(z ^ 1);
        ImageView imageView = this.ivAdd;
        if (z) {
            i = 4;
        }
        imageView.setVisibility(i);
        if (z) {
            sendSelectedTaskListRequest(true);
        } else {
            sendAcceptTaskListRequest();
        }
    }

    private void initSelectedTaskListAdapter() {
        ((DefaultItemAnimator) this.rvSelectedList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvSelectedList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.selectTaskListAdapter = new QMTaskListAdapter(R.layout.fq_item_list_qm_task_detail);
        this.rvSelectedList.setAdapter(this.selectTaskListAdapter);
        this.selectTaskListAdapter.bindToRecyclerView(this.rvSelectedList);
        this.selectTaskListAdapter.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    private void initAcceptTaskListAdapter() {
        ((DefaultItemAnimator) this.rvAcceptedList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvAcceptedList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.acceptTaskListAdapter = new QMTaskListAdapter(R.layout.fq_item_list_qm_task_detail);
        this.rvAcceptedList.setAdapter(this.acceptTaskListAdapter);
        this.acceptTaskListAdapter.bindToRecyclerView(this.rvAcceptedList);
        this.acceptTaskListAdapter.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    private void sendAcceptTaskListRequest() {
        ApiRetrofit.getInstance().getApiService().anchorAcceptedTaskListService(new RequestParams().getIntimateTaskListParams(this.liveId, "2")).map(new ServerResultFunction<List<QMInteractTaskEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<QMInteractTaskEntity>>(this.mContext) {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
            }

            public void accept(List<QMInteractTaskEntity> list) {
                if (list != null) {
                    QMTaskListDialog.this.acceptTaskListAdapter.setNewData(list);
                }
            }
        });
    }

    private void sendSelectedTaskListRequest(final boolean z) {
        if (z) {
            this.pageNum = 1;
        }
        timerDispose();
        ApiRetrofit.getInstance().getApiService().anchorSelectTaskListService(new RequestParams().getIntimateTaskListParams(this.pageNum, this.liveId, "1")).map(new ServerResultFunction<HttpResultPageModel<QMInteractTaskEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<HttpResultPageModel<QMInteractTaskEntity>>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
            }

            public void accept(HttpResultPageModel<QMInteractTaskEntity> httpResultPageModel) {
                if (httpResultPageModel != null && httpResultPageModel.dataList != null) {
                    if (z) {
                        QMTaskListDialog.this.selectTaskListAdapter.replaceData(httpResultPageModel.dataList);
                    } else {
                        QMTaskListDialog.this.selectTaskListAdapter.addData(httpResultPageModel.dataList);
                    }
                    AppUtils.updateRefreshLayoutFinishStatus(QMTaskListDialog.this.refreshSelectedList, httpResultPageModel.isMorePage(), z);
                }
            }

            public void onError(Throwable th) {
                if (z == null) {
                    QMTaskListDialog.this.refreshSelectedList.finishLoadMore();
                }
            }
        });
    }

    private void sendTaskStatusUpdateRequest(boolean z, String str, int i, BaseQuickAdapter baseQuickAdapter, QMInteractTaskEntity qMInteractTaskEntity) {
        if (!TextUtils.isEmpty(str)) {
            final boolean z2 = z;
            final BaseQuickAdapter baseQuickAdapter2 = baseQuickAdapter;
            final String str2 = str;
            final QMInteractTaskEntity qMInteractTaskEntity2 = qMInteractTaskEntity;
            final int i2 = i;
            ApiRetrofit.getInstance().getApiService().statusUpdateService(new RequestParams().getTaskStatusUpdateParams(qMInteractTaskEntity.id, str)).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    if (z2 != null) {
                        QMTaskListDialog.this.showLoadingDialog(true);
                    }
                }

                /* JADX WARNING: inconsistent code. */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void accept(java.lang.Object r8) {
                    /*
                    r7 = this;
                    r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this;
                    r8.dismissLoadingDialog();
                    r8 = r5;
                    r8 = r8 instanceof com.slzhibo.library.ui.adapter.QMTaskListAdapter;
                    if (r8 == 0) goto L_0x00b2;
                L_0x000b:
                    r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this;
                    r8 = r8.tvSelected;
                    r8 = r8.isSelected();
                    r0 = 0;
                    r1 = -1;
                    r2 = 1;
                    if (r8 == 0) goto L_0x004d;
                L_0x001a:
                    r8 = r6;
                    r3 = r8.hashCode();
                    switch(r3) {
                        case 49588: goto L_0x002e;
                        case 49589: goto L_0x0024;
                        default: goto L_0x0023;
                    };
                L_0x0023:
                    goto L_0x0037;
                L_0x0024:
                    r0 = "203";
                    r8 = r8.equals(r0);
                    if (r8 == 0) goto L_0x0037;
                L_0x002c:
                    r0 = 1;
                    goto L_0x0038;
                L_0x002e:
                    r3 = "202";
                    r8 = r8.equals(r3);
                    if (r8 == 0) goto L_0x0037;
                L_0x0036:
                    goto L_0x0038;
                L_0x0037:
                    r0 = -1;
                L_0x0038:
                    if (r0 == 0) goto L_0x00b2;
                L_0x003a:
                    if (r0 == r2) goto L_0x003e;
                L_0x003c:
                    goto L_0x00b2;
                L_0x003e:
                    r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this;
                    r0 = com.slzhibo.library.R.string.fq_qm_task_accept_success_tips;
                    r8.showToast(r0);
                    r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this;
                    r0 = r7;
                    r8.showTaskStartPlayDialog(r0);
                    goto L_0x00b2;
                L_0x004d:
                    r8 = r6;
                    r3 = r8.hashCode();
                    r4 = "204";
                    r5 = 3;
                    r6 = 2;
                    switch(r3) {
                        case 48627: goto L_0x0077;
                        case 48629: goto L_0x006d;
                        case 49590: goto L_0x0065;
                        case 49591: goto L_0x005b;
                        default: goto L_0x005a;
                    };
                L_0x005a:
                    goto L_0x0080;
                L_0x005b:
                    r0 = "205";
                    r8 = r8.equals(r0);
                    if (r8 == 0) goto L_0x0080;
                L_0x0063:
                    r0 = 2;
                    goto L_0x0081;
                L_0x0065:
                    r8 = r8.equals(r4);
                    if (r8 == 0) goto L_0x0080;
                L_0x006b:
                    r0 = 3;
                    goto L_0x0081;
                L_0x006d:
                    r0 = "104";
                    r8 = r8.equals(r0);
                    if (r8 == 0) goto L_0x0080;
                L_0x0075:
                    r0 = 1;
                    goto L_0x0081;
                L_0x0077:
                    r3 = "102";
                    r8 = r8.equals(r3);
                    if (r8 == 0) goto L_0x0080;
                L_0x007f:
                    goto L_0x0081;
                L_0x0080:
                    r0 = -1;
                L_0x0081:
                    if (r0 == 0) goto L_0x00b2;
                L_0x0083:
                    if (r0 == r2) goto L_0x009b;
                L_0x0085:
                    if (r0 == r6) goto L_0x009b;
                L_0x0087:
                    if (r0 == r5) goto L_0x008a;
                L_0x0089:
                    goto L_0x00b2;
                L_0x008a:
                    r8 = r7;
                    r8.status = r4;
                    r0 = r5;
                    r1 = r8;
                    r0.setData(r1, r8);
                    r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this;
                    r8.dismiss();
                    goto L_0x00b2;
                L_0x009b:
                    r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this;
                    r8 = r8.onQMInteractCallback;
                    if (r8 == 0) goto L_0x00b2;
                L_0x00a3:
                    r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this;
                    r8 = r8.onQMInteractCallback;
                    r0 = r7;
                    r0 = r0.id;
                    r1 = r6;
                    r8.onTaskStatusUpdateListener(r0, r1);
                L_0x00b2:
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.QMTaskListDialog.11.accept(java.lang.Object):void");
                }

                public void onError(Throwable th) {
                    super.onError(th);
                    QMTaskListDialog.this.dismissLoadingDialog();
                }

                public void onError(int i, String str) {
                    super.onError(i, str);
                    QMTaskListDialog.this.dismissLoadingDialog();
                    if (!(TextUtils.equals(str2, ConstantUtils.QM_TASK_STATUS_203) == null || QMTaskListDialog.this.isStartTimer(i) == null)) {
                        str = qMInteractTaskEntity2;
                        str.isStartTask = true;
                        baseQuickAdapter2.setData(i2, str);
                        QMTaskListDialog.this.startTimer(qMInteractTaskEntity2.id, str2);
                    }
                    if (i == 200158 || i == 200159) {
                        QMTaskListDialog.this.sendSelectedTaskListRequest(true);
                    }
                }
            });
        }
    }

    public void sendTaskStatusUpdateRequest(String str, String str2) {
        sendTaskStatusUpdateRequest(str, str2, null);
    }

    public void sendTaskStatusUpdateRequest(String str, final String str2, final ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().statusUpdateService(new RequestParams().getTaskStatusUpdateParams(str, str2)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(Object obj) {
                if (TextUtils.equals(str2, ConstantUtils.QM_TASK_STATUS_204)) {
                    QMTaskListDialog.this.dismiss();
                }
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(obj);
                }
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = resultCallBack;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }
        });
    }

    public void updateTaskChargeList(List<QMInteractTaskEntity> list) {
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            Observable.just(this.acceptTaskListAdapter.getData()).map(new -$$Lambda$QMTaskListDialog$YmvGiiD9GdWo_JNuszy05UeD9AY(list)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>(this.mContext) {
                public void accept(Boolean bool) {
                    QMTaskListDialog.this.acceptTaskListAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    static /* synthetic */ Boolean lambda$updateTaskChargeList$0(List list, List list2) throws Exception {
        for (QMInteractTaskEntity qMInteractTaskEntity : list2) {
            for (QMInteractTaskEntity qMInteractTaskEntity2 : list) {
                if (TextUtils.equals(qMInteractTaskEntity.id, qMInteractTaskEntity2.taskId)) {
                    qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity2.chargeGiftNum;
                }
            }
        }
        return Boolean.valueOf(true);
    }

    public void completeTaskCharge(String str) {
        if (!TextUtils.isEmpty(str)) {
            Observable.just(this.acceptTaskListAdapter.getData()).map(new -$$Lambda$QMTaskListDialog$DqINARBxfwDSdyktiKQm03PWCCA(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
                public void accept(Boolean bool) {
                    QMTaskListDialog.this.acceptTaskListAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    static /* synthetic */ Boolean lambda$completeTaskCharge$1(String str, List list) throws Exception {
        for (QMInteractTaskEntity qMInteractTaskEntity : list) {
            if (TextUtils.equals(qMInteractTaskEntity.id, str)) {
                qMInteractTaskEntity.status = ConstantUtils.QM_TASK_STATUS_103;
            }
        }
        return Boolean.valueOf(true);
    }

    private void showTaskStartPlayDialog(final QMInteractTaskEntity qMInteractTaskEntity) {
        this.qmTaskStartPlayAnimDialog = SureCancelDialog.newInstance(this.mContext.getString(R.string.fq_qm_task_start_tips, new Object[]{qMInteractTaskEntity.putName}), qMInteractTaskEntity.taskName, this.mContext.getString(R.string.fq_qm_task_later_play_tips), this.mContext.getString(R.string.fq_qm_task_start_play_tips), R.color.fq_colorRed, new OnClickListener() {
            public void onClick(View view) {
            }
        }, new OnClickListener() {
            public void onClick(View view) {
                QMTaskListDialog.this.sendTaskStatusUpdateRequest(qMInteractTaskEntity.id, ConstantUtils.QM_TASK_STATUS_204);
            }
        });
        this.qmTaskStartPlayAnimDialog.show(getChildFragmentManager());
    }

    private void startTimer(final String str, final String str2) {
        this.timerDisposable = Observable.timer(10, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() {
            public void accept(Long l) throws Exception {
                if (QMTaskListDialog.this.timerDisposable != null) {
                    QMTaskListDialog.this.sendTaskStatusUpdateRequest(str, str2, new ResultCallBack<Object>() {
                        public void onSuccess(Object obj) {
                        }

                        public void onError(int i, String str) {
                            i = AnonymousClass19.this;
                            QMTaskListDialog.this.sendTaskStatusUpdateRequest(str, ConstantUtils.QM_TASK_STATUS_202, new ResultCallBack<Object>() {
                                public void onError(int i, String str) {
                                }

                                public void onSuccess(Object obj) {
                                    QMTaskListDialog.this.sendSelectedTaskListRequest(true);
                                }
                            });
                        }
                    });
                }
            }
        });
    }

    private void timerDispose() {
        Disposable disposable = this.timerDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.timerDisposable.dispose();
            this.timerDisposable = null;
        }
    }
}
