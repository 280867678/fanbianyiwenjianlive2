package com.tomatolive.library.p400ui.activity.mylive;

import android.os.Bundle;
import android.support.p019v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.p400ui.presenter.AnchorGradePresenter;
import com.tomatolive.library.p400ui.view.custom.AnchorGradeView;
import com.tomatolive.library.p400ui.view.iview.IAnchorGradeView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;

/* renamed from: com.tomatolive.library.ui.activity.mylive.AnchorGradeActivity */
/* loaded from: classes5.dex */
public class AnchorGradeActivity extends BaseActivity<AnchorGradePresenter> implements IAnchorGradeView {
    private AnchorGradeView currentGradeView;
    private ImageView ivAvatar;
    private AnchorGradeView nextGradeView;
    private TextView tvCurrentLv;
    private TextView tvExperience;
    private TextView tvNextLv;
    private TextView tvNickName;

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseActivity
    public AnchorGradePresenter createPresenter() {
        return new AnchorGradePresenter(this.mContext, this);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return C14375R.C14379layout.fq_activity_anchor_grade;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected View injectStateView() {
        return findViewById(C14375R.C14378id.fl_content_view);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(C14375R.string.fq_my_live_anchor_grade);
        this.tvNickName = (TextView) findViewById(C14375R.C14378id.tv_nick_name);
        this.tvExperience = (TextView) findViewById(C14375R.C14378id.tv_experience);
        this.tvCurrentLv = (TextView) findViewById(C14375R.C14378id.tv_current_lv);
        this.tvNextLv = (TextView) findViewById(C14375R.C14378id.tv_next_lv);
        this.ivAvatar = (ImageView) findViewById(C14375R.C14378id.iv_avatar);
        this.currentGradeView = (AnchorGradeView) findViewById(C14375R.C14378id.current_grade_view);
        this.nextGradeView = (AnchorGradeView) findViewById(C14375R.C14378id.next_grade_view);
        ((AnchorGradePresenter) this.mPresenter).getData(this.mStateView, true);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$AnchorGradeActivity$FptS93L2JXZwuHDBhWY5Vgv_wJs
            @Override // com.tomatolive.library.p400ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                AnchorGradeActivity.this.lambda$initListener$0$AnchorGradeActivity();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$AnchorGradeActivity() {
        ((AnchorGradePresenter) this.mPresenter).getData(this.mStateView, true);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IAnchorGradeView
    public void onDataSuccess(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            GlideUtils.loadAvatar(this.mContext, this.ivAvatar, anchorEntity.avatar, 6, ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite));
            this.tvNickName.setText(anchorEntity.nickname);
            this.tvExperience.setText(getExperienceTips(anchorEntity));
            this.tvCurrentLv.setText(getCurrentLv(anchorEntity));
            this.tvNextLv.setText(getNextLv(anchorEntity));
            if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
                this.nextGradeView.setVisibility(4);
                this.currentGradeView.initUserGrade(getExpGrade(String.valueOf(30)));
            } else {
                this.nextGradeView.setVisibility(0);
                this.currentGradeView.initUserGrade(getExpGrade(anchorEntity.expGrade));
            }
            this.nextGradeView.initUserGrade(getNextExpGrade(anchorEntity.expGrade));
        }
    }

    private int getExpGrade(String str) {
        return NumberUtils.string2int(AppUtils.formatExpGrade(str), 1);
    }

    private int getNextExpGrade(String str) {
        int expGrade = getExpGrade(str) + 1;
        if (expGrade > 30) {
            return 30;
        }
        return expGrade;
    }

    private String getCurrentLv(AnchorEntity anchorEntity) {
        return AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade) ? getString(C14375R.string.fq_my_live_grade_current_exp, new Object[]{String.valueOf(30), AppUtils.formatExp(anchorEntity.exp)}) : getString(C14375R.string.fq_my_live_grade_current_exp, new Object[]{AppUtils.formatExpGrade(anchorEntity.expGrade), AppUtils.formatExp(anchorEntity.exp)});
    }

    private String getNextLv(AnchorEntity anchorEntity) {
        if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
            return "";
        }
        return getString(C14375R.string.fq_my_live_grade_current_exp, new Object[]{String.valueOf(getNextExpGrade(anchorEntity.expGrade)), AppUtils.formatExp(anchorEntity.nextGradeExp)});
    }

    private String getExperienceTips(AnchorEntity anchorEntity) {
        if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
            return getString(C14375R.string.fq_my_live_grade_current_next_exp_tips, new Object[]{String.valueOf(anchorEntity.exp)});
        }
        int string2int = NumberUtils.string2int(anchorEntity.nextGradeExp, 0) - NumberUtils.string2int(anchorEntity.exp, 0);
        if (string2int < 0) {
            string2int = Math.abs(string2int);
        }
        return getString(C14375R.string.fq_my_live_grade_next_exp_tips, new Object[]{String.valueOf(string2int), String.valueOf(getNextExpGrade(anchorEntity.expGrade))});
    }
}
