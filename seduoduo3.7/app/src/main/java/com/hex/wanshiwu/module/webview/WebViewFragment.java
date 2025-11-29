package com.hex.wanshiwu.module.webview;

import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.base.BaseActivityWithNavBar;
import com.hex.wanshiwu.base.ContainerActivityWithNavbar;
import com.hex.wanshiwu.base.ContainerBaseFragment;
import com.hex.wanshiwu.http.api.AppApi;
import com.hex.wanshiwu.ui.CommonNavBar;
import com.hex.wanshiwu.util.RouterUtil;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class WebViewFragment extends ContainerBaseFragment {
    public LinearLayout btn_back;

    /* renamed from: la */
    public Uri f28693la;
    public SwipeRefreshLayout mSwipeRefreshLayout;
    public BDWebView mWebView;
    public ProgressBar progressBar;
    public LinearLayout tabHead_title;
    public TextView txtTitle;

    /* renamed from: ka */
    public boolean f28692ka = false;

    /* renamed from: ma */
    public boolean f28694ma = true;

    /* renamed from: na */
    public boolean f28695na = false;

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ja */
    public void mo14760Ja() {
    }

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ma */
    public int mo14759Ma() {
        return R.layout.fragment_webview_bd;
    }

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Na */
    public void mo14776Na() {
        m14773Qa();
    }

    /* renamed from: Oa */
    public void m14775Oa() {
        this.mWebView.clearHistory();
    }

    /* renamed from: Pa */
    public BaseActivityWithNavBar m14774Pa() {
        return this.f28541fa;
    }

    /* renamed from: Qa */
    public void m14773Qa() {
        m14770Ta();
        if (!this.mWebView.getUrl().contains("wx_jspay_page") || this.f28695na) {
            m14772Ra();
        } else {
            this.f28695na = true;
        }
    }

    /* renamed from: Ra */
    public void m14772Ra() {
        m14770Ta();
        try {
            if (this.f28693la.toString().equals("")) {
                ContainerActivityWithNavbar.issOpen = false;
                this.f28537ba.finish();
            }
            if (this.mWebView.canGoBack()) {
                this.mWebView.goBack();
                return;
            }
            ContainerActivityWithNavbar.issOpen = false;
            this.f28537ba.finish();
            if (m38694t() != null) {
                m38694t().m38596L();
            }
        } catch (Exception unused) {
            this.f28537ba.finish();
        }
    }

    /* renamed from: Sa */
    public boolean m14771Sa() {
        return this.f28692ka;
    }

    /* renamed from: Ta */
    public final boolean m14770Ta() {
        return true;
    }

    /* renamed from: Ua */
    public void m14769Ua() {
        this.txtTitle.setText(this.mWebView.getTitle());
        m14770Ta();
    }

    /* renamed from: Va */
    public void m14768Va() {
    }

    /* renamed from: c */
    public void m14764c(String str) {
    }

    /* renamed from: e */
    public /* synthetic */ void m14762e(View view) {
        m14773Qa();
    }

    @Override // com.hex.wanshiwu.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: ja */
    public void mo10742ja() {
        BDWebView bDWebView = this.mWebView;
        if (bDWebView != null) {
            bDWebView.removeAllViews();
            this.mWebView.destroy();
        }
        super.mo10742ja();
    }

    /* renamed from: n */
    public void m14761n(boolean z) {
        this.f28692ka = z;
    }

    /* renamed from: a */
    public final void m14766a(final SwipeRefreshLayout swipeRefreshLayout) {
        swipeRefreshLayout.setColorSchemeResources(R.color.colorPrimary, R.color.colorPrimary, R.color.colorPrimary, R.color.colorPrimary, R.color.colorPrimary);
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.hex.wanshiwu.module.webview.WebViewFragment.1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            /* renamed from: a */
            public void mo10727a() {
                WebViewFragment webViewFragment = WebViewFragment.this;
                webViewFragment.mo14758a(webViewFragment.f28540ea);
                swipeRefreshLayout.setRefreshing(false);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: e */
    public void mo14763e(Bundle bundle) {
        super.mo14763e(bundle);
    }

    @Override // com.hex.wanshiwu.base.ContainerBaseFragment
    /* renamed from: a */
    public void mo14758a(CommonNavBar commonNavBar) {
        this.mWebView.m14779a(this, this.progressBar);
        this.mWebView.setNetworkAvailable(true);
        CommonNavBar commonNavBar2 = this.f28540ea;
        if (commonNavBar2 != null) {
            commonNavBar2.setVisibility(0);
            this.f28540ea.setTitle(this.mWebView.getTitle());
            this.f28540ea.setOnNavbarClickListener(new CommonNavBar.OnNavBarClicked() { // from class: com.hex.wanshiwu.module.webview.WebViewFragment.2
                @Override // com.hex.wanshiwu.p344ui.CommonNavBar.OnNavBarClicked
                /* renamed from: a */
                public void mo14731a() {
                    WebViewFragment.this.m14773Qa();
                }

                @Override // com.hex.wanshiwu.p344ui.CommonNavBar.OnNavBarClicked
                /* renamed from: b */
                public void mo14730b() {
                }
            });
        }
        this.f28537ba.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        if (!ContainerActivityWithNavbar.issOpen) {
            this.btn_back.setVisibility(8);
        }
        this.btn_back.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.c.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebViewFragment.this.m14762e(view);
            }
        });
        m14766a(this.mSwipeRefreshLayout);
        this.mWebView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.hex.wanshiwu.module.webview.WebViewFragment.3
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                return false;
            }
        });
        this.mWebView.setOnKeyListener(new View.OnKeyListener() { // from class: com.hex.wanshiwu.module.webview.WebViewFragment.4
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0 || i != 4) {
                    return false;
                }
                WebViewFragment.this.m14773Qa();
                return false;
            }
        });
    }

    /* renamed from: a */
    public void m14767a(Uri uri) {
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "http://playlw.com");
        this.mWebView.loadUrl(uri.toString(), hashMap);
        if (!uri.toString().contains(AppApi.f28662a) || !this.f28694ma) {
            this.f28694ma = false;
        } else {
            this.f28693la = uri;
        }
        String url = this.mWebView.getUrl();
        if (url.contains(AppApi.f28662a + "/" + RouterUtil.f28737a + "/?cat=")) {
            this.btn_back.setVisibility(8);
        }
    }
}
