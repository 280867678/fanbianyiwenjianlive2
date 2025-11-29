package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import kotlinx.coroutines.Debug;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.iy */
/* loaded from: classes.dex */
public final class C3726iy {

    /* renamed from: a */
    final /* synthetic */ C3721it f21268a;

    /* renamed from: b */
    private final Runnable f21269b = new Runnable(this) { // from class: com.google.android.gms.measurement.internal.ix

        /* renamed from: a */
        private final C3726iy f21267a;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f21267a = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final C3726iy iyVar = this.f21267a;
            iyVar.f21268a.mo15689E_().m16361a(new Runnable(iyVar) { // from class: com.google.android.gms.measurement.internal.ja

                /* renamed from: a */
                private final C3726iy f21276a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21276a = iyVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C3726iy iyVar2 = this.f21276a;
                    iyVar2.f21268a.mo15665j();
                    iyVar2.f21268a.mo15690D_().m16432w().m16429a("Application backgrounded");
                    iyVar2.f21268a.mo15678b().m16161b(Debug.f31904c, "_ab", new Bundle());
                }
            });
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3726iy(C3721it itVar) {
        this.f21268a = itVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16044a(long j) {
        Handler handler;
        this.f21268a.mo15665j();
        if (this.f21268a.mo15692B_().m15834a(C3769o.f21429aJ)) {
            handler = this.f21268a.f21261c;
            handler.removeCallbacks(this.f21269b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m16043b(long j) {
        Handler handler;
        if (this.f21268a.mo15692B_().m15834a(C3769o.f21429aJ)) {
            handler = this.f21268a.f21261c;
            handler.postDelayed(this.f21269b, AdaptiveTrackSelection.f17650f);
        }
    }
}
