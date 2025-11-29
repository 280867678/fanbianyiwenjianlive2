package com.umeng.p412qq.handler;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.p412qq.p413a.AbstractC16235d;
import com.umeng.p412qq.p413a.C16241j;
import com.umeng.p412qq.p413a.C16244l;
import com.umeng.socialize.Config;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.p418c.C16302a;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16508g;

/* renamed from: com.umeng.qq.handler.UmengQZoneHandler */
/* loaded from: classes5.dex */
public class UmengQZoneHandler extends UmengQBaseHandler {

    /* renamed from: S */
    private UmengQQPreferences f50637S;

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: d */
    public boolean mo22440d() {
        return false;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: e */
    public int mo23128e() {
        return 10104;
    }

    @Override // com.umeng.p412qq.handler.UmengQBaseHandler, com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo22464a(Context context, PlatformConfig.Platform platform) {
        super.mo22464a(context, platform);
        this.f50637S = new UmengQQPreferences(context, SHARE_MEDIA.QQ.toString());
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public boolean mo22461a(ShareContent shareContent, final UMShareListener uMShareListener) {
        UmengQZoneShareContent umengQZoneShareContent = new UmengQZoneShareContent(shareContent);
        if (uMShareListener != null) {
            this.f50587f = uMShareListener;
        }
        if (this.f50586e == null) {
            C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQZoneHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    UMShareListener b = UmengQZoneHandler.this.m23129b(uMShareListener);
                    SHARE_MEDIA share_media = SHARE_MEDIA.QZONE;
                    b.onError(share_media, new Throwable(UmengErrorCode.ShareFailed.getMessage() + C16508g.m22508a(Config.isUmengQQ.booleanValue())));
                }
            });
            return false;
        }
        if (!mo22444c()) {
            if (Config.isJumptoAppStore) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(C16310c.f50896j));
                this.f51137Q.get().startActivity(intent);
            }
            C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQZoneHandler.2
                @Override // java.lang.Runnable
                public void run() {
                    UmengQZoneHandler.this.m23129b(uMShareListener).onError(SHARE_MEDIA.QZONE, new Throwable(UmengErrorCode.NotInstall.getMessage()));
                }
            });
        }
        Bundle a = umengQZoneShareContent.m23415a(m23123m().getAppName());
        final String string = a.getString("error");
        if (!TextUtils.isEmpty(string)) {
            C16302a.m23290a(new Runnable() { // from class: com.umeng.qq.handler.UmengQZoneHandler.3
                @Override // java.lang.Runnable
                public void run() {
                    UMShareListener b = UmengQZoneHandler.this.m23129b(uMShareListener);
                    SHARE_MEDIA share_media = SHARE_MEDIA.QZONE;
                    b.onError(share_media, new Throwable(UmengErrorCode.ShareFailed.getMessage() + string));
                }
            });
            return false;
        }
        if (this.f51137Q.get() != null && !this.f51137Q.get().isFinishing()) {
            this.f50586e.m23484b(this.f51137Q.get(), a, m23420a(this.f50587f));
        }
        return false;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: c */
    public boolean mo22444c() {
        return this.f51137Q.get() == null || this.f51137Q.get().isFinishing() || this.f50586e.m23492a(this.f51137Q.get());
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo23132a(int i, int i2, Intent intent) {
        if (i == 10104) {
            C16241j.m23493a(i, i2, intent, m23420a(this.f50587f));
        }
    }

    /* renamed from: a */
    public AbstractC16235d m23420a(final UMShareListener uMShareListener) {
        return new AbstractC16235d() { // from class: com.umeng.qq.handler.UmengQZoneHandler.4
            @Override // com.umeng.p412qq.p413a.AbstractC16235d
            /* renamed from: a */
            public void mo23417a(Object obj) {
                UmengQZoneHandler.this.m23129b(uMShareListener).onResult(SHARE_MEDIA.QZONE);
            }

            @Override // com.umeng.p412qq.p413a.AbstractC16235d
            /* renamed from: a */
            public void mo23418a(C16244l lVar) {
                UMShareListener b = UmengQZoneHandler.this.m23129b(uMShareListener);
                SHARE_MEDIA share_media = SHARE_MEDIA.QZONE;
                b.onError(share_media, new Throwable(UmengErrorCode.ShareFailed.getMessage() + lVar.f50551b));
            }

            @Override // com.umeng.p412qq.p413a.AbstractC16235d
            /* renamed from: a */
            public void mo23419a() {
                UmengQZoneHandler.this.m23129b(uMShareListener).onCancel(SHARE_MEDIA.QZONE);
            }
        };
    }
}
