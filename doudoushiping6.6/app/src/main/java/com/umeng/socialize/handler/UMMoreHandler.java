package com.umeng.socialize.handler;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.umeng.socialize.Config;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.utils.C16506e;

/* loaded from: classes5.dex */
public class UMMoreHandler extends UMSSOHandler {

    /* renamed from: a */
    private Activity f51108a;

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo22464a(Context context, PlatformConfig.Platform platform) {
        super.mo22464a(context, platform);
        this.f51108a = (Activity) context;
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public boolean mo22461a(ShareContent shareContent, UMShareListener uMShareListener) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        if (shareContent.mMedia == null || !(shareContent.mMedia instanceof UMImage)) {
            intent.setType("text/plain");
        } else {
            intent.setType("image/*");
            UMImage uMImage = (UMImage) shareContent.mMedia;
            if (uMImage.m23099j().getPath() != null) {
                intent.putExtra("android.intent.extra.STREAM", C16506e.m22531b(m23125k(), uMImage.m23099j().getPath()));
            }
        }
        intent.putExtra("android.intent.extra.SUBJECT", shareContent.subject);
        intent.putExtra("android.intent.extra.TEXT", shareContent.mText);
        Intent createChooser = Intent.createChooser(intent, Config.MORE_TITLE);
        createChooser.addFlags(C16398a.f51297ad);
        try {
            if (this.f51108a != null && !this.f51108a.isFinishing()) {
                this.f51108a.startActivity(createChooser);
            }
            uMShareListener.onResult(SHARE_MEDIA.MORE);
            return true;
        } catch (Exception e) {
            uMShareListener.onError(SHARE_MEDIA.MORE, e);
            return true;
        }
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: f */
    public void mo22434f() {
        super.mo22434f();
        this.f51108a = null;
    }
}
