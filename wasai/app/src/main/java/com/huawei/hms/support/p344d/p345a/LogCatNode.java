package com.huawei.hms.support.p344d.p345a;

import android.util.Log;
import com.huawei.hms.support.p344d.LogNode;

/* renamed from: com.huawei.hms.support.d.a.a */
/* loaded from: classes.dex */
public class LogCatNode implements LogNode {

    /* renamed from: a */
    private LogNode f16283a;

    @Override // com.huawei.hms.support.p344d.LogNode
    /* renamed from: a */
    public void mo7966a(String str, int i, String str2, String str3) {
        Log.println(i, "HMSSDK_" + str2, str3);
        LogNode cVar = this.f16283a;
        if (cVar != null) {
            cVar.mo7966a(str, i, str2, str3);
        }
    }
}
