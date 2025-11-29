package com.tencent.p409mm.opensdk.diffdev.p411a;

import com.tencent.p409mm.opensdk.diffdev.OAuthListener;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.c */
/* loaded from: classes.dex */
final class RunnableC4167c implements Runnable {

    /* renamed from: g */
    final /* synthetic */ C4166b f18796g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4167c(C4166b bVar) {
        this.f18796g = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        ArrayList<OAuthListener> arrayList = new ArrayList();
        list = this.f18796g.f18795f.f18792c;
        arrayList.addAll(list);
        for (OAuthListener oAuthListener : arrayList) {
            oAuthListener.onQrcodeScanned();
        }
    }
}
