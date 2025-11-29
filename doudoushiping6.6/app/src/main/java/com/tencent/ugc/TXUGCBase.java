package com.tencent.ugc;

import android.content.Context;
import com.tencent.liteav.basic.p361c.C12410e;
import com.tencent.liteav.basic.p361c.C12412f;

/* loaded from: classes5.dex */
public class TXUGCBase {
    private static TXUGCBase sInstance;
    private C12410e mUGCLicenseNewCheck;

    public static TXUGCBase getInstance() {
        if (sInstance == null) {
            synchronized (TXUGCBase.class) {
                if (sInstance == null) {
                    sInstance = new TXUGCBase();
                }
            }
        }
        return sInstance;
    }

    private TXUGCBase() {
    }

    public void setLicence(Context context, String str, String str2) {
        this.mUGCLicenseNewCheck = C12410e.m30122a();
        this.mUGCLicenseNewCheck.m30119a(context, str, str2);
    }

    public String getLicenceInfo(Context context) {
        C12412f fVar = new C12412f();
        C12410e.m30122a().m30114a(fVar, context);
        return fVar.f42383a;
    }
}
