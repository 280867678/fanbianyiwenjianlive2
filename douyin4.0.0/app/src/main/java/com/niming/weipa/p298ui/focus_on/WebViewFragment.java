package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.browser.BaseWebView;
import com.niming.weipa.p298ui.focus_on.manager.CommonWebViewControl;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WebViewFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0016"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/WebViewFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "commonWebViewControl", "Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;", "getCommonWebViewControl", "()Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;", "setCommonWebViewControl", "(Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;)V", "getViewRes", "", "initView", "", "view", "Landroid/view/View;", "loadWebView", "url", "", "onClick", "v", "onDestroy", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.ae  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class WebViewFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5588a f30149j = new C5588a(null);
    @Nullable

    /* renamed from: k */
    private CommonWebViewControl f30150k;

    /* renamed from: l */
    private HashMap f30151l;

    /* renamed from: a */
    public View m10028a(int i) {
        if (this.f30151l == null) {
            this.f30151l = new HashMap();
        }
        View view = (View) this.f30151l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30151l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_webview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m10024s();
    }

    /* renamed from: s */
    public void m10024s() {
        HashMap hashMap = this.f30151l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m10027a(@Nullable CommonWebViewControl aVar) {
        this.f30150k = aVar;
    }

    @Nullable
    /* renamed from: r */
    public final CommonWebViewControl m10025r() {
        return this.f30150k;
    }

    /* compiled from: WebViewFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/WebViewFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/WebViewFragment;", "url", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ae$a */
    /* loaded from: classes2.dex */
    public static final class C5588a {
        private C5588a() {
        }

        public /* synthetic */ C5588a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WebViewFragment m10023a(@NotNull String url) {
            Intrinsics.checkParameterIsNotNull(url, "url");
            Bundle bundle = new Bundle();
            bundle.putString("url", url);
            WebViewFragment aeVar = new WebViewFragment();
            aeVar.setArguments(bundle);
            return aeVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("url") : null;
        if (string != null) {
            m10026b(string);
        }
    }

    /* compiled from: WebViewFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/WebViewFragment$loadWebView$1", "Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl$WebViewClientListener;", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ae$b */
    /* loaded from: classes2.dex */
    public static final class C5589b implements CommonWebViewControl.AbstractC5600b {
        C5589b() {
        }

        @Override // com.niming.weipa.p298ui.focus_on.manager.CommonWebViewControl.AbstractC5600b
        /* renamed from: a */
        public void mo9976a(@NotNull WebView view, @NotNull String url, @NotNull Bitmap favicon) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            Intrinsics.checkParameterIsNotNull(favicon, "favicon");
            WebViewFragment aeVar = WebViewFragment.this;
            aeVar.setStatusLoading((BaseWebView) aeVar.m10028a(C5205R.C5207id.baseWebView));
        }

        @Override // com.niming.weipa.p298ui.focus_on.manager.CommonWebViewControl.AbstractC5600b
        /* renamed from: a */
        public void mo9977a(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            WebViewFragment.this.setStatusComplete();
        }
    }

    /* renamed from: b */
    private final void m10026b(String str) {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BaseWebView baseWebView = (BaseWebView) m10028a(C5205R.C5207id.baseWebView);
        Intrinsics.checkExpressionValueIsNotNull(baseWebView, "baseWebView");
        this.f30150k = new CommonWebViewControl(activity, str, baseWebView);
        CommonWebViewControl aVar = this.f30150k;
        if (aVar != null) {
            aVar.m9988b(new C5589b());
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f30150k = null;
    }
}
