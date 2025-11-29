package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMLog;
import org.repackage.com.heytap.openid.sdk.OpenIDSDK;

/* renamed from: com.umeng.analytics.pro.ah */
/* loaded from: classes.dex */
public class C6441ah implements AbstractC6576z {

    /* renamed from: a */
    private boolean f23940a = false;

    @Override // com.umeng.analytics.pro.AbstractC6576z
    /* renamed from: a */
    public String mo23512a(Context context) {
        try {
            if (!this.f23940a) {
                OpenIDSDK.m32795a(context);
                this.f23940a = true;
            }
            if (OpenIDSDK.m32796a()) {
                return OpenIDSDK.m32798c(context);
            }
            UMLog.mutlInfo(2, "当前设备不支持获取OAID");
            return null;
        } catch (Exception unused) {
            UMLog.mutlInfo(2, "未检测到您集成OAID SDK包");
            return null;
        }
    }
}
