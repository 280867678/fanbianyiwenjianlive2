package com.one.tomato.utils.foreground;

import android.app.Activity;
import com.one.tomato.entity.LockScreenRecodeInfo;
import com.one.tomato.utils.DataUploadUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.UserInfoManager;
import com.one.tomato.utils.foreground.ForegroundCallbacks;

/* loaded from: classes3.dex */
public class ForegroundUtil {
    private static ForegroundUtil foregroundUtil;
    private long appResumeTime = System.currentTimeMillis();

    private ForegroundUtil() {
        new LockScreenRecodeInfo();
    }

    public static ForegroundUtil getInstance() {
        if (foregroundUtil == null) {
            synchronized (ForegroundUtil.class) {
                if (foregroundUtil == null) {
                    foregroundUtil = new ForegroundUtil();
                }
            }
        }
        return foregroundUtil;
    }

    public void addListener() {
        ForegroundCallbacks.get().addListener(new ForegroundCallbacks.Listener() { // from class: com.one.tomato.utils.foreground.ForegroundUtil.1
            @Override // com.one.tomato.utils.foreground.ForegroundCallbacks.Listener
            public void onBecameForeground(Activity activity) {
                LogUtil.i("当前程序切换到前台");
                ForegroundUtil.this.appResumeTime = System.currentTimeMillis();
            }

            @Override // com.one.tomato.utils.foreground.ForegroundCallbacks.Listener
            public void onBecameBackground(Activity activity) {
                LogUtil.i("当前程序切换到后台");
                DataUploadUtil.uploadUseTime();
                UserInfoManager.requestUserInfo(false);
            }
        });
    }

    public long getAppResumeTime() {
        return this.appResumeTime;
    }
}
