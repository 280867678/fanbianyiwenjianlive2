package com.umeng.weixin.handler;

import android.os.Bundle;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p418c.C16302a;
import com.umeng.socialize.utils.C16506e;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.weixin.handler.m */
/* loaded from: classes5.dex */
public class RunnableC16544m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ StringBuilder f51953a;

    /* renamed from: b */
    final /* synthetic */ UMAuthListener f51954b;

    /* renamed from: c */
    final /* synthetic */ UmengWXHandler f51955c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16544m(UmengWXHandler umengWXHandler, StringBuilder sb, UMAuthListener uMAuthListener) {
        this.f51955c = umengWXHandler;
        this.f51953a = sb;
        this.f51954b = uMAuthListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle d;
        PlatformConfig.APPIDPlatform aPPIDPlatform;
        PlatformConfig.APPIDPlatform aPPIDPlatform2;
        String a = C16549r.m22405a(this.f51953a.toString());
        try {
            Map<String, String> d2 = C16506e.m22526d(a);
            if (d2 == null || d2.size() == 0) {
                this.f51955c.m22425t();
            }
            d = this.f51955c.m22437d(a);
            this.f51955c.m22463a(d);
            aPPIDPlatform = this.f51955c.f51923h;
            d2.put("aid", aPPIDPlatform.appId);
            aPPIDPlatform2 = this.f51955c.f51923h;
            d2.put(C16398a.f51326u, aPPIDPlatform2.appkey);
            d2.put("uid", d2.get("openid"));
            d2.put(C16398a.f51324s, d2.get(C16398a.f51324s));
            C16302a.m23290a(new RunnableC16545n(this, d2));
        } catch (Exception unused) {
        }
    }
}
