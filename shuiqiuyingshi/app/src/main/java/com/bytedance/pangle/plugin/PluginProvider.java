package com.bytedance.pangle.plugin;

import com.bytedance.pangle.download.PluginDownloadBean;
import java.io.File;
import java.util.List;

/* loaded from: classes7.dex */
public interface PluginProvider {
    File provideBuiltInPlugin();

    List<PluginDownloadBean> providePluginConfig();

    boolean useLocalPlugin();
}
