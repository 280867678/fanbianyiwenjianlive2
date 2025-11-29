package com.wasai.apk.p433h;

import android.content.Context;
import com.tencent.cos.xml.CosXmlService;
import com.tencent.cos.xml.CosXmlServiceConfig;

/* renamed from: com.wasai.apk.h.b */
/* loaded from: classes2.dex */
public class QServiceCfg {

    /* renamed from: b */
    private static volatile QServiceCfg f22996b;

    /* renamed from: a */
    private CosXmlService f22997a;

    /* renamed from: a */
    public static QServiceCfg m3977a(Context context) {
        if (f22996b == null) {
            synchronized (QServiceCfg.class) {
                if (f22996b == null) {
                    f22996b = new QServiceCfg(context);
                }
            }
        }
        return f22996b;
    }

    private QServiceCfg(Context context) {
        this.f22997a = new CosXmlService(context, new CosXmlServiceConfig.Builder().isHttps(false).setAppidAndRegion("1306294050", "ap-nanjing").setDebuggable(true).builder(), new LocalCredentialProvider("AKIDNaYGitnQmsnVx83i6D2e05tRiiRt5VfY", "e17wUllUw71e06vUlmX1EApCI7gy1oLc", 600L));
    }

    /* renamed from: a */
    public CosXmlService m3978a() {
        return this.f22997a;
    }
}
