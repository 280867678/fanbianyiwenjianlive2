package com.tomatolive.library.p400ui.view.dialog;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.DefaultItemAnimator;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.HttpResultPageModel;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.QMInteractTaskEntity;
import com.tomatolive.library.p400ui.adapter.QMTaskListAdapter;
import com.tomatolive.library.p400ui.interfaces.OnQMInteractCallback;
import com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment;
import com.tomatolive.library.p400ui.view.dialog.confirm.SureCancelDialog;
import com.tomatolive.library.p400ui.view.emptyview.QMTaskListEmptyView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

/* renamed from: com.tomatolive.library.ui.view.dialog.QMTaskListDialog */
/* loaded from: classes5.dex */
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
    private AbstractC17789b timerDisposable;
    private TextView tvAccepted;
    private TextView tvSelected;

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isStartTimer(int i) {
        return i == 200074 || i == 200006 || i == 200073 || i == 200503;
    }

    public static QMTaskListDialog newInstance(String str, OnQMInteractCallback onQMInteractCallback) {
        Bundle bundle = new Bundle();
        QMTaskListDialog qMTaskListDialog = new QMTaskListDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        qMTaskListDialog.setOnQMInteractCallback(onQMInteractCallback);
        qMTaskListDialog.setArguments(bundle);
        return qMTaskListDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    protected int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_qm_task;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    protected void initView(View view) {
        this.ivDialogBg = (ImageView) view.findViewById(C14375R.C14378id.iv_dialog_bg);
        this.tvSelected = (TextView) view.findViewById(C14375R.C14378id.tv_selected);
        this.tvAccepted = (TextView) view.findViewById(C14375R.C14378id.tv_accepted);
        this.rvSelectedList = (RecyclerView) view.findViewById(C14375R.C14378id.rv_selected_list);
        this.rvAcceptedList = (RecyclerView) view.findViewById(C14375R.C14378id.rv_accepted_list);
        this.ivAdd = (ImageView) view.findViewById(C14375R.C14378id.iv_add);
        this.refreshSelectedList = (SmartRefreshLayout) view.findViewById(C14375R.C14378id.refresh_selected_list);
        this.rlSelectedListBg = view.findViewById(C14375R.C14378id.rl_selected_list_bg);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivDialogBg, C14375R.C14377drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.TOP);
        initSelectedTaskListAdapter();
        initAcceptTaskListAdapter();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.ivAdd.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (QMTaskListDialog.this.onQMInteractCallback != null) {
                    QMTaskListDialog.this.onQMInteractCallback.onBackQMInteractConfigListener();
                }
            }
        });
        this.tvSelected.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!QMTaskListDialog.this.tvSelected.isSelected()) {
                    QMTaskListDialog.this.changeTaskTabView(true);
                }
            }
        });
        this.tvAccepted.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!QMTaskListDialog.this.tvAccepted.isSelected()) {
                    QMTaskListDialog.this.changeTaskTabView(false);
                }
            }
        });
        this.refreshSelectedList.mo33373a(new AbstractC11542e() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.4
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(@AbstractC0208af AbstractC11536j jVar) {
                QMTaskListDialog.this.pageNum++;
                QMTaskListDialog.this.sendSelectedTaskListRequest(false);
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(@AbstractC0208af AbstractC11536j jVar) {
                jVar.mo33371b();
                QMTaskListDialog.this.sendSelectedTaskListRequest(true);
                jVar.mo33366c();
            }
        });
        this.selectTaskListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.5
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                int id = view2.getId();
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    if (id == C14375R.C14378id.tv_refuse) {
                        QMTaskListDialog.this.sendTaskStatusUpdateRequest(false, ConstantUtils.QM_TASK_STATUS_202, i, baseQuickAdapter, qMInteractTaskEntity);
                    } else if (id == C14375R.C14378id.tv_accept) {
                        QMTaskListDialog.this.sendTaskStatusUpdateRequest(true, ConstantUtils.QM_TASK_STATUS_203, i, baseQuickAdapter, qMInteractTaskEntity);
                    }
                }
            }
        });
        this.acceptTaskListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.6
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                String str;
                String str2;
                int id = view2.getId();
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null && id == C14375R.C14378id.tv_status) {
                    if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_203)) {
                        str = ConstantUtils.QM_TASK_STATUS_204;
                    } else {
                        if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_204)) {
                            str2 = ConstantUtils.QM_TASK_STATUS_205;
                        } else if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103)) {
                            str2 = ConstantUtils.QM_TASK_STATUS_104;
                        } else {
                            str2 = TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101) ? ConstantUtils.QM_TASK_STATUS_102 : "";
                        }
                        str = str2;
                    }
                    QMTaskListDialog.this.sendTaskStatusUpdateRequest(false, str, i, baseQuickAdapter, qMInteractTaskEntity);
                }
            }
        });
    }

    @Override // com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        changeTaskTabView(true);
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment, android.support.p019v4.app.DialogFragment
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

    /* JADX INFO: Access modifiers changed from: private */
    public void changeTaskTabView(boolean z) {
        this.tvSelected.setTextColor(ContextCompat.getColor(this.mContext, z ? C14375R.color.fq_qm_primary : C14375R.color.fq_qm_primary_light_2));
        int i = 0;
        this.tvSelected.setBackgroundResource(z ? C14375R.C14377drawable.fq_qm_primary_btn_light : 0);
        this.tvAccepted.setTextColor(ContextCompat.getColor(this.mContext, !z ? C14375R.color.fq_qm_primary : C14375R.color.fq_qm_primary_light_2));
        this.tvAccepted.setBackgroundResource(!z ? C14375R.C14377drawable.fq_qm_primary_btn_light : 0);
        this.rlSelectedListBg.setVisibility(z ? 0 : 4);
        this.rvAcceptedList.setVisibility(!z ? 0 : 4);
        this.tvSelected.setSelected(z);
        this.tvAccepted.setSelected(!z);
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
        this.selectTaskListAdapter = new QMTaskListAdapter(C14375R.C14379layout.fq_item_list_qm_task_detail);
        this.rvSelectedList.setAdapter(this.selectTaskListAdapter);
        this.selectTaskListAdapter.bindToRecyclerView(this.rvSelectedList);
        this.selectTaskListAdapter.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    private void initAcceptTaskListAdapter() {
        ((DefaultItemAnimator) this.rvAcceptedList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvAcceptedList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.acceptTaskListAdapter = new QMTaskListAdapter(C14375R.C14379layout.fq_item_list_qm_task_detail);
        this.rvAcceptedList.setAdapter(this.acceptTaskListAdapter);
        this.acceptTaskListAdapter.bindToRecyclerView(this.rvAcceptedList);
        this.acceptTaskListAdapter.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    private void sendAcceptTaskListRequest() {
        ApiRetrofit.getInstance().getApiService().anchorAcceptedTaskListService(new RequestParams().getIntimateTaskListParams(this.liveId, "2")).m15073u(new ServerResultFunction<List<QMInteractTaskEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.8
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new SimpleRxObserver<List<QMInteractTaskEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.7
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
            }

            public void accept(List<QMInteractTaskEntity> list) {
                if (list != null) {
                    QMTaskListDialog.this.acceptTaskListAdapter.setNewData(list);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendSelectedTaskListRequest(final boolean z) {
        if (z) {
            this.pageNum = 1;
        }
        timerDispose();
        ApiRetrofit.getInstance().getApiService().anchorSelectTaskListService(new RequestParams().getIntimateTaskListParams(this.pageNum, this.liveId, "1")).m15073u(new ServerResultFunction<HttpResultPageModel<QMInteractTaskEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.10
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new SimpleRxObserver<HttpResultPageModel<QMInteractTaskEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.9
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
            }

            public void accept(HttpResultPageModel<QMInteractTaskEntity> httpResultPageModel) {
                if (httpResultPageModel != null && httpResultPageModel.dataList != null) {
                    if (z) {
                        QMTaskListDialog.this.selectTaskListAdapter.replaceData(httpResultPageModel.dataList);
                    } else {
                        QMTaskListDialog.this.selectTaskListAdapter.addData((Collection) httpResultPageModel.dataList);
                    }
                    AppUtils.updateRefreshLayoutFinishStatus(QMTaskListDialog.this.refreshSelectedList, httpResultPageModel.isMorePage(), z);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                if (!z) {
                    QMTaskListDialog.this.refreshSelectedList.mo33363d();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendTaskStatusUpdateRequest(final boolean z, final String str, final int i, final BaseQuickAdapter baseQuickAdapter, final QMInteractTaskEntity qMInteractTaskEntity) {
        if (!TextUtils.isEmpty(str)) {
            ApiRetrofit.getInstance().getApiService().statusUpdateService(new RequestParams().getTaskStatusUpdateParams(qMInteractTaskEntity.f48998id, str)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.12
            }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.11
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    super.onSubscribe(bVar);
                    if (z) {
                        QMTaskListDialog.this.showLoadingDialog(true);
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
                    if (r8.equals(com.tomatolive.library.utils.ConstantUtils.QM_TASK_STATUS_202) != false) goto L14;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
                    if (r8.equals(com.tomatolive.library.utils.ConstantUtils.QM_TASK_STATUS_102) != false) goto L31;
                 */
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void accept(java.lang.Object r8) {
                    /*
                        r7 = this;
                        com.tomatolive.library.ui.view.dialog.QMTaskListDialog r8 = com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.this
                        r8.dismissLoadingDialog()
                        com.chad.library.adapter.base.BaseQuickAdapter r8 = r3
                        boolean r8 = r8 instanceof com.tomatolive.library.p400ui.adapter.QMTaskListAdapter
                        if (r8 == 0) goto Lb2
                        com.tomatolive.library.ui.view.dialog.QMTaskListDialog r8 = com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.this
                        android.widget.TextView r8 = com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.access$100(r8)
                        boolean r8 = r8.isSelected()
                        r0 = 0
                        r1 = -1
                        r2 = 1
                        if (r8 == 0) goto L4d
                        java.lang.String r8 = r4
                        int r3 = r8.hashCode()
                        switch(r3) {
                            case 49588: goto L2e;
                            case 49589: goto L24;
                            default: goto L23;
                        }
                    L23:
                        goto L37
                    L24:
                        java.lang.String r0 = "203"
                        boolean r8 = r8.equals(r0)
                        if (r8 == 0) goto L37
                        r0 = 1
                        goto L38
                    L2e:
                        java.lang.String r3 = "202"
                        boolean r8 = r8.equals(r3)
                        if (r8 == 0) goto L37
                        goto L38
                    L37:
                        r0 = -1
                    L38:
                        if (r0 == 0) goto Lb2
                        if (r0 == r2) goto L3e
                        goto Lb2
                    L3e:
                        com.tomatolive.library.ui.view.dialog.QMTaskListDialog r8 = com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.this
                        int r0 = com.tomatolive.library.C14375R.string.fq_qm_task_accept_success_tips
                        r8.showToast(r0)
                        com.tomatolive.library.ui.view.dialog.QMTaskListDialog r8 = com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.this
                        com.tomatolive.library.model.QMInteractTaskEntity r0 = r5
                        com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.access$900(r8, r0)
                        goto Lb2
                    L4d:
                        java.lang.String r8 = r4
                        int r3 = r8.hashCode()
                        java.lang.String r4 = "204"
                        r5 = 3
                        r6 = 2
                        switch(r3) {
                            case 48627: goto L77;
                            case 48629: goto L6d;
                            case 49590: goto L65;
                            case 49591: goto L5b;
                            default: goto L5a;
                        }
                    L5a:
                        goto L80
                    L5b:
                        java.lang.String r0 = "205"
                        boolean r8 = r8.equals(r0)
                        if (r8 == 0) goto L80
                        r0 = 2
                        goto L81
                    L65:
                        boolean r8 = r8.equals(r4)
                        if (r8 == 0) goto L80
                        r0 = 3
                        goto L81
                    L6d:
                        java.lang.String r0 = "104"
                        boolean r8 = r8.equals(r0)
                        if (r8 == 0) goto L80
                        r0 = 1
                        goto L81
                    L77:
                        java.lang.String r3 = "102"
                        boolean r8 = r8.equals(r3)
                        if (r8 == 0) goto L80
                        goto L81
                    L80:
                        r0 = -1
                    L81:
                        if (r0 == 0) goto Lb2
                        if (r0 == r2) goto L9b
                        if (r0 == r6) goto L9b
                        if (r0 == r5) goto L8a
                        goto Lb2
                    L8a:
                        com.tomatolive.library.model.QMInteractTaskEntity r8 = r5
                        r8.status = r4
                        com.chad.library.adapter.base.BaseQuickAdapter r0 = r3
                        int r1 = r6
                        r0.setData(r1, r8)
                        com.tomatolive.library.ui.view.dialog.QMTaskListDialog r8 = com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.this
                        r8.dismiss()
                        goto Lb2
                    L9b:
                        com.tomatolive.library.ui.view.dialog.QMTaskListDialog r8 = com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.this
                        com.tomatolive.library.ui.interfaces.OnQMInteractCallback r8 = com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.access$000(r8)
                        if (r8 == 0) goto Lb2
                        com.tomatolive.library.ui.view.dialog.QMTaskListDialog r8 = com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.this
                        com.tomatolive.library.ui.interfaces.OnQMInteractCallback r8 = com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.access$000(r8)
                        com.tomatolive.library.model.QMInteractTaskEntity r0 = r5
                        java.lang.String r0 = r0.f48998id
                        java.lang.String r1 = r4
                        r8.onTaskStatusUpdateListener(r0, r1)
                    Lb2:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tomatolive.library.p400ui.view.dialog.QMTaskListDialog.C1542411.accept(java.lang.Object):void");
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    super.onError(th);
                    QMTaskListDialog.this.dismissLoadingDialog();
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                public void onError(int i2, String str2) {
                    super.onError(i2, str2);
                    QMTaskListDialog.this.dismissLoadingDialog();
                    if (TextUtils.equals(str, ConstantUtils.QM_TASK_STATUS_203) && QMTaskListDialog.this.isStartTimer(i2)) {
                        QMInteractTaskEntity qMInteractTaskEntity2 = qMInteractTaskEntity;
                        qMInteractTaskEntity2.isStartTask = true;
                        baseQuickAdapter.setData(i, qMInteractTaskEntity2);
                        QMTaskListDialog.this.startTimer(qMInteractTaskEntity.f48998id, str);
                    }
                    if (i2 == 200158 || i2 == 200159) {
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
        ApiRetrofit.getInstance().getApiService().statusUpdateService(new RequestParams().getTaskStatusUpdateParams(str, str2)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.14
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.13
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                if (TextUtils.equals(str2, ConstantUtils.QM_TASK_STATUS_204)) {
                    QMTaskListDialog.this.dismiss();
                }
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onSuccess(obj);
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str3) {
                super.onError(i, str3);
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onError(i, str3);
                }
            }
        });
    }

    public void updateTaskChargeList(final List<QMInteractTaskEntity> list) {
        if (list != null && !list.isEmpty()) {
            AbstractC18590z.m15369a(this.acceptTaskListAdapter.getData()).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$QMTaskListDialog$D411uk44BFGzHNt3PkQ8-a0sY0E
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    return QMTaskListDialog.lambda$updateTaskChargeList$0(list, (List) obj);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Boolean>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.15
                public void accept(Boolean bool) {
                    QMTaskListDialog.this.acceptTaskListAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Boolean lambda$updateTaskChargeList$0(List list, List list2) throws Exception {
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) it2.next();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                QMInteractTaskEntity qMInteractTaskEntity2 = (QMInteractTaskEntity) it3.next();
                if (TextUtils.equals(qMInteractTaskEntity.f48998id, qMInteractTaskEntity2.taskId)) {
                    qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity2.chargeGiftNum;
                }
            }
        }
        return true;
    }

    public void completeTaskCharge(final String str) {
        if (!TextUtils.isEmpty(str)) {
            AbstractC18590z.m15369a(this.acceptTaskListAdapter.getData()).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$QMTaskListDialog$dGdYkywiT2xRylaxvVrJStC9nlw
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    return QMTaskListDialog.lambda$completeTaskCharge$1(str, (List) obj);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Boolean>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.16
                public void accept(Boolean bool) {
                    QMTaskListDialog.this.acceptTaskListAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Boolean lambda$completeTaskCharge$1(String str, List list) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) it2.next();
            if (TextUtils.equals(qMInteractTaskEntity.f48998id, str)) {
                qMInteractTaskEntity.status = ConstantUtils.QM_TASK_STATUS_103;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTaskStartPlayDialog(final QMInteractTaskEntity qMInteractTaskEntity) {
        this.qmTaskStartPlayAnimDialog = SureCancelDialog.newInstance(this.mContext.getString(C14375R.string.fq_qm_task_start_tips, qMInteractTaskEntity.putName), qMInteractTaskEntity.taskName, this.mContext.getString(C14375R.string.fq_qm_task_later_play_tips), this.mContext.getString(C14375R.string.fq_qm_task_start_play_tips), C14375R.color.fq_colorRed, new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.17
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.18
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QMTaskListDialog.this.sendTaskStatusUpdateRequest(qMInteractTaskEntity.f48998id, ConstantUtils.QM_TASK_STATUS_204);
            }
        });
        this.qmTaskStartPlayAnimDialog.show(getChildFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimer(String str, String str2) {
        this.timerDisposable = AbstractC18590z.m15326b(10L, TimeUnit.SECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15126j(new C1543219(str, str2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tomatolive.library.ui.view.dialog.QMTaskListDialog$19 */
    /* loaded from: classes5.dex */
    public class C1543219 implements AbstractC17773g<Long> {
        final /* synthetic */ String val$id;
        final /* synthetic */ String val$status;

        C1543219(String str, String str2) {
            this.val$id = str;
            this.val$status = str2;
        }

        public void accept(Long l) throws Exception {
            if (QMTaskListDialog.this.timerDisposable != null) {
                QMTaskListDialog.this.sendTaskStatusUpdateRequest(this.val$id, this.val$status, new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.19.1
                    @Override // com.tomatolive.library.http.ResultCallBack
                    public void onSuccess(Object obj) {
                    }

                    @Override // com.tomatolive.library.http.ResultCallBack
                    public void onError(int i, String str) {
                        QMTaskListDialog.this.sendTaskStatusUpdateRequest(C1543219.this.val$id, ConstantUtils.QM_TASK_STATUS_202, new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.view.dialog.QMTaskListDialog.19.1.1
                            @Override // com.tomatolive.library.http.ResultCallBack
                            public void onError(int i2, String str2) {
                            }

                            @Override // com.tomatolive.library.http.ResultCallBack
                            public void onSuccess(Object obj) {
                                QMTaskListDialog.this.sendSelectedTaskListRequest(true);
                            }
                        });
                    }
                });
            }
        }
    }

    private void timerDispose() {
        AbstractC17789b bVar = this.timerDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            this.timerDisposable.dispose();
            this.timerDisposable = null;
        }
    }
}
