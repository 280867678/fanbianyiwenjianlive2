package com;

import android.os.Process;
import android.os.StrictMode;

/* compiled from: ۖۢۢۢۢۢۖۖۖۖۖۖۖۖۖۖۖۢۢۖۖۖۢۢۖۢۖۢۖۢ */
/* renamed from: com.gZ */
/* loaded from: classes6.dex */
public class C5195gZ extends Thread {

    /* renamed from: a */
    public final /* synthetic */ ThreadFactoryC7575ha f15450a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5195gZ(ThreadFactoryC7575ha haVar, Runnable runnable, String str) {
        super(runnable, str);
        this.f15450a = haVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(9);
        if (this.f15450a.f25319c) {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
        }
        try {
            super.run();
        } catch (Throwable th) {
            this.f15450a.f25318b.mo44545a(th);
        }
    }
}
