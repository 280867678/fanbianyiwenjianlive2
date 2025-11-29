package com.hex.wanshiwu.v2.main.fragment;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aiyouni.sdd67.R;
import com.github.ybq.android.spinkit.SpinKitView;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.webview.LJRWebViewChromeClient;
import com.hex.wanshiwu.v2.webview.LJRWebViewClient;
import com.hex.wanshiwu.v2.webview.WebViewLoadProgressListener;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: TuiJianFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.main.fragment.TuiJianFragment */
/* loaded from: classes2.dex */
public final class TuiJianFragment extends BaseFragment implements WebViewLoadProgressListener {
    @NotNull

    /* renamed from: da */
    public static final Companion f29260da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f29261ea;
    @NotNull

    /* renamed from: fa */
    public String f29262fa = "";
    @NotNull

    /* renamed from: ga */
    public final LJRWebViewChromeClient f29263ga = new LJRWebViewChromeClient();

    /* compiled from: TuiJianFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.main.fragment.TuiJianFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final Fragment m14383a(@NotNull String url) {
            Intrinsics.m3923c(url, "url");
            Bundle bundle = new Bundle();
            TuiJianFragment tuiJianFragment = new TuiJianFragment();
            bundle.putString("key_url", url);
            tuiJianFragment.m38703m(bundle);
            return tuiJianFragment;
        }
    }

    public TuiJianFragment() {
        String simpleName = TuiJianFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "TuiJianFragment::class.java.simpleName");
        this.f29261ea = simpleName;
    }

    /* renamed from: a */
    public static final void m14385a(TuiJianFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14386Na();
    }

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final Fragment m14384c(@NotNull String str) {
        return f29260da.m14383a(str);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_tui_jian;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m14388La();
        m14387Ma();
        m14386Na();
    }

    /* renamed from: La */
    public final void m14388La() {
        View R = m38794R();
        View view = null;
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setColorSchemeColors(Color.rgb(47, (int) TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 189));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.swipe_refresh_layout);
        }
        ((SwipeRefreshLayout) view).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: c.c.a.g.b.a.t
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            /* renamed from: a */
            public final void mo10727a() {
                TuiJianFragment.m14385a(TuiJianFragment.this);
            }
        });
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: Ma */
    public final void m14387Ma() {
        this.f29263ga.m8842a(this);
        View R = m38794R();
        View view = null;
        ((WebView) (R == null ? null : R.findViewById(C5413R.C5417id.webview))).setWebChromeClient(this.f29263ga);
        View R2 = m38794R();
        View findViewById = R2 == null ? null : R2.findViewById(C5413R.C5417id.webview);
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        ((WebView) findViewById).setWebViewClient(new LJRWebViewClient(Ca));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.webview);
        }
        WebSettings settings = ((WebView) view).getSettings();
        settings.setUseWideViewPort(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setDomStorageEnabled(true);
        settings.setUserAgentString(Intrinsics.m3930a(settings.getUserAgentString(), (Object) "_ljr"));
        settings.setJavaScriptEnabled(true);
    }

    /* renamed from: Na */
    public final void m14386Na() {
        if (this.f29262fa.length() > 0) {
            View R = m38794R();
            ((WebView) (R == null ? null : R.findViewById(C5413R.C5417id.webview))).loadUrl(this.f29262fa);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("key_url", "");
            Intrinsics.m3926b(string, "getString(KEY_URL, \"\")");
            this.f29262fa = string;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: la */
    public void mo9833la() {
        this.f29263ga.m8841b(this);
        super.mo9833la();
    }

    @Override // com.hex.wanshiwu.p345v2.webview.WebViewLoadProgressListener
    /* renamed from: a */
    public void mo8840a(int i) {
        View view = null;
        if (i == 100) {
            View R = m38794R();
            ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setEnabled(true);
            View R2 = m38794R();
            if (R2 != null) {
                view = R2.findViewById(C5413R.C5417id.webview_loading_view);
            }
            ((SpinKitView) view).setVisibility(8);
            return;
        }
        View R3 = m38794R();
        ((SwipeRefreshLayout) (R3 == null ? null : R3.findViewById(C5413R.C5417id.swipe_refresh_layout))).setEnabled(false);
        View R4 = m38794R();
        ((SwipeRefreshLayout) (R4 == null ? null : R4.findViewById(C5413R.C5417id.swipe_refresh_layout))).setRefreshing(false);
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.webview_loading_view);
        }
        ((SpinKitView) view).setVisibility(0);
    }
}
