package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.event.BannedEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.ui.adapter.BannedSearchAdapter;
import com.slzhibo.library.ui.adapter.HouseAdapter;
import com.slzhibo.library.ui.presenter.HouseSettingPresenter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IHouseSettingView;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SoftKeyboardUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.EventBus;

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

    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    public void onResultError(int i) {
    }

    protected HouseSettingPresenter createPresenter() {
        return new HouseSettingPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_banned_setting;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        int i = 0;
        this.isSearch = getIntent().getBooleanExtra(ConstantUtils.SEARCH_RESULT, false);
        setActivityRightIconTitle(getString(R.string.fq_my_live_house_setting), R.drawable.fq_ic_search_gray_dark, new -$$Lambda$HouseSettingActivity$k-3XiMELIR2q9XiI-gTCzT6enV4());
        this.etSearch = (EditText) findViewById(R.id.et_search);
        this.tvCancel = (TextView) findViewById(R.id.tv_cancel);
        this.tvCurrentCount = (TextView) findViewById(R.id.tv_current_count);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mRecyclerViewSearch = (RecyclerView) findViewById(R.id.recycler_search);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.mSmartRefreshLayout.setEnableLoadMore(this.isSearch ^ 1);
        this.etSearch.setHint(R.string.fq_my_live_house_manager_search_hint);
        int i2 = 8;
        findViewById(R.id.tb_prepare_title_bar).setVisibility(this.isSearch ? 8 : 0);
        this.tvCurrentCount.setVisibility(this.isSearch ? 8 : 0);
        bundle = findViewById(R.id.ll_search_bg);
        if (this.isSearch) {
            i2 = 0;
        }
        bundle.setVisibility(i2);
        bundle = this.mRecyclerViewSearch;
        if (!this.isSearch) {
            i = 4;
        }
        bundle.setVisibility(i);
        findViewById(R.id.rl_content).setBackgroundColor(ContextCompat.getColor(this.mContext, this.isSearch ? R.color.fq_colorWhite : 17170445));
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
        view = new Intent(this.mContext, HouseSettingActivity.class);
        view.putExtra(ConstantUtils.SEARCH_RESULT, true);
        startActivity(view);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        this.mAdapter = new HouseAdapter(R.layout.fq_item_list_house_setting, this.isSearch);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 35));
    }

    private void initSearchAdapter() {
        this.mRecyclerViewSearch.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerViewSearch.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        this.mSearchAdapter = new BannedSearchAdapter(R.layout.fq_item_list_search_setting);
        this.mRecyclerViewSearch.setAdapter(this.mSearchAdapter);
        this.mSearchAdapter.bindToRecyclerView(this.mRecyclerViewSearch);
    }

    private void sendRequest(boolean z, boolean z2) {
        ((HouseSettingPresenter) this.mPresenter).getDataList(this.mStateView, this.isSearch, this.keyword, this.pageNum, z, z2);
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$HouseSettingActivity$UuguQ0VghA2BpRuWpya0R25AiEE());
        this.mSmartRefreshLayout.setOnLoadMoreListener(new -$$Lambda$HouseSettingActivity$S6E154nGCehutdWmtYvcvsjnN4Y());
        RxTextView.textChanges(this.etSearch).map(-$$Lambda$o0pFIlsUNXLvEOX1QJRnwdVBJFE.INSTANCE).debounce(300, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<String>() {
            public void onComplete() {
            }

            public void onError(@NonNull Throwable th) {
            }

            public void onSubscribe(@NonNull Disposable disposable) {
            }

            public void onNext(@NonNull String str) {
                if (TextUtils.isEmpty(str)) {
                    HouseSettingActivity.this.mRecyclerViewSearch.setVisibility(4);
                    HouseSettingActivity.this.mRecyclerView.setVisibility(0);
                    return;
                }
                HouseSettingActivity.this.mRecyclerViewSearch.setVisibility(0);
                HouseSettingActivity.this.mRecyclerView.setVisibility(4);
                HouseSettingActivity.this.mSearchAdapter.setNewData(HouseSettingActivity.this.getMenuList(str));
            }
        });
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$HouseSettingActivity$m3l2QRCGpRE-C0oWQg7xhAQLgy4());
        this.mSearchAdapter.setOnItemClickListener(new -$$Lambda$HouseSettingActivity$I_Uz_L_oa7VBJzEHKMp75ApIxHU());
        this.tvCancel.setOnClickListener(new -$$Lambda$HouseSettingActivity$fmQnaSPAeoRbnAU0jmvZShhC-98());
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
        if (bannedEntity != null && view.getId() == R.id.tv_banned) {
            if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), bannedEntity.userId) != null) {
                showToast(R.string.fq_dont_setting_house_manager_yourself);
            } else if (bannedEntity.isHouseManager() != null) {
                SureCancelDialog.newInstance(getString(R.string.fq_sure_cancel_house_manager), new -$$Lambda$HouseSettingActivity$9yB6y67wz7SjTvKxy-WLxIq0yCg(this, bannedEntity, i)).show(getSupportFragmentManager());
            } else {
                ((HouseSettingPresenter) this.mPresenter).houseSetting(bannedEntity.userId, bannedEntity.isHouseManager() ? 2 : 1, i, bannedEntity);
            }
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

    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        sendRequest(false, true);
    }

    public void onDataListSuccess(int i, List<BannedEntity> list, boolean z, boolean z2) {
        this.atomicIntegerTotalCount.set(i);
        setCurrentCount(i);
        if (z2) {
            this.mAdapter.setNewData(list);
        } else {
            this.mAdapter.addData(list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onSearchDataListSuccess(List<BannedEntity> list) {
        if (list != null) {
            this.etSearch.setText("");
            this.mAdapter.setNewData(list);
        }
    }

    public void onHouseSettingSuccess(int i, BannedEntity bannedEntity) {
        bannedEntity.managerStatus = bannedEntity.isHouseManager() ? "0" : "1";
        this.mAdapter.setData(i, bannedEntity);
        showToast(bannedEntity.isHouseManager() ? R.string.fq_setting_house_manager_suc : R.string.fq_cancel_house_manager_suc);
        if (!this.isSearch && bannedEntity.isHouseManager() == null) {
            this.mAdapter.remove(i);
            this.atomicIntegerTotalCount.decrementAndGet();
            setCurrentCount(this.atomicIntegerTotalCount.get());
        }
        if (this.isSearch != 0) {
            EventBus.getDefault().post(new BannedEvent());
        }
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof BannedEvent) != null && this.isSearch == null) {
            this.pageNum = 1;
            ((HouseSettingPresenter) this.mPresenter).getDataList(this.mStateView, false, this.keyword, this.pageNum, true, true);
        }
    }

    private List<MenuEntity> getMenuList(String str) {
        List<MenuEntity> arrayList = new ArrayList();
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
        this.tvCurrentCount.setText(getString(R.string.fq_my_live_current_house_personal, new Object[]{Integer.valueOf(i), Integer.valueOf(200)}));
    }
}
