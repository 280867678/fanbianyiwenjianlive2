package com.one.tomato.thirdpart.webapp;

import android.os.Bundle;
import android.support.annotation.Nullable;
import com.gen.mh.webapp_extensions.fragments.MainFragment;

/* loaded from: classes3.dex */
public class WebFragment extends MainFragment {
    @Override // com.gen.mh.webapp_extensions.fragments.MainFragment, com.gen.mh.webapp_extensions.fragments.WebAppFragment, com.gen.mh.webapps.WebViewLaunchFragment, android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.gen.mh.webapp_extensions.fragments.MainFragment, com.gen.mh.webapp_extensions.fragments.WebAppFragment, com.gen.mh.webapps.WebViewLaunchFragment, com.gen.mh.webapps.listener.IWebFragmentController
    public void initializerPlugins() {
        super.initializerPlugins();
        registerPlugin(new AppToolsPlugin());
    }
}
