package com.gen.p031mh.webapp_extensions.listener;

import java.io.File;

/* renamed from: com.gen.mh.webapp_extensions.listener.CoverOperationListener */
/* loaded from: classes7.dex */
public interface CoverOperationListener {
    void onClose();

    void onRefresh();

    File provideAnimFile();

    String provideConfigData();

    File provideIconFile();
}
