package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMLog;
import org.repackage.com.heytap.openid.sdk.OpenIDSDK;

/* renamed from: com.umeng.analytics.pro.ah */
/* loaded from: classes.dex */
public class C6468ah implements AbstractC6603z {

    /* renamed from: a */
    private boolean f26101a = false;

    @Override // com.umeng.analytics.pro.AbstractC6603z
    /* renamed from: a */
    public String mo3467a(Context context) {
        try {
            if (!this.f26101a) {
                OpenIDSDK.m99a(context);
                this.f26101a = true;
            }
            if (OpenIDSDK.m100a()) {
                return OpenIDSDK.m97c(context);
            }
            UMLog.mutlInfo(2, "当前设备不支持获取OAID");
            return null;
        } catch (Exception unused) {
            UMLog.mutlInfo(2, "未检测到您集成OAID SDK包");
            return null;
        }
    }
}
