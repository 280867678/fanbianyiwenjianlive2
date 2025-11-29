package com.wasai.apk.p435im;

import com.tencent.qcloud.tim.uikit.TUIKit;
import com.tencent.qcloud.tim.uikit.config.GeneralConfig;
import com.tencent.qcloud.tim.uikit.config.TUIKitConfigs;
import com.wasai.apk.base.AppManager;

/* renamed from: com.wasai.apk.im.b */
/* loaded from: classes2.dex */
public class ConfigHelper {
    /* renamed from: a */
    public TUIKitConfigs m3948a() {
        GeneralConfig generalConfig = new GeneralConfig();
        generalConfig.setShowRead(true);
        generalConfig.setAppCacheDir(AppManager.m4489h().getFilesDir().getPath());
        TUIKit.getConfigs().setGeneralConfig(generalConfig);
        return TUIKit.getConfigs();
    }
}
