package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import kotlinx.coroutines.C7025as;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.iy */
/* loaded from: classes.dex */
public final class C4089iy {

    /* renamed from: a */
    final /* synthetic */ C4084it f23294a;

    /* renamed from: b */
    private final Runnable f23295b = new Runnable(this) { // from class: com.google.android.gms.measurement.internal.ix

        /* renamed from: a */
        private final C4089iy f23293a;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f23293a = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final C4089iy iyVar = this.f23293a;
            iyVar.f23294a.mo18275D_().m18946a(new Runnable(iyVar) { // from class: com.google.android.gms.measurement.internal.ja

                /* renamed from: a */
                private final C4089iy f23302a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23302a = iyVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C4089iy iyVar2 = this.f23302a;
                    iyVar2.f23294a.mo18251j();
                    iyVar2.f23294a.mo18276C_().m19017w().m19014a("Application backgrounded");
                    iyVar2.f23294a.mo18264b().m18746b(C7025as.f35422c, "_ab", new Bundle());
                }
            });
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4089iy(C4084it itVar) {
        this.f23294a = itVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18629a(long j) {
        Handler handler;
        this.f23294a.mo18251j();
        if (this.f23294a.mo18278A_().m18419a(C4132o.f23455aJ)) {
            handler = this.f23294a.f23287c;
            handler.removeCallbacks(this.f23295b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m18628b(long j) {
        Handler handler;
        if (this.f23294a.mo18278A_().m18419a(C4132o.f23455aJ)) {
            handler = this.f23294a.f23287c;
            handler.postDelayed(this.f23295b, AdaptiveTrackSelection.f19676f);
        }
    }
}
