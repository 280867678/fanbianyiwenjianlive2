package com.xiaomi.push;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.fi */
/* loaded from: classes2.dex */
public class C6481fi extends Thread {

    /* renamed from: a */
    final /* synthetic */ C6480fh f24608a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6481fi(C6480fh fhVar, String str) {
        super(str);
        this.f24608a = fhVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        C6471fc fcVar;
        try {
            fcVar = this.f24608a.f24604a;
            fcVar.m1913a();
        } catch (Exception e) {
            this.f24608a.m1828c(9, e);
        }
    }
}
