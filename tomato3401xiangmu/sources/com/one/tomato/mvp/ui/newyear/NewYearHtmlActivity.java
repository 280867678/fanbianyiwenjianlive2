package com.one.tomato.mvp.ui.newyear;

import android.view.View;
import android.webkit.WebView;
import com.broccoli.bh.R;
import com.one.tomato.R$id;
import com.one.tomato.entity.HtmlConfig;
import com.one.tomato.entity.db.LoginInfo;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.BaseHtmlActivity;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.utils.DBUtil;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewYearHtmlActivity.kt */
/* loaded from: classes3.dex */
public final class NewYearHtmlActivity extends BaseHtmlActivity {
    private HashMap _$_findViewCache;

    static {
        new Companion(null);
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

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_new_year_html;
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    public NewYearHtmlActivity() {
        DBUtil.getUserInfo();
    }

    /* compiled from: NewYearHtmlActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        super.initView();
        WebView webView = (WebView) _$_findCachedViewById(R$id.webView);
        Intrinsics.checkExpressionValueIsNotNull(webView, "webView");
        initWebView(webView);
        Serializable serializableExtra = getIntent().getSerializableExtra("html_config");
        if (serializableExtra != null) {
            setHtmlConfig((HtmlConfig) serializableExtra);
            loadUrl();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.HtmlConfig");
    }

    private final void loadUrl() {
        String str;
        String url = getHtmlConfig().getUrl();
        int memberId = DBUtil.getMemberId();
        LoginInfo loginInfo = DBUtil.getLoginInfo();
        Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
        boolean isLogin = loginInfo.isLogin();
        String str2 = isLogin ? "1" : "0";
        if (isLogin) {
            UserInfo userInfo = DBUtil.getUserInfo();
            Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
            str = userInfo.getInviteCode();
        } else {
            str = "--";
        }
        ((WebView) _$_findCachedViewById(R$id.webView)).loadUrl(url + "?memberId=" + memberId + "&isLogin=" + str2 + "&inviteCode=" + str);
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        super.initData();
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity
    public void webViewPageFinished() {
        super.webViewPageFinished();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        loadUrl();
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}
