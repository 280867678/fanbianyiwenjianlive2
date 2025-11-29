package com.kwad.components.core.c.a;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.c.kwai.b;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.AdWebViewVideoActivityProxy;
import com.kwad.components.core.page.DownloadLandPageActivity;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.NetworkMonitor;
import com.kwad.sdk.core.diskcache.ApkCacheManager;
import com.kwad.sdk.core.download.e;
import com.kwad.sdk.core.download.f;
import com.kwad.sdk.core.download.h;
import com.kwad.sdk.core.report.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.af;
import com.kwad.sdk.utils.g;
import com.kwad.sdk.utils.t;
import com.kwad.sdk.utils.u;
import com.kwad.sdk.utils.z;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b implements NetworkMonitor.a, f, com.kwad.sdk.core.webview.a {

    /* renamed from: a */
    private Handler f2522a;

    /* renamed from: b */
    private AdTemplate f2523b;
    private AdInfo c;
    private JSONObject d;
    private long e;
    private boolean f;
    private boolean g;
    private a h;
    private DialogInterface.OnShowListener i;
    private DialogInterface.OnDismissListener j;
    private List<KsAppDownloadListener> k;

    /* loaded from: classes6.dex */
    public interface a {
        boolean a(DialogInterface.OnClickListener onClickListener);
    }

    public b(AdTemplate adTemplate) {
        this(adTemplate, null, null);
    }

    public b(AdTemplate adTemplate, KsAppDownloadListener ksAppDownloadListener) {
        this(adTemplate, null, ksAppDownloadListener);
    }

    public b(AdTemplate adTemplate, KsAppDownloadListener ksAppDownloadListener, String str, String str2) {
        this(adTemplate, null, null);
        this.c.adConversionInfo.appDownloadUrl = str;
        this.c.adBaseInfo.appPackageName = str2;
        this.c.downloadId = z.a(str);
    }

    public b(AdTemplate adTemplate, JSONObject jSONObject) {
        this(adTemplate, jSONObject, null);
    }

    public b(AdTemplate adTemplate, JSONObject jSONObject, KsAppDownloadListener ksAppDownloadListener) {
        this.f2522a = new Handler(Looper.getMainLooper());
        this.k = new ArrayList();
        this.f2523b = adTemplate;
        this.c = com.kwad.sdk.core.response.a.d.i(adTemplate);
        this.d = jSONObject;
        if (ksAppDownloadListener != null) {
            a(ksAppDownloadListener);
        }
        k();
        e.a().a(this, this.f2523b);
        e.a().a(this.f2523b);
        this.g = com.kwad.sdk.core.response.a.a.aR(com.kwad.sdk.core.response.a.d.i(this.f2523b));
        if (com.kwad.sdk.core.config.d.V()) {
            NetworkMonitor.a().a(KsAdSDKImpl.get().getContext(), this);
        }
        com.kwad.sdk.kwai.kwai.b.a().a(this.f2523b);
    }

    private static void a(Context context, AdTemplate adTemplate) {
        if (context == null || adTemplate == null) {
            return;
        }
        DownloadLandPageActivity.launch(context, adTemplate, false);
    }

    public static int b(a.C0278a c0278a) {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(c0278a.b());
        if (i.downloadSafeInfo.complianceInfo != null) {
            int h = c0278a.h();
            return h != 2 ? h != 3 ? i.downloadSafeInfo.complianceInfo.actionBarType : i.downloadSafeInfo.complianceInfo.materialJumpType : i.downloadSafeInfo.complianceInfo.describeBarType;
        }
        return 0;
    }

    private int c(a.C0278a c0278a) {
        Context a2 = c0278a.a();
        String be = com.kwad.sdk.core.response.a.a.be(this.c);
        if (com.kwad.sdk.utils.d.a(a2, be, this.f2523b)) {
            com.kwad.sdk.core.report.a.f(this.f2523b, 1);
            return 0;
        } else if (com.kwad.sdk.utils.d.a(a2, be, com.kwad.sdk.core.response.a.a.C(this.c))) {
            com.kwad.sdk.core.report.a.f(this.f2523b, 0);
            return 0;
        } else if (p()) {
            return 0;
        } else {
            if (!ac.b(a2)) {
                t.a(a2, u.b(a2));
                return 0;
            } else if (c0278a.o() && com.kwad.sdk.core.config.d.o()) {
                return d(c0278a);
            } else {
                if (c0278a.k()) {
                    return e(c0278a);
                }
                if (f(c0278a)) {
                    return 0;
                }
                r();
                return 0;
            }
        }
    }

    private int d(a.C0278a c0278a) {
        Context a2 = c0278a.a();
        AdTemplate b2 = c0278a.b();
        int p = c0278a.p();
        if (p == 1) {
            r();
            return 0;
        }
        if (p == 2 && com.kwad.sdk.core.response.a.b.x(b2)) {
            com.kwad.components.core.c.kwai.b.a(new b.a().a(a2).a(b2).a(com.kwad.sdk.core.response.a.b.w(b2)).a(this.i).a(this.j).a());
        }
        return 0;
    }

    public void d(KsAppDownloadListener ksAppDownloadListener) {
        int i = this.c.progress;
        int i2 = this.c.status;
        if (i2 == 0) {
            ksAppDownloadListener.onIdle();
        } else if (i2 == 1) {
            ksAppDownloadListener.onProgressUpdate(0);
            if (ksAppDownloadListener instanceof com.kwad.sdk.core.download.kwai.a) {
                ((com.kwad.sdk.core.download.kwai.a) ksAppDownloadListener).onDownloadStarted();
                return;
            }
            try {
                ksAppDownloadListener.onDownloadStarted();
            } catch (Throwable th) {
                com.kwad.sdk.core.d.b.b(th);
            }
        } else if (i2 == 2 || i2 == 3) {
            ksAppDownloadListener.onProgressUpdate(i);
        } else if (i2 == 4) {
            if (!(ksAppDownloadListener instanceof com.kwad.sdk.core.download.kwai.a)) {
                return;
            }
            ((com.kwad.sdk.core.download.kwai.a) ksAppDownloadListener).a(i);
        } else if (i2 == 7) {
            ksAppDownloadListener.onDownloadFailed();
        } else if (i2 == 8 || i2 == 9) {
            ksAppDownloadListener.onDownloadFinished();
        } else if (i2 != 12) {
        } else {
            ksAppDownloadListener.onInstalled();
        }
    }

    private int e(a.C0278a c0278a) {
        Context a2 = c0278a.a();
        AdTemplate b2 = c0278a.b();
        int b3 = b(c0278a);
        if (b3 == 1) {
            if (com.kwad.sdk.core.response.a.b.x(b2)) {
                com.kwad.components.core.c.kwai.b.a(new b.a().a(a2).a(b2).a(com.kwad.sdk.core.response.a.b.w(b2)).a(this.i).a(this.j).a());
            }
            return 0;
        } else if (b3 == 2) {
            a(c0278a.a(), c0278a.b());
            return 0;
        } else if (b3 == 3 || f(c0278a)) {
            return 0;
        } else {
            r();
            return 0;
        }
    }

    private boolean f(a.C0278a c0278a) {
        if (c0278a.g() || this.c.status == 4 || !com.kwad.sdk.core.response.a.b.z(this.f2523b) || !g(c0278a)) {
            return false;
        }
        return com.kwad.components.core.c.kwai.b.a(new b.a().a(c0278a.a()).a(this.f2523b).a(com.kwad.sdk.core.response.a.b.y(this.f2523b)).a(this.i).a(this.j).a());
    }

    private static boolean g(a.C0278a c0278a) {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(c0278a.b());
        if (!com.kwad.sdk.core.response.a.a.ag(i) || (!DownloadLandPageActivity.showingAdWebViewLandPage && !AdWebViewVideoActivityProxy.showingAdWebViewVideoActivity && !c0278a.b().isWebViewDownload)) {
            return com.kwad.sdk.core.response.a.a.ah(i) && !ac.c(c0278a.a());
        }
        return true;
    }

    private void k() {
        e.a();
        int a2 = e.a(b());
        if (a2 != 0) {
            this.c.status = a2;
        }
        n();
        m();
    }

    private boolean l() {
        boolean z = false;
        if (Build.VERSION.SDK_INT < 29) {
            if (this.f2523b.mIsFromContent && com.kwad.sdk.core.config.d.a()) {
                z = q();
                if (z) {
                    com.kwad.sdk.core.report.a.f(this.f2523b);
                }
            } else if (!this.f2523b.mIsFromContent && com.kwad.sdk.core.config.d.E()) {
                boolean a2 = com.kwad.components.core.f.b.a(KsAdSDKImpl.get().getContext());
                com.kwad.sdk.core.d.b.a("ApkDownloadHelper", "handleForceOpenApp enableForceOpen: " + a2);
                if (a2) {
                    z = q();
                }
                if (z) {
                    com.kwad.sdk.core.report.a.g(this.f2523b);
                }
            }
        }
        return z;
    }

    private void m() {
        this.f2522a.post(new Runnable() { // from class: com.kwad.components.core.c.a.b.3
            {
                b.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList<KsAppDownloadListener> arrayList = new ArrayList(b.this.k.size());
                arrayList.addAll(b.this.k);
                for (KsAppDownloadListener ksAppDownloadListener : arrayList) {
                    if (ksAppDownloadListener != null) {
                        b.this.d(ksAppDownloadListener);
                    }
                }
            }
        });
    }

    private void n() {
        String str = this.c.adBaseInfo.appPackageName;
        Context context = KsAdSDKImpl.get().getContext();
        if (context == null) {
            return;
        }
        if (af.a(context, str)) {
            this.c.status = 12;
            return;
        }
        if (this.c.status == 12) {
            this.c.status = 0;
            this.c.progress = 0;
        }
        if (this.c.status == 8 || this.c.status == 9) {
            String str2 = this.c.downloadFilePath;
            if (TextUtils.isEmpty(str2) || !new File(str2).exists()) {
                this.c.status = 0;
                this.c.progress = 0;
            }
        }
        if (this.c.status != 0) {
            return;
        }
        String a2 = com.kwad.sdk.core.download.a.a(this.c);
        if (TextUtils.isEmpty(a2) || !new File(a2).exists()) {
            return;
        }
        this.c.downloadFilePath = a2;
        this.c.status = 8;
    }

    private boolean o() {
        String str = this.c.adConversionInfo.marketUrl;
        com.kwad.sdk.core.d.b.c("ApkDownloadHelper", "isMarKet URL Schema=" + str);
        boolean a2 = !TextUtils.isEmpty(str) ? com.kwad.sdk.utils.d.a(KsAdSDKImpl.get().getContext(), str, this.c.adBaseInfo.appPackageName) : false;
        if (a2) {
            com.kwad.sdk.core.report.a.f(this.f2523b, 0);
        }
        return a2;
    }

    private boolean p() {
        a aVar = this.h;
        if (aVar != null) {
            return aVar.a(new DialogInterface.OnClickListener() { // from class: com.kwad.components.core.c.a.b.4
                {
                    b.this = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    if (i == -1) {
                        switch (b.this.c.status) {
                            case 0:
                            case 1:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                b.this.r();
                                return;
                            case 2:
                            case 3:
                            case 10:
                            default:
                                return;
                            case 8:
                            case 9:
                            case 11:
                                b.this.h();
                                return;
                            case 12:
                                b.this.g();
                                return;
                        }
                    }
                }
            });
        }
        return false;
    }

    private boolean q() {
        Context context = KsAdSDKImpl.get().getContext();
        if (c.a(new a.C0278a(context).a(this.f2523b), 1) == 1) {
            return true;
        }
        boolean c = af.c(context, com.kwad.sdk.core.response.a.a.C(this.c));
        if (c) {
            com.kwad.sdk.core.report.a.e(this.f2523b);
        }
        return c;
    }

    public void r() {
        com.kwad.sdk.core.download.a.b(this.c);
    }

    public final int a() {
        n();
        if (this.c.status == 3) {
            return 2;
        }
        return this.c.status;
    }

    public final int a(a.C0278a c0278a) {
        this.f = false;
        n();
        switch (this.c.status) {
            case 0:
            case 1:
            case 5:
            case 6:
            case 7:
                return c(c0278a);
            case 2:
            case 3:
                if (!c0278a.e() || !this.g) {
                    return 0;
                }
                com.kwad.sdk.core.download.a.a(this.c.downloadId);
                return 0;
            case 4:
                r();
                return 0;
            case 8:
            case 9:
            case 11:
                h();
                return 0;
            case 10:
            default:
                return 0;
            case 12:
                g();
                return 0;
        }
    }

    public final void a(int i) {
        this.f2523b.downloadSource = i;
    }

    public final void a(DialogInterface.OnDismissListener onDismissListener) {
        this.j = onDismissListener;
    }

    public final void a(DialogInterface.OnShowListener onShowListener) {
        this.i = onShowListener;
    }

    public final void a(a aVar) {
        this.h = aVar;
    }

    public final void a(final KsAppDownloadListener ksAppDownloadListener) {
        if (ksAppDownloadListener == null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f2522a.post(new Runnable() { // from class: com.kwad.components.core.c.a.b.6
                {
                    b.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (!b.this.k.contains(ksAppDownloadListener)) {
                        b.this.k.add(0, ksAppDownloadListener);
                    }
                }
            });
        } else if (!this.k.contains(ksAppDownloadListener)) {
            this.k.add(0, ksAppDownloadListener);
        }
        n();
        d(ksAppDownloadListener);
    }

    @Override // com.kwad.sdk.core.NetworkMonitor.a
    public final void a(NetworkMonitor.NetworkState networkState) {
        if (this.c.status == 7 && networkState == NetworkMonitor.NetworkState.NETWORK_WIFI) {
            r();
        }
    }

    @Override // com.kwad.sdk.core.download.f
    public final void a(String str) {
        if (!this.c.downloadId.equals(str)) {
            return;
        }
        com.kwad.sdk.core.report.a.d(this.f2523b);
    }

    @Override // com.kwad.sdk.core.download.f
    public final void a(String str, int i, int i2, int i3) {
        if (!this.c.downloadId.equals(str)) {
            return;
        }
        this.c.status = 3;
        this.c.progress = i;
        this.c.soFarBytes = i2;
        this.c.totalBytes = i3;
        m();
    }

    @Override // com.kwad.sdk.core.download.f
    public final void a(String str, int i, h hVar) {
        final boolean z;
        AdInfo i2 = com.kwad.sdk.core.response.a.d.i(this.f2523b);
        if (hVar.b()) {
            com.kwad.sdk.core.report.a.c(this.f2523b);
            hVar.a();
            z = l();
            com.kwad.sdk.kwai.kwai.b.a().d(this.f2523b);
            com.kwad.sdk.kwai.kwai.b.a().b(this.f2523b);
        } else {
            z = false;
        }
        g.a(new Runnable() { // from class: com.kwad.components.core.c.a.b.2
            {
                b.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.sdk.components.c.a(com.kwad.components.kwai.kwai.a.class);
            }
        });
        com.kwad.sdk.core.a.a().d(i2.downloadId);
        this.c.status = 12;
        m();
    }

    @Override // com.kwad.sdk.core.download.f
    public final void a(String str, int i, String str2, h hVar) {
        if (!this.c.downloadId.equals(str)) {
            return;
        }
        this.c.status = 7;
        m();
        if (hVar.b()) {
            a.C0315a c0315a = new a.C0315a(i, str2);
            com.kwad.sdk.core.report.a.a(this.f2523b, c0315a);
            com.kwad.components.core.i.a.a().b(this.f2523b, this.c.adConversionInfo.appDownloadUrl, c0315a.toJson().toString());
            hVar.a();
        }
        if (this.c.adConversionInfo.retryH5TimeStep <= 0 || this.f || System.currentTimeMillis() - this.e >= this.c.adConversionInfo.retryH5TimeStep || TextUtils.isEmpty(com.kwad.sdk.core.response.a.a.N(this.c))) {
            return;
        }
        AdWebViewActivityProxy.launch(KsAdSDKImpl.get().getContext(), this.f2523b);
        this.f = true;
    }

    @Override // com.kwad.sdk.core.download.f
    public final void a(String str, h hVar) {
        if (!this.c.downloadId.equals(str)) {
            return;
        }
        if (this.c.status != 1) {
            if (hVar.b()) {
                com.kwad.sdk.core.report.a.b(this.f2523b);
                hVar.a();
            }
            this.e = System.currentTimeMillis();
        }
        this.c.status = 1;
        m();
    }

    @Override // com.kwad.sdk.core.download.f
    public final void a(String str, String str2, h hVar) {
        if (!this.c.downloadId.equals(str)) {
            return;
        }
        this.c.downloadFilePath = str2;
        this.c.progress = 100;
        if (this.c.status != 8 && !this.f2523b.mDownloadFinishReported) {
            g.a(new Runnable() { // from class: com.kwad.components.core.c.a.b.1
                {
                    b.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    com.kwad.sdk.components.c.a(com.kwad.components.kwai.kwai.a.class);
                }
            });
            if (hVar.b()) {
                com.kwad.sdk.core.report.a.d(this.f2523b, this.d);
                hVar.a();
            }
            com.kwad.sdk.kwai.kwai.b.a().c(this.f2523b);
            com.kwad.sdk.kwai.kwai.b.a().a(this.f2523b);
            this.f2523b.mDownloadFinishReported = true;
        }
        this.c.status = 8;
        m();
        ApkCacheManager.a().b();
    }

    @Override // com.kwad.sdk.core.download.f
    public final String b() {
        return this.c.downloadId;
    }

    public final void b(final KsAppDownloadListener ksAppDownloadListener) {
        if (ksAppDownloadListener == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.k.remove(ksAppDownloadListener);
        } else {
            this.f2522a.post(new Runnable() { // from class: com.kwad.components.core.c.a.b.7
                {
                    b.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b.this.k.remove(ksAppDownloadListener);
                }
            });
        }
    }

    @Override // com.kwad.sdk.core.download.f
    public final void b(String str, h hVar) {
        if (!this.c.downloadId.equals(str)) {
            return;
        }
        if (this.c.status != 4 && hVar.b()) {
            com.kwad.sdk.core.report.a.b(this.f2523b, this.d);
            hVar.a();
        }
        this.c.status = 4;
        m();
    }

    @Override // com.kwad.sdk.core.download.f
    public final String c() {
        return this.c.adBaseInfo.appPackageName;
    }

    public final void c(KsAppDownloadListener ksAppDownloadListener) {
        if (ksAppDownloadListener == null) {
            return;
        }
        n();
        d(ksAppDownloadListener);
    }

    @Override // com.kwad.sdk.core.download.f
    public final void c(String str, h hVar) {
        if (!this.c.downloadId.equals(str)) {
            return;
        }
        if (this.c.status != 2 && hVar.b()) {
            com.kwad.sdk.core.report.a.c(this.f2523b, this.d);
            hVar.a();
        }
        this.c.status = 2;
        m();
    }

    @Override // com.kwad.sdk.core.download.f
    public final void d(String str, h hVar) {
        if (!this.c.downloadId.equals(str)) {
            return;
        }
        if (this.c.status != 5 && hVar.b()) {
            com.kwad.sdk.core.report.a.e(this.f2523b, this.d);
            hVar.a();
        }
        this.c.status = 5;
        m();
    }

    public final boolean d() {
        switch (this.c.status) {
            case 0:
            case 1:
            case 4:
            case 5:
            case 6:
            case 7:
                return o();
            case 2:
            case 3:
            case 10:
            default:
                return false;
            case 8:
            case 9:
            case 11:
                h();
                return true;
            case 12:
                g();
                return true;
        }
    }

    public final AdTemplate e() {
        return this.f2523b;
    }

    @Override // com.kwad.sdk.core.download.f
    public final void e(String str, h hVar) {
        if (!this.c.downloadId.equals(str)) {
            return;
        }
        if (hVar.b()) {
            com.kwad.sdk.core.report.a.b(this.f2523b, 2);
            hVar.a();
        }
        this.c.status = 9;
        m();
    }

    public final boolean f() {
        if (this.c.status == 0) {
            return o();
        }
        return false;
    }

    public final void g() {
        g.a(new Runnable() { // from class: com.kwad.components.core.c.a.b.5
            {
                b.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.sdk.components.c.a(com.kwad.components.kwai.kwai.a.class);
            }
        });
        if (af.c(KsAdSDKImpl.get().getContext(), com.kwad.sdk.core.response.a.a.C(this.c))) {
            com.kwad.sdk.core.report.a.e(this.f2523b);
        }
    }

    public final void h() {
        if (af.d(KsAdSDKImpl.get().getContext(), this.c.downloadFilePath)) {
            com.kwad.sdk.core.report.a.b(this.f2523b, 1);
        }
    }

    public final void i() {
        j();
        e.a().a(this);
        if (com.kwad.sdk.core.config.d.V()) {
            NetworkMonitor.a().a(this);
        }
    }

    @Override // com.kwad.sdk.core.webview.a
    public final void j() {
        List<KsAppDownloadListener> list = this.k;
        if (list != null) {
            list.clear();
        }
    }
}
