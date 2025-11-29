package com.tomatolive.library.p400ui.activity.mylive;

import android.animation.Animator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.DefaultItemAnimator;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.model.CarEntity;
import com.tomatolive.library.model.CarHistoryRecordEntity;
import com.tomatolive.library.p400ui.adapter.CarMallAdapter;
import com.tomatolive.library.p400ui.interfaces.impl.SimpleAnimatorListener;
import com.tomatolive.library.p400ui.presenter.CarMallPresenter;
import com.tomatolive.library.p400ui.view.dialog.CarBuyDialog;
import com.tomatolive.library.p400ui.view.divider.RVDividerCarMall;
import com.tomatolive.library.p400ui.view.emptyview.RecyclerIncomeEmptyView;
import com.tomatolive.library.p400ui.view.headview.CarMallHeadView;
import com.tomatolive.library.p400ui.view.iview.ICarMallView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.HandlerUtils;
import com.tomatolive.library.utils.LogEventUtils;
import com.tomatolive.library.utils.UserInfoManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import master.flame.danmaku.danmaku.model.android.C19883d;

/* renamed from: com.tomatolive.library.ui.activity.mylive.CarMallActivity */
/* loaded from: classes5.dex */
public class CarMallActivity extends BaseActivity<CarMallPresenter> implements Handler.Callback, ICarMallView {
    private static final int CAR_NOTICE = 10004;
    private CarMallAdapter mAdapter;
    private Handler mHandler;
    private CarMallHeadView mHeadView;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private ArrayList<CarHistoryRecordEntity> mCarNoticeQueue = new ArrayList<>();
    private final long mPlayPeriod = C19883d.f60812h;
    private boolean mCanShowNotice = true;
    private boolean isRouterFlag = true;
    private AtomicInteger noticeQueuePosition = new AtomicInteger(0);

    @Override // com.tomatolive.library.base.BaseActivity
    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    @Override // com.tomatolive.library.p400ui.view.iview.ICarMallView
    public void onBuyCarFail(int i) {
    }

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseActivity
    public CarMallPresenter createPresenter() {
        return new CarMallPresenter(this.mContext, this);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return C14375R.C14379layout.fq_activity_car_mall;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected View injectStateView() {
        return findViewById(C14375R.C14378id.fl_content_view);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.isRouterFlag = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        this.mRecyclerView = (RecyclerView) findViewById(C14375R.C14378id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(C14375R.C14378id.refreshLayout);
        this.mHandler = HandlerUtils.getInstance().startIOThread(getClass().getName(), this);
        if (this.isRouterFlag) {
            setActivityTitle(getString(C14375R.string.fq_my_live_car_mall));
        } else {
            setActivityRightTitle(getString(C14375R.string.fq_my_live_car_mall), getString(C14375R.string.fq_my_live_my_garage), new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$CarMallActivity$7oZbCDEfzXo3_fISX7k5RD7Rm2k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CarMallActivity.this.lambda$initView$0$CarMallActivity(view);
                }
            });
        }
        initAdapter();
        ((CarMallPresenter) this.mPresenter).getCarPurchaseCarouselRecord();
        ((CarMallPresenter) this.mPresenter).getCarList(this.mStateView, this.pageNum, true, true);
    }

    public /* synthetic */ void lambda$initView$0$CarMallActivity(View view) {
        startActivity(MyCarActivity.class);
    }

