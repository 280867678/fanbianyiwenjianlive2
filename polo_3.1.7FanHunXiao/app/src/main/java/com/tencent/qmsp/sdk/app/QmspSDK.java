package com.tencent.qmsp.sdk.app;

import android.content.Context;
import com.tencent.qmsp.sdk.p040a.C3481c;
import com.tencent.qmsp.sdk.p041b.AbstractC3498f;
import com.tencent.qmsp.sdk.p042c.C3517f;
import com.tencent.qmsp.sdk.p045f.C3569g;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* loaded from: classes2.dex */
public class QmspSDK extends AbstractC6080a {
    public static String getQmspVer() {
        return C3481c.m12384d();
    }

    public static boolean getSDKIsAlive() {
        if (AbstractC6080a.getTaskStatus()) {
            return C3488b.m12362e().m12368a();
        }
        return false;
    }

    public static int sendCmdToLib(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        return C3517f.m12275i().m12296a(i, i2, i3, objArr, objArr2);
    }

    public static void setLogcat(boolean z) {
        C3569g.m12122a(z);
    }

    public static int startQmsp(Context context, String str, String str2, String str3, String str4) {
        return AbstractC6080a.login(context, str, str2, str3, str4);
    }

    public static int startQmsp(Context context, String str, String str2, String str3, String str4, AbstractC3498f fVar) {
        return AbstractC6080a.login(context, str, str2, str3, str4, fVar);
    }

    public static void stopQmsp() {
        AbstractC6080a.logout();
    }
}
