package com.slzhibo.library.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.blankj.utilcode.util.ToastUtils;

public class LiveInfoUtils {
    private String mCheckUrl = "";

    /* access modifiers changed from: private */
    public static class SingletonHolder {
        private static final LiveInfoUtils INSTANCE = new LiveInfoUtils();

        private SingletonHolder() {
        }
    }

    public static LiveInfoUtils getSingleton() {
        return SingletonHolder.INSTANCE;
    }

    public void setCheckUrl(String str) {
        this.mCheckUrl = str;
    }

    public void startCheckUrl(Context context) {
        if (!TextUtils.isEmpty(this.mCheckUrl)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.mCheckUrl));
            intent.setFlags(268435456);
            context.startActivity(intent);
            return;
        }
        ToastUtils.showLong("群链接信息错误，请联系客服");
    }
}
