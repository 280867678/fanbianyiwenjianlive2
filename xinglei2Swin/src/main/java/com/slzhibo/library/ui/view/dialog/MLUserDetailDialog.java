package com.slzhibo.library.ui.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ConvertUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.activity.ml.MLReportActivity;
import com.slzhibo.library.ui.adapter.MLOptimalFriendsAdapter;
import com.slzhibo.library.ui.adapter.MLUserDetailTagAdapter;
import com.slzhibo.library.ui.fragment.ml.MLUserDetailEvaluationFragment;
import com.slzhibo.library.ui.fragment.ml.MLUserDetailVideoFragment;
import com.slzhibo.library.ui.interfaces.MLCommonCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleMLCommonCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.MLOptimalFriendsHeadView;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.ui.view.widget.ActionSheetView.ActionSheetOperateListener;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.UIUtil;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.ShowUserCardManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MLUserDetailDialog extends BaseBottomDialogFragment {
    private String anchorAvatar;
    private String anchorId;
    private AppBarLayout appBarLayout;
    private Dialog blacklistActionDialog;
    private MLCommonCallback commonCallback;
    private CommonNavigator commonNavigator;
    private CommonNavigatorAdapter commonNavigatorAdapter;
    private CoordinatorLayout coordinatorLayout;
    private List<BaseFragment> fragmentList = new ArrayList();
    private MLOptimalFriendsHeadView headView;
    private boolean isShowHideMyInfoView = false;
    private ImageView ivAnchorAvatar;
    private ImageView ivAvatar;
    private ImageView ivHelpDesc;
    private ImageView ivUserBaseInfoBg;
    private List<LabelEntity> labelList = new ArrayList();
    private View llOptimalFriendsBg;
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private MLUserDetailTagAdapter menuTagAdapter;
    private MLOptimalFriendsAdapter optimalFriendsAdapter;
    private RecyclerView rvRanking;
    private ShowUserCardManager showUserCardManager;
    private TextView tlTaLive;
    private TextView tvAttentionNum;
    private TextView tvBtnAttention;
    private TextView tvDesc;
    private TextView tvFansNum;
    private TextView tvHideMyInfo;
    private TextView tvNickName;
    private TextView tvOptimalFriendsBack;
    private TextView tvPrice;
    private TextView tvStatus;
    private MLAnchorEntity userEntity;
    private Html5WebView webView;

    protected double getHeightScale() {
        return 0.62d;
    }

    public static MLUserDetailDialog newInstance(String str, String str2, MLCommonCallback mLCommonCallback) {
        Bundle bundle = new Bundle();
        Fragment mLUserDetailDialog = new MLUserDetailDialog();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putString(ConstantUtils.RESULT_FLAG_VAR, str2);
        mLUserDetailDialog.setCommonCallback(mLCommonCallback);
        mLUserDetailDialog.setArguments(bundle);
        return mLUserDetailDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.anchorId = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.anchorAvatar = bundle.getString(ConstantUtils.RESULT_FLAG_VAR);
    }

    protected int getLayoutRes() {
        return R.layout.fq_ml_dialog_anchor_detail;
    }

    protected void initView(View view) {
        this.coordinatorLayout = (CoordinatorLayout) view.findViewById(R.id.coordinatorLayout);
        this.llOptimalFriendsBg = view.findViewById(R.id.ll_optimal_friends_bg);
        this.appBarLayout = (AppBarLayout) view.findViewById(R.id.app_bar_layout);
        this.magicIndicator = (MagicIndicator) view.findViewById(R.id.magic_indicator);
        this.mViewPager = (ViewPager) view.findViewById(R.id.view_pager);
        this.tvNickName = (TextView) view.findViewById(R.id.tv_nick_name);
        this.tvStatus = (TextView) view.findViewById(R.id.tv_status);
        this.tvDesc = (TextView) view.findViewById(R.id.tv_desc);
        this.tvAttentionNum = (TextView) view.findViewById(R.id.tv_attention_num);
        this.tvFansNum = (TextView) view.findViewById(R.id.tv_fans_num);
        this.tvPrice = (TextView) view.findViewById(R.id.tv_price);
        this.tvOptimalFriendsBack = (TextView) view.findViewById(R.id.tv_optimal_friends);
        this.tvBtnAttention = (TextView) view.findViewById(R.id.tv_btn_attention);
        this.tlTaLive = (TextView) view.findViewById(R.id.tl_ta_live);
        this.rvRanking = (RecyclerView) view.findViewById(R.id.recycler_view_ranking);
        this.ivUserBaseInfoBg = (ImageView) view.findViewById(R.id.iv_ml_avatar_bg);
        this.ivAvatar = (ImageView) view.findViewById(R.id.iv_avatar);
        this.ivAnchorAvatar = (ImageView) view.findViewById(R.id.iv_anchor_avatar);
        this.webView = (Html5WebView) view.findViewById(R.id.web_view);
        this.ivHelpDesc = (ImageView) view.findViewById(R.id.iv_help);
        this.tvHideMyInfo = (TextView) view.findViewById(R.id.tv_hide_my_info);
        updateHideMyInfoViewStatus(null);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivUserBaseInfoBg, R.drawable.fq_ic_ml_avatar_bg, 14, CornerType.TOP);
        initViewPager();
        initOptimalFriendsAdapter();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.tvOptimalFriendsBack.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                int i = 4;
                if (TextUtils.equals(MLUserDetailDialog.this.tvOptimalFriendsBack.getText().toString(), MLUserDetailDialog.this.mContext.getString(R.string.fq_week_star_rule_desc)) != null) {
                    MLUserDetailDialog.this.tvOptimalFriendsBack.setText(R.string.fq_ml_optimal_friends);
                    MLUserDetailDialog.this.ivHelpDesc.setVisibility(0);
                    MLUserDetailDialog.this.rvRanking.setVisibility(0);
                    MLUserDetailDialog.this.webView.setVisibility(4);
                    view = MLUserDetailDialog.this.tvHideMyInfo;
                    if (MLUserDetailDialog.this.isShowHideMyInfoView) {
                        i = 0;
                    }
                    view.setVisibility(i);
                    return;
                }
                MLUserDetailDialog.this.coordinatorLayout.setVisibility(0);
                MLUserDetailDialog.this.llOptimalFriendsBg.setVisibility(4);
            }
        });
        view.findViewById(R.id.rl_avatar_bg).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                MLUserDetailDialog.this.coordinatorLayout.setVisibility(4);
                MLUserDetailDialog.this.llOptimalFriendsBg.setVisibility(0);
                MLUserDetailDialog.this.sendFriendRankListRequest();
            }
        });
        this.optimalFriendsAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
                if (anchorEntity != null) {
                    MLUserDetailDialog.this.showUserCard(anchorEntity);
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(view.findViewById(R.id.iv_more), 500, new -$$Lambda$MLUserDetailDialog$6TbOG3KGMupVoY1wrAa1s3aR5sA());
        RxViewUtils.getInstance().throttleFirst(view.findViewById(R.id.ll_start_video_chat_bg), 500, new -$$Lambda$MLUserDetailDialog$x6SZLOuYCbP5qEexYLIlTVLFKpA());
        RxViewUtils.getInstance().throttleFirst(this.tvBtnAttention, 500, new -$$Lambda$MLUserDetailDialog$accMZYuTpZ6ZJ_Pqm_ZWiyRsuUg());
        RxViewUtils.getInstance().throttleFirst(this.tlTaLive, 500, new -$$Lambda$MLUserDetailDialog$C6NGz6oXkrJuuc7Fbfz9wxHPZ3M());
        RxViewUtils.getInstance().throttleFirst(this.tvHideMyInfo, 500, new -$$Lambda$MLUserDetailDialog$U-R5ZCyXEhqtHFJ1SjGqHW1HvfE());
        this.ivHelpDesc.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                MLUserDetailDialog.this.tvOptimalFriendsBack.setText(R.string.fq_week_star_rule_desc);
                MLUserDetailDialog.this.ivHelpDesc.setVisibility(4);
                MLUserDetailDialog.this.tvHideMyInfo.setVisibility(4);
                MLUserDetailDialog.this.rvRanking.setVisibility(4);
                MLUserDetailDialog.this.webView.setVisibility(0);
                MLUserDetailDialog.this.sendDescRequest();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$MLUserDetailDialog(Object obj) {
        showActionMenuDialog(new ActionSheetOperateListener() {
            public void onCancel() {
            }

            public void onOperateListener(MenuEntity menuEntity, int i) {
                if (i != 0) {
                    if (i == 1) {
                        if (MLUserDetailDialog.this.isOneselfOperating() == null) {
                            MLUserDetailDialog.this.dismiss();
                            menuEntity = new Intent(MLUserDetailDialog.this.mContext, MLReportActivity.class);
                            menuEntity.putExtra(ConstantUtils.RESULT_ID, MLUserDetailDialog.this.anchorId);
                            MLUserDetailDialog.this.startActivity(menuEntity);
                        }
                    }
                } else if (MLUserDetailDialog.this.isOneselfOperating() == 0) {
                    if (MLUserDetailDialog.this.userEntity == 0 || MLUserDetailDialog.this.userEntity.isBlacklistStatus() == 0) {
                        MLUserDetailDialog.this.sendBlacklistAction(true);
                    } else {
                        MLUserDetailDialog.this.sendBlacklistAction(0);
                    }
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$MLUserDetailDialog(Object obj) {
        if (isOneselfOperating() == null && this.commonCallback != null) {
            dismiss();
            this.commonCallback.onVideoChatCallback(this.userEntity);
        }
    }

    public /* synthetic */ void lambda$initListener$2$MLUserDetailDialog(Object obj) {
        if (isOneselfOperating() == null) {
            obj = this.userEntity;
            if (obj == null || obj.isFollowStatus() == null) {
                sendAttentionAnchorRequest(true);
            } else {
                sendAttentionAnchorRequest(null);
            }
        }
    }

    public /* synthetic */ void lambda$initListener$3$MLUserDetailDialog(Object obj) {
        obj = this.userEntity;
        obj = obj != null ? obj.liveId : "";
        if (!TextUtils.isEmpty(obj)) {
            BaseUserEntity liveEntity = new LiveEntity();
            liveEntity.liveId = obj;
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "2", getString(R.string.fq_hot_list));
        }
    }

    public /* synthetic */ void lambda$initListener$4$MLUserDetailDialog(Object obj) {
        sendFriendRankHideRequest(this.tvHideMyInfo.isSelected() ^ 1);
    }

    public void onResume() {
        super.onResume();
        sendUserInfoDetailRequest();
    }

    public void dismiss() {
        super.dismiss();
        ShowUserCardManager showUserCardManager = this.showUserCardManager;
        if (showUserCardManager != null) {
            showUserCardManager.dismissDialogs();
        }
        Dialog dialog = this.blacklistActionDialog;
        if (dialog != null && dialog.isShowing()) {
            this.blacklistActionDialog.dismiss();
        }
    }

    public void setCommonCallback(MLCommonCallback mLCommonCallback) {
        this.commonCallback = mLCommonCallback;
    }

    private void initViewPager() {
        this.menuTagAdapter = new MLUserDetailTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigatorAdapter = new CommonNavigatorAdapter() {
            public int getCount() {
                return MLUserDetailDialog.this.fragmentList == null ? 0 : MLUserDetailDialog.this.fragmentList.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                CharSequence charSequence = ((LabelEntity) MLUserDetailDialog.this.labelList.get(i)).name;
                Object simplePagerTitleView = new SimplePagerTitleView(context);
                simplePagerTitleView.setText(charSequence);
                simplePagerTitleView.setTextSize(14.0f);
                simplePagerTitleView.setTypeface(Typeface.defaultFromStyle(1));
                simplePagerTitleView.setNormalColor(ContextCompat.getColor(MLUserDetailDialog.this.mContext, R.color.fq_ml_text_black_39));
                simplePagerTitleView.setSelectedColor(ContextCompat.getColor(MLUserDetailDialog.this.mContext, R.color.fq_colorRed));
                simplePagerTitleView.setOnClickListener(new -$$Lambda$MLUserDetailDialog$6$EGI5JiZVu4-j4-9KQSow7g8z4iM(this, i));
                return simplePagerTitleView;
            }

            public /* synthetic */ void lambda$getTitleView$0$MLUserDetailDialog$6(int i, View view) {
                MLUserDetailDialog.this.mViewPager.setCurrentItem(i, false);
            }

            public IPagerIndicator getIndicator(Context context) {
                IPagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(context, R.color.fq_tab_menu_text_select_color)));
                linePagerIndicator.setLineHeight((float) ConvertUtils.dp2px(3.0f));
                linePagerIndicator.setRoundRadius((float) UIUtil.dip2px(context, 2.0d));
                linePagerIndicator.setLineWidth((float) ConvertUtils.dp2px(8.0f));
                linePagerIndicator.setMode(2);
                return linePagerIndicator;
            }
        };
        this.commonNavigator.setAdapter(this.commonNavigatorAdapter);
        this.magicIndicator.setNavigator(this.commonNavigator);
        ViewPagerHelper.bind(this.magicIndicator, this.mViewPager);
        this.mViewPager.setAdapter(this.menuTagAdapter);
    }

    private void notifyDataSetChangedViewPager() {
        this.commonNavigatorAdapter.notifyDataSetChanged();
        this.menuTagAdapter.notifyDataSetChanged();
        this.mViewPager.setOffscreenPageLimit(this.fragmentList.size());
        this.mViewPager.setCurrentItem(0, false);
    }

    private void initFragmentLabelList() {
        List list = this.fragmentList;
        if (list != null) {
            list.clear();
        }
        list = this.labelList;
        if (list != null) {
            list.clear();
        }
        MLAnchorEntity mLAnchorEntity = this.userEntity;
        String totalScore = mLAnchorEntity == null ? "5.0" : mLAnchorEntity.getTotalScore();
        addFragment(MLUserDetailVideoFragment.newInstance(true, this.anchorId, new SimpleMLCommonCallback() {
            public void onDismissUserDetailDialog() {
                super.onDismissUserDetailDialog();
            }
        }), getString(R.string.fq_ml_user_detail_tag_video));
        addFragment(MLUserDetailVideoFragment.newInstance(false, this.anchorId, new SimpleMLCommonCallback() {
            public void onDismissUserDetailDialog() {
                super.onDismissUserDetailDialog();
            }
        }), getString(R.string.fq_ml_user_detail_tag_img));
        addFragment(MLUserDetailEvaluationFragment.newInstance(this.anchorId), getString(R.string.fq_ml_user_detail_tag_evaluation, new Object[]{totalScore}));
    }

    private void addFragment(BaseFragment baseFragment, String str) {
        if (this.fragmentList == null) {
            this.fragmentList = new ArrayList();
        }
        if (this.labelList == null) {
            this.labelList = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.fragmentList.add(baseFragment);
            this.labelList.add(new LabelEntity(str));
        }
    }

    private void initDataView() {
        MLAnchorEntity mLAnchorEntity = this.userEntity;
        if (mLAnchorEntity != null) {
            this.tvNickName.setText(mLAnchorEntity.anchorName);
            this.tvDesc.setText(this.userEntity.signature);
            this.tvAttentionNum.setText(AppUtils.formatTenThousandUnit(String.valueOf(this.userEntity.followAnchorCount)));
            this.tvFansNum.setText(AppUtils.formatTenThousandUnit(String.valueOf(this.userEntity.followerCount)));
            this.tvPrice.setText(AppUtils.formatDisplayPrice(this.userEntity.videoCallUnitPrice, false));
            updateAttentionStatusView();
            this.tlTaLive.setText(AppUtils.isLiving(this.userEntity.isLiving) ? R.string.fq_ml_ta_live_room_start : R.string.fq_ml_ta_live_room);
            GlideUtils.loadAvatar(this.mContext, this.ivAvatar, this.userEntity.friendAvatar, R.drawable.fq_ic_placeholder_avatar);
            AppUtils.initMLStatusView(this.mContext, this.tvStatus, this.userEntity.status);
        }
    }

    private void initOptimalFriendsAdapter() {
        this.headView = new MLOptimalFriendsHeadView(this.mContext);
        this.optimalFriendsAdapter = new MLOptimalFriendsAdapter(R.layout.fq_ml_item_list_optimal_friends);
        this.rvRanking.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.rvRanking.setAdapter(this.optimalFriendsAdapter);
        this.optimalFriendsAdapter.bindToRecyclerView(this.rvRanking);
        this.optimalFriendsAdapter.addHeaderView(this.headView);
        this.optimalFriendsAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 100));
        this.optimalFriendsAdapter.setHeaderAndEmpty(false);
        this.headView.setCommonCallback(new SimpleMLCommonCallback() {
            public void onShowUserCardCallback(AnchorEntity anchorEntity) {
                super.onShowUserCardCallback(anchorEntity);
                MLUserDetailDialog.this.showUserCard(anchorEntity);
            }
        });
    }

    private void sendFriendRankListRequest() {
        ApiRetrofit.getInstance().getApiService().getMLFriendRankListService(new RequestParams().getAnchorIdParams(this.anchorId)).map(new ServerResultFunction<List<AnchorEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<AnchorEntity>>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(List<AnchorEntity> list) {
                if (list != null) {
                    MLUserDetailDialog.this.formatOptimalFriendsAdapter(list);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void sendFriendRankHideRequest(boolean z) {
        ApiRetrofit.getInstance().getApiService().getMLFriendRankHideService(new RequestParams().getMLFriendRankHideParams(this.anchorId, z)).map(new ServerResultFunction<List<AnchorEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<AnchorEntity>>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(List<AnchorEntity> list) {
                if (list != null) {
                    MLUserDetailDialog.this.formatOptimalFriendsAdapter(list);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private List<AnchorEntity> getEmptyAnchorList() {
        List<AnchorEntity> arrayList = new ArrayList();
        BaseUserEntity anchorEntity = new AnchorEntity();
        anchorEntity.nickname = null;
        arrayList.add(anchorEntity);
        return arrayList;
    }

    private void showActionMenuDialog(ActionSheetOperateListener actionSheetOperateListener) {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_ml_report);
        List arrayList = new ArrayList();
        MLAnchorEntity mLAnchorEntity = this.userEntity;
        if (mLAnchorEntity == null || !mLAnchorEntity.isBlacklistStatus()) {
            arrayList.add(new MenuEntity(stringArray[0]));
        } else {
            arrayList.add(new MenuEntity(stringArray[1]));
        }
        arrayList.add(new MenuEntity(stringArray[2]));
        this.blacklistActionDialog = ActionSheetView.showOperateCancelDialog(this.mContext, arrayList, actionSheetOperateListener);
    }

    private void showUserCard(AnchorEntity anchorEntity) {
        if (!anchorEntity.isRankHideBoolean() || TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
            if (this.showUserCardManager == null) {
                this.showUserCardManager = new ShowUserCardManager(this.mContext, getChildFragmentManager());
            }
            this.showUserCardManager.showUserCard(anchorEntity);
            return;
        }
        showToast(R.string.fq_ml_user_stealth_tips);
    }

    private void sendUserInfoDetailRequest() {
        ApiRetrofit.getInstance().getApiService().getMLAnchorInfoDetailService(new RequestParams().getAnchorIdParams(this.anchorId)).map(new ServerResultFunction<MLAnchorEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<MLAnchorEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(MLAnchorEntity mLAnchorEntity) {
                MLUserDetailDialog.this.userEntity = mLAnchorEntity;
                MLUserDetailDialog.this.initDataView();
                MLUserDetailDialog.this.initFragmentLabelList();
                MLUserDetailDialog.this.notifyDataSetChangedViewPager();
            }

            public void onError(Throwable th) {
                super.onError(th);
                MLUserDetailDialog.this.dismiss();
            }
        });
    }

    private void sendAttentionAnchorRequest(final boolean z) {
        ApiRetrofit.getInstance().getApiService().getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(this.anchorId, z)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(Object obj) {
                if (MLUserDetailDialog.this.userEntity != null) {
                    MLUserDetailDialog.this.userEntity.setFollowStatus(z);
                }
                MLUserDetailDialog.this.showToast(z ? R.string.fq_text_attention_success : R.string.fq_text_attention_cancel_success);
                MLUserDetailDialog.this.updateAttentionStatusView();
                DBUtils.attentionAnchor(MLUserDetailDialog.this.anchorId, z);
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void sendBlacklistAction(final boolean z) {
        Observable onErrorResumeNext;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map targetUserIdParams = new RequestParams().getTargetUserIdParams(this.anchorId);
        if (z) {
            onErrorResumeNext = apiService.getMLBlacklistAddService(targetUserIdParams).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            onErrorResumeNext = apiService.getMLBlacklistRemoveService(targetUserIdParams).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction());
        }
        onErrorResumeNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>() {
            public void accept(Object obj) {
                if (MLUserDetailDialog.this.userEntity != null) {
                    MLUserDetailDialog.this.userEntity.setBlacklistStatus(z);
                }
                MLUserDetailDialog.this.showToast(z ? R.string.fq_ml_add_blacklist_success_toast : R.string.fq_ml_remove_blacklist_success_toast);
            }
        });
    }

    private void sendDescRequest() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_VIDEO_CALL_ANCHOR_FRIEND_NOTE)).map(new ServerResultFunction<H5WebDataEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<H5WebDataEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(H5WebDataEntity h5WebDataEntity) {
                if (h5WebDataEntity != null) {
                    MLUserDetailDialog.this.webView.loadDataWithUrl(h5WebDataEntity.value);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private boolean isShowHideMyInfoView(List<AnchorEntity> list) {
        for (AnchorEntity anchorEntity : list) {
            if (TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                return true;
            }
        }
        return null;
    }

    private boolean isShowHideText(List<AnchorEntity> list) {
        for (AnchorEntity anchorEntity : list) {
            if (TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                return anchorEntity.isRankHideBoolean();
            }
        }
        return null;
    }

    private void formatOptimalFriendsAdapter(List<AnchorEntity> list) {
        this.isShowHideMyInfoView = isShowHideMyInfoView(list);
        this.headView.initDataView(list);
        this.tvHideMyInfo.setVisibility(this.isShowHideMyInfoView ? 0 : 4);
        if (this.tvHideMyInfo.getVisibility() == 0) {
            updateHideMyInfoViewStatus(isShowHideText(list));
        }
        if (list.size() == 1) {
            this.optimalFriendsAdapter.setNewData(getEmptyAnchorList());
            return;
        }
        if (list.size() >= 1) {
            this.optimalFriendsAdapter.setNewData(list.subList(1, list.size()));
        }
    }

    private void updateHideMyInfoViewStatus(boolean z) {
        this.tvHideMyInfo.setSelected(z);
        this.tvHideMyInfo.setText(z ? R.string.fq_ml_show_my_info : R.string.fq_ml_hide_my_info);
    }

    private void updateAttentionStatusView() {
        MLAnchorEntity mLAnchorEntity = this.userEntity;
        if (mLAnchorEntity != null) {
            this.tvBtnAttention.setText(mLAnchorEntity.isFollowStatus() ? R.string.fq_home_btn_attention_yes : R.string.fq_home_btn_attention);
            this.tvBtnAttention.setTextColor(ContextCompat.getColor(this.mContext, this.userEntity.isFollowStatus() ? R.color.fq_ml_text_gray : R.color.fq_ml_text_black_39));
        }
    }

    private boolean isOneselfOperating() {
        if (!TextUtils.equals(UserInfoManager.getInstance().getUserId(), this.anchorId)) {
            return false;
        }
        showToast(R.string.fq_ml_no_launch_oneself_oper_tips);
        return true;
    }
}
