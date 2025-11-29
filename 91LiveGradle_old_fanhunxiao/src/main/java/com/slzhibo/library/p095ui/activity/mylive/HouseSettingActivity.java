package com.slzhibo.library.p095ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.p002v4.content.ContextCompat;
import android.support.p005v7.widget.DefaultItemAnimator;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.event.BannedEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.p095ui.adapter.BannedSearchAdapter;
import com.slzhibo.library.p095ui.adapter.HouseAdapter;
import com.slzhibo.library.p095ui.presenter.HouseSettingPresenter;
import com.slzhibo.library.p095ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p095ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p095ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p095ui.view.iview.IHouseSettingView;
import com.slzhibo.library.p095ui.view.widget.StateView;
import com.slzhibo.library.p095ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SoftKeyboardUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.EventBus;
import p114io.reactivex.Observer;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.activity.mylive.HouseSettingActivity */
public class HouseSettingActivity extends BaseActivity<HouseSettingPresenter> implements IHouseSettingView {
    private AtomicInteger atomicIntegerTotalCount = new AtomicInteger(0);
    private EditText etSearch;
    private boolean isSearch = false;
    private String keyword = "";
    private HouseAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private RecyclerView mRecyclerViewSearch;
    private BannedSearchAdapter mSearchAdapter;
    private SmartRefreshLayout mSmartRefreshLayout;
    private TextView tvCancel;
    private TextView tvCurrentCount;

