package com.alipay.apmobilesecuritysdk.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ b f3114a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar) {
        this.f3114a = bVar;
    }

    /* JADX WARN: Incorrect condition in loop: B:5:0x000e */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r3 = this;
            r0 = 0
            android.os.Process.setThreadPriority(r0)     // Catch: Exception -> 0x002b, all -> 0x0031
        L_0x0004:
            com.alipay.apmobilesecuritysdk.f.b r1 = r3.f3114a     // Catch: Exception -> 0x002b, all -> 0x0031
            java.util.LinkedList r1 = com.alipay.apmobilesecuritysdk.f.b.a(r1)     // Catch: Exception -> 0x002b, all -> 0x0031
            boolean r1 = r1.isEmpty()     // Catch: Exception -> 0x002b, all -> 0x0031
            if (r1 != 0) goto L_0x002b
            com.alipay.apmobilesecuritysdk.f.b r1 = r3.f3114a     // Catch: Exception -> 0x002b, all -> 0x0031
            java.util.LinkedList r1 = com.alipay.apmobilesecuritysdk.f.b.a(r1)     // Catch: Exception -> 0x002b, all -> 0x0031
            java.lang.Object r1 = r1.get(r0)     // Catch: Exception -> 0x002b, all -> 0x0031
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: Exception -> 0x002b, all -> 0x0031
            com.alipay.apmobilesecuritysdk.f.b r2 = r3.f3114a     // Catch: Exception -> 0x002b, all -> 0x0031
            java.util.LinkedList r2 = com.alipay.apmobilesecuritysdk.f.b.a(r2)     // Catch: Exception -> 0x002b, all -> 0x0031
            r2.remove(r0)     // Catch: Exception -> 0x002b, all -> 0x0031
            if (r1 == 0) goto L_0x0004
            r1.run()     // Catch: Exception -> 0x002b, all -> 0x0031
            goto L_0x0004
        L_0x002b:
            com.alipay.apmobilesecuritysdk.f.b r0 = r3.f3114a
            com.alipay.apmobilesecuritysdk.f.b.b(r0)
            return
        L_0x0031:
            r0 = move-exception
            com.alipay.apmobilesecuritysdk.f.b r1 = r3.f3114a
            com.alipay.apmobilesecuritysdk.f.b.b(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.f.c.run():void");
    }
}
