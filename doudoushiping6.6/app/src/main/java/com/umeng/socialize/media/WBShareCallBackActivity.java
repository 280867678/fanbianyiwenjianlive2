package com.umeng.socialize.media;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.handler.SinaSimplyHandler;
import com.umeng.socialize.media.IWeiboHandler;
import com.umeng.socialize.p421e.p424c.AbstractC16318b;
import com.umeng.socialize.utils.C16504c;

/* loaded from: classes5.dex */
public class WBShareCallBackActivity extends Activity implements IWeiboHandler.Response {

    /* renamed from: b */
    private final String f51193b = WBShareCallBackActivity.class.getSimpleName();

    /* renamed from: a */
    protected SinaSimplyHandler f51192a = null;

    /* renamed from: a */
    protected void m23090a(Intent intent) {
        this.f51192a.m23149g().m23263a(intent, this);
    }

    @Override // com.umeng.socialize.media.IWeiboHandler.Response
    /* renamed from: a */
    public void mo23089a(AbstractC16318b bVar) {
        SinaSimplyHandler sinaSimplyHandler = this.f51192a;
        if (sinaSimplyHandler != null) {
            sinaSimplyHandler.m23162a(bVar);
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C16504c.m22575c("WBShareCallBackActivity");
        this.f51192a = (SinaSimplyHandler) UMShareAPI.get(getApplicationContext()).getHandler(SHARE_MEDIA.SINA);
        String str = this.f51193b;
        C16504c.m22577b(str, "handleid=" + this.f51192a);
        this.f51192a.mo22464a(this, PlatformConfig.getPlatform(SHARE_MEDIA.SINA));
        if (getIntent() != null) {
            m23090a(getIntent());
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        UMShareAPI uMShareAPI = UMShareAPI.get(getApplicationContext());
        String str = this.f51193b;
        C16504c.m22577b(str, "handleid=" + this.f51192a);
        this.f51192a = (SinaSimplyHandler) uMShareAPI.getHandler(SHARE_MEDIA.SINA);
        this.f51192a.mo22464a(this, PlatformConfig.getPlatform(SHARE_MEDIA.SINA));
        m23090a(intent);
    }
}
