package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.model.UserEntity;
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
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class UserGuardAvatarDialog extends BaseDialogFragment {
    private AnchorEntity anchorEntity;
    private String appId;
    private String avatar;
    private String expGrade;
    private String gender;
    private int guardType;
    private boolean isManager;
    private ImageView ivAvatar;
    private ImageView ivAvatarBg;
    private ImageView ivGender;
    private ImageView ivManager;
    private String nickName;
    private OnUserCardCallback onUserCardCallback;
    private String openId;
    private RelativeLayout rlDialogBg;
    private String role;
    private String tips;
    private String totalAchieveCount = "0";
    private TextView tvHomepage;
    private TextView tvMarkContent;
    private TextView tvNickname;
    private UserCardFunctionView userCardFunctionView;
    private UserGradeView userGradeView;
    private String userId;
    private String userRole;

    public double getWidthScale() {
        return 0.73d;
    }

    public static UserGuardAvatarDialog newInstance(UserEntity userEntity, boolean z, OnUserCardCallback onUserCardCallback) {
        userEntity = AppUtils.formatAnchorEntity(userEntity);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        userEntity = new UserGuardAvatarDialog();
        userEntity.setArguments(bundle);
        userEntity.setOnUserCardCallback(onUserCardCallback);
        return userEntity;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.anchorEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.isManager = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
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
            this.guardType = NumberUtils.string2int(bundle.guardType);
        }
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_live_user_guard_avatar;
    }

    public void initView(View view) {
        this.rlDialogBg = (RelativeLayout) view.findViewById(R.id.rl_dialog_bg);
        this.ivAvatar = (ImageView) view.findViewById(R.id.iv_avatar);
        this.ivAvatarBg = (ImageView) view.findViewById(R.id.iv_avatar_bg);
        this.ivManager = (ImageView) view.findViewById(R.id.iv_manage);
        this.ivGender = (ImageView) view.findViewById(R.id.iv_gender);
        this.tvNickname = (TextView) view.findViewById(R.id.tv_nick_name);
        this.tvHomepage = (TextView) view.findViewById(R.id.tv_homepage);
        this.userCardFunctionView = (UserCardFunctionView) view.findViewById(R.id.corner_user_grade);
        this.tvMarkContent = (TextView) view.findViewById(R.id.tv_mark_content);
        this.userGradeView = (UserGradeView) view.findViewById(R.id.user_grade_view);
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.ivManager.setOnClickListener(new -$$Lambda$UserGuardAvatarDialog$2h2xTCNJMeBirtsCB-uIqKyaZug(this, view));
        this.tvHomepage.setOnClickListener(new -$$Lambda$UserGuardAvatarDialog$yg6edjsaDxoACh5IQuvnhVjVHWU());
        view.findViewById(R.id.iv_close).setOnClickListener(new -$$Lambda$UserGuardAvatarDialog$80fCyyx5S1i8s3IkXTd7l-Iqhjk());
        this.userCardFunctionView.setOnFunctionViewListener(new UserCardFunctionViewListener() {
            public void onGuardClickListener() {
            }

            public void onImpressionClickListener() {
            }

            public void onAchieveClickListener() {
                if (UserGuardAvatarDialog.this.onUserCardCallback != null) {
                    UserGuardAvatarDialog.this.dismiss();
                    UserGuardAvatarDialog.this.onUserCardCallback.onUserAchieveListener(UserGuardAvatarDialog.this.getUserAchieveUser(), UserGuardAvatarDialog.this.totalAchieveCount);
                }
            }

            public void onGiftWallClickListener() {
                if (UserGuardAvatarDialog.this.onUserCardCallback != null) {
                    UserGuardAvatarDialog.this.dismiss();
                    UserGuardAvatarDialog.this.onUserCardCallback.onGiftWallClickListener(UserGuardAvatarDialog.this.anchorEntity);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$UserGuardAvatarDialog(View view, View view2) {
        if (this.onUserCardCallback != null && isRestrictionUser() != null) {
            this.onUserCardCallback.onClickManageListener(view);
        }
    }

    public /* synthetic */ void lambda$initListener$1$UserGuardAvatarDialog(View view) {
        if (isRestrictionUser() != null) {
            dismiss();
            view = new UserEntity();
            view.setUserId(this.userId);
            view.setAvatar(this.avatar);
            view.setName(this.nickName);
            view.setSex(this.gender);
            view.setExpGrade(this.expGrade);
            view.setRole(this.role);
            view.setAppId(this.appId);
            view.setOpenId(this.openId);
            AppUtils.onUserHomepageListener(this.mContext, view);
        }
    }

    public /* synthetic */ void lambda$initListener$2$UserGuardAvatarDialog(View view) {
        dismiss();
    }

    public void onResume() {
        super.onResume();
        updateData();
        sendRequest();
    }

    private void updateData() {
        AppUtils.isAnchor(this.userRole);
        int i = 0;
        Object obj = (!SysConfigInfoManager.getInstance().isEnableUserHomepage() || TextUtils.isEmpty(this.openId) || TextUtils.isEmpty(this.appId)) ? null : 1;
        this.tvHomepage.setVisibility(obj != null ? 0 : 8);
        this.tvNickname.setText(this.nickName);
        if (AppUtils.getGenderRes(this.gender) != -1) {
            this.ivGender.setImageResource(AppUtils.getGenderRes(this.gender));
        }
        ImageView imageView = this.ivManager;
        if (!this.isManager) {
            i = 4;
        }
        imageView.setVisibility(i);
        this.rlDialogBg.setBackgroundResource(AppUtils.isYearGuard(this.guardType) ? R.drawable.fq_ic_dialog_bg_guard_year : R.drawable.fq_ic_dialog_bg_guard_month);
        this.ivAvatarBg.setImageResource(AppUtils.isYearGuard(this.guardType) ? R.drawable.fq_ic_guard_year_avatar_bg_big : R.drawable.fq_ic_guard_month_avatar_bg_big);
    }

    private void sendRequest() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.userId)).map(new ServerResultFunction<UserCardEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<UserCardEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                UserGuardAvatarDialog.this.userCardFunctionView.setVisibility(4);
            }

            public void accept(UserCardEntity userCardEntity) {
                UserGuardAvatarDialog.this.userCardFunctionView.setVisibility(0);
                boolean isAnchor = AppUtils.isAnchor(UserGuardAvatarDialog.this.userRole);
                UserGuardAvatarDialog.this.totalAchieveCount = userCardEntity == null ? "0" : userCardEntity.getAchievementTotalNum();
                String access$600 = UserGuardAvatarDialog.this.expGrade;
                if (!(userCardEntity == null || TextUtils.isEmpty(userCardEntity.getAnchorGrade()))) {
                    access$600 = userCardEntity.getAnchorGrade();
                    isAnchor = true;
                }
                UserGuardAvatarDialog.this.userCardFunctionView.initData(isAnchor, false, access$600, userCardEntity);
                if (userCardEntity != null) {
                    UserGuardAvatarDialog.this.avatar = userCardEntity.avatar;
                    GlideUtils.loadAvatar(UserGuardAvatarDialog.this.mContext, UserGuardAvatarDialog.this.ivAvatar, UserGuardAvatarDialog.this.avatar, R.drawable.fq_ic_placeholder_avatar);
                    AppUtils.initUserCardDynamicMark(UserGuardAvatarDialog.this.mContext, UserGuardAvatarDialog.this.tvMarkContent, UserGuardAvatarDialog.this.userGradeView, UserGuardAvatarDialog.this.role, UserGuardAvatarDialog.this.expGrade, UserGuardAvatarDialog.this.guardType, UserGuardAvatarDialog.this.getMarks(userCardEntity.userMark), false);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                UserGuardAvatarDialog.this.userCardFunctionView.setVisibility(4);
                UserGuardAvatarDialog.this.totalAchieveCount = "0";
                AppUtils.initUserCardDynamicMark(UserGuardAvatarDialog.this.mContext, UserGuardAvatarDialog.this.tvMarkContent, UserGuardAvatarDialog.this.userGradeView, UserGuardAvatarDialog.this.role, UserGuardAvatarDialog.this.expGrade, UserGuardAvatarDialog.this.guardType, UserGuardAvatarDialog.this.getMarks(null), false);
            }
        });
    }

    private List<String> getMarks(List<String> list) {
        List<String> arrayList = new ArrayList();
        if (AppUtils.isAnchor(this.role) || AppUtils.isHouseManager(this.role)) {
            arrayList.add(ConstantUtils.ROLE_ICON_KEY);
        }
        if (AppUtils.isGuardUser(this.guardType)) {
            arrayList.add(ConstantUtils.GUARD_TYPE_ICON_KEY);
        }
        if (!(list == null || list.isEmpty())) {
            arrayList.addAll(list);
        }
        arrayList.add(ConstantUtils.EXP_GRADE_ICON_KEY);
        return arrayList;
    }

    public OnUserCardCallback getOnUserCardCallback() {
        return this.onUserCardCallback;
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback) {
        this.onUserCardCallback = onUserCardCallback;
    }

    public String getTargetId() {
        return this.userId;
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
