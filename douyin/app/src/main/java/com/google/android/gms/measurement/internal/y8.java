package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.trackselection.a;
import kotlinx.coroutines.s0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class y8 {

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f6684a = new Runnable(this) { // from class: com.google.android.gms.measurement.internal.x8
        private final y8 o0;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.o0 = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            y8 y8Var = this.o0;
            y8Var.f6685b.a().a(new Runnable(y8Var) { // from class: com.google.android.gms.measurement.internal.a9
                private final y8 o0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.o0 = y8Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    y8 y8Var2 = this.o0;
                    y8Var2.f6685b.g();
                    y8Var2.f6685b.b().B().a("Application backgrounded");
                    y8Var2.f6685b.o().b(s0.f10237c, "_ab", new Bundle());
                }
            });
        }
    };

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ t8 f6685b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y8(t8 t8Var) {
        this.f6685b = t8Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(long j) {
        Handler handler;
        this.f6685b.g();
        if (this.f6685b.m().a(o.O0)) {
            handler = this.f6685b.f6643c;
            handler.removeCallbacks(this.f6684a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void b(long j) {
        Handler handler;
        if (this.f6685b.m().a(o.O0)) {
            handler = this.f6685b.f6643c;
            handler.postDelayed(this.f6684a, a.x);
        }
    }
}
