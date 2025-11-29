package com.tencent.p387mm.opensdk.diffdev.p390a;

import com.tencent.p387mm.opensdk.diffdev.OAuthListener;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.c */
/* loaded from: classes5.dex */
final class RunnableC13046c implements Runnable {

    /* renamed from: ad */
    final /* synthetic */ C13045b f45639ad;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13046c(C13045b bVar) {
        this.f45639ad = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        ArrayList<OAuthListener> arrayList = new ArrayList();
        list = this.f45639ad.f45638ac.f45635Z;
        arrayList.addAll(list);
        for (OAuthListener oAuthListener : arrayList) {
            oAuthListener.onQrcodeScanned();
        }
    }
}
