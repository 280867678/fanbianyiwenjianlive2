package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.ui.adapter.AnchorGuardAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.emptyview.GuardListEmptyView;
import com.slzhibo.library.ui.view.headview.GuardListHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class GuardListDialog extends BaseDialogFragment {
    private static final String LIVE_TYPE = "liveType";
    private static final String SER_ITEM = "serItem";
    private GuardListEmptyView emptyView;
    private GuardItemEntity guardItem;
    private GuardListHeadView headView;
    private AnchorGuardAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private StateView mStateView;
    private OnClickListener openListener;
    private int pageNum = 1;
    private TextView tvContinue;
    private TextView tvOpen;

    public double getHeightScale() {
        return 0.65d;
    }

    public double getWidthScale() {
        return 0.75d;
    }

    public static GuardListDialog newInstance(int i, GuardItemEntity guardItemEntity, OnClickListener onClickListener) {
        Fragment guardListDialog = new GuardListDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable(SER_ITEM, guardItemEntity);
        bundle.putInt("liveType", i);
        guardListDialog.setOpenGuardListener(onClickListener);
        guardListDialog.setArguments(bundle);
        return guardListDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_anchor_guard;
    }

    public void initView(View view) {
        this.guardItem = (GuardItemEntity) getArguments().getParcelable(SER_ITEM);
        int argumentsInt = getArgumentsInt("liveType", 2);
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        ViewGroup viewGroup = (FrameLayout) view.findViewById(R.id.fl_content_view);
        this.tvOpen = (TextView) view.findViewById(R.id.tv_open);
        TextView textView = (TextView) view.findViewById(R.id.tv_guard_num);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.rl_continue_bg);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_continue_tips);
        this.tvContinue = (TextView) view.findViewById(R.id.tv_continue);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(R.id.rl_open_bg);
        View findViewById = view.findViewById(R.id.v_divider);
        this.emptyView = (GuardListEmptyView) view.findViewById(R.id.empty_view);
        this.mStateView = StateView.inject(viewGroup);
        textView.setText(formatGuardCountStr());
        initAdapter();
        sendRequest(true, true);
        findViewById.setVisibility(AppUtils.isAudienceLiveType(argumentsInt) ? 0 : 4);
        relativeLayout2.setVisibility(AppUtils.isAudienceLiveType(argumentsInt) ? 0 : 4);
        if (AppUtils.isAudienceLiveType(argumentsInt)) {
            GuardItemEntity guardItemEntity = this.guardItem;
            if (guardItemEntity == null) {
                return;
            }
            if (TextUtils.equals(guardItemEntity.userGuardType, "0")) {
                relativeLayout.setVisibility(4);
                this.tvOpen.setVisibility(0);
                return;
            }
            relativeLayout.setVisibility(0);
            this.tvOpen.setVisibility(4);
            textView2.setText(Html.fromHtml(this.mContext.getString(R.string.fq_guard_open_maturity_date_tips, new Object[]{getGuardType(this.guardItem.userGuardType), this.guardItem.userGuardExpireTime})));
        }
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$GuardListDialog$HY4nvpus6Gz0efAKgitFdDT4fCo());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                GuardListDialog.this.pageNum = GuardListDialog.this.pageNum + 1;
                GuardListDialog.this.sendRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                GuardListDialog.this.pageNum = 1;
                GuardListDialog.this.sendRequest(true, false);
                refreshLayout.finishRefresh();
            }
        });
        this.tvOpen.setOnClickListener(new -$$Lambda$GuardListDialog$kx4J8MOjfE-Ay9Tr9hfsW1vXHv4());
        this.tvContinue.setOnClickListener(new -$$Lambda$GuardListDialog$ozf6EWjqPlAPaKuQJOgAu87xOMY());
    }

    public /* synthetic */ void lambda$initListener$0$GuardListDialog() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$1$GuardListDialog(View view) {
        if (this.openListener != null) {
            dismiss();
            this.openListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initListener$2$GuardListDialog(View view) {
        if (this.openListener != null) {
            dismiss();
            this.openListener.onClick(view);
        }
    }

    private void initAdapter() {
        this.headView = new GuardListHeadView(this.mContext);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new AnchorGuardAdapter(R.layout.fq_item_list_anchor_guard);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.headView);
    }

    private void sendRequest(final boolean z, boolean z2) {
        if (this.guardItem != null) {
            ApiRetrofit.getInstance().getApiService().getAnchorGuardListService(new RequestParams().getAnchorGuardListParams(this.guardItem.anchorId, this.pageNum)).map(new ServerResultFunction<HttpResultPageModel<AnchorEntity>>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new HttpRxObserver(this.mContext, new ResultCallBack<HttpResultPageModel<AnchorEntity>>() {
                public void onSuccess(HttpResultPageModel<AnchorEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        if (z) {
                            GuardListDialog.this.headView.initData(httpResultPageModel.dataList);
                            if (httpResultPageModel.dataList.size() >= 1) {
                                if (NumberUtils.string2int(((AnchorEntity) httpResultPageModel.dataList.get(0)).contribution, 0) > 0) {
                                    BaseQuickAdapter access$300 = GuardListDialog.this.mAdapter;
                                    List list = httpResultPageModel.dataList;
                                    access$300.setNewData(list.subList(1, list.size()));
                                } else {
                                    GuardListDialog.this.mAdapter.setNewData(httpResultPageModel.dataList);
                                }
                            }
                        } else {
                            GuardListDialog.this.mAdapter.addData(httpResultPageModel.dataList);
                        }
                        AppUtils.updateRefreshLayoutFinishStatus(GuardListDialog.this.mSmartRefreshLayout, httpResultPageModel.isMorePage(), z);
                        GuardListDialog.this.showContentView(httpResultPageModel.isNoEmptyData());
                    }
                }

                public void onError(int i, String str) {
                    if (z == 0) {
                        GuardListDialog.this.mSmartRefreshLayout.finishLoadMore();
                    }
                }
            }, this.mStateView, z2));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        setOpenGuardListener(null);
    }

    private void setOpenGuardListener(OnClickListener onClickListener) {
        this.openListener = onClickListener;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String getGuardType(java.lang.String r4) {
        /*
        r3 = this;
        r0 = r4.hashCode();
        r1 = 2;
        r2 = 1;
        switch(r0) {
            case 49: goto L_0x001e;
            case 50: goto L_0x0014;
            case 51: goto L_0x000a;
            default: goto L_0x0009;
        };
    L_0x0009:
        goto L_0x0028;
    L_0x000a:
        r0 = "3";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0028;
    L_0x0012:
        r4 = 2;
        goto L_0x0029;
    L_0x0014:
        r0 = "2";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0028;
    L_0x001c:
        r4 = 1;
        goto L_0x0029;
    L_0x001e:
        r0 = "1";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0028;
    L_0x0026:
        r4 = 0;
        goto L_0x0029;
    L_0x0028:
        r4 = -1;
    L_0x0029:
        if (r4 == 0) goto L_0x0044;
    L_0x002b:
        if (r4 == r2) goto L_0x003b;
    L_0x002d:
        if (r4 == r1) goto L_0x0032;
    L_0x002f:
        r4 = "";
        return r4;
    L_0x0032:
        r4 = r3.mContext;
        r0 = com.slzhibo.library.R.string.fq_guard_year;
        r4 = r4.getString(r0);
        return r4;
    L_0x003b:
        r4 = r3.mContext;
        r0 = com.slzhibo.library.R.string.fq_guard_month;
        r4 = r4.getString(r0);
        return r4;
    L_0x0044:
        r4 = r3.mContext;
        r0 = com.slzhibo.library.R.string.fq_guard_week;
        r4 = r4.getString(r0);
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.GuardListDialog.getGuardType(java.lang.String):java.lang.String");
    }

    private String formatGuardCountStr() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.mContext.getString(R.string.fq_guard_anchor));
        stringBuffer.append("(");
        stringBuffer.append(this.guardItem.anchorGuardCount);
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    private void showContentView(boolean z) {
        int i = 4;
        this.emptyView.setVisibility(z ? 4 : 0);
        ViewGroup viewGroup = this.mRecyclerView;
        if (z) {
            i = 0;
        }
        viewGroup.setVisibility(i);
    }
}
