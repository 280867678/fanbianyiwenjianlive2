package com.hex.wanshiwu.module.detail;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.hex.wanshiwu.base.BaseActivityWithNavBar;
import com.hex.wanshiwu.base.ContainerActivityWithNavbar;
import com.hex.wanshiwu.module.webview.WebViewFragment;
import com.hex.wanshiwu.module.webview.dto.WebArgs;
import com.hex.wanshiwu.ui.CommonNavBar;
import com.swift.sandhook.xposedcompat.methodgen.HookerDexMaker;

/* loaded from: classes2.dex */
public class DetailBridWebView extends WebViewFragment {

    /* renamed from: oa */
    public BaseActivityWithNavBar f28665oa;

    /* renamed from: pa */
    public WebArgs f28666pa;

    @Override // com.hex.wanshiwu.module.webview.WebViewFragment, com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Na */
    public void mo14776Na() {
        m14773Qa();
    }

    @Override // com.hex.wanshiwu.base.ContainerBaseFragment, com.hex.wanshiwu.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9105a(Context context) {
        super.mo9105a(context);
        this.f28665oa = (BaseActivityWithNavBar) context;
    }

    @Override // com.hex.wanshiwu.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(Bundle bundle) {
        Bundle j = m38714j();
        if (j != null) {
            this.f28666pa = (WebArgs) j.getParcelable(HookerDexMaker.PARAMS_FIELD_NAME_ARGS);
        }
        super.mo362c(bundle);
        ContainerActivityWithNavbar.issOpen = true;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
    }

    @Override // com.hex.wanshiwu.module.webview.WebViewFragment, com.hex.wanshiwu.base.ContainerBaseFragment
    /* renamed from: a */
    public void mo14758a(CommonNavBar commonNavBar) {
        super.mo14758a(commonNavBar);
        if (!this.f28666pa.f28701d.isEmpty()) {
            this.f28540ea.setTitle(this.f28666pa.f28701d);
        }
    }

    @Override // com.hex.wanshiwu.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(View view, Bundle bundle) {
        super.mo9235a(view, bundle);
        WebArgs webArgs = this.f28666pa;
        if (webArgs != null && !TextUtils.isEmpty(webArgs.f28700c)) {
            this.mWebView.loadUrl(this.f28666pa.f28700c);
        }
    }
}
