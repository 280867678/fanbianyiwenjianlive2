package com.tencent.p387mm.opensdk.modelmsg;

import android.os.Bundle;
import android.util.Log;
import com.tencent.p387mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.p387mm.opensdk.p388a.C13040d;

/* renamed from: com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject */
/* loaded from: classes5.dex */
public class WXMiniProgramObject implements WXMediaMessage.IMediaObject {
    private static final String TAG = "MicroMsg.SDK.WXMiniProgramObject";
    public String path;
    public String userName;
    public String webpageUrl;

    @Override // com.tencent.p387mm.opensdk.modelmsg.WXMediaMessage.IMediaObject
    public boolean checkArgs() {
        String str;
        if (C13040d.m27390h(this.webpageUrl)) {
            str = "webPageUrl is null";
        } else if (!C13040d.m27390h(this.userName)) {
            return true;
        } else {
            str = "userName is null";
        }
        Log.e(TAG, str);
        return false;
    }

    @Override // com.tencent.p387mm.opensdk.modelmsg.WXMediaMessage.IMediaObject
    public void serialize(Bundle bundle) {
        bundle.putString("_wxminiprogram_webpageurl", this.webpageUrl);
        bundle.putString("_wxminiprogram_username", this.userName);
        bundle.putString("_wxminiprogram_path", this.path);
    }

    @Override // com.tencent.p387mm.opensdk.modelmsg.WXMediaMessage.IMediaObject
    public int type() {
        return 36;
    }

    @Override // com.tencent.p387mm.opensdk.modelmsg.WXMediaMessage.IMediaObject
    public void unserialize(Bundle bundle) {
        this.webpageUrl = bundle.getString("_wxminiprogram_webpageurl");
        this.userName = bundle.getString("_wxminiprogram_username");
        this.path = bundle.getString("_wxminiprogram_path");
    }
}
