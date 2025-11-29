package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebSettings.PluginState;
import android.widget.ImageView;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u0018\u001a\u00020\u0016R\u001a\u0010\n\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/dialog/view/AnnouncementView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "url", "", "outLink", "", "(Landroid/content/Context;Ljava/lang/String;Z)V", "(Landroid/content/Context;)V", "isOutLink", "()Z", "setOutLink", "(Z)V", "mUrl", "getMUrl", "()Ljava/lang/String;", "setMUrl", "(Ljava/lang/String;)V", "getImplLayoutId", "", "init", "", "initView", "initWebView", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public AnnouncementView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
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

    protected int getImplLayoutId() {
        return R.layout.m_announcement;
    }

    public AnnouncementView(@NotNull Context context, @Nullable String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.isOutLink = z;
        this.mUrl = str;
    }

    protected void init() {
        super.init();
        initView();
    }

    public final void initView() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivShadow);
        Intrinsics.checkNotNullExpressionValue(imageView, "ivShadow");
        imageView.setVisibility(8);
        initView();
        ((PMWebview) _$_findCachedViewById(R.id.wvNotice)).loadUrl(this.mUrl);
        ((ImageView) _$_findCachedViewById(R.id.ivClose)).setOnClickListener(new AnnouncementView$initView$1(this));
    }

    public final void initWebView() {
        PMWebview pMWebview = (PMWebview) _$_findCachedViewById(R.id.wvNotice);
        String str = "wvNotice";
        Intrinsics.checkNotNullExpressionValue(pMWebview, str);
        WebSettings settings = pMWebview.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "wvNotice.settings");
        settings.setUseWideViewPort(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowContentAccess(true);
        settings.setAppCacheEnabled(true);
        settings.setPluginState(PluginState.ON);
        ((PMWebview) _$_findCachedViewById(R.id.wvNotice)).setLayerType(1, null);
        pMWebview = (PMWebview) _$_findCachedViewById(R.id.wvNotice);
        Intrinsics.checkNotNullExpressionValue(pMWebview, str);
        pMWebview.setScrollBarStyle(0);
        pMWebview = (PMWebview) _$_findCachedViewById(R.id.wvNotice);
        Intrinsics.checkNotNullExpressionValue(pMWebview, str);
        pMWebview.setVerticalScrollBarEnabled(true);
        pMWebview = (PMWebview) _$_findCachedViewById(R.id.wvNotice);
        Intrinsics.checkNotNullExpressionValue(pMWebview, str);
        pMWebview.setHorizontalScrollBarEnabled(false);
        pMWebview = (PMWebview) _$_findCachedViewById(R.id.wvNotice);
        Intrinsics.checkNotNullExpressionValue(pMWebview, str);
        pMWebview.setWebViewClient(new AnnouncementView$initWebView$1(this));
    }
}
