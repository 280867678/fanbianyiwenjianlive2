package com.slzhibo.library.ui.view.dialog;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.activity.live.AnchorImpressionActivity;
import com.slzhibo.library.ui.interfaces.OnUserCardCallback;
import com.slzhibo.library.ui.view.custom.UserCardFunctionView;
import com.slzhibo.library.ui.view.custom.UserCardFunctionView.UserCardFunctionViewListener;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class UserNormalAvatarDialog extends BaseDialogFragment {
    private AnchorEntity anchorEntity;
    private String appId;
    private String avatar;
    private String expGrade;
    private int fansCount = 0;
    private FrameLayout flManageBg;
    private String gender;
    private boolean isManager;
    private boolean isReport = false;
    private boolean isShowImpression = false;
    private ImageView ivAvatar;
    private ImageView ivGender;
    private ImageView ivMore;
    private int liveType = 2;
    private LinearLayout llBottomBg;
    private LinearLayout llRoomNumFansBg;
    private LinearLayout llUserIconBg;
    private String nickName;
    private OnUserCardCallback onUserCardCallback;
    private String openId;
    private String role;
    private String tips;
    private String totalAchieveCount = "0";
    private TextView tvAttention;
    private TextView tvFansNum;
    private TextView tvHomepage;
    private TextView tvMarkContent;
    private TextView tvNickname;
    private TextView tvReport;
    private TextView tvRoomNumber;
    private UserCardFunctionView userCardFunctionView;
    private UserGradeView userGradeView;
    private String userId;
    private String userRole;

    public double getWidthScale() {
        return 0.73d;
    }

    public static UserNormalAvatarDialog newInstance(UserEntity userEntity, boolean z, OnUserCardCallback onUserCardCallback) {
        Parcelable formatAnchorEntity = AppUtils.formatAnchorEntity(userEntity);
        if (AppUtils.isAnchor(userEntity.getUserRole()) != null) {
            return newInstance(formatAnchorEntity, 2, z, false, false, onUserCardCallback);
        }
        userEntity = new Bundle();
        userEntity.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        userEntity.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        userEntity.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        userEntity.putInt("liveType", true);
        userEntity.putParcelable(ConstantUtils.RESULT_ITEM, formatAnchorEntity);
        z = new UserNormalAvatarDialog();
        z.setArguments(userEntity);
        z.setOnUserCardCallback(onUserCardCallback);
        return z;
    }

    public static UserNormalAvatarDialog newInstance(AnchorEntity anchorEntity, OnUserCardCallback onUserCardCallback) {
        return newInstance(anchorEntity, 2, onUserCardCallback);
    }

    public static UserNormalAvatarDialog newInstance(AnchorEntity anchorEntity, int i, OnUserCardCallback onUserCardCallback) {
        return newInstance(anchorEntity, i, true, true, true, onUserCardCallback);
    }

    public static UserNormalAvatarDialog newInstance(AnchorEntity anchorEntity, int i, boolean z, boolean z2, boolean z3, OnUserCardCallback onUserCardCallback) {
        Bundle bundle = new Bundle();
        if (AppUtils.isAnchorLiveType(i)) {
            String str = "1";
            anchorEntity.userRole = str;
            if (!TextUtils.isEmpty(anchorEntity.role)) {
                str = anchorEntity.role;
            }
            anchorEntity.role = str;
        }
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, z2);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, z3);
        bundle.putInt("liveType", i);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        anchorEntity = new UserNormalAvatarDialog();
        anchorEntity.setArguments(bundle);
        anchorEntity.setOnUserCardCallback(onUserCardCallback);
        return anchorEntity;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.anchorEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.isManager = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
        this.isReport = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        this.isShowImpression = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        this.liveType = bundle.getInt("liveType", 2);
        bundle = this.anchorEntity;
        if (bundle != null) {
            this.userId = bundle.userId;
            this.nickName = bundle.nickname;
            this.avatar = bundle.avatar;
            this.gender = bundle.sex;
            this.tips = bundle.signature;
            this.role = bundle.role;
            this.userRole = bundle.userRole;
            this.expGrade = bundle.expGrade;
            this.appId = bundle.appId;
            this.openId = bundle.openId;
        }
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_live_user_normal_avatar;
    }

    public void initView(View view) {
        this.ivAvatar = (ImageView) view.findViewById(R.id.iv_avatar);
        this.ivGender = (ImageView) view.findViewById(R.id.iv_gender);
        this.tvNickname = (TextView) view.findViewById(R.id.tv_nick_name);
        this.tvRoomNumber = (TextView) view.findViewById(R.id.tv_room_number);
        this.llBottomBg = (LinearLayout) view.findViewById(R.id.ll_bottom_bg);
        this.llRoomNumFansBg = (LinearLayout) view.findViewById(R.id.ll_attention_fans_bg);
        this.llUserIconBg = (LinearLayout) view.findViewById(R.id.ll_user_icon_bg);
        this.ivMore = (ImageView) view.findViewById(R.id.iv_more);
        this.userCardFunctionView = (UserCardFunctionView) view.findViewById(R.id.corner_user_grade);
        this.tvReport = (TextView) view.findViewById(R.id.tv_report);
        this.tvFansNum = (TextView) view.findViewById(R.id.tv_fans_num);
        this.tvAttention = (TextView) view.findViewById(R.id.tv_manage);
        this.flManageBg = (FrameLayout) view.findViewById(R.id.rl_manage_btn);
        this.tvHomepage = (TextView) view.findViewById(R.id.tv_homepage);
        this.tvMarkContent = (TextView) view.findViewById(R.id.tv_mark_content);
        this.userGradeView = (UserGradeView) view.findViewById(R.id.user_grade_view);
    }

    protected void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.iv_close).setOnClickListener(new -$$Lambda$UserNormalAvatarDialog$akWKPp2_IDQ_tpPu_DhCxPtKCzQ());
        this.tvAttention.setOnClickListener(new -$$Lambda$UserNormalAvatarDialog$IBGtf3Qvnl69-i9wg3zqJ3RtzNg());
        this.flManageBg.setOnClickListener(new -$$Lambda$UserNormalAvatarDialog$xGkBdrP0kt11VF4fXPu76ZoRg5M());
        this.tvHomepage.setOnClickListener(new -$$Lambda$UserNormalAvatarDialog$Wx7om20e_LWi8jRuOrTuBxOreBs());
        this.userCardFunctionView.setOnFunctionViewListener(new UserCardFunctionViewListener() {
            public void onGuardClickListener() {
                if (UserNormalAvatarDialog.this.onUserCardCallback != null) {
                    UserNormalAvatarDialog.this.onUserCardCallback.onClickGuardListener();
                }
            }

            public void onAchieveClickListener() {
                if (UserNormalAvatarDialog.this.onUserCardCallback != null) {
                    UserNormalAvatarDialog.this.dismiss();
                    UserNormalAvatarDialog.this.onUserCardCallback.onUserAchieveListener(UserNormalAvatarDialog.this.getUserAchieveUser(), UserNormalAvatarDialog.this.totalAchieveCount);
                }
            }

            public void onGiftWallClickListener() {
                if (UserNormalAvatarDialog.this.onUserCardCallback != null) {
                    UserNormalAvatarDialog.this.dismiss();
                    UserNormalAvatarDialog.this.onUserCardCallback.onGiftWallClickListener(UserNormalAvatarDialog.this.anchorEntity);
                }
            }

            public void onImpressionClickListener() {
                if (UserNormalAvatarDialog.this.isRestrictionUser() && !AppUtils.isAnchorLiveType(UserNormalAvatarDialog.this.liveType)) {
                    UserNormalAvatarDialog.this.dismiss();
                    Intent intent = new Intent(UserNormalAvatarDialog.this.mContext, AnchorImpressionActivity.class);
                    intent.putExtra(ConstantUtils.RESULT_ITEM, AppUtils.getAnchorImpressionEntity(UserNormalAvatarDialog.this.anchorEntity));
                    UserNormalAvatarDialog.this.mContext.startActivity(intent);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$UserNormalAvatarDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initListener$1$UserNormalAvatarDialog(View view) {
        if (this.onUserCardCallback != null) {
            if (AppUtils.isAnchorLiveType(this.liveType)) {
                this.onUserCardCallback.onClickAttentionListener(view);
            } else if (isRestrictionUser() && this.anchorEntity != null && AppUtils.isAttentionUser(getContext(), this.anchorEntity.userId)) {
                this.onUserCardCallback.onClickAttentionListener(view);
                view = view.isSelected();
                int i = this.fansCount;
                this.fansCount = view != null ? i + 1 : i - 1;
                if (this.fansCount < 0) {
                    this.fansCount = 0;
                }
                this.tvAttention.setSelected(view);
                this.tvAttention.setText(view == null ? R.string.fq_home_btn_attention : R.string.fq_home_btn_attention_yes);
                this.tvFansNum.setText(getFansStr());
            }
        }
    }

    public /* synthetic */ void lambda$initListener$2$UserNormalAvatarDialog(View view) {
        if (this.onUserCardCallback != null && isRestrictionUser()) {
            if (this.ivMore.getVisibility() == 0 || this.tvReport.getVisibility() == 0) {
                this.onUserCardCallback.onClickManageListener(view);
            }
        }
    }

    public /* synthetic */ void lambda$initListener$3$UserNormalAvatarDialog(View view) {
        if (isRestrictionUser() != null) {
            dismiss();
            AppUtils.onUserHomepageListener(this.mContext, this.anchorEntity);
        }
    }

    public void onResume() {
        super.onResume();
        updateData();
        sendRequest();
    }

    private void updateData() {
        boolean isAnchor = AppUtils.isAnchor(this.userRole);
        Object obj = (!SysConfigInfoManager.getInstance().isEnableUserHomepage() || TextUtils.isEmpty(this.openId) || TextUtils.isEmpty(this.appId)) ? null : 1;
        this.flManageBg.setVisibility(this.isManager ? 0 : 4);
        this.tvHomepage.setVisibility(SysConfigInfoManager.getInstance().isEnableAnchorHomepage() ? 0 : 8);
        this.tvNickname.setText(this.nickName);
        if (AppUtils.getGenderRes(this.gender) != -1) {
            this.ivGender.setImageResource(AppUtils.getGenderRes(this.gender));
        }
        BaseUserEntity baseUserEntity = this.anchorEntity;
        if (baseUserEntity == null || !isAnchor) {
            this.llUserIconBg.setVisibility(0);
            this.llRoomNumFansBg.setVisibility(8);
            this.tvReport.setVisibility(4);
            this.ivMore.setVisibility(0);
            if (obj != null) {
                this.llBottomBg.setVisibility(0);
                this.tvAttention.setVisibility(8);
                this.tvHomepage.setVisibility(0);
            } else {
                this.llBottomBg.setVisibility(8);
            }
        } else {
            this.nickName = baseUserEntity.nickname;
            this.gender = baseUserEntity.sex;
            this.expGrade = baseUserEntity.expGrade;
            this.llUserIconBg.setVisibility(8);
            this.llBottomBg.setVisibility(0);
            this.llRoomNumFansBg.setVisibility(0);
            this.fansCount = NumberUtils.string2int(this.anchorEntity.followerCount, 0);
            this.tvRoomNumber.setText(getString(R.string.fq_room_id, new Object[]{this.anchorEntity.liveId}));
            this.tvFansNum.setText(getFansStr());
            this.tvAttention.setText(this.anchorEntity.isAttention() ? R.string.fq_home_btn_attention_yes : R.string.fq_home_btn_attention);
            this.tvAttention.setVisibility(TextUtils.equals(this.anchorEntity.userId, UserInfoManager.getInstance().getUserId()) ? 8 : 0);
            this.tvAttention.setSelected(this.anchorEntity.isAttention());
            this.tvHomepage.setVisibility(obj != null ? 0 : 8);
            if (this.isReport) {
                this.ivMore.setVisibility(4);
                TextView textView = this.tvReport;
                int i = (TextUtils.equals(this.anchorEntity.userId, UserInfoManager.getInstance().getUserId()) || !SysConfigInfoManager.getInstance().isEnableReport()) ? 8 : 0;
                textView.setVisibility(i);
            } else {
                this.ivMore.setVisibility(0);
                this.tvReport.setVisibility(4);
            }
            if (AppUtils.isAnchorLiveType(this.liveType)) {
                this.flManageBg.setVisibility(8);
                this.llBottomBg.setVisibility(8);
            } else if (TextUtils.isEmpty(this.anchorEntity.liveId)) {
                this.llUserIconBg.setVisibility(0);
                this.llRoomNumFansBg.setVisibility(8);
                this.tvReport.setVisibility(4);
                this.ivMore.setVisibility(0);
                if (obj != null) {
                    this.tvAttention.setVisibility(8);
                    this.tvHomepage.setVisibility(0);
                } else {
                    this.llBottomBg.setVisibility(8);
                }
            }
        }
        if (this.llUserIconBg.getVisibility() == 0) {
            this.tvMarkContent.setText("");
            this.userGradeView.initUserGrade(this.expGrade);
        }
    }

    private void sendRequest() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.userId)).map(new ServerResultFunction<UserCardEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<UserCardEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                UserNormalAvatarDialog.this.userCardFunctionView.setVisibility(4);
            }

            public void accept(UserCardEntity userCardEntity) {
                boolean z = false;
                UserNormalAvatarDialog.this.userCardFunctionView.setVisibility(0);
                boolean isAnchor = AppUtils.isAnchor(UserNormalAvatarDialog.this.userRole);
                if (isAnchor && UserNormalAvatarDialog.this.isShowImpression) {
                    z = true;
                }
                UserNormalAvatarDialog.this.totalAchieveCount = userCardEntity == null ? "0" : userCardEntity.getAchievementTotalNum();
                String access$1000 = UserNormalAvatarDialog.this.expGrade;
                if (!(userCardEntity == null || TextUtils.isEmpty(userCardEntity.getAnchorGrade()))) {
                    access$1000 = userCardEntity.getAnchorGrade();
                    isAnchor = true;
                }
                UserNormalAvatarDialog.this.userCardFunctionView.initData(isAnchor, z, access$1000, userCardEntity);
                if (userCardEntity != null) {
                    UserNormalAvatarDialog.this.avatar = userCardEntity.avatar;
                    GlideUtils.loadAvatar(UserNormalAvatarDialog.this.mContext, UserNormalAvatarDialog.this.ivAvatar, UserNormalAvatarDialog.this.avatar, R.drawable.fq_ic_placeholder_avatar);
                    AppUtils.initUserCardDynamicMark(UserNormalAvatarDialog.this.mContext, UserNormalAvatarDialog.this.tvMarkContent, UserNormalAvatarDialog.this.userGradeView, UserNormalAvatarDialog.this.role, UserNormalAvatarDialog.this.expGrade, 0, UserNormalAvatarDialog.this.getMarks(userCardEntity.userMark), false);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                th.printStackTrace();
                UserNormalAvatarDialog.this.userCardFunctionView.setVisibility(4);
                UserNormalAvatarDialog.this.totalAchieveCount = "0";
                AppUtils.initUserCardDynamicMark(UserNormalAvatarDialog.this.mContext, UserNormalAvatarDialog.this.tvMarkContent, UserNormalAvatarDialog.this.userGradeView, UserNormalAvatarDialog.this.role, UserNormalAvatarDialog.this.expGrade, 0, UserNormalAvatarDialog.this.getMarks(null), false);
            }
        });
    }

    private List<String> getMarks(List<String> list) {
        List<String> arrayList = new ArrayList();
        if (AppUtils.isAnchor(this.role) || AppUtils.isHouseManager(this.role)) {
            arrayList.add(ConstantUtils.ROLE_ICON_KEY);
        }
        if (!(list == null || list.isEmpty())) {
            arrayList.addAll(list);
        }
        arrayList.add(ConstantUtils.EXP_GRADE_ICON_KEY);
        return arrayList;
    }

    public OnUserCardCallback getOnAnchorCardCallback() {
        return this.onUserCardCallback;
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback) {
        this.onUserCardCallback = onUserCardCallback;
    }

    public String getTargetId() {
        return this.userId;
    }

    private String getFansStr() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getString(R.string.fq_fans));
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(AppUtils.formatTenThousandUnit(String.valueOf(this.fansCount)));
        return stringBuilder.toString();
    }

    private UserEntity getUserAchieveUser() {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(this.userId);
        userEntity.setAvatar(this.avatar);
        userEntity.setName(this.nickName);
        userEntity.setRole(this.role);
        userEntity.setUserRole(this.userRole);
        userEntity.setAppId(this.appId);
        userEntity.setOpenId(this.openId);
        return userEntity;
    }
}
