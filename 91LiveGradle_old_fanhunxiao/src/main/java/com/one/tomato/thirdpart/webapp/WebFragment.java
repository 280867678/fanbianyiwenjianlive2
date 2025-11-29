package com.one.tomato.thirdpart.webapp;

import android.os.Bundle;
import android.support.annotation.Nullable;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;

public class WebFragment extends MainFragment {
    @Override // android.support.p002v4.app.Fragment, com.gen.p060mh.webapp_extensions.fragments.MainFragment, com.gen.p060mh.webapps.WebViewLaunchFragment, com.gen.p060mh.webapp_extensions.fragments.WebAppFragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.gen.p060mh.webapps.listener.IWebFragmentController, com.gen.p060mh.webapp_extensions.fragments.MainFragment, com.gen.p060mh.webapps.WebViewLaunchFragment, com.gen.p060mh.webapp_extensions.fragments.WebAppFragment
    public void initializerPlugins() {
        super.initializerPlugins();
        registerPlugin(new AppToolsPlugin());
    }
}
