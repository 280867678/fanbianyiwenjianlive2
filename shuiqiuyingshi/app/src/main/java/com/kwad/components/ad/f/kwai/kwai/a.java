package com.kwad.components.ad.f.kwai.kwai;

import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class a implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    public static int f1510a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static int f1511b = 2;
    private com.kwad.sdk.core.webview.kwai.c c;
    private int d;
    private int e;
    private b g;
    private c f = new c(this, (byte) 0);
    private Runnable h = null;

    /* renamed from: com.kwad.components.ad.f.kwai.kwai.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0232a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public int f1513a;

        /* renamed from: b  reason: collision with root package name */
        public int f1514b;
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        private boolean f1516b;
        private int c;

        private c() {
            this.f1516b = false;
            this.c = -1;
        }

        /* synthetic */ c(a aVar, byte b2) {
            this();
        }

        public final void a(int i) {
            this.c = i;
        }

        public final void a(boolean z) {
            this.f1516b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.kwad.sdk.core.d.b.a("RegisterTimer", "TimerRunnable run timerPaused:  " + this.f1516b + ", currentTime: " + this.c);
            if (this.f1516b) {
                az.a(this, null, 1000L);
                return;
            }
            int i = this.c;
            if (i < 0) {
                return;
            }
            a.this.a(i);
            this.c--;
            az.a(this, null, 1000L);
        }
    }

    private a(int i, int i2) {
        this.d = i;
        this.e = i2;
    }

    private static int a(AdInfo adInfo) {
        int i = adInfo.adInsertScreenInfo.autoCloseTime;
        int a2 = com.kwad.components.ad.interstitial.kwai.b.a(adInfo);
        if (i > 0) {
            a2 = Math.min(a2, i);
        }
        if (a2 > 0) {
            return a2;
        }
        return 60;
    }

    public static a a(AdTemplate adTemplate) {
        AdInfo i = d.i(adTemplate);
        boolean ar = com.kwad.sdk.core.response.a.a.ar(i);
        boolean z = !com.kwad.sdk.core.response.a.a.W(i);
        if (!ar || !z) {
            if (i.adInsertScreenInfo.autoCloseTime <= 0) {
                return null;
            }
            return new a(f1510a, a(i));
        }
        return new a(f1511b, a(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        com.kwad.sdk.core.d.b.a("RegisterTimer", "updateTimer: " + i + ", mCallBackFunction: " + this.c);
        if (i >= 0 && this.c != null) {
            b bVar = this.g;
            if (bVar != null && i == 0) {
                bVar.a(this.d);
            }
            C0232a c0232a = new C0232a();
            c0232a.f1514b = i;
            c0232a.f1513a = this.d;
            this.c.a(c0232a);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "registerTimerListener";
    }

    public final void a(b bVar) {
        this.g = bVar;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.c = cVar;
        Runnable runnable = this.h;
        if (runnable != null) {
            runnable.run();
            this.h = null;
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.c = null;
    }

    public final void c() {
        com.kwad.sdk.core.d.b.a("RegisterTimer", "startTimer: mCallBackFunction: " + this.c);
        if (this.c == null) {
            this.h = new Runnable() { // from class: com.kwad.components.ad.f.kwai.kwai.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.c();
                }
            };
            return;
        }
        this.f.a(this.e);
        az.a(this.f);
    }

    public final void d() {
        this.f.a(true);
    }

    public final void e() {
        this.f.a(false);
    }
}
