package com.slzhibo.library.ui.activity.home;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LiveTopAttentionEvent;
import com.slzhibo.library.ui.adapter.RankingAdapter;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.presenter.RankingPresenter;
import com.slzhibo.library.ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.RankingAllDialog;
import com.slzhibo.library.ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.ui.view.headview.RankingHeadView;
import com.slzhibo.library.ui.view.iview.IRankingView;
import com.slzhibo.library.ui.view.widget.LoadingView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

public class RankingActivity extends BaseActivity<RankingPresenter> implements IRankingView {
    private static final int DAY_TOP_VALUE = 1;
    private static final int MONTH_TOP_VALUE = 2;
    private static final int WEEK_TOP_VALUE = 3;
    private final int CHARM_DAY_KEY = 11;
    private final int CHARM_MONTH_KEY = 12;
    private final int CHARM_WEEK_KEY = 13;
    private final int STRENGTH_DAY_KEY = 21;
    private final int STRENGTH_MONTH_KEY = 22;
    private final int STRENGTH_WEEK_KEY = 23;
    private int dayTagValue = 1;
    private LoadingView ivLoadingView;
    private SparseArray<List<AnchorEntity>> listMap = new SparseArray();
    private LinearLayout llContentBg;
    private LinearLayout llEmptyView;
    private RankingAdapter mAdapter;
    private RankingHeadView mHeadView;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private RelativeLayout rlBottomTopBg;
    private int topTagValue = 4;
    private TextView tvCharmTop;
    private TextView tvDayTop;
    private TextView tvMonthTop;
    private TextView tvStrengthTop;
    private TextView tvWeekTop;

    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    protected RankingPresenter createPresenter() {
        return new RankingPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_ranking;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_home_top);
        this.tvDayTop = (TextView) findViewById(R.id.tv_day_top);
        this.tvMonthTop = (TextView) findViewById(R.id.tv_month_top);
        this.tvWeekTop = (TextView) findViewById(R.id.tv_all_top);
        this.tvCharmTop = (TextView) findViewById(R.id.tv_charm_top);
        this.tvStrengthTop = (TextView) findViewById(R.id.tv_strength_top);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.llEmptyView = (LinearLayout) findViewById(R.id.ll_empty_view);
        this.ivLoadingView = (LoadingView) findViewById(R.id.iv_loading);
        this.llContentBg = (LinearLayout) findViewById(R.id.ll_content_bg);
        TextView textView = (TextView) findViewById(R.id.tv_bottom_top);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.rlBottomTopBg = (RelativeLayout) findViewById(R.id.rl_bottom_top_bg);
        textView.getPaint().setFlags(8);
        textView.getPaint().setAntiAlias(true);
        initAdapter();
        setTextViewDrawable(4);
        ((RankingPresenter) this.mPresenter).getRankConfig(this.ivLoadingView, this.llContentBg);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mHeadView = new RankingHeadView(this.mContext);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new RankingAdapter(R.layout.fq_item_list_live_top_new, 4);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.mHeadView);
    }

    public void initListener() {
        super.initListener();
        this.tvCharmTop.setOnClickListener(new -$$Lambda$RankingActivity$hFX0_580KvAmybdfkcFfJ0tp7Iw());
        this.tvStrengthTop.setOnClickListener(new -$$Lambda$RankingActivity$eKwcJK0ozRqlMaE6tsp9WDR-3sI());
        this.tvDayTop.setOnClickListener(new -$$Lambda$RankingActivity$u6cz91acwb9QBla5Pe76NTTsrzY());
        this.tvMonthTop.setOnClickListener(new -$$Lambda$RankingActivity$M4amQYJZ7FFYZAkKA-e65nrfyTE());
        this.tvWeekTop.setOnClickListener(new -$$Lambda$RankingActivity$-AWwSebMsfjHzef8yv9qXsUg8wo());
        this.mSmartRefreshLayout.setOnRefreshListener(new -$$Lambda$RankingActivity$SFXlsLSrwDhe-AYb2ti783IcLn0());
        this.mStateView.setOnRetryClickListener(new -$$Lambda$RankingActivity$sG4B0_-FhH10voSQBGmqV4ndQsU());
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$RankingActivity$oV0IOCnk7VNcZYk7NyP88Uy3lXU());
        this.mAdapter.setOnItemClickListener(new -$$Lambda$RankingActivity$0pQU7zgtaW8UwbR6GGE-PH4FHD4());
        this.mHeadView.setOnUserCardCallback(new SimpleUserCardCallback() {
            public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    if (RankingActivity.this.topTagValue == 5) {
                        RankingActivity.this.showUserCard(anchorEntity);
                    } else {
                        RankingActivity.this.toLiveActivity(anchorEntity);
                    }
                }
            }

            public void onAttentionAnchorListener(View view, AnchorEntity anchorEntity) {
                if (AppUtils.isAttentionUser(RankingActivity.this.mContext, anchorEntity.userId) && RankingActivity.this.topTagValue != 5) {
                    RankingActivity.this.attentionAnchor(anchorEntity, view);
                }
            }
        });
        findViewById(R.id.tv_bottom_top).setOnClickListener(new -$$Lambda$RankingActivity$lt8CfPP_UlBzFkaxRNuGJN2yHqs());
    }

    public /* synthetic */ void lambda$initListener$0$RankingActivity(View view) {
        setTextViewDrawable(4);
        this.mAdapter.setType(4);
        sendRequest(true, false);
    }

    public /* synthetic */ void lambda$initListener$1$RankingActivity(View view) {
        setTextViewDrawable(5);
        this.mAdapter.setType(5);
        sendRequest(true, false);
    }

    public /* synthetic */ void lambda$initListener$2$RankingActivity(View view) {
        hideTopTagView(1, true, false);
    }

    public /* synthetic */ void lambda$initListener$3$RankingActivity(View view) {
        hideTopTagView(2, true, false);
    }

    public /* synthetic */ void lambda$initListener$4$RankingActivity(View view) {
        hideTopTagView(3, true, false);
    }

    public /* synthetic */ void lambda$initListener$5$RankingActivity(RefreshLayout refreshLayout) {
        removeData();
        sendRequest(false, false);
        this.mSmartRefreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$6$RankingActivity() {
        this.listMap.clear();
        sendRequest(true, false);
    }

    public /* synthetic */ void lambda$initListener$7$RankingActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == R.id.tv_attention) {
            AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
            if (anchorEntity == null) {
                return;
            }
            if (AppUtils.isAttentionUser(this.mContext, anchorEntity.userId) != 0) {
                attentionAnchor(anchorEntity, view);
            }
        }
    }

    public /* synthetic */ void lambda$initListener$8$RankingActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (this.topTagValue == 5) {
            showUserCard(anchorEntity);
        } else if (anchorEntity != null) {
            toLiveActivity(anchorEntity);
        }
    }

    public /* synthetic */ void lambda$initListener$9$RankingActivity(View view) {
        RankingAllDialog.newInstance(this.topTagValue, new SimpleUserCardCallback() {
            public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    if (RankingActivity.this.topTagValue == 5) {
                        RankingActivity.this.showUserCard(anchorEntity);
                    } else {
                        RankingActivity.this.toLiveActivity(anchorEntity);
                    }
                }
            }

            public void onAttentionAnchorListener(View view, AnchorEntity anchorEntity) {
                if (AppUtils.isAttentionUser(RankingActivity.this.mContext, anchorEntity.userId) && RankingActivity.this.topTagValue != 5) {
                    RankingActivity.this.attentionAnchor(anchorEntity, view);
                }
            }
        }).show(getSupportFragmentManager());
    }

    private void hideTopTagView(int i, boolean z, boolean z2) {
        this.dayTagValue = i;
        boolean z3 = false;
        this.tvDayTop.setSelected(i == 1);
        this.tvMonthTop.setSelected(i == 2);
        TextView textView = this.tvWeekTop;
        if (i == 3) {
            z3 = true;
        }
        textView.setSelected(z3);
        setTagTextViewDrawable(i);
        sendRequest(z, z2);
    }

    private void setTagTextViewDrawable(int i) {
        Drawable drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_shape_top_tag_red_divider);
        this.tvDayTop.setCompoundDrawablesWithIntrinsicBounds(null, null, null, i == 1 ? drawable : null);
        this.tvMonthTop.setCompoundDrawablesWithIntrinsicBounds(null, null, null, i == 2 ? drawable : null);
        TextView textView = this.tvWeekTop;
        if (i != 3) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(null, null, null, drawable);
    }

    private void sendRequest(boolean z, boolean z2) {
        boolean z3 = z && !z2;
        if (this.topTagValue) {
            z = getCharmDataList(this.dayTagValue);
            if (z) {
                initDataList(z);
                return;
            }
            z = this.mPresenter;
            if (z) {
                ((RankingPresenter) z).getCharmTopList(this.mStateView, getDateType(), this.dayTagValue, z3, z2);
            }
        } else {
            z = getStrengthDataList(this.dayTagValue);
            if (z) {
                initDataList(z);
                return;
            }
            z = this.mPresenter;
            if (z) {
                ((RankingPresenter) z).getStrengthTopList(this.mStateView, getDateType(), this.dayTagValue, z3, z2);
            }
        }
    }

    private void setTextViewDrawable(int i) {
        this.topTagValue = i;
        boolean z = true;
        this.tvCharmTop.setSelected(i == 4);
        TextView textView = this.tvStrengthTop;
        if (i != 5) {
            z = false;
        }
        textView.setSelected(z);
    }

    private String getDateType() {
        int i = this.dayTagValue;
        String str = "day";
        if (i == 1) {
            return str;
        }
        if (i != 2) {
            return i != 3 ? str : "week";
        } else {
            return "month";
        }
    }

    public void onResultError(int i) {
        showContentView();
    }

    public void onCharmTopListSuccess(List<AnchorEntity> list, int i, boolean z) {
        if (z) {
            showContentView();
        }
        if (list != null) {
            putCharmDataList(list, i);
            initDataList(list);
        }
    }

    public void onStrengthTopListSuccess(List<AnchorEntity> list, int i, boolean z) {
        if (z) {
            showContentView();
        }
        if (list != null) {
            putStrengthDataList(list, i);
            initDataList(list);
        }
    }

    public void onAttentionSuccess() {
        EventBus.getDefault().postSticky(new AttentionEvent());
    }

    public void onRankConfigSuccess(List<String> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                for (String str : list) {
                    int i = -1;
                    switch (str.hashCode()) {
                        case 96673:
                            if (str.equals("all")) {
                                i = 3;
                                break;
                            }
                            break;
                        case 99228:
                            if (str.equals("day")) {
                                i = 0;
                                break;
                            }
                            break;
                        case 3645428:
                            if (str.equals("week")) {
                                i = 1;
                                break;
                            }
                            break;
                        case 104080000:
                            if (str.equals("month")) {
                                i = 2;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (i == 0) {
                        this.tvDayTop.setVisibility(0);
                    } else if (i == 1) {
                        this.tvWeekTop.setVisibility(0);
                    } else if (i == 2) {
                        this.tvMonthTop.setVisibility(0);
                    } else if (i == 3) {
                        this.rlBottomTopBg.setVisibility(0);
                    }
                }
                hideTopTagView(formatTopValue(list), false, true);
                return;
            }
        }
        this.tvDayTop.setVisibility(0);
        this.tvWeekTop.setVisibility(0);
        this.tvMonthTop.setVisibility(0);
        hideTopTagView(1, false, true);
    }

    public void onRankConfigFail() {
        this.tvDayTop.setVisibility(0);
        this.tvWeekTop.setVisibility(0);
        this.tvMonthTop.setVisibility(0);
        hideTopTagView(1, false, true);
    }

    private int formatTopValue(List<String> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                int i = 0;
                String str = (String) list.get(0);
                int hashCode = str.hashCode();
                if (hashCode != 99228) {
                    if (hashCode != 3645428) {
                        if (hashCode == 104080000) {
                            if (str.equals("month") != null) {
                                i = 2;
                                if (i != 0) {
                                    if (i == 1) {
                                        return 3;
                                    }
                                    if (i == 2) {
                                        return 1;
                                    }
                                    return 2;
                                }
                            }
                        }
                    } else if (str.equals("week") != null) {
                        i = 1;
                        if (i != 0) {
                            if (i == 1) {
                                return 3;
                            }
                            if (i == 2) {
                                return 2;
                            }
                            return 1;
                        }
                    }
                } else if (str.equals("day") != null) {
                    if (i != 0) {
                        if (i == 1) {
                            return 3;
                        }
                        if (i == 2) {
                            return 1;
                        }
                        return 2;
                    }
                }
                i = -1;
                if (i != 0) {
                    if (i == 1) {
                        return 3;
                    }
                    if (i == 2) {
                        return 2;
                    }
                    return 1;
                }
            }
        }
        return 1;
    }

    private void initDataList(List<AnchorEntity> list) {
        if (list != null) {
            this.mHeadView.initData(list, this.topTagValue);
            if (list.size() >= 1) {
                this.mAdapter.setNewData(list.subList(1, list.size()));
            }
            int i = 0;
            this.llEmptyView.setVisibility(list.size() == 0 ? 0 : 4);
            ViewGroup viewGroup = this.mRecyclerView;
            if (list.size() == null) {
                i = 4;
            }
            viewGroup.setVisibility(i);
        }
    }

    private void putCharmDataList(List<AnchorEntity> list, int i) {
        if (i == 1) {
            this.listMap.put(11, list);
        } else if (i == 2) {
            this.listMap.put(12, list);
        } else if (i == 3) {
            this.listMap.put(13, list);
        }
    }

    private void putStrengthDataList(List<AnchorEntity> list, int i) {
        if (i == 1) {
            this.listMap.put(21, list);
        } else if (i == 2) {
            this.listMap.put(22, list);
        } else if (i == 3) {
            this.listMap.put(23, list);
        }
    }

    private List<AnchorEntity> getCharmDataList(int i) {
        if (i == 1) {
            return (List) this.listMap.get(11);
        }
        if (i == 2) {
            return (List) this.listMap.get(12);
        }
        if (i != 3) {
            return new ArrayList();
        }
        return (List) this.listMap.get(13);
    }

    private List<AnchorEntity> getStrengthDataList(int i) {
        if (i == 1) {
            return (List) this.listMap.get(21);
        }
        if (i == 2) {
            return (List) this.listMap.get(22);
        }
        if (i != 3) {
            return new ArrayList();
        }
        return (List) this.listMap.get(23);
    }

    private void removeData() {
        int i;
        if (this.topTagValue == 4) {
            i = this.dayTagValue;
            if (i == 1) {
                this.listMap.remove(11);
            } else if (i == 2) {
                this.listMap.remove(12);
            } else if (i == 3) {
                this.listMap.remove(13);
            } else {
                return;
            }
        }
        i = this.dayTagValue;
        if (i == 1) {
            this.listMap.remove(21);
        } else if (i == 2) {
            this.listMap.remove(22);
        } else if (i == 3) {
            this.listMap.remove(23);
        }
    }

    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if ((baseEvent instanceof LiveTopAttentionEvent) != null) {
            removeData();
            sendRequest(false, false);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        SparseArray sparseArray = this.listMap;
        if (sparseArray != null) {
            sparseArray.clear();
            this.listMap = null;
        }
    }

    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        removeData();
        sendRequest(false, false);
    }

    private void showContentView() {
        this.ivLoadingView.setVisibility(4);
        this.llContentBg.setVisibility(0);
        this.ivLoadingView.stopLoading();
    }

    private void attentionAnchor(AnchorEntity anchorEntity, View view) {
        boolean isAttentionAnchor = AppUtils.isAttentionAnchor(anchorEntity.userId) ^ 1;
        showToast(isAttentionAnchor ? R.string.fq_text_attention_success : R.string.fq_text_attention_cancel_success);
        view.setSelected(isAttentionAnchor);
        DBUtils.attentionAnchor(anchorEntity.userId, isAttentionAnchor);
        ((RankingPresenter) this.mPresenter).attentionAnchor(anchorEntity.userId, isAttentionAnchor);
        LogEventUtils.uploadFollow(anchorEntity.openId, anchorEntity.appId, getString(R.string.fq_home_hot), anchorEntity.expGrade, anchorEntity.name, getString(R.string.fq_live_enter_source_ranking), isAttentionAnchor, anchorEntity.liveId);
    }

    private void showUserCard(AnchorEntity anchorEntity) {
        if (anchorEntity.isRankHideBoolean() && !TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
            NobilityOpenTipsDialog.newInstance(13, new -$$Lambda$RankingActivity$wcUnQA1PA0VVdMzo4IhqF8ZwTWU()).show(getSupportFragmentManager());
        } else if (AppUtils.isNobilityUser(anchorEntity.nobilityType)) {
            UserNobilityAvatarDialog.newInstance(anchorEntity, 2, false, false, false, new SimpleUserCardCallback() {
                public void onClickNobilityListener(View view) {
                    AppUtils.toNobilityOpenActivity(RankingActivity.this.mContext, null);
                }

                public void onUserAchieveListener(UserEntity userEntity, String str) {
                    super.onUserAchieveListener(userEntity, str);
                    UserAchieveDialog.newInstance(userEntity, str).show(RankingActivity.this.getSupportFragmentManager());
                }
            }).show(getSupportFragmentManager());
        } else {
            UserNormalAvatarDialog.newInstance(anchorEntity, 2, false, false, false, new SimpleUserCardCallback() {
                public void onUserAchieveListener(UserEntity userEntity, String str) {
                    super.onUserAchieveListener(userEntity, str);
                    UserAchieveDialog.newInstance(userEntity, str).show(RankingActivity.this.getSupportFragmentManager());
                }

                public void onGiftWallClickListener(AnchorEntity anchorEntity) {
                    super.onGiftWallClickListener(anchorEntity);
                }
            }).show(getSupportFragmentManager());
        }
    }

    public /* synthetic */ void lambda$showUserCard$10$RankingActivity(View view) {
        AppUtils.toNobilityOpenActivity(this.mContext, null);
    }

    private void toLiveActivity(AnchorEntity anchorEntity) {
        AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R.string.fq_live_enter_source_ranking));
    }
}
