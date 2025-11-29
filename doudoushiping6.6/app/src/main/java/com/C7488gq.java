package com;

import android.os.Handler;
import android.os.Looper;
import arm.f9;

/* compiled from: ۢۢۢۖۖۖۖۢۢۖۢۢۖۢۖۢۢۢۢۖۢۖۖۖۖۖۖۢۢۖ */
/* renamed from: com.gq */
/* loaded from: classes6.dex */
public class C7488gq {

    /* renamed from: a */
    public boolean f24976a;

    /* renamed from: b */
    public final Handler f24977b = new Handler(Looper.getMainLooper(), new C7487gp());

    /* renamed from: a */
    public synchronized void m45075a(f9<?> f9Var, boolean z) {
        if (!this.f24976a && !z) {
            this.f24976a = true;
            f9Var.mo67800e();
            this.f24976a = false;
        }
        this.f24977b.obtainMessage(1, f9Var).sendToTarget();
    }
}
