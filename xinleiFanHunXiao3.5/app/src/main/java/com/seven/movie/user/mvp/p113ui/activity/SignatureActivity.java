package com.seven.movie.user.mvp.p113ui.activity;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.SignatureContract;
import com.seven.movie.user.mvp.presenter.SignaturePresenter;
import com.seven.movie.user.p112di.component.DaggerSignatureComponent;
import com.seven.movie.user.p112di.module.SignatureModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.USER_SIGNATURE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0014J\b\u0010\f\u001a\u00020\nH\u0014J\b\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0014J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/SignatureActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/SignaturePresenter;", "Lcom/seven/movie/user/mvp/contract/SignatureContract$View;", "()V", "isRightBtnEnable", "", "getLayoutId", "", "initSignature", "", "initTitleBarView", "initWidget", "killMyself", "onRightTitleClick", "setRightEnable", "enable", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.SignatureActivity */
/* loaded from: classes6.dex */
public final class SignatureActivity extends HLWBaseActivity<SignaturePresenter> implements SignatureContract.View {
    private HashMap _$_findViewCache;
    private boolean isRightBtnEnable;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSignatureComponent.builder().appComponent(appComponent).signatureModule(new SignatureModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_signature;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("个性签名", "保存");
        this.mTitleBarView.isLine(true);
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        EditText et_signature = (EditText) _$_findCachedViewById(C5753R.C5758id.et_signature);
        Intrinsics.checkNotNullExpressionValue(et_signature, "et_signature");
        if (!TextUtils.isEmpty(et_signature.getText().toString())) {
            SignaturePresenter signaturePresenter = (SignaturePresenter) this.mPresenter;
            if (signaturePresenter != null) {
                EditText et_signature2 = (EditText) _$_findCachedViewById(C5753R.C5758id.et_signature);
                Intrinsics.checkNotNullExpressionValue(et_signature2, "et_signature");
                signaturePresenter.signature(et_signature2.getText().toString());
                return;
            }
            return;
        }
        showMessage("个性签名不能为空");
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        ((EditText) _$_findCachedViewById(C5753R.C5758id.et_signature)).setText(sessionUser != null ? sessionUser.getSignature() : null);
        EditText et_signature = (EditText) _$_findCachedViewById(C5753R.C5758id.et_signature);
        Intrinsics.checkNotNullExpressionValue(et_signature, "et_signature");
        ((EditText) _$_findCachedViewById(C5753R.C5758id.et_signature)).setSelection(et_signature.getText().toString().length());
        this.mTitleBarView.updateRightTxtColor(C5753R.C5756color.theme);
    }

    private final void initSignature() {
        ((EditText) _$_findCachedViewById(C5753R.C5758id.et_signature)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.mvp.ui.activity.SignatureActivity$initSignature$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable == null || editable.length() <= 4) {
                    SignatureActivity.this.setRightEnable(false);
                } else {
                    SignatureActivity.this.setRightEnable(true);
                }
            }
        });
    }

    public final void setRightEnable(boolean z) {
        this.isRightBtnEnable = z;
        this.mTitleBarView.updateRightTxtColor(z ? C5753R.C5756color.text_title : C5753R.C5756color.text_9f);
    }
}
