package com.slzhibo.library.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ShowCurrentTopEvent;
import com.slzhibo.library.model.event.WeekStarAnchorEvent;
import com.slzhibo.library.ui.adapter.WeekStarRankingAnchorAdapter;
import com.slzhibo.library.ui.interfaces.OnUserCardCallback;
import com.slzhibo.library.ui.presenter.WeekStarRankingAnchorPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IWeekStarRankingAnchorView;
import com.slzhibo.library.ui.view.widget.WrapContentHeightViewPager;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import java.util.List;
import org.apache.commons.cli.HelpFormatter;
import org.greenrobot.eventbus.EventBus;

public class RankingWeekStarAnchorFragment extends BaseFragment<WeekStarRankingAnchorPresenter> implements IWeekStarRankingAnchorView {
    private AnchorEntity anchorItemEntity;
    private WeekStarAnchorEntity currentWeekStarAnchorEntity;
    private boolean isHomeStarRanking = true;
    private boolean isUserRanking = false;
    private ImageView ivRankingAvatar;
    private ImageView ivRankingLive;
    private LinearLayout llBottomBg;
    private LinearLayout llContentView;
    private WeekStarRankingAnchorAdapter mAdapter;
    private List<WeekStarAnchorEntity> mDataList;
    private RecyclerView mRecyclerView;
    private String markId;
    private String noRankingNumTips = HelpFormatter.DEFAULT_LONG_OPT_PREFIX;
    private OnUserCardCallback onUserCardCallback = null;
    private TextView tvContributionCount;
    private TextView tvCurrentTop10;
    private TextView tvFail;
    private TextView tvLoading;
    private TextView tvRanking;
    private TextView tvRankingAnchor;
    private TextView tvRankingUser;
    private TextView tvReceiveCount;
    private WrapContentHeightViewPager viewPager = null;

    public boolean isLazyLoad() {
        return true;
    }

    public void onDataListFail(boolean z) {
    }

    public void onResultError(int i) {
    }

    public static RankingWeekStarAnchorFragment newInstance(String str, boolean z, int i, WrapContentHeightViewPager wrapContentHeightViewPager) {
        Bundle bundle = new Bundle();
        Fragment rankingWeekStarAnchorFragment = new RankingWeekStarAnchorFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putInt(ConstantUtils.RESULT_COUNT, i);
        rankingWeekStarAnchorFragment.setArguments(bundle);
        rankingWeekStarAnchorFragment.setViewPager(wrapContentHeightViewPager);
        return rankingWeekStarAnchorFragment;
    }

    public static RankingWeekStarAnchorFragment newInstance(AnchorEntity anchorEntity, String str, boolean z, OnUserCardCallback onUserCardCallback) {
        Bundle bundle = new Bundle();
        Fragment rankingWeekStarAnchorFragment = new RankingWeekStarAnchorFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        rankingWeekStarAnchorFragment.setArguments(bundle);
        rankingWeekStarAnchorFragment.setOnUserCardCallback(onUserCardCallback);
        return rankingWeekStarAnchorFragment;
    }

