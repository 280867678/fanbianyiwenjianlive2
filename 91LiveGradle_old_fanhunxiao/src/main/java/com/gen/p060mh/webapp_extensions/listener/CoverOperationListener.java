package com.gen.p060mh.webapp_extensions.listener;

import java.io.File;

/* renamed from: com.gen.mh.webapp_extensions.listener.CoverOperationListener */
public interface CoverOperationListener {
    void onClose();

    void onRefresh();

    File provideAnimFile();

    String provideConfigData();

    File provideIconFile();
}
