package com.seven.movie.user.mvp.p113ui.activity;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import com.jess.arms.base.BaseActivity;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.entity.ResgisterShowq;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.InvitationCodeContract;
import com.seven.movie.user.mvp.presenter.InvitationCodePresenter;
import com.seven.movie.user.p112di.component.DaggerInvitationCodeComponent;
import java.util.ArrayList;

/* renamed from: com.seven.movie.user.mvp.ui.activity.InvitationCodeActivity */
/* loaded from: classes6.dex */
public class InvitationCodeActivity extends HLWBaseActivity<InvitationCodePresenter> implements InvitationCodeContract.View {
    private static final int MAX = 6;
    @BindView(2131427600)
    EditText etCode;
    @BindView(2131428480)
    TextView textTip;

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.View
    public void setTipsText(CharSequence charSequence) {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerInvitationCodeComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_invitation_code;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("", "跳过");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        ((InvitationCodePresenter) this.mPresenter).registerPhone(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.mLoadingDialog = new LoadingDialog(this, 2);
        initViewListener();
    }

    public void initViewListener() {
        this.etCode.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.mvp.ui.activity.InvitationCodeActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable.length() == 6) {
                    ((InvitationCodePresenter) ((BaseActivity) InvitationCodeActivity.this).mPresenter).registerPhone(false);
                }
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.View
    public void setSuccess(ArrayList<ResgisterShowq> arrayList) {
        killMyself();
    }

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.View
    public String getCode() {
        return this.etCode.getText().toString().trim();
    }

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.View
    public void setHint(String str) {
        this.etCode.setHint(str);
    }

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.View
    public void setInvatationCodeText(String str) {
        this.etCode.setText(str);
    }

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.View
    public void registerFailure() {
        this.etCode.setText("");
    }

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.View
    public void setDialogText(String str) {
        this.mLoadingDialog.setText(str);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.user.mvp.contract.InvitationCodeContract.View
    public void setEditTextEnable(boolean z) {
        this.etCode.setFocusable(z);
        this.etCode.setFocusableInTouchMode(z);
        this.etCode.setLongClickable(z);
        this.etCode.setInputType(z ? 1 : 0);
    }
}
