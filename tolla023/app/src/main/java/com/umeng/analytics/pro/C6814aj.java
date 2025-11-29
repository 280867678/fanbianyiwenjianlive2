package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMLog;
import org.repackage.com.vivo.identifier.IdentifierManager;

/* renamed from: com.umeng.analytics.pro.aj */
/* loaded from: classes2.dex */
public class C6814aj implements AbstractC6945z {
    @Override // com.umeng.analytics.pro.AbstractC6945z
    /* renamed from: a */
    public String mo3596a(Context context) {
        String str = null;
        try {
            if (!IdentifierManager.m45a(context)) {
                UMLog.mutlInfo(2, "当前设备不支持获取OAID");
            } else {
                str = IdentifierManager.m43b(context);
            }
        } catch (Exception unused) {
            UMLog.mutlInfo(2, "未检测到您集成OAID SDK包");
        }
        return str;
    }
}
