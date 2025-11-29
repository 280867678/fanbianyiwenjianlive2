package com.alipay.apmobilesecuritysdk.f;

import android.os.Process;
import java.util.LinkedList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ b f332a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar) {
        this.f332a = bVar;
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
                linkedList2 = this.f332a.c;
                Runnable runnable = (Runnable) linkedList2.get(0);
                linkedList3 = this.f332a.c;
                linkedList3.remove(0);
                if (runnable != null) {
                    runnable.run();
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            this.f332a.f331b = null;
            throw th;
        }
        this.f332a.f331b = null;
    }
}
