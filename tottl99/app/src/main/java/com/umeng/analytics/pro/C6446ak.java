package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMLog;
import org.repackage.com.miui.deviceid.IdentifierManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.analytics.pro.ak */
/* loaded from: classes.dex */
public class C6446ak implements AbstractC6576z {
    @Override // com.umeng.analytics.pro.AbstractC6576z
    /* renamed from: a */
    public String mo23512a(Context context) {
        String str = null;
        try {
            if (!IdentifierManager.m32830a()) {
                UMLog.mutlInfo(2, "当前设备不支持获取OAID");
            } else {
                str = IdentifierManager.m32831b(context);
            }
        } catch (Exception unused) {
            UMLog.mutlInfo(2, "未检测到您集成OAID SDK包");
        }
        return str;
    }
}
