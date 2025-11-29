package com.slzhibo.library.ui.activity.mylive;

import android.animation.Animator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Handler.Callback;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.CarHistoryRecordEntity;
import com.slzhibo.library.ui.adapter.CarMallAdapter;
import com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener;
import com.slzhibo.library.ui.presenter.CarMallPresenter;
import com.slzhibo.library.ui.view.dialog.CarBuyDialog;
import com.slzhibo.library.ui.view.divider.RVDividerCarMall;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.CarMallHeadView;
import com.slzhibo.library.ui.view.iview.ICarMallView;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.HandlerUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class CarMallActivity extends BaseActivity<CarMallPresenter> implements ICarMallView, Callback {
    private static final int CAR_NOTICE = 10004;
    private boolean isRouterFlag = true;
    private CarMallAdapter mAdapter;
    private boolean mCanShowNotice = true;
    private ArrayList<CarHistoryRecordEntity> mCarNoticeQueue = new ArrayList();
    private Handler mHandler;
    private CarMallHeadView mHeadView;
    private final long mPlayPeriod = DanmakuFactory.MAX_DANMAKU_DURATION_HIGH_DENSITY;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private AtomicInteger noticeQueuePosition = new AtomicInteger(0);

    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    public void onBuyCarFail(int i) {
    }

    public void onResultError(int i) {
    }

    protected CarMallPresenter createPresenter() {
        return new CarMallPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_car_mall;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        this.isRouterFlag = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.mHandler = HandlerUtils.getInstance().startIOThread(CarMallActivity.class.getName(), this);
        if (this.isRouterFlag != null) {
            setActivityTitle(getString(R.string.fq_my_live_car_mall));
        } else {
            setActivityRightTitle(getString(R.string.fq_my_live_car_mall), getString(R.string.fq_my_live_my_garage), new -$$Lambda$CarMallActivity$rhYPISoqHrUApPHHmSe5f5oq7V0());
        }
        initAdapter();
        ((CarMallPresenter) this.mPresenter).getCarPurchaseCarouselRecord();
        ((CarMallPresenter) this.mPresenter).getCarList(this.mStateView, this.pageNum, true, true);
    }

    public /* synthetic */ void lambda$initView$0$CarMallActivity(View view) {
        startActivity(MyCarActivity.class);
    }

    private void initAdapter() {
        this.mAdapter = new CarMallAdapter(R.layout.fq_item_list_car_mall);
        this.mHeadView = new CarMallHeadView(this.mContext);
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.addItemDecoration(new RVDividerCarMall(this.mContext, 17170445, true));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 41));
        this.mAdapter.addHeaderView(this.mHeadView);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$CarMallActivity$REtjoek3to5pTUQgItJe3xt4rKo());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = CarMallActivity.this;
                refreshLayout.pageNum++;
                refreshLayout.sendRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                BaseActivity baseActivity = CarMallActivity.this;
                baseActivity.pageNum = 1;
                baseActivity.sendRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mHeadView.setCarNoticeAnimListener(new SimpleAnimatorListener() {
            public void onAnimationStart(Animator animator) {
                CarMallActivity.this.mCanShowNotice = false;
            }

            public void onAnimationEnd(Animator animator) {
                CarMallActivity.this.mCanShowNotice = true;
                if (CarMallActivity.this.mCarNoticeQueue.isEmpty() != null) {
                    CarMallActivity.this.mHeadView.setVisibility(8);
                }
            }

            public void onAnimationCancel(Animator animator) {
                CarMallActivity.this.mCanShowNotice = true;
            }
        });
        this.mAdapter.setOnItemClickListener(new -$$Lambda$CarMallActivity$WQM0uoGRvrFaw3mG5gWRz-m0ya8());
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$CarMallActivity$WizZdJKFL7XjZb8zwkAG6APs0Zw());
    }

    public /* synthetic */ void lambda$initListener$1$CarMallActivity() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$2$CarMallActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CarEntity carEntity = (CarEntity) baseQuickAdapter.getItem(i);
        if (carEntity != null) {
            view = new Intent(this.mContext, CarMallDetailActivity.class);
            view.putExtra(ConstantUtils.RESULT_ITEM, carEntity);
            startActivity(view);
        }
    }

    public /* synthetic */ void lambda$initListener$4$CarMallActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CarEntity carEntity = (CarEntity) baseQuickAdapter.getItem(i);
        if (view.getId() == R.id.tv_money && carEntity != null) {
            if (carEntity.isPublicCar() == null) {
                showToast(R.string.fq_private_car_buy_tips);
            } else {
                CarBuyDialog.newInstance(carEntity, new -$$Lambda$CarMallActivity$ZltaFig8AhMwuQYeN5rnwpbqfq4(this, carEntity)).show(getSupportFragmentManager());
            }
        }
    }

    public /* synthetic */ void lambda$null$3$CarMallActivity(CarEntity carEntity, String str, String str2) {
        ((CarMallPresenter) this.mPresenter).buyCar(carEntity, str, str2);
    }

    private void sendRequest(boolean z, boolean z2) {
        ((CarMallPresenter) this.mPresenter).getCarList(this.mStateView, this.pageNum, z, z2);
    }

    public void onBuyCarSuccess(CarEntity carEntity, String str, String str2) {
        AppUtils.onBalanceUpdateCallback(this.mContext);
        showToast(R.string.fq_purchase_succeeded);
        LogEventUtils.uploadBuyCar(carEntity.id, getString(carEntity.isPrivatePermission() ? R.string.fq_private_car : R.string.fq_public_car), str, carEntity.name, str2, UserInfoManager.getInstance().getExpGrade());
    }

    public void onDataListSuccess(List<CarEntity> list, boolean z, boolean z2) {
        this.mAdapter.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    public void onGetCarPurchaseCarouselRecordSuccess(List<CarHistoryRecordEntity> list) {
        ArrayList arrayList = this.mCarNoticeQueue;
        if (arrayList == null) {
            this.mCarNoticeQueue = new ArrayList();
        } else {
            arrayList.clear();
        }
        this.mCarNoticeQueue.addAll(list);
        if (this.mHandler.hasMessages(10004) || list.isEmpty() != null) {
            this.mHeadView.setVisibility(8);
        } else {
            this.mHandler.sendEmptyMessage(10004);
        }
    }

    public void onGetCarPurchaseCarouselRecordFail() {
        this.mHeadView.setVisibility(8);
    }

    public boolean handleMessage(Message message) {
        if (message.what == 10004) {
            dealCarNotice();
        }
        return true;
    }

    private void dealCarNotice() {
        if (this.mCanShowNotice) {
            this.mCanShowNotice = false;
            if (this.noticeQueuePosition.get() == this.mCarNoticeQueue.size()) {
                this.noticeQueuePosition.set(0);
            }
            int i = this.noticeQueuePosition.get();
            if (i < this.mCarNoticeQueue.size()) {
                CarHistoryRecordEntity carHistoryRecordEntity = (CarHistoryRecordEntity) this.mCarNoticeQueue.get(i);
                this.noticeQueuePosition.incrementAndGet();
                if (carHistoryRecordEntity != null) {
                    runOnUiThread(new -$$Lambda$CarMallActivity$gCdVaTfqOrzoxCmzweZyGT-o_ys(this, carHistoryRecordEntity));
                }
            } else {
                return;
            }
        }
        ArrayList arrayList = this.mCarNoticeQueue;
        if (!(arrayList == null || arrayList.isEmpty())) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.sendEmptyMessage(10004);
            }
        }
    }

    public /* synthetic */ void lambda$dealCarNotice$5$CarMallActivity(CarHistoryRecordEntity carHistoryRecordEntity) {
        this.mHeadView.setVisibility(0);
        this.mHeadView.setCarNoticeNoticeAnim(carHistoryRecordEntity.getUserName(), carHistoryRecordEntity.getPostTime(), carHistoryRecordEntity.getCarName(), DanmakuFactory.MAX_DANMAKU_DURATION_HIGH_DENSITY);
    }

    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        sendRequest(false, true);
    }

    public void onDestroy() {
        super.onDestroy();
        HandlerUtils.getInstance().stopIOThread();
        ArrayList arrayList = this.mCarNoticeQueue;
        if (arrayList != null) {
            arrayList.clear();
        }
        CarMallHeadView carMallHeadView = this.mHeadView;
        if (carMallHeadView != null) {
            carMallHeadView.onDestroy();
        }
    }
}
