package com.slzhibo.library.p115ui.activity.mylive;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p115ui.presenter.UserGradePresenter;
import com.slzhibo.library.p115ui.view.iview.IUserGradeView;
import com.slzhibo.library.p115ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.text.NumberFormat;

/* renamed from: com.slzhibo.library.ui.activity.mylive.UserGradeActivity */
/* loaded from: classes6.dex */
public class UserGradeActivity extends BaseActivity<UserGradePresenter> implements IUserGradeView {
    private ImageView ivAvatar;
    private ImageView ivGrade;
    private ProgressBar progressBar;
    private LinearLayout rlGradeBg;
    private TextView tvExperience;
    private TextView tvGrade;
    private TextView tvLv;
    private TextView tvNickName;
    private TextView tvPercentage;

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public UserGradePresenter createPresenter() {
        return new UserGradePresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    protected int getLayoutId() {
        return C6134R.C6141layout.fq_activity_user_grade;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    protected View injectStateView() {
        return findViewById(C6134R.C6139id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(C6134R.string.fq_my_live_user_grade);
        this.ivAvatar = (ImageView) findViewById(C6134R.C6139id.iv_avatar);
        this.ivGrade = (ImageView) findViewById(C6134R.C6139id.iv_grade);
        this.tvNickName = (TextView) findViewById(C6134R.C6139id.tv_nick_name);
        this.tvGrade = (TextView) findViewById(C6134R.C6139id.tv_grade);
        this.tvExperience = (TextView) findViewById(C6134R.C6139id.tv_experience);
        this.tvLv = (TextView) findViewById(C6134R.C6139id.tv_lv);
        this.tvPercentage = (TextView) findViewById(C6134R.C6139id.tv_percentage);
        this.rlGradeBg = (LinearLayout) findViewById(C6134R.C6139id.rl_grade_bg);
        this.progressBar = (ProgressBar) findViewById(C6134R.C6139id.progressBar);
        ((TextView) findViewById(C6134R.C6139id.tv_send_gift_tips)).setText(getString(C6134R.string.fq_my_live_send_gift_tips, new Object[]{AppUtils.getLiveMoneyUnitStr(this.mContext)}));
        ((UserGradePresenter) this.mPresenter).getData(this.mStateView, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.slzhibo.library.ui.activity.mylive.UserGradeActivity.1
            @Override // com.slzhibo.library.p115ui.view.widget.StateView.OnRetryClickListener
            public void onRetryClick() {
                ((UserGradePresenter) ((BaseActivity) UserGradeActivity.this).mPresenter).getData(((BaseActivity) UserGradeActivity.this).mStateView, true);
            }
        });
    }

    @Override // com.slzhibo.library.p115ui.view.iview.IUserGradeView
    public void onDataSuccess(UserEntity userEntity) {
        GlideUtils.loadAvatar(this.mContext, this.ivAvatar, userEntity.avatar, C6134R.C6138drawable.fq_ic_placeholder_avatar_white);
        this.tvNickName.setText(userEntity.name);
        this.tvExperience.setText(Html.fromHtml(getExperienceTips(userEntity)));
        this.tvLv.setText(String.format(getString(C6134R.string.fq_lv), AppUtils.formatExpGrade(userEntity.expGrade)));
        this.progressBar.setMax(NumberUtils.string2int(userEntity.nextGradeExp, 100));
        this.progressBar.setProgress(NumberUtils.string2int(userEntity.exp, 1));
        initUserGrade(NumberUtils.string2int(AppUtils.formatExpGrade(userEntity.expGrade)));
        if (isMaxGrade(userEntity)) {
            this.tvPercentage.setText("∞");
            return;
        }
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        percentInstance.setMinimumFractionDigits(1);
        double string2Double = NumberUtils.string2Double(userEntity.exp) / NumberUtils.string2Double(userEntity.nextGradeExp);
        if (Double.isNaN(string2Double) || Double.isInfinite(string2Double)) {
            this.tvPercentage.setText("0%");
        } else if (this.progressBar.getProgress() >= this.progressBar.getMax()) {
            this.tvPercentage.setText("100%");
        } else {
            this.tvPercentage.setText(percentInstance.format(string2Double));
        }
    }

    private void initUserGrade(int i) {
        AppUtils.formatTvNumTypeface(this.mContext, this.tvGrade, "");
        this.tvGrade.setText(String.valueOf(i));
        this.rlGradeBg.setBackgroundResource(AppUtils.getUserGradeBackgroundResource(false, i));
        this.ivGrade.setImageResource(AppUtils.getUserGradeIconResource(false, i));
    }

    private String getExperienceTips(UserEntity userEntity) {
        int string2int = NumberUtils.string2int(userEntity.nextGradeExp, 0) - NumberUtils.string2int(userEntity.exp, 0);
        if (string2int < 0) {
            string2int = Math.abs(string2int);
        }
        return isMaxGrade(userEntity) ? getString(C6134R.string.fq_my_live_grade_current_experience_tips, new Object[]{String.valueOf(userEntity.exp)}) : getString(C6134R.string.fq_my_live_grade_experience_tips, new Object[]{String.valueOf(string2int), String.valueOf(getNextExpGrade(userEntity.expGrade))});
    }

    private int getExpGrade(String str) {
        return NumberUtils.string2int(AppUtils.formatExpGrade(str), 1);
    }

    private int getNextExpGrade(String str) {
        int expGrade = getExpGrade(str) + 1;
        if (expGrade > 120) {
            return 120;
        }
        return expGrade;
    }

    private boolean isMaxGrade(UserEntity userEntity) {
        return getExpGrade(userEntity.expGrade) >= 120;
    }
}
