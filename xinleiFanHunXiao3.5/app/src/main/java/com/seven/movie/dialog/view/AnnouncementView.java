package com.seven.movie.dialog.view;

import android.content.Context;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import com.common.use.util.StringUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u0018\u001a\u00020\u0016R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/dialog/view/AnnouncementView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "url", "", "outLink", "", "(Landroid/content/Context;Ljava/lang/String;Z)V", "(Landroid/content/Context;)V", "isOutLink", "()Z", "setOutLink", "(Z)V", "mUrl", "getMUrl", "()Ljava/lang/String;", "setMUrl", "(Ljava/lang/String;)V", "getImplLayoutId", "", "init", "", "initView", "initWebView", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class AnnouncementView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private boolean isOutLink;
    @Nullable
    private String mUrl;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnouncementView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean isOutLink() {
        return this.isOutLink;
    }

    public final void setOutLink(boolean z) {
        this.isOutLink = z;
    }

    @Nullable
    public final String getMUrl() {
        return this.mUrl;
    }

    public final void setMUrl(@Nullable String str) {
        this.mUrl = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_announcement;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnnouncementView(@NotNull Context context, @Nullable String str, boolean z) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isOutLink = z;
        this.mUrl = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    public final void initView() {
        ImageView ivShadow = (ImageView) _$_findCachedViewById(C4417R.C4422id.ivShadow);
        Intrinsics.checkNotNullExpressionValue(ivShadow, "ivShadow");
        ivShadow.setVisibility(8);
        initView();
        ((PMWebview) _$_findCachedViewById(C4417R.C4422id.wvNotice)).loadUrl(this.mUrl);
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.ivClose)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.AnnouncementView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnouncementView.this.dismiss();
            }
        });
    }

    public final void initWebView() {
        PMWebview wvNotice = (PMWebview) _$_findCachedViewById(C4417R.C4422id.wvNotice);
        Intrinsics.checkNotNullExpressionValue(wvNotice, "wvNotice");
        WebSettings settings = wvNotice.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "wvNotice.settings");
        settings.setUseWideViewPort(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowContentAccess(true);
        settings.setAppCacheEnabled(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        ((PMWebview) _$_findCachedViewById(C4417R.C4422id.wvNotice)).setLayerType(1, null);
        PMWebview wvNotice2 = (PMWebview) _$_findCachedViewById(C4417R.C4422id.wvNotice);
        Intrinsics.checkNotNullExpressionValue(wvNotice2, "wvNotice");
        wvNotice2.setScrollBarStyle(0);
        PMWebview wvNotice3 = (PMWebview) _$_findCachedViewById(C4417R.C4422id.wvNotice);
        Intrinsics.checkNotNullExpressionValue(wvNotice3, "wvNotice");
        wvNotice3.setVerticalScrollBarEnabled(true);
        PMWebview wvNotice4 = (PMWebview) _$_findCachedViewById(C4417R.C4422id.wvNotice);
        Intrinsics.checkNotNullExpressionValue(wvNotice4, "wvNotice");
        wvNotice4.setHorizontalScrollBarEnabled(false);
        PMWebview wvNotice5 = (PMWebview) _$_findCachedViewById(C4417R.C4422id.wvNotice);
        Intrinsics.checkNotNullExpressionValue(wvNotice5, "wvNotice");
        wvNotice5.setWebViewClient(new WebViewClient() { // from class: com.seven.movie.dialog.view.AnnouncementView$initWebView$1
            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler, @Nullable SslError sslError) {
                if (sslErrorHandler != null) {
                    sslErrorHandler.proceed();
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
                boolean startsWith$default;
                boolean startsWith$default2;
                Intrinsics.checkNotNull(str);
                startsWith$default = StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null);
                if (!startsWith$default) {
                    startsWith$default2 = StringsKt__StringsJVMKt.startsWith$default(str, "https", false, 2, null);
                    if (!startsWith$default2) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                }
                if (AnnouncementView.this.isOutLink()) {
                    WebViewUtils.startWebViewActivity(AnnouncementView.this.getContext(), StringUtils.emptyString(str), "链接地址错误");
                    AnnouncementView.this.dismiss();
                    return true;
                }
                Bundle bundle = new Bundle();
                bundle.putString(ApiConstant.WEB_URL, str);
                bundle.putSerializable(ApiConstant.PARAMETER_MAP, new HashMap());
                Utils.navigation(AnnouncementView.this.getContext(), RouterHub.SHARE_NORMAL_ACTIVITY_WEB, bundle);
                return true;
            }
        });
    }
}
