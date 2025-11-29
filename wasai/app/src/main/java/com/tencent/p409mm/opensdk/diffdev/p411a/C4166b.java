package com.tencent.p409mm.opensdk.diffdev.p411a;

import android.os.Handler;
import com.tencent.p409mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p409mm.opensdk.diffdev.OAuthListener;
import com.tencent.p409mm.opensdk.utils.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.mm.opensdk.diffdev.a.b */
/* loaded from: classes.dex */
public final class C4166b implements OAuthListener {

    /* renamed from: f */
    final /* synthetic */ C4165a f18795f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4166b(C4165a aVar) {
        this.f18795f = aVar;
    }

    @Override // com.tencent.p409mm.opensdk.diffdev.OAuthListener
    public final void onAuthFinish(OAuthErrCode oAuthErrCode, String str) {
        List list;
        Log.m5670d("MicroMsg.SDK.ListenerWrapper", String.format("onAuthFinish, errCode = %s, authCode = %s", oAuthErrCode.toString(), str));
        this.f18795f.f18793d = null;
        ArrayList<OAuthListener> arrayList = new ArrayList();
        list = this.f18795f.f18792c;
        arrayList.addAll(list);
        for (OAuthListener oAuthListener : arrayList) {
            oAuthListener.onAuthFinish(oAuthErrCode, str);
        }
    }

    @Override // com.tencent.p409mm.opensdk.diffdev.OAuthListener
    public final void onAuthGotQrcode(String str, byte[] bArr) {
        List list;
        Log.m5670d("MicroMsg.SDK.ListenerWrapper", "onAuthGotQrcode, qrcodeImgPath = " + str);
        ArrayList<OAuthListener> arrayList = new ArrayList();
        list = this.f18795f.f18792c;
        arrayList.addAll(list);
        for (OAuthListener oAuthListener : arrayList) {
            oAuthListener.onAuthGotQrcode(str, bArr);
        }
    }

    @Override // com.tencent.p409mm.opensdk.diffdev.OAuthListener
    public final void onQrcodeScanned() {
        Handler handler;
        Handler handler2;
        Log.m5670d("MicroMsg.SDK.ListenerWrapper", "onQrcodeScanned");
        handler = this.f18795f.handler;
        if (handler != null) {
            handler2 = this.f18795f.handler;
            handler2.post(new RunnableC4167c(this));
        }
    }
}
