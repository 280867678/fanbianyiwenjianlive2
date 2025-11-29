package com.wasai.apk.p436j;

import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;

/* renamed from: com.wasai.apk.j.b */
/* loaded from: classes2.dex */
public class BeanParamUtil {
    /* renamed from: a */
    public static String m3922a(int i, int i2) {
        return (i == 1 && i2 == 1) ? "互相关注" : i == 1 ? "已关注" : "关注";
    }

    /* renamed from: a */
    public static String m3923a(int i) {
        if (i == 0) {
            return "";
        }
        String string = AppManager.m4489h().getString(R.string.data_age);
        return String.format(string, i + "");
    }
}
