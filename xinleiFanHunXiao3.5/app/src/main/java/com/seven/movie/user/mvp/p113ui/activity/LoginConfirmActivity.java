package com.seven.movie.user.mvp.p113ui.activity;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.LoginConfirmContract;
import com.seven.movie.user.mvp.presenter.LoginConfirmPresenter;
import com.seven.movie.user.p112di.component.DaggerLoginConfirmComponent;
import com.seven.movie.user.p112di.module.LoginConfirmModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.USER_LOGIN_CONFIRM)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\u0006H\u0014J\b\u0010\u000b\u001a\u00020\u0006H\u0014J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/LoginConfirmActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/LoginConfirmPresenter;", "Lcom/seven/movie/user/mvp/contract/LoginConfirmContract$View;", "()V", "checkBrand", "", "action", "", "getLayoutId", "initTitleBarView", "initWidget", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.LoginConfirmActivity */
/* loaded from: classes6.dex */
public final class LoginConfirmActivity extends HLWBaseActivity<LoginConfirmPresenter> implements LoginConfirmContract.View {
    private HashMap _$_findViewCache;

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
        DaggerLoginConfirmComponent.builder().appComponent(appComponent).loginConfirmModule(new LoginConfirmModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_login_confirm;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        TitleTheme titleTheme = this.mTitleBarView;
        if (titleTheme != null) {
            titleTheme.hasBackAndTitle("扫码登录");
        }
        TitleTheme titleTheme2 = this.mTitleBarView;
        if (titleTheme2 != null) {
            titleTheme2.chooseWhiteTheme();
        }
        TitleTheme titleTheme3 = this.mTitleBarView;
        if (titleTheme3 != null) {
            titleTheme3.isLine(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        getIntent().getIntExtra(LoginConfirmActivityKt.LOGIN_PARAMS_BRAND, 0);
        getIntent().getStringExtra(LoginConfirmActivityKt.LOGIN_PARAMS_TOKEN);
        ((Button) _$_findCachedViewById(C5753R.C5758id.btn_login)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.LoginConfirmActivity$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginConfirmActivity.this.checkBrand(1);
            }
        });
        ((TextView) _$_findCachedViewById(C5753R.C5758id.btn_login_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.LoginConfirmActivity$initWidget$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginConfirmActivity.this.checkBrand(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkBrand(int i) {
        Intent intent = new Intent();
        intent.putExtra("action", i);
        setResult(-1, intent);
        finish();
    }
}
