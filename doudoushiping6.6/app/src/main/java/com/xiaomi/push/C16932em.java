package com.xiaomi.push;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.em */
/* loaded from: classes5.dex */
public class C16932em extends Thread {

    /* renamed from: a */
    final /* synthetic */ C16931el f53178a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16932em(C16931el elVar, String str) {
        super(str);
        this.f53178a = elVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        C16922eg egVar;
        try {
            egVar = this.f53178a.f53175w;
            egVar.m20703a();
        } catch (Exception e) {
            this.f53178a.m20574c(9, e);
        }
    }
}