    private void initAdapter() {
        this.mAdapter = new CarMallAdapter(C14375R.C14379layout.fq_item_list_car_mall);
        this.mHeadView = new CarMallHeadView(this.mContext);
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.addItemDecoration(new RVDividerCarMall(this.mContext, 17170445, true));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 41));
        this.mAdapter.addHeaderView(this.mHeadView);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$CarMallActivity$sZw9g_qPnl7Ix8HFROafBk_3uGE
            @Override // com.tomatolive.library.p400ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                CarMallActivity.this.lambda$initListener$1$CarMallActivity();
            }
        });
        this.mSmartRefreshLayout.mo33373a(new AbstractC11542e() { // from class: com.tomatolive.library.ui.activity.mylive.CarMallActivity.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(@AbstractC0208af AbstractC11536j jVar) {
                CarMallActivity.this.pageNum++;
                CarMallActivity.this.sendRequest(false, false);
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(@AbstractC0208af AbstractC11536j jVar) {
                jVar.mo33371b();
                CarMallActivity carMallActivity = CarMallActivity.this;
                carMallActivity.pageNum = 1;
                carMallActivity.sendRequest(false, true);
                jVar.mo33366c();
            }
        });
        this.mHeadView.setCarNoticeAnimListener(new SimpleAnimatorListener() { // from class: com.tomatolive.library.ui.activity.mylive.CarMallActivity.2
            @Override // com.tomatolive.library.p400ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                CarMallActivity.this.mCanShowNotice = false;
            }

            @Override // com.tomatolive.library.p400ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                CarMallActivity.this.mCanShowNotice = true;
                if (CarMallActivity.this.mCarNoticeQueue.isEmpty()) {
                    CarMallActivity.this.mHeadView.setVisibility(8);
                }
            }

            @Override // com.tomatolive.library.p400ui.interfaces.impl.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                CarMallActivity.this.mCanShowNotice = true;
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$CarMallActivity$OjfxsLVY1URXH12dK4d2efpyO_M
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CarMallActivity.this.lambda$initListener$2$CarMallActivity(baseQuickAdapter, view, i);
            }
        });
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$CarMallActivity$m-70TtnaHA_zE-sdrP1t8BtjYxs
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CarMallActivity.this.lambda$initListener$4$CarMallActivity(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$CarMallActivity() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$2$CarMallActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CarEntity carEntity = (CarEntity) baseQuickAdapter.getItem(i);
        if (carEntity != null) {
            Intent intent = new Intent(this.mContext, CarMallDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ITEM, carEntity);
            startActivity(intent);
        }
    }

    public /* synthetic */ void lambda$initListener$4$CarMallActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        final CarEntity carEntity = (CarEntity) baseQuickAdapter.getItem(i);
        if (view.getId() == C14375R.C14378id.tv_money && carEntity != null) {
            if (!carEntity.isPublicCar()) {
                showToast(C14375R.string.fq_private_car_buy_tips);
            } else {
                CarBuyDialog.newInstance(carEntity, new CarBuyDialog.OnBuyListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$CarMallActivity$Zwf8aEkPSfAuT16pMU20cMwQ_Es
                    @Override // com.tomatolive.library.p400ui.view.dialog.CarBuyDialog.OnBuyListener
                    public final void onBuy(String str, String str2) {
                        CarMallActivity.this.lambda$null$3$CarMallActivity(carEntity, str, str2);
                    }
                }).show(getSupportFragmentManager());
            }
        }
    }

    public /* synthetic */ void lambda$null$3$CarMallActivity(CarEntity carEntity, String str, String str2) {
        ((CarMallPresenter) this.mPresenter).buyCar(carEntity, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRequest(boolean z, boolean z2) {
        ((CarMallPresenter) this.mPresenter).getCarList(this.mStateView, this.pageNum, z, z2);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.ICarMallView
    public void onBuyCarSuccess(CarEntity carEntity, String str, String str2) {
        showToast(C14375R.string.fq_purchase_succeeded);
        LogEventUtils.uploadBuyCar(carEntity.f48989id, getString(carEntity.isPrivatePermission() ? C14375R.string.fq_private_car : C14375R.string.fq_public_car), str, carEntity.name, str2, UserInfoManager.getInstance().getExpGrade());
    }

    @Override // com.tomatolive.library.p400ui.view.iview.ICarMallView
    public void onDataListSuccess(List<CarEntity> list, boolean z, boolean z2) {
        this.mAdapter.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.ICarMallView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.mo33363d();
        }
    }

    @Override // com.tomatolive.library.p400ui.view.iview.ICarMallView
    public void onGetCarPurchaseCarouselRecordSuccess(List<CarHistoryRecordEntity> list) {
        ArrayList<CarHistoryRecordEntity> arrayList = this.mCarNoticeQueue;
        if (arrayList == null) {
            this.mCarNoticeQueue = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        this.mCarNoticeQueue.addAll(list);
        if (this.mHandler.hasMessages(10004) || list.isEmpty()) {
            this.mHeadView.setVisibility(8);
        } else {
            this.mHandler.sendEmptyMessage(10004);
        }
    }

    @Override // com.tomatolive.library.p400ui.view.iview.ICarMallView
    public void onGetCarPurchaseCarouselRecordFail() {
        this.mHeadView.setVisibility(8);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 10004) {
            return true;
        }
        dealCarNotice();
        return true;
    }

    private void dealCarNotice() {
        Handler handler;
        if (this.mCanShowNotice) {
            this.mCanShowNotice = false;
            if (this.noticeQueuePosition.get() == this.mCarNoticeQueue.size()) {
                this.noticeQueuePosition.set(0);
            }
            int i = this.noticeQueuePosition.get();
            if (i < this.mCarNoticeQueue.size()) {
                final CarHistoryRecordEntity carHistoryRecordEntity = this.mCarNoticeQueue.get(i);
                this.noticeQueuePosition.incrementAndGet();
                if (carHistoryRecordEntity != null) {
                    runOnUiThread(new Runnable() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$CarMallActivity$lZi9K28yaZg5jyRP8v8AOxpoNQ4
                        @Override // java.lang.Runnable
                        public final void run() {
                            CarMallActivity.this.lambda$dealCarNotice$5$CarMallActivity(carHistoryRecordEntity);
                        }
                    });
                }
            } else {
                return;
            }
        }
        ArrayList<CarHistoryRecordEntity> arrayList = this.mCarNoticeQueue;
        if (arrayList != null && !arrayList.isEmpty() && (handler = this.mHandler) != null) {
            handler.sendEmptyMessage(10004);
        }
    }

    public /* synthetic */ void lambda$dealCarNotice$5$CarMallActivity(CarHistoryRecordEntity carHistoryRecordEntity) {
        this.mHeadView.setVisibility(0);
        this.mHeadView.setCarNoticeNoticeAnim(carHistoryRecordEntity.getUserName(), carHistoryRecordEntity.getPostTime(), carHistoryRecordEntity.getCarName(), C19883d.f60812h);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        sendRequest(false, true);
    }

    @Override // com.tomatolive.library.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HandlerUtils.getInstance().stopIOThread();
        ArrayList<CarHistoryRecordEntity> arrayList = this.mCarNoticeQueue;
        if (arrayList != null) {
            arrayList.clear();
        }
        CarMallHeadView carMallHeadView = this.mHeadView;
        if (carMallHeadView != null) {
            carMallHeadView.onDestroy();
        }
    }
}
