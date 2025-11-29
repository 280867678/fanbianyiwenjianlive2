package com.efs.sdk.h5pagesdk;

import android.util.Log;
import android.webkit.JavascriptInterface;

/* loaded from: classes7.dex */
public class UApmJSBridge {
    @JavascriptInterface
    public void sendData(String str) {
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return;
                }
                if (H5Manager.isDebug) {
                    Log.d("sendData", str);
                }
                if (H5Manager.getH5ConfigMananger() == null) {
                    return;
                }
                H5Manager.getH5ConfigMananger().sendData(str);
            } catch (Throwable unused) {
            }
        }
    }

    @JavascriptInterface
    public String getLaunchOptionsSync() {
        if (H5Manager.getH5ConfigMananger() != null) {
            String generateLaunchOptions = H5Manager.getH5ConfigMananger().generateLaunchOptions();
            if (H5Manager.isDebug) {
                Log.d("getLaunchOptionsSync", generateLaunchOptions);
            }
            return generateLaunchOptions;
        }
        if (H5Manager.isDebug) {
            Log.d("getLaunchOptionsSync", "H5Manager.getH5ConfigMananger() is null.");
        }
        return "";
    }
}