    @Override // com.slzhibo.library.base.BaseActivity
    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public HouseSettingPresenter createPresenter() {
        return new HouseSettingPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R$layout.fq_activity_banned_setting;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        int i = 0;
        this.isSearch = getIntent().getBooleanExtra(ConstantUtils.SEARCH_RESULT, false);
        setActivityRightIconTitle(getString(R$string.fq_my_live_house_setting), R$drawable.fq_ic_search_gray_dark, new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$HouseSettingActivity$k3XiMELIR2q9XiIgTCzT6enV4 */

            public final void onClick(View view) {
                HouseSettingActivity.this.lambda$initView$0$HouseSettingActivity(view);
            }
        });
        this.etSearch = (EditText) findViewById(R$id.et_search);
        this.tvCancel = (TextView) findViewById(R$id.tv_cancel);
        this.tvCurrentCount = (TextView) findViewById(R$id.tv_current_count);
        this.mRecyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        this.mRecyclerViewSearch = (RecyclerView) findViewById(R$id.recycler_search);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.mSmartRefreshLayout.setEnableLoadMore(!this.isSearch);
        this.etSearch.setHint(R$string.fq_my_live_house_manager_search_hint);
        int i2 = 8;
        findViewById(R$id.tb_prepare_title_bar).setVisibility(this.isSearch ? 8 : 0);
        this.tvCurrentCount.setVisibility(this.isSearch ? 8 : 0);
        View findViewById = findViewById(R$id.ll_search_bg);
        if (this.isSearch) {
            i2 = 0;
        }
        findViewById.setVisibility(i2);
        RecyclerView recyclerView = this.mRecyclerViewSearch;
        if (!this.isSearch) {
            i = 4;
        }
        recyclerView.setVisibility(i);
        findViewById(R$id.rl_content).setBackgroundColor(ContextCompat.getColor(this.mContext, this.isSearch ? R$color.fq_colorWhite : 17170445));
        initAdapter();
        initSearchAdapter();
        boolean z = this.isSearch;
        if (z) {
            this.mStateView.showContent();
        } else {
            ((HouseSettingPresenter) this.mPresenter).getDataList(this.mStateView, z, this.keyword, this.pageNum, true, false);
        }
    }

    public /* synthetic */ void lambda$initView$0$HouseSettingActivity(View view) {
        Intent intent = new Intent(this.mContext, HouseSettingActivity.class);
        intent.putExtra(ConstantUtils.SEARCH_RESULT, true);
        startActivity(intent);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.mAdapter = new HouseAdapter(R$layout.fq_item_list_house_setting, this.isSearch);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 35));
    }

    private void initSearchAdapter() {
        this.mRecyclerViewSearch.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerViewSearch.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.mSearchAdapter = new BannedSearchAdapter(R$layout.fq_item_list_search_setting);
        this.mRecyclerViewSearch.setAdapter(this.mSearchAdapter);
        this.mSearchAdapter.bindToRecyclerView(this.mRecyclerViewSearch);
    }

    private void sendRequest(boolean z, boolean z2) {
        ((HouseSettingPresenter) this.mPresenter).getDataList(this.mStateView, this.isSearch, this.keyword, this.pageNum, z, z2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$HouseSettingActivity$UuguQ0VghA2BpRuWpya0R25AiEE */

            @Override // com.slzhibo.library.p095ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                HouseSettingActivity.this.lambda$initListener$1$HouseSettingActivity();
            }
        });
        this.mSmartRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$HouseSettingActivity$S6E154nGCehutdWmtYvcvsjnN4Y */

            @Override // com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                HouseSettingActivity.this.lambda$initListener$2$HouseSettingActivity(refreshLayout);
            }
        });
        RxTextView.textChanges(this.etSearch).map($$Lambda$o0pFIlsUNXLvEOX1QJRnwdVBJFE.INSTANCE).debounce(300, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<String>() {
            /* class com.slzhibo.library.p095ui.activity.mylive.HouseSettingActivity.C30491 */

            @Override // p114io.reactivex.Observer
            public void onComplete() {
            }

            @Override // p114io.reactivex.Observer
            public void onError(Throwable th) {
            }

            @Override // p114io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(String str) {
                if (!TextUtils.isEmpty(str)) {
                    HouseSettingActivity.this.mRecyclerViewSearch.setVisibility(0);
                    HouseSettingActivity.this.mRecyclerView.setVisibility(4);
                    HouseSettingActivity.this.mSearchAdapter.setNewData(HouseSettingActivity.this.getMenuList(str));
                    return;
                }
                HouseSettingActivity.this.mRecyclerViewSearch.setVisibility(4);
                HouseSettingActivity.this.mRecyclerView.setVisibility(0);
            }
        });
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$HouseSettingActivity$m3l2QRCGpREC0oWQg7xhAQLgy4 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HouseSettingActivity.this.lambda$initListener$4$HouseSettingActivity(baseQuickAdapter, view, i);
            }
        });
        this.mSearchAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$HouseSettingActivity$I_Uz_L_oa7VBJzEHKMp75ApIxHU */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HouseSettingActivity.this.lambda$initListener$5$HouseSettingActivity(baseQuickAdapter, view, i);
            }
        });
        this.tvCancel.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$HouseSettingActivity$fmQnaSPAeoRbnAU0jmvZShhC98 */

            public final void onClick(View view) {
                HouseSettingActivity.this.lambda$initListener$6$HouseSettingActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$HouseSettingActivity() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$2$HouseSettingActivity(RefreshLayout refreshLayout) {
        this.pageNum++;
        sendRequest(false, false);
    }

    public /* synthetic */ void lambda$initListener$4$HouseSettingActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        BannedEntity bannedEntity = (BannedEntity) baseQuickAdapter.getItem(i);
        if (bannedEntity == null || view.getId() != R$id.tv_banned) {
            return;
        }
        if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), bannedEntity.userId)) {
            showToast(R$string.fq_dont_setting_house_manager_yourself);
        } else if (bannedEntity.isHouseManager()) {
            SureCancelDialog.newInstance(getString(R$string.fq_sure_cancel_house_manager), new View.OnClickListener(bannedEntity, i) {
                /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$HouseSettingActivity$9yB6y67wz7SjTvKxyWLxIq0yCg */
                private final /* synthetic */ BannedEntity f$1;
                private final /* synthetic */ int f$2;

                {
                    this.f$1 = r2;
                    this.f$2 = r3;
                }

                public final void onClick(View view) {
                    HouseSettingActivity.this.lambda$null$3$HouseSettingActivity(this.f$1, this.f$2, view);
                }
            }).show(getSupportFragmentManager());
        } else {
            ((HouseSettingPresenter) this.mPresenter).houseSetting(bannedEntity.userId, bannedEntity.isHouseManager() ? 2 : 1, i, bannedEntity);
        }
    }

    public /* synthetic */ void lambda$null$3$HouseSettingActivity(BannedEntity bannedEntity, int i, View view) {
        ((HouseSettingPresenter) this.mPresenter).houseSetting(bannedEntity.userId, bannedEntity.isHouseManager() ? 2 : 1, i, bannedEntity);
    }

    public /* synthetic */ void lambda$initListener$5$HouseSettingActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        SoftKeyboardUtils.hideSoftKeyboard(this.mActivity);
        this.mRecyclerViewSearch.setVisibility(8);
        MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
        this.keyword = menuEntity != null ? menuEntity.getMenuTitle() : "";
        ((HouseSettingPresenter) this.mPresenter).getSearchUsersList(this.mStateView, this.keyword, true);
    }

    public /* synthetic */ void lambda$initListener$6$HouseSettingActivity(View view) {
        SoftKeyboardUtils.hideSoftKeyboard(this.mActivity);
        onBackPressed();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        sendRequest(false, true);
    }

    @Override // com.slzhibo.library.p095ui.view.iview.IHouseSettingView
    public void onDataListSuccess(int i, List<BannedEntity> list, boolean z, boolean z2) {
        this.atomicIntegerTotalCount.set(i);
        setCurrentCount(i);
        if (z2) {
            this.mAdapter.setNewData(list);
        } else {
            this.mAdapter.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.slzhibo.library.p095ui.view.iview.IHouseSettingView
    public void onSearchDataListSuccess(List<BannedEntity> list) {
        if (list != null) {
            this.etSearch.setText("");
            this.mAdapter.setNewData(list);
        }
    }

    @Override // com.slzhibo.library.p095ui.view.iview.IHouseSettingView
    public void onHouseSettingSuccess(int i, BannedEntity bannedEntity) {
        bannedEntity.managerStatus = bannedEntity.isHouseManager() ? "0" : "1";
        this.mAdapter.setData(i, bannedEntity);
        showToast(bannedEntity.isHouseManager() ? R$string.fq_setting_house_manager_suc : R$string.fq_cancel_house_manager_suc);
        if (!this.isSearch && !bannedEntity.isHouseManager()) {
            this.mAdapter.remove(i);
            this.atomicIntegerTotalCount.decrementAndGet();
            setCurrentCount(this.atomicIntegerTotalCount.get());
        }
        if (this.isSearch) {
            EventBus.getDefault().post(new BannedEvent());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof BannedEvent) && !this.isSearch) {
            this.pageNum = 1;
            ((HouseSettingPresenter) this.mPresenter).getDataList(this.mStateView, false, this.keyword, this.pageNum, true, true);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private List<MenuEntity> getMenuList(String str) {
        ArrayList arrayList = new ArrayList();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.setMenuTitle(str);
        arrayList.add(menuEntity);
        return arrayList;
    }

    private void setCurrentCount(int i) {
        if (i > 200) {
            i = 200;
        }
        this.tvCurrentCount.setVisibility(i > 0 ? 0 : 4);
        this.tvCurrentCount.setText(getString(R$string.fq_my_live_current_house_personal, new Object[]{Integer.valueOf(i), 200}));
    }
}
