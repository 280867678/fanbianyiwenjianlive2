package com.umeng.socialize.weixin.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.utils.C16504c;
import com.umeng.weixin.handler.UmengWXHandler;
import com.umeng.weixin.p432a.AbstractC16521b;
import com.umeng.weixin.p432a.AbstractC16522c;
import com.umeng.weixin.p432a.AbstractC16525f;

/* loaded from: classes5.dex */
public abstract class WXCallbackActivity extends Activity implements AbstractC16525f {

    /* renamed from: b */
    private final String f51865b = WXCallbackActivity.class.getSimpleName();

    /* renamed from: a */
    protected UmengWXHandler f51864a = null;

    /* renamed from: a */
    protected void m22485a(Intent intent) {
        this.f51864a.m22431i().m22483a(intent, this);
    }

    @Override // com.umeng.weixin.p432a.AbstractC16525f
    /* renamed from: a */
    public void mo22420a(AbstractC16521b bVar) {
        UmengWXHandler umengWXHandler = this.f51864a;
        if (umengWXHandler != null) {
            umengWXHandler.m22432g().mo22420a(bVar);
        }
        finish();
    }

    @Override // com.umeng.weixin.p432a.AbstractC16525f
    /* renamed from: a */
    public void mo22419a(AbstractC16522c cVar) {
        UmengWXHandler umengWXHandler = this.f51864a;
        if (!(umengWXHandler == null || cVar == null)) {
            try {
                umengWXHandler.m22432g().mo22419a(cVar);
            } catch (Exception unused) {
            }
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UMShareAPI uMShareAPI = UMShareAPI.get(getApplicationContext());
        C16504c.m22575c("WXCallbackActivity");
        this.f51864a = (UmengWXHandler) uMShareAPI.getHandler(SHARE_MEDIA.WEIXIN);
        this.f51864a.mo22464a(getApplicationContext(), PlatformConfig.getPlatform(SHARE_MEDIA.WEIXIN));
        m22485a(getIntent());
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f51864a = (UmengWXHandler) UMShareAPI.get(getApplicationContext()).getHandler(SHARE_MEDIA.WEIXIN);
        String str = this.f51865b;
        C16504c.m22577b(str, "handleid=" + this.f51864a);
        this.f51864a.mo22464a(getApplicationContext(), PlatformConfig.getPlatform(SHARE_MEDIA.WEIXIN));
        m22485a(intent);
    }
}
