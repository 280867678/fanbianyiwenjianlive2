package com.tencent.p387mm.opensdk.diffdev.p390a;

import android.os.Handler;
import android.util.Log;
import com.tencent.p387mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p387mm.opensdk.diffdev.OAuthListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.mm.opensdk.diffdev.a.b */
/* loaded from: classes5.dex */
public final class C13045b implements OAuthListener {

    /* renamed from: ac */
    final /* synthetic */ C13044a f45638ac;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C13045b(C13044a aVar) {
        this.f45638ac = aVar;
    }

    @Override // com.tencent.p387mm.opensdk.diffdev.OAuthListener
    public final void onAuthFinish(OAuthErrCode oAuthErrCode, String str) {
        List list;
        Log.d("MicroMsg.SDK.ListenerWrapper", String.format("onAuthFinish, errCode = %s, authCode = %s", oAuthErrCode.toString(), str));
        this.f45638ac.f45636aa = null;
        ArrayList<OAuthListener> arrayList = new ArrayList();
        list = this.f45638ac.f45635Z;
        arrayList.addAll(list);
        for (OAuthListener oAuthListener : arrayList) {
            oAuthListener.onAuthFinish(oAuthErrCode, str);
        }
    }

    @Override // com.tencent.p387mm.opensdk.diffdev.OAuthListener
    public final void onAuthGotQrcode(String str, byte[] bArr) {
        List list;
        Log.d("MicroMsg.SDK.ListenerWrapper", "onAuthGotQrcode, qrcodeImgPath = " + str);
        ArrayList<OAuthListener> arrayList = new ArrayList();
        list = this.f45638ac.f45635Z;
        arrayList.addAll(list);
        for (OAuthListener oAuthListener : arrayList) {
            oAuthListener.onAuthGotQrcode(str, bArr);
        }
    }

    @Override // com.tencent.p387mm.opensdk.diffdev.OAuthListener
    public final void onQrcodeScanned() {
        Handler handler;
        Handler handler2;
        Log.d("MicroMsg.SDK.ListenerWrapper", "onQrcodeScanned");
        handler = this.f45638ac.handler;
        if (handler != null) {
            handler2 = this.f45638ac.handler;
            handler2.post(new RunnableC13046c(this));
        }
    }
}
