package com.qq.e.comm.managers.devtool;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public class DevTools {

    /* renamed from: a  reason: collision with root package name */
    private String f4092a;

    public String getDemoGameUrl() {
        String str = this.f4092a;
        this.f4092a = null;
        return str;
    }

    public void testDemoGame(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context.getPackageName().equals("com.qq.e.union.demo.union")) {
            this.f4092a = str;
        }
    }
}
