package com.kwad.components.ad.splashscreen.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.kwad.sdk.utils.t;

/* loaded from: classes6.dex */
public final class l extends e {

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.sdk.core.download.kwai.a f2386b;

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return context.getResources().getString(packageInfo.applicationInfo.labelRes);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.kwad.components.ad.splashscreen.b.e, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2386b = new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.ad.splashscreen.b.l.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
            }

            @Override // com.kwad.sdk.core.download.kwai.a, com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadStarted() {
                String str;
                super.onDownloadStarted();
                Context u = l.this.u();
                if (u != null) {
                    String b2 = l.b(u);
                    if (b2 != null) {
                        str = b2 + ":已开始下载";
                    } else {
                        str = "已开始下载";
                    }
                    t.a(u, str);
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
            }
        };
        this.f2358a.f.a(this.f2386b);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        if (this.f2386b != null) {
            this.f2358a.f.b(this.f2386b);
        }
    }
}
