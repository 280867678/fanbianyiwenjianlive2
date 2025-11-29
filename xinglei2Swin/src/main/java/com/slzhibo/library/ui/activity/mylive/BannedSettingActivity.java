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
import com.slzhibo.library.ui.adapter.BannedAdapter;
import com.slzhibo.library.ui.adapter.BannedSearchAdapter;
import com.slzhibo.library.ui.presenter.BannedPresenter;
import com.slzhibo.library.ui.view.dialog.BottomDialogUtils;
import com.slzhibo.library.ui.view.dialog.confirm.MyLiveBannedDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IBannedView;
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
import org.greenrobot.eventbus.EventBus;

public class BannedSettingActivity extends BaseActivity<BannedPresenter> implements IBannedView {
    private EditText etSearch;
    private boolean isSearch = false;
    private String keyword = "";
    private BannedAdapter mAdapter;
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

    protected BannedPresenter createPresenter() {
        return new BannedPresenter(this.mContext, this);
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
        setActivityRightIconTitle(getString(R.string.fq_my_live_banned_setting), R.drawable.fq_ic_search_gray_dark, new -$$Lambda$BannedSettingActivity$dSl6iU8SXVmbwPIt284ZR3id5Tw());
        this.etSearch = (EditText) findViewById(R.id.et_search);
        this.tvCancel = (TextView) findViewById(R.id.tv_cancel);
        this.tvCurrentCount = (TextView) findViewById(R.id.tv_current_count);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mRecyclerViewSearch = (RecyclerView) findViewById(R.id.recycler_search);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.mSmartRefreshLayout.setEnableLoadMore(this.isSearch ^ 1);
        this.etSearch.setHint(R.string.fq_my_live_banned_search_hint);
        int i2 = 8;
        findViewById(R.id.tb_prepare_title_bar).setVisibility(this.isSearch ? 8 : 0);
        findViewById(R.id.ll_search_bg).setVisibility(this.isSearch ? 0 : 8);
        bundle = this.tvCurrentCount;
        if (!this.isSearch) {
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
            ((BannedPresenter) this.mPresenter).getDataList(this.mStateView, z, this.keyword, this.pageNum, true, false);
        }
    }

