package com.tomatolive.library.p400ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.DefaultItemAnimator;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jakewharton.rxbinding2.p261b.C7867ax;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.model.BannedEntity;
import com.tomatolive.library.model.MenuEntity;
import com.tomatolive.library.model.event.BannedEvent;
import com.tomatolive.library.model.event.BaseEvent;
import com.tomatolive.library.p400ui.adapter.BannedAdapter;
import com.tomatolive.library.p400ui.adapter.BannedSearchAdapter;
import com.tomatolive.library.p400ui.presenter.BannedPresenter;
import com.tomatolive.library.p400ui.view.dialog.BottomDialogUtils;
import com.tomatolive.library.p400ui.view.dialog.confirm.MyLiveBannedDialog;
import com.tomatolive.library.p400ui.view.divider.RVDividerLinear;
import com.tomatolive.library.p400ui.view.emptyview.RecyclerIncomeEmptyView;
import com.tomatolive.library.p400ui.view.iview.IBannedView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.SoftKeyboardUtils;
import com.tomatolive.library.utils.UserInfoManager;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.C21094c;

/* renamed from: com.tomatolive.library.ui.activity.mylive.BannedSettingActivity */
/* loaded from: classes5.dex */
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

    @Override // com.tomatolive.library.base.BaseActivity
    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseActivity
    public BannedPresenter createPresenter() {
        return new BannedPresenter(this.mContext, this);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return C14375R.C14379layout.fq_activity_banned_setting;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected View injectStateView() {
        return findViewById(C14375R.C14378id.fl_content_view);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        int i = 0;
        this.isSearch = getIntent().getBooleanExtra(ConstantUtils.SEARCH_RESULT, false);
        setActivityRightIconTitle(getString(C14375R.string.fq_my_live_banned_setting), C14375R.C14377drawable.fq_ic_search_gray_dark, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$BannedSettingActivity$UoaXWNP6ta1WnvwJTQ8pPez9IK0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannedSettingActivity.this.lambda$initView$0$BannedSettingActivity(view);
            }
        });
        this.etSearch = (EditText) findViewById(C14375R.C14378id.et_search);
        this.tvCancel = (TextView) findViewById(C14375R.C14378id.tv_cancel);
        this.tvCurrentCount = (TextView) findViewById(C14375R.C14378id.tv_current_count);
        this.mRecyclerView = (RecyclerView) findViewById(C14375R.C14378id.recycler_view);
        this.mRecyclerViewSearch = (RecyclerView) findViewById(C14375R.C14378id.recycler_search);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(C14375R.C14378id.refreshLayout);
        this.mSmartRefreshLayout.mo33368b(!this.isSearch);
        this.etSearch.setHint(C14375R.string.fq_my_live_banned_search_hint);
        int i2 = 8;
        findViewById(C14375R.C14378id.tb_prepare_title_bar).setVisibility(this.isSearch ? 8 : 0);
        findViewById(C14375R.C14378id.ll_search_bg).setVisibility(this.isSearch ? 0 : 8);
        TextView textView = this.tvCurrentCount;
        if (!this.isSearch) {
            i2 = 0;
        }
        textView.setVisibility(i2);
        RecyclerView recyclerView = this.mRecyclerViewSearch;
        if (!this.isSearch) {
            i = 4;
        }
        recyclerView.setVisibility(i);
        findViewById(C14375R.C14378id.rl_content).setBackgroundColor(ContextCompat.getColor(this.mContext, this.isSearch ? C14375R.color.fq_colorWhite : 17170445));
        initAdapter();
        initSearchAdapter();
        if (this.isSearch) {
            this.mStateView.showContent();
        } else {
            ((BannedPresenter) this.mPresenter).getDataList(this.mStateView, this.isSearch, this.keyword, this.pageNum, true, false);
        }
    }

    public /* synthetic */ void lambda$initView$0$BannedSettingActivity(View view) {
        Intent intent = new Intent(this.mContext, BannedSettingActivity.class);
        intent.putExtra(ConstantUtils.SEARCH_RESULT, true);
        startActivity(intent);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, C14375R.color.fq_view_divider_color));
        this.mAdapter = new BannedAdapter(C14375R.C14379layout.fq_item_list_banned_setting);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 36));
    }

    private void initSearchAdapter() {
        this.mRecyclerViewSearch.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerViewSearch.addItemDecoration(new RVDividerLinear(this.mContext, C14375R.color.fq_view_divider_color));
        this.mSearchAdapter = new BannedSearchAdapter(C14375R.C14379layout.fq_item_list_search_setting);
        this.mRecyclerViewSearch.setAdapter(this.mSearchAdapter);
        this.mSearchAdapter.bindToRecyclerView(this.mRecyclerViewSearch);
    }

    private void sendRequest(boolean z, boolean z2) {
        ((BannedPresenter) this.mPresenter).getDataList(this.mStateView, this.isSearch, this.keyword, this.pageNum, z, z2);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$BannedSettingActivity$3ok-tmh2YlZTnhx_v9fGLxu4SBs
            @Override // com.tomatolive.library.p400ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                BannedSettingActivity.this.lambda$initListener$1$BannedSettingActivity();
            }
        });
        this.mSmartRefreshLayout.mo33376a(new AbstractC11539b() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$BannedSettingActivity$uLvDt3AaooXuLbL1HE4q6loS5mI
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                BannedSettingActivity.this.lambda$initListener$2$BannedSettingActivity(jVar);
            }
        });
        C7867ax.m43811c(this.etSearch).m15073u($$Lambda$8QCmybawXy4w_nJfFOzSfsTfM4c.INSTANCE).m15227d(300L, TimeUnit.MILLISECONDS).m15250c(C17730a.m17310a()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new AbstractC17742ag<String>() { // from class: com.tomatolive.library.ui.activity.mylive.BannedSettingActivity.1
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(@AbstractC17758e Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
            }

            public void onNext(@AbstractC17758e String str) {
                if (!TextUtils.isEmpty(str)) {
                    BannedSettingActivity.this.mRecyclerViewSearch.setVisibility(0);
                    BannedSettingActivity.this.mRecyclerView.setVisibility(4);
                    BannedSettingActivity.this.mSearchAdapter.setNewData(BannedSettingActivity.this.getMenuList(str));
                    return;
                }
                BannedSettingActivity.this.mRecyclerViewSearch.setVisibility(4);
                BannedSettingActivity.this.mRecyclerView.setVisibility(0);
            }
        });
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$BannedSettingActivity$2kHgKKNKr63jTMw99etgGbkW30M
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BannedSettingActivity.this.lambda$initListener$5$BannedSettingActivity(baseQuickAdapter, view, i);
            }
        });
        this.mSearchAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$BannedSettingActivity$hIv-DYzSZh9rjL0pzyMbn3FBBsc
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BannedSettingActivity.this.lambda$initListener$6$BannedSettingActivity(baseQuickAdapter, view, i);
            }
        });
        this.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$BannedSettingActivity$tOafUyp3Si6_1aiclyFV30ZRCZs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannedSettingActivity.this.lambda$initListener$7$BannedSettingActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$BannedSettingActivity() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$2$BannedSettingActivity(AbstractC11536j jVar) {
        this.pageNum++;
        sendRequest(false, false);
    }

    public /* synthetic */ void lambda$initListener$5$BannedSettingActivity(final BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        final BannedEntity bannedEntity = (BannedEntity) baseQuickAdapter.getItem(i);
        if (bannedEntity == null || view.getId() != C14375R.C14378id.tv_banned) {
            return;
        }
        if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), bannedEntity.userId)) {
            showToast(C14375R.string.fq_dont_setting_bannd_yourself);
        } else if (bannedEntity.isBanned()) {
            MyLiveBannedDialog.newInstance(bannedEntity.name, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$BannedSettingActivity$wt_eO_YQve4uTWI_jHda_Lt2u9s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BannedSettingActivity.this.lambda$null$3$BannedSettingActivity(bannedEntity, baseQuickAdapter, i, view2);
                }
            }).show(getSupportFragmentManager());
        } else {
            BottomDialogUtils.showBannedDialog(this.mContext, new BottomDialogUtils.LiveBottomBannedMenuListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$BannedSettingActivity$1wcq_v9QAs-x3DNu8QikBmvM-rk
                @Override // com.tomatolive.library.p400ui.view.dialog.BottomDialogUtils.LiveBottomBannedMenuListener
                public final void onLiveBottomBannedMenuListener(long j) {
                    BannedSettingActivity.this.lambda$null$4$BannedSettingActivity(bannedEntity, baseQuickAdapter, i, j);
                }
            });
        }
    }

    public /* synthetic */ void lambda$null$3$BannedSettingActivity(BannedEntity bannedEntity, BaseQuickAdapter baseQuickAdapter, int i, View view) {
        bannedEntity.banPostStatus = bannedEntity.isBanned() ? "0" : "1";
        baseQuickAdapter.setData(i, bannedEntity);
        ((BannedPresenter) this.mPresenter).bannedSetting(bannedEntity.userId, bannedEntity.isBanned() ? 1 : 2, bannedEntity.duration, i, bannedEntity);
    }

    public /* synthetic */ void lambda$null$4$BannedSettingActivity(BannedEntity bannedEntity, BaseQuickAdapter baseQuickAdapter, int i, long j) {
        bannedEntity.banPostStatus = bannedEntity.isBanned() ? "0" : "1";
        bannedEntity.duration = String.valueOf(j);
        baseQuickAdapter.setData(i, bannedEntity);
        ((BannedPresenter) this.mPresenter).bannedSetting(bannedEntity.userId, bannedEntity.isBanned() ? 1 : 2, String.valueOf(j), i, bannedEntity);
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

    @Override // com.tomatolive.library.base.BaseActivity
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        sendRequest(false, true);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IBannedView
    public void onDataListSuccess(int i, List<BannedEntity> list, boolean z, boolean z2) {
        this.tvCurrentCount.setVisibility(i > 0 ? 0 : 4);
        this.tvCurrentCount.setText(getString(C14375R.string.fq_my_live_current_banned_personal, new Object[]{Integer.valueOf(i)}));
        if (z2) {
            this.mAdapter.setNewData(list);
        } else {
            this.mAdapter.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IBannedView
    public void onSearchDataListSuccess(List<BannedEntity> list) {
        if (list != null) {
            this.etSearch.setText("");
            this.mAdapter.setNewData(list);
        }
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IBannedView
    public void onBannedSettingSuccess(int i, BannedEntity bannedEntity) {
        if (!this.isSearch && !bannedEntity.isBanned()) {
            this.mAdapter.remove(i);
            this.tvCurrentCount.setVisibility(this.mAdapter.getData().size() > 0 ? 0 : 4);
            this.tvCurrentCount.setText(getString(C14375R.string.fq_my_live_current_banned_personal, new Object[]{Integer.valueOf(this.mAdapter.getData().size())}));
        }
        if (this.isSearch) {
            C21094c.m2907a().m2886d(new BannedEvent());
        }
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof BannedEvent) && !this.isSearch) {
            this.pageNum = 1;
            ((BannedPresenter) this.mPresenter).getDataList(this.mStateView, false, this.keyword, this.pageNum, true, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<MenuEntity> getMenuList(String str) {
        ArrayList arrayList = new ArrayList();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.setMenuTitle(str);
        arrayList.add(menuEntity);
        return arrayList;
    }
}
