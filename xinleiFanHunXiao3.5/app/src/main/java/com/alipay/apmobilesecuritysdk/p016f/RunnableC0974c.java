package com.alipay.apmobilesecuritysdk.p016f;

import android.os.Process;
import java.util.LinkedList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.apmobilesecuritysdk.f.c */
/* loaded from: classes.dex */
public final class RunnableC0974c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C0973b f218a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC0974c(C0973b bVar) {
        this.f218a = bVar;
    }

    /* JADX WARN: Incorrect condition in loop: B:5:0x000e */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        LinkedList linkedList;
        LinkedList linkedList2;
        LinkedList linkedList3;
        try {
            Process.setThreadPriority(0);
            while (!linkedList.isEmpty()) {
                linkedList2 = this.f218a.f217c;
                Runnable runnable = (Runnable) linkedList2.get(0);
                linkedList3 = this.f218a.f217c;
                linkedList3.remove(0);
                if (runnable != null) {
                    runnable.run();
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            this.f218a.f216b = null;
            throw th;
        }
        this.f218a.f216b = null;
    }
}
