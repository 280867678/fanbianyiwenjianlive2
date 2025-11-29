package com.slzhibo.library.ui.fragment.ml;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.model.MLCallAnchorEntity;
import com.slzhibo.library.model.event.MLCallSocketEvent;
import com.slzhibo.library.ui.activity.ml.MLRankingActivity;
import com.slzhibo.library.ui.adapter.MLFriendsAdapter;
import com.slzhibo.library.ui.interfaces.impl.SimpleMLCommonCallback;
import com.slzhibo.library.ui.presenter.MLFriendsPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.MLFriendsHeadView;
import com.slzhibo.library.ui.view.iview.IMLFriendsView;
import com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.LiveEventBus;
import com.slzhibo.library.utils.MLCallAnchorManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

public class MLFriendsFragment extends BaseFragment<MLFriendsPresenter> implements IMLFriendsView {
    private MLCallAnchorManager callAnchorManager;
    private MLFriendsHeadView headView;
    private MLFriendsAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private int typeFragment = 1;

    public void onResultError(int i) {
    }

    public static MLFriendsFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment mLFriendsFragment = new MLFriendsFragment();
        mLFriendsFragment.setArguments(bundle);
        return mLFriendsFragment;
    }

    protected MLFriendsPresenter createPresenter() {
        return new MLFriendsPresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_ml_fragment_friends;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.callAnchorManager = new MLCallAnchorManager(this.mContext, getChildFragmentManager());
        initAdapter();
        ((MLFriendsPresenter) this.mPresenter).getBannerList("8");
        sendDataListRequest(true, true);
        observeActivityEvent();
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                MLFriendsFragment.this.pageNum = MLFriendsFragment.this.pageNum + 1;
                MLFriendsFragment.this.sendDataListRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                MLFriendsFragment.this.sendDataListRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mStateView.setOnRetryClickListener(new OnRetryClickListener() {
            public void onRetryClick() {
                MLFriendsFragment.this.sendDataListRequest(true, true);
            }
        });
        this.headView.setCommonCallback(new SimpleMLCommonCallback() {
            public void onFriendsFragmentChangeCallback(int i) {
                super.onFriendsFragmentChangeCallback(i);
            }

            public void onRankingCallback() {
                super.onRankingCallback();
                MLFriendsFragment.this.startActivity(MLRankingActivity.class);
            }

            public void onWSConnectionCallback() {
                super.onWSConnectionCallback();
                LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_KEY, String.class).postValue(ConstantUtils.LIVE_EVENT_VALUE_WS_CONNECTION);
            }
        });
        this.mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MLAnchorEntity mLAnchorEntity = (MLAnchorEntity) baseQuickAdapter.getItem(i);
                if (mLAnchorEntity != null) {
                    view = view.getId();
                    if (view == R.id.tv_video_chat) {
                        MLFriendsFragment.this.sendVideoChat(mLAnchorEntity);
                    } else if (view == R.id.iv_cover) {
                        MLFriendsFragment.this.callAnchorManager.showUserDetailDialog(mLAnchorEntity);
                    }
                }
            }
        });
        this.callAnchorManager.setCommonCallback(new SimpleMLCommonCallback() {
            public void onVideoChatCallback(MLAnchorEntity mLAnchorEntity) {
                super.onVideoChatCallback(mLAnchorEntity);
                if (!TextUtils.isEmpty(mLAnchorEntity.status)) {
                    MLFriendsFragment.this.sendVideoChat(mLAnchorEntity);
                } else if (AppUtils.isEnableVideoCallUrlAndRequest(MLFriendsFragment.this.mContext)) {
                    ((MLFriendsPresenter) MLFriendsFragment.this.mPresenter).sendCallAnchorRequest(mLAnchorEntity);
                }
            }

            public void onShowRecommendAnchorCallback() {
                super.onShowRecommendAnchorCallback();
                ((MLFriendsPresenter) MLFriendsFragment.this.mPresenter).sendRecommendAnchorRequest();
            }
        });
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.headView = new MLFriendsHeadView(this.mContext);
        this.mAdapter = new MLFriendsAdapter(R.layout.fq_ml_item_list_friends);
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_colorWhite, 15.0f));
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.headView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 67));
        this.mAdapter.setHeaderAndEmpty(true);
    }

    public void onDataListSuccess(List<MLAnchorEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.mAdapter.setNewData(list);
        } else {
            this.mAdapter.addData(list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    public void onBannerListSuccess(List<BannerEntity> list) {
        this.headView.initBannerData(list);
    }

    public void onCallAnchorSuccess(MLCallAnchorEntity mLCallAnchorEntity) {
        this.callAnchorManager.onDealCallAnchorSuccess(mLCallAnchorEntity);
    }

    public void onCallAnchorFail(int i) {
        this.callAnchorManager.onDealCallAnchorFail(i);
    }

    public void onRecommendAnchorDataListSuccess(List<MLAnchorEntity> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                this.callAnchorManager.showChoiceAnchorDialog(new ArrayList(list));
                return;
            }
        }
        showToast(R.string.fq_ml_anchor_busy_toast);
    }

    private void sendDataListRequest(boolean z, boolean z2) {
        if (z2) {
            this.pageNum = 1;
        }
        ((MLFriendsPresenter) this.mPresenter).sendDataListRequest(this.typeFragment, this.mStateView, z, this.pageNum, z2);
    }

    private void sendVideoChat(final MLAnchorEntity mLAnchorEntity) {
        if (!isConsumptionPermissionUserToLogin() || !AppUtils.isEnableVideoCallUrlAndRequest(this.mContext)) {
            return;
        }
        if (this.headView.isWSConnectionStatus()) {
            this.callAnchorManager.checkPermission(new ResultCallBack<Boolean>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(Boolean bool) {
                    ((MLFriendsPresenter) MLFriendsFragment.this.mPresenter).sendCallAnchorRequest(mLAnchorEntity);
                }
            });
        } else {
            EventBus.getDefault().post(new MLCallSocketEvent(true, mLAnchorEntity.anchorId));
        }
    }

    private void observeActivityEvent() {
        LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_KEY, String.class).observe(this, new -$$Lambda$MLFriendsFragment$53vx7xLfh6zLdUzciJgox21Yiuw());
        LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_SOCKET_RECONNECTION_KEY, MLAnchorEntity.class).observe(this, new -$$Lambda$MLFriendsFragment$e5833G-8-TPh1y3F5V-FTFaJSRg());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void lambda$observeActivityEvent$0$MLFriendsFragment(java.lang.String r5) {
        /*
        r4 = this;
        r0 = r5.hashCode();
        r1 = 3;
        r2 = 2;
        r3 = 1;
        switch(r0) {
            case -1469242173: goto L_0x0029;
            case -1254967950: goto L_0x001f;
            case 1341871401: goto L_0x0015;
            case 1834956396: goto L_0x000b;
            default: goto L_0x000a;
        };
    L_0x000a:
        goto L_0x0033;
    L_0x000b:
        r0 = "event_value_ws_disconnect";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0033;
    L_0x0013:
        r5 = 0;
        goto L_0x0034;
    L_0x0015:
        r0 = "event_value_balance";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0033;
    L_0x001d:
        r5 = 3;
        goto L_0x0034;
    L_0x001f:
        r0 = "event_value_ws_connection_success";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0033;
    L_0x0027:
        r5 = 1;
        goto L_0x0034;
    L_0x0029:
        r0 = "event_value_dismiss_dialogs";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0033;
    L_0x0031:
        r5 = 2;
        goto L_0x0034;
    L_0x0033:
        r5 = -1;
    L_0x0034:
        if (r5 == 0) goto L_0x0057;
    L_0x0036:
        if (r5 == r3) goto L_0x004d;
    L_0x0038:
        if (r5 == r2) goto L_0x0045;
    L_0x003a:
        if (r5 == r1) goto L_0x003d;
    L_0x003c:
        goto L_0x0060;
    L_0x003d:
        r5 = r4.callAnchorManager;
        if (r5 == 0) goto L_0x0060;
    L_0x0041:
        r5.showBalanceDialog();
        goto L_0x0060;
    L_0x0045:
        r5 = r4.callAnchorManager;
        if (r5 == 0) goto L_0x0060;
    L_0x0049:
        r5.dismissDialogs();
        goto L_0x0060;
    L_0x004d:
        r5 = r4.headView;
        if (r5 == 0) goto L_0x0060;
    L_0x0051:
        r0 = com.slzhibo.library.websocket.nvwebsocket.WsStatus.CONNECT_SUCCESS;
        r5.updateWSConnectionStatus(r0);
        goto L_0x0060;
    L_0x0057:
        r5 = r4.headView;
        if (r5 == 0) goto L_0x0060;
    L_0x005b:
        r0 = com.slzhibo.library.websocket.nvwebsocket.WsStatus.CONNECT_FAIL;
        r5.updateWSConnectionStatus(r0);
    L_0x0060:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.fragment.ml.MLFriendsFragment.lambda$observeActivityEvent$0$MLFriendsFragment(java.lang.String):void");
    }

    public /* synthetic */ void lambda$observeActivityEvent$1$MLFriendsFragment(MLAnchorEntity mLAnchorEntity) {
        MLFriendsHeadView mLFriendsHeadView = this.headView;
        if (mLFriendsHeadView != null) {
            mLFriendsHeadView.updateWSConnectionStatus(WsStatus.CONNECT_SUCCESS);
        }
        sendVideoChat(mLAnchorEntity);
    }
}