    public /* synthetic */ void lambda$initView$0$BannedSettingActivity(View view) {
        view = new Intent(this.mContext, BannedSettingActivity.class);
        view.putExtra(ConstantUtils.SEARCH_RESULT, true);
        startActivity(view);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        this.mAdapter = new BannedAdapter(R.layout.fq_item_list_banned_setting);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 36));
    }

    private void initSearchAdapter() {
        this.mRecyclerViewSearch.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerViewSearch.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        this.mSearchAdapter = new BannedSearchAdapter(R.layout.fq_item_list_search_setting);
        this.mRecyclerViewSearch.setAdapter(this.mSearchAdapter);
        this.mSearchAdapter.bindToRecyclerView(this.mRecyclerViewSearch);
    }

    private void sendRequest(boolean z, boolean z2) {
        ((BannedPresenter) this.mPresenter).getDataList(this.mStateView, this.isSearch, this.keyword, this.pageNum, z, z2);
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$BannedSettingActivity$dqlegpobeWJqUOjNZAIWws4YKVA());
        this.mSmartRefreshLayout.setOnLoadMoreListener(new -$$Lambda$BannedSettingActivity$PDfpjGLC9v9ao6GSX55nWaw8Z_4());
        RxTextView.textChanges(this.etSearch).map(-$$Lambda$o0pFIlsUNXLvEOX1QJRnwdVBJFE.INSTANCE).debounce(300, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<String>() {
            public void onComplete() {
            }

            public void onError(@NonNull Throwable th) {
            }

            public void onSubscribe(@NonNull Disposable disposable) {
            }

            public void onNext(@NonNull String str) {
                if (TextUtils.isEmpty(str)) {
                    BannedSettingActivity.this.mRecyclerViewSearch.setVisibility(4);
                    BannedSettingActivity.this.mRecyclerView.setVisibility(0);
                    return;
                }
                BannedSettingActivity.this.mRecyclerViewSearch.setVisibility(0);
                BannedSettingActivity.this.mRecyclerView.setVisibility(4);
                BannedSettingActivity.this.mSearchAdapter.setNewData(BannedSettingActivity.this.getMenuList(str));
            }
        });
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$BannedSettingActivity$fYQJoQmHDMt-j_A6YjnsiCIzQqs());
        this.mSearchAdapter.setOnItemClickListener(new -$$Lambda$BannedSettingActivity$cBwC4VsqTs9-FdA_Ew7c6d5OI48());
        this.tvCancel.setOnClickListener(new -$$Lambda$BannedSettingActivity$1VPxR57NRg60yIryHXagIvu0bfo());
    }

    public /* synthetic */ void lambda$initListener$1$BannedSettingActivity() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$2$BannedSettingActivity(RefreshLayout refreshLayout) {
        this.pageNum++;
        sendRequest(false, false);
    }

    public /* synthetic */ void lambda$initListener$5$BannedSettingActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        BannedEntity bannedEntity = (BannedEntity) baseQuickAdapter.getItem(i);
        if (bannedEntity != null && view.getId() == R.id.tv_banned) {
            if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), bannedEntity.userId) != null) {
                showToast(R.string.fq_dont_setting_bannd_yourself);
            } else if (bannedEntity.isBanned() != null) {
                MyLiveBannedDialog.newInstance(bannedEntity.name, new -$$Lambda$BannedSettingActivity$0TzMxlyzQcd4py1AxZoEEjzUV_0(this, bannedEntity, baseQuickAdapter, i)).show(getSupportFragmentManager());
            } else {
                BottomDialogUtils.showBannedDialog(this.mContext, new -$$Lambda$BannedSettingActivity$xaZDEbb5pBKGeWmSBoYJF9CG8LQ(this, bannedEntity, baseQuickAdapter, i));
            }
        }
    }

    public /* synthetic */ void lambda$null$3$BannedSettingActivity(BannedEntity bannedEntity, BaseQuickAdapter baseQuickAdapter, int i, View view) {
        bannedEntity.banPostStatus = bannedEntity.isBanned() != null ? "0" : "1";
        baseQuickAdapter.setData(i, bannedEntity);
        ((BannedPresenter) this.mPresenter).bannedSetting(bannedEntity.userId, bannedEntity.isBanned() != null ? 1 : 2, bannedEntity.duration, i, bannedEntity);
    }

    public /* synthetic */ void lambda$null$4$BannedSettingActivity(BannedEntity bannedEntity, BaseQuickAdapter baseQuickAdapter, int i, long j) {
        bannedEntity.banPostStatus = bannedEntity.isBanned() ? "0" : "1";
        bannedEntity.duration = String.valueOf(j);
        baseQuickAdapter.setData(i, bannedEntity);
        ((BannedPresenter) this.mPresenter).bannedSetting(bannedEntity.userId, bannedEntity.isBanned() != null ? 1 : 2, String.valueOf(j), i, bannedEntity);
    }

    public /* synthetic */ void lambda$initListener$6$BannedSettingActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        SoftKeyboardUtils.hideSoftKeyboard(this.mActivity);
        this.mRecyclerViewSearch.setVisibility(8);
        MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
        if (menuEntity != null) {
            this.keyword = menuEntity.getMenuTitle();
            ((BannedPresenter) this.mPresenter).getSearchUsersList(this.mStateView, menuEntity.getMenuTitle(), true);
        }
    }

    public /* synthetic */ void lambda$initListener$7$BannedSettingActivity(View view) {
        SoftKeyboardUtils.hideSoftKeyboard(this.mActivity);
        onBackPressed();
    }

    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        sendRequest(false, true);
    }

    public void onDataListSuccess(int i, List<BannedEntity> list, boolean z, boolean z2) {
        this.tvCurrentCount.setVisibility(i > 0 ? 0 : 4);
        this.tvCurrentCount.setText(getString(R.string.fq_my_live_current_banned_personal, new Object[]{Integer.valueOf(i)}));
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

    public void onBannedSettingSuccess(int i, BannedEntity bannedEntity) {
        if (!this.isSearch && bannedEntity.isBanned() == null) {
            this.mAdapter.remove(i);
            this.tvCurrentCount.setVisibility(this.mAdapter.getData().size() > null ? null : 4);
            this.tvCurrentCount.setText(getString(R.string.fq_my_live_current_banned_personal, new Object[]{Integer.valueOf(this.mAdapter.getData().size())}));
        }
        if (this.isSearch != 0) {
            EventBus.getDefault().post(new BannedEvent());
        }
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof BannedEvent) != null && this.isSearch == null) {
            this.pageNum = 1;
            ((BannedPresenter) this.mPresenter).getDataList(this.mStateView, false, this.keyword, this.pageNum, true, true);
        }
    }

    private List<MenuEntity> getMenuList(String str) {
        List<MenuEntity> arrayList = new ArrayList();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.setMenuTitle(str);
        arrayList.add(menuEntity);
        return arrayList;
    }
}
