package com.seven.movie.user.mvp.p113ui.activity;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.widget.PromotionLevelPanelView;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.EveryDayTaskAdapter;
import com.seven.movie.user.mvp.adapter.FunctionAdapter;
import com.seven.movie.user.mvp.contract.PromotionShareContract;
import com.seven.movie.user.mvp.model.entity.rep.EveryDayTaskp;
import com.seven.movie.user.mvp.model.entity.rep.FunctionInfop;
import com.seven.movie.user.mvp.presenter.MypromotionPresenter;
import com.seven.movie.user.mvp.presenter.PromotionSharePresenter;
import com.seven.movie.user.mvp.presenter.ShareAccessPrivilegePresenter;
import com.seven.movie.user.p112di.component.DaggerPromotionShareComponent;
import com.seven.movie.user.p112di.module.PromotionShareModule;
import java.util.List;

@Route(path = RouterHub.USER_PROMOTION_SHARE)
/* renamed from: com.seven.movie.user.mvp.ui.activity.PromotionShareActivity */
/* loaded from: classes6.dex */
public class PromotionShareActivity extends HLWBaseActivity<PromotionSharePresenter> implements PromotionShareContract.View {
    @BindView(2131427776)
    TextView ivCopyLink;
    @BindView(2131427853)
    TextView ivScanCode;
    @BindView(2131428050)
    LinearLayout llUserDayTask;
    @BindView(2131428070)
    LinearLayout llUserTask;
    private RecyclerView.LayoutManager mEveryDayManager;
    private EveryDayTaskAdapter mEveryDayTaskAdapter;
    private FunctionAdapter mFunctionAdapter;
    private RecyclerView.LayoutManager mFunctionManager;
    private SessionUser mSessionUser;
    @BindView(2131428882)
    TextView mTvWatchMax;
    @BindView(2131428223)
    PromotionLevelPanelView pvUserView;
    @BindView(2131428346)
    RecyclerView rvUserFunction;
    @BindView(2131428349)
    RecyclerView rvUserTask;
    @BindView(2131428363)
    StatusBar sbUserTitle;
    @BindView(2131428442)
    NestedScrollView svUserPromotion;
    @BindView(2131428858)
    TextView tvUserTipsPerson;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerPromotionShareComponent.builder().appComponent(appComponent).promotionShareModule(new PromotionShareModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_promotion_share;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.svUserPromotion.setNestedScrollingEnabled(false);
        initTitle();
        initData();
        initRecyclerView();
        initRequest();
    }

    public void initTitle() {
        this.sbUserTitle.setImmersive(this);
        this.sbUserTitle.setRightOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$PromotionShareActivity$rQ3RmbmvyyUOH-7MV-eujomPG6o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromotionShareActivity.this.lambda$initTitle$0$PromotionShareActivity(view);
            }
        });
        this.sbUserTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$PromotionShareActivity$wgGJ74BrxPK5cxIknLjqNyySnHY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromotionShareActivity.this.lambda$initTitle$1$PromotionShareActivity(view);
            }
        });
        this.sbUserTitle.setWhiteToBlackImmersive(this);
        this.sbUserTitle.setTitleColor(C5753R.C5756color.black);
        this.sbUserTitle.setRightTextColor(C5753R.C5756color.black);
    }

    public /* synthetic */ void lambda$initTitle$0$PromotionShareActivity(View view) {
        MypromotionPresenter.startActivity(this);
    }

    public /* synthetic */ void lambda$initTitle$1$PromotionShareActivity(View view) {
        onBackPressed();
    }

    public void initRequest() {
        ((PromotionSharePresenter) this.mPresenter).getUserInfo();
        ((PromotionSharePresenter) this.mPresenter).getEveryDayTaskInfo();
    }

    public void initRecyclerView() {
        this.mEveryDayManager = new LinearLayoutManager(this);
        this.mFunctionManager = new LinearLayoutManager(this);
        ((LinearLayoutManager) this.mEveryDayManager).setSmoothScrollbarEnabled(true);
        ((LinearLayoutManager) this.mFunctionManager).setSmoothScrollbarEnabled(true);
        this.mFunctionAdapter = new FunctionAdapter(C5753R.C5760layout.item_function);
        this.mEveryDayTaskAdapter = new EveryDayTaskAdapter(C5753R.C5760layout.item_everyday_task);
        this.rvUserTask.setLayoutManager(this.mEveryDayManager);
        this.rvUserTask.setHasFixedSize(true);
        this.rvUserTask.setNestedScrollingEnabled(false);
        this.rvUserTask.setAdapter(this.mEveryDayTaskAdapter);
        this.rvUserFunction.setLayoutManager(this.mFunctionManager);
        this.rvUserFunction.setHasFixedSize(true);
        this.rvUserFunction.setNestedScrollingEnabled(false);
        this.rvUserFunction.setAdapter(this.mFunctionAdapter);
    }

    public void initData() {
        setPromotionUI();
        this.pvUserView.setCreditValueWithAnim(0, 0);
        this.ivScanCode.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.PromotionShareActivity.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ShareAccessPrivilegePresenter.startActivity(PromotionShareActivity.this);
            }
        });
        this.ivCopyLink.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.PromotionShareActivity.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PromotionShareActivity.this.showLocationShare();
            }
        });
    }

    public void setPromotionUI() {
        this.mSessionUser = SessionManager.getDefault().getSessionUser();
        this.mTvWatchMax.setVisibility(ChannelInfoMgr.getChannelInfo().getInvitationWatchMax() != 0 ? 0 : 8);
        this.mTvWatchMax.setText(String.format(getResources().getString(C5753R.string.invitation_watch_max), Integer.valueOf(ChannelInfoMgr.getChannelInfo().getInvitationWatchMax())));
        if (this.mSessionUser.isTopLevel()) {
            this.tvUserTipsPerson.setText(ArmsUtils.getString(this, C5753R.string.promotion_level_max));
            return;
        }
        SpannableString spannableString = new SpannableString(String.format(getResources().getString(C5753R.string.user_distance_next_level), this.mSessionUser.getShowTitleName(), Integer.valueOf(this.mSessionUser.getInvitationNextLevelLeft())));
        spannableString.setSpan(new AbsoluteSizeSpan(16, true), 14, Integer.toString(this.mSessionUser.getInvitationNextLevelLeft()).length() + 14, 18);
        this.tvUserTipsPerson.setText(spannableString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLocationShare() {
        ((PromotionSharePresenter) this.mPresenter).queryShareAddr(HLWurlUtils.getWebSiteUrl());
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionShareContract.View
    public void shareUrl(String str) {
        CopyUtils.copyText(this, ShareUtils.getShareContent(str), "复制成功，您可以发给好友了");
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionShareContract.View
    public void setData(List<FunctionInfop> list) {
        this.mFunctionAdapter.setNewData(list);
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionShareContract.View
    public void refreshData() {
        setPromotionUI();
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionShareContract.View
    public void setPercent(int i, int i2) {
        this.pvUserView.setCreditValueWithAnim(i, i2);
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionShareContract.View
    public void setTaskData(List<EveryDayTaskp> list) {
        if (list == null || list.size() <= 0) {
            this.llUserTask.setVisibility(8);
            return;
        }
        this.llUserTask.setVisibility(0);
        this.mEveryDayTaskAdapter.setNewData(list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ButterKnife.bind(this);
    }
}