    protected WeekStarRankingAnchorPresenter createPresenter() {
        return new WeekStarRankingAnchorPresenter(this.mContext, this);
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.markId = bundle.getString(ConstantUtils.RESULT_ID);
        this.anchorItemEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        boolean z = false;
        this.isUserRanking = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        if (this.onUserCardCallback == null) {
            z = true;
        }
        this.isHomeStarRanking = z;
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_ranking_week_star_anchor;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        if (this.isHomeStarRanking != null) {
            bundle = this.viewPager;
            if (bundle != null) {
                bundle.setViewForPosition(view, getArguments().getInt(ConstantUtils.RESULT_COUNT, 0));
            }
        }
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.llBottomBg = (LinearLayout) view.findViewById(R.id.ll_bottom_bg);
        this.tvRanking = (TextView) view.findViewById(R.id.tv_index);
        this.tvRankingAnchor = (TextView) view.findViewById(R.id.tv_ranking_anchor);
        this.tvRankingUser = (TextView) view.findViewById(R.id.tv_ranking_user);
        this.tvReceiveCount = (TextView) view.findViewById(R.id.tv_receive_count);
        this.tvContributionCount = (TextView) view.findViewById(R.id.tv_contribution_count);
        this.tvCurrentTop10 = (TextView) view.findViewById(R.id.tv_current_top_10);
        this.ivRankingAvatar = (ImageView) view.findViewById(R.id.iv_ranking_avatar);
        this.ivRankingLive = (ImageView) view.findViewById(R.id.iv_ranking_live);
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading);
        this.tvFail = (TextView) view.findViewById(R.id.tv_fail);
        this.llContentView = (LinearLayout) view.findViewById(R.id.ll_content_view);
        initAdapter();
    }

    public void onLazyLoad() {
        if (TextUtils.isEmpty(this.markId)) {
            ((WeekStarRankingAnchorPresenter) this.mPresenter).getDefaultHomeStarRanking(this.llContentView, this.tvLoading, this.tvFail, true, true);
            return;
        }
        sendDataRequest(true, true);
        if (!this.isHomeStarRanking) {
            BaseUserEntity baseUserEntity = this.anchorItemEntity;
            ((WeekStarRankingAnchorPresenter) this.mPresenter).getUserRanking(this.isUserRanking, this.markId, baseUserEntity == null ? "" : baseUserEntity.userId);
        }
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WeekStarAnchorEntity weekStarAnchorEntity = (WeekStarAnchorEntity) baseQuickAdapter.getItem(i);
                if (weekStarAnchorEntity != null) {
                    if (RankingWeekStarAnchorFragment.this.isHomeStarRanking != null) {
                        baseQuickAdapter = AppUtils.formatLiveEntity(weekStarAnchorEntity);
                        if (baseQuickAdapter != null) {
                            if (TextUtils.isEmpty(baseQuickAdapter.liveId) == null) {
                                AppUtils.startSLLiveActivity(RankingWeekStarAnchorFragment.this.mContext, baseQuickAdapter, "2", RankingWeekStarAnchorFragment.this.getString(R.string.fq_live_enter_source_week_star_ranking));
                            }
                        }
                        return;
                    }
                    RankingWeekStarAnchorFragment.this.onUserCardCallbackClick(weekStarAnchorEntity);
                }
            }
        });
        this.tvCurrentTop10.setOnClickListener(new -$$Lambda$RankingWeekStarAnchorFragment$EYwZjuftkXg_0N9Qd121c-AFKeU());
        this.tvFail.setOnClickListener(new -$$Lambda$RankingWeekStarAnchorFragment$4CmPF--Uo1frAx5ah7Y6zZ7-0bg());
    }

    public /* synthetic */ void lambda$initListener$0$RankingWeekStarAnchorFragment(View view) {
        this.tvCurrentTop10.setVisibility(8);
        SysConfigInfoManager.getInstance().setEnableShowCurrentTop10(true);
        EventBus.getDefault().post(new ShowCurrentTopEvent());
    }

    public /* synthetic */ void lambda$initListener$1$RankingWeekStarAnchorFragment(View view) {
        sendDataRequest(true, true);
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new WeekStarRankingAnchorAdapter(R.layout.fq_item_list_week_star_ranking, this.isUserRanking);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
    }

    public void onDataListSuccess(List<WeekStarAnchorEntity> list, boolean z) {
        if (list != null) {
            int i = 0;
            if (this.onUserCardCallback) {
                this.mAdapter.setNewData(list);
            } else if (SysConfigInfoManager.getInstance().isEnableShowCurrentTop10()) {
                this.tvCurrentTop10.setVisibility(8);
                this.mAdapter.setNewData(list);
            } else if (list.size() > true) {
                this.mDataList = list;
                this.tvCurrentTop10.setVisibility(0);
                this.mAdapter.setNewData(list.subList(0, 5));
            } else {
                this.tvCurrentTop10.setVisibility(8);
                this.mAdapter.setNewData(list);
            }
            z = this.llBottomBg;
            if (this.isHomeStarRanking || TextUtils.isEmpty(this.markId) || list.isEmpty() != null) {
                i = 8;
            }
            z.setVisibility(i);
        }
    }

    public void onUserRankingSuccess(WeekStarAnchorEntity weekStarAnchorEntity) {
        initSingleRanking(weekStarAnchorEntity);
    }

    public void onUserRankingFail() {
        initSingleRanking(null);
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof ShowCurrentTopEvent) {
            if (this.mDataList != null) {
                this.tvCurrentTop10.setVisibility(8);
                this.mAdapter.setNewData(this.mDataList);
            }
            return;
        }
        if (!(!(baseEvent instanceof WeekStarAnchorEvent) || TextUtils.isEmpty(this.markId) || TextUtils.equals(this.markId, ((WeekStarAnchorEvent) baseEvent).markId) == null)) {
            sendDataRequest(true, false);
        }
    }

    private void sendDataRequest(boolean z, boolean z2) {
        ((WeekStarRankingAnchorPresenter) this.mPresenter).getDataList(this.isHomeStarRanking, this.isUserRanking, this.markId, this.llContentView, this.tvLoading, this.tvFail, z, z2);
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback) {
        this.onUserCardCallback = onUserCardCallback;
    }

    public WrapContentHeightViewPager getViewPager() {
        return this.viewPager;
    }

    public void setViewPager(WrapContentHeightViewPager wrapContentHeightViewPager) {
        this.viewPager = wrapContentHeightViewPager;
    }

    private UserEntity formatUserEntity(WeekStarAnchorEntity weekStarAnchorEntity) {
        BaseUserEntity userEntity = new UserEntity();
        userEntity.setUserId(weekStarAnchorEntity.userId);
        userEntity.setAvatar(weekStarAnchorEntity.avatar);
        userEntity.setName(weekStarAnchorEntity.name);
        userEntity.setSex(weekStarAnchorEntity.sex);
        userEntity.setExpGrade(weekStarAnchorEntity.expGrade);
        userEntity.setGuardType(NumberUtils.string2int(weekStarAnchorEntity.guardType));
        userEntity.setRole(weekStarAnchorEntity.role);
        userEntity.setNobilityType(weekStarAnchorEntity.nobilityType);
        userEntity.setLiveId(weekStarAnchorEntity.liveId);
        userEntity.setOpenId(weekStarAnchorEntity.openId);
        userEntity.setAppId(weekStarAnchorEntity.appId);
        userEntity.setLiveStatus(weekStarAnchorEntity.isLiving);
        userEntity.isRankHide = weekStarAnchorEntity.isRankHide;
        return userEntity;
    }

    private AnchorEntity formatAnchorEntity(WeekStarAnchorEntity weekStarAnchorEntity) {
        BaseUserEntity anchorEntity = new AnchorEntity();
        anchorEntity.liveId = weekStarAnchorEntity.liveId;
        anchorEntity.userId = weekStarAnchorEntity.anchorId;
        anchorEntity.avatar = weekStarAnchorEntity.avatar;
        anchorEntity.sex = weekStarAnchorEntity.sex;
        anchorEntity.nickname = weekStarAnchorEntity.anchorName;
        anchorEntity.expGrade = weekStarAnchorEntity.expGrade;
        return anchorEntity;
    }

    private void initSingleRanking(WeekStarAnchorEntity weekStarAnchorEntity) {
        int i = 8;
        if (this.isUserRanking && AppUtils.isVisitor()) {
            this.tvRanking.setText(this.noRankingNumTips);
            this.tvRankingAnchor.setText(R.string.fq_not_login_user);
            this.tvReceiveCount.setText(R.string.fq_not_ranking);
            this.tvRankingUser.setVisibility(8);
            this.tvContributionCount.setVisibility(8);
            this.ivRankingLive.setVisibility(8);
            GlideUtils.loadAvatar(this.mContext, this.ivRankingAvatar, R.drawable.fq_ic_placeholder_avatar_white);
        } else if (weekStarAnchorEntity == null) {
            if (this.isUserRanking != null) {
                showDefaultUserRanking();
            } else {
                showDefaultAnchorRanking();
            }
        } else {
            this.currentWeekStarAnchorEntity = weekStarAnchorEntity;
            CharSequence formatNum = formatNum(weekStarAnchorEntity.rank);
            boolean equals = TextUtils.equals(formatNum, this.noRankingNumTips);
            this.tvRanking.setText(formatNum);
            if (equals) {
                if (this.isUserRanking != null) {
                    showDefaultUserRanking();
                } else {
                    showDefaultAnchorRanking();
                }
                return;
            }
            int i2;
            ImageView imageView;
            this.tvRankingAnchor.setText(AppUtils.formatUserNickName(this.isUserRanking ? weekStarAnchorEntity.name : weekStarAnchorEntity.anchorName));
            this.tvRankingUser.setText(AppUtils.formatUserNickName(weekStarAnchorEntity.name));
            this.tvReceiveCount.setText(equals ? getString(R.string.fq_not_ranking) : getReceiveStr(weekStarAnchorEntity));
            TextView textView = this.tvContributionCount;
            Context context = this.mContext;
            int i3 = R.string.fq_week_star_assists;
            Object[] objArr = new Object[1];
            int i4 = 0;
            objArr[0] = weekStarAnchorEntity.userStarGiftNum;
            textView.setText(context.getString(i3, objArr));
            textView = this.tvRankingUser;
            if (!this.isUserRanking) {
                if (!equals) {
                    i2 = 0;
                    textView.setVisibility(i2);
                    textView = this.tvContributionCount;
                    if (!this.isUserRanking) {
                        if (equals) {
                            i = 0;
                        }
                    }
                    textView.setVisibility(i);
                    imageView = this.ivRankingLive;
                    if (AppUtils.isLiving(weekStarAnchorEntity.liveStatus)) {
                        i4 = 4;
                    }
                    imageView.setVisibility(i4);
                    GlideUtils.loadAvatar(this.mContext, this.ivRankingAvatar, weekStarAnchorEntity.avatar);
                    GlideUtils.loadLivingGif(this.mContext, this.ivRankingLive);
                }
            }
            i2 = 8;
            textView.setVisibility(i2);
            textView = this.tvContributionCount;
            if (this.isUserRanking) {
                if (equals) {
                    i = 0;
                }
            }
            textView.setVisibility(i);
            imageView = this.ivRankingLive;
            if (AppUtils.isLiving(weekStarAnchorEntity.liveStatus)) {
                i4 = 4;
            }
            imageView.setVisibility(i4);
            GlideUtils.loadAvatar(this.mContext, this.ivRankingAvatar, weekStarAnchorEntity.avatar);
            GlideUtils.loadLivingGif(this.mContext, this.ivRankingLive);
        }
    }

    private String getReceiveStr(WeekStarAnchorEntity weekStarAnchorEntity) {
        if (this.isUserRanking) {
            return this.mContext.getString(R.string.fq_week_star_send, new Object[]{weekStarAnchorEntity.giftNum});
        }
        return this.mContext.getString(R.string.fq_week_star_receive, new Object[]{weekStarAnchorEntity.anchorStarGiftNum});
    }

    private String formatNum(int i) {
        if (i <= 0) {
            return this.noRankingNumTips;
        }
        if (i > 99) {
            return "99+";
        }
        return String.valueOf(i);
    }

    private void onUserCardCallbackClick(WeekStarAnchorEntity weekStarAnchorEntity) {
        if (this.onUserCardCallback != null) {
            if (!this.isUserRanking) {
                weekStarAnchorEntity = formatAnchorEntity(weekStarAnchorEntity);
                if (weekStarAnchorEntity != null) {
                    if (!TextUtils.isEmpty(weekStarAnchorEntity.liveId)) {
                        this.onUserCardCallback.onAnchorItemClickListener(weekStarAnchorEntity);
                    }
                }
            } else if (AppUtils.isLiving(weekStarAnchorEntity.liveStatus)) {
                weekStarAnchorEntity = formatAnchorEntity(weekStarAnchorEntity);
                if (weekStarAnchorEntity != null) {
                    if (!TextUtils.isEmpty(weekStarAnchorEntity.liveId)) {
                        this.onUserCardCallback.onAnchorItemClickListener(weekStarAnchorEntity);
                    }
                }
            } else {
                if (TextUtils.equals(weekStarAnchorEntity.role, "1")) {
                    weekStarAnchorEntity.role = "2";
                }
                this.onUserCardCallback.onUserItemClickListener(formatUserEntity(weekStarAnchorEntity));
            }
        }
    }

    private void showDefaultUserRanking() {
        this.tvRanking.setText(formatNum(-1));
        this.tvRankingAnchor.setText(AppUtils.formatUserNickName(UserInfoManager.getInstance().getUserNickname()));
        this.tvReceiveCount.setText(R.string.fq_not_ranking);
        this.tvRankingUser.setVisibility(8);
        this.tvContributionCount.setVisibility(8);
        this.ivRankingLive.setVisibility(8);
        GlideUtils.loadAvatar(this.mContext, this.ivRankingAvatar, UserInfoManager.getInstance().getAvatar());
    }

    private void showDefaultAnchorRanking() {
        if (this.anchorItemEntity != null) {
            this.tvRanking.setText(formatNum(-1));
            this.tvRankingAnchor.setText(AppUtils.formatUserNickName(this.anchorItemEntity.nickname));
            this.tvReceiveCount.setText(R.string.fq_not_ranking);
            this.tvRankingUser.setVisibility(8);
            this.tvContributionCount.setVisibility(8);
            this.ivRankingLive.setVisibility(8);
            GlideUtils.loadAvatar(this.mContext, this.ivRankingAvatar, this.anchorItemEntity.avatar);
        }
    }
}
