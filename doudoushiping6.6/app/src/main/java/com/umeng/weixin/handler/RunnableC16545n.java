package com.umeng.weixin.handler;

import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import java.util.Map;

/* renamed from: com.umeng.weixin.handler.n */
/* loaded from: classes5.dex */
class RunnableC16545n implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Map f51956a;

    /* renamed from: b */
    final /* synthetic */ RunnableC16544m f51957b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16545n(RunnableC16544m mVar, Map map) {
        this.f51957b = mVar;
        this.f51956a = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f51956a.get("errcode") != null) {
            this.f51957b.f51955c.m23127e(this.f51957b.f51954b).onError(SHARE_MEDIA.WEIXIN, 0, new Throwable(UmengErrorCode.RequestForUserProfileFailed.getMessage() + ((String) this.f51956a.get("errmsg"))));
            return;
        }
        this.f51957b.f51955c.m23127e(this.f51957b.f51954b).onComplete(SHARE_MEDIA.WEIXIN, 0, this.f51956a);
    }
}
