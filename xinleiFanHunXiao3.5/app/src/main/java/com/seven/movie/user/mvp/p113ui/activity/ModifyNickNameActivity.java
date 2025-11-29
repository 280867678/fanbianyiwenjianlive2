package com.seven.movie.user.mvp.p113ui.activity;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.OnClick;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.ModifyNickNameContract;
import com.seven.movie.user.mvp.presenter.ModifyNickNamePresenter;
import com.seven.movie.user.p112di.component.DaggerModifyNickNameComponent;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ModifyNickNameActivity */
/* loaded from: classes6.dex */
public class ModifyNickNameActivity extends HLWBaseActivity<ModifyNickNamePresenter> implements ModifyNickNameContract.View {
    public static final int MAX_NUM = 16;
    EditText etNickname;
    ImageView ivClearInfo;
    TextView tvNickname;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerModifyNickNameComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_modify_nick_name;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("修改昵称", "提交");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        ((ModifyNickNamePresenter) this.mPresenter).setRightTitleClick(this.etNickname.getText().toString().trim());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.tvNickname = (TextView) findViewById(C5753R.C5758id.tv_nickname);
        this.etNickname = (EditText) findViewById(C5753R.C5758id.et_nickname);
        this.ivClearInfo = (ImageView) findViewById(C5753R.C5758id.iv_clear_info);
        initLoading();
        this.tvNickname.setText(StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getNickName()));
        initNicknameView();
        FilterUtils.setFilterChineseCharacter(16, this.etNickname);
    }

    public void initNicknameView() {
        this.etNickname.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.mvp.ui.activity.ModifyNickNameActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                ModifyNickNameActivity.this.ivClearInfo.setVisibility(editable.toString().length() > 0 ? 0 : 8);
            }
        });
    }

    @OnClick({2131427770})
    public void onClick(View view) {
        if (view.getId() == C5753R.C5758id.iv_clear_info) {
            this.etNickname.setText("");
        }
    }

    @Override // com.seven.movie.user.mvp.contract.ModifyNickNameContract.View
    public void modifyNicknameSuccess(String str) {
        this.tvNickname.setText(str);
        this.etNickname.setText("");
        showMessage("修改成功");
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }
}
