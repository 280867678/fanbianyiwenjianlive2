package com.kwad.components.core.offline.init.kwai;

import com.kwad.components.offline.api.core.IOfflineHostApi;
import com.kwad.components.offline.api.core.api.IAsync;
import com.kwad.components.offline.api.core.api.ICrash;
import com.kwad.components.offline.api.core.api.IDownloader;
import com.kwad.components.offline.api.core.api.IEncrypt;
import com.kwad.components.offline.api.core.api.IEnvironment;
import com.kwad.components.offline.api.core.api.IImageLoader;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.components.offline.api.core.api.INet;
import com.kwad.components.offline.api.core.api.IOfflineCompoLogcat;
import com.kwad.components.offline.api.core.api.IZipper;
import com.kwad.sdk.core.report.k;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f implements IOfflineHostApi {

    /* renamed from: a  reason: collision with root package name */
    private IAsync f2630a;

    /* renamed from: b  reason: collision with root package name */
    private IEnvironment f2631b;
    private IZipper c;
    private INet d;
    private IEncrypt e;
    private IOfflineCompoLogcat f;
    private ICrash g;
    private ILoggerReporter h;
    private IDownloader i;
    private IImageLoader j;

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IAsync async() {
        if (this.f2630a == null) {
            this.f2630a = new a();
        }
        return this.f2630a;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final ICrash crash() {
        if (this.g == null) {
            this.g = new ICrash() { // from class: com.kwad.components.core.offline.init.kwai.f.1
                @Override // com.kwad.components.offline.api.core.api.ICrash
                public final void gatherException(Throwable th) {
                    com.kwad.sdk.service.a.a(th);
                }
            };
        }
        return this.g;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IDownloader downloader() {
        if (this.i == null) {
            this.i = new IDownloader() { // from class: com.kwad.components.core.offline.init.kwai.f.3
                @Override // com.kwad.components.offline.api.core.api.IDownloader
                public final boolean downloadSync(File file, String str) {
                    return com.kwad.sdk.core.download.a.a(str, file);
                }
            };
        }
        return this.i;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IEncrypt encrypt() {
        if (this.e == null) {
            this.e = new b();
        }
        return this.e;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IEnvironment env() {
        if (this.f2631b == null) {
            this.f2631b = new c();
        }
        return this.f2631b;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IImageLoader imageLoader() {
        if (this.j == null) {
            this.j = new d();
        }
        return this.j;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IOfflineCompoLogcat log() {
        if (this.f == null) {
            this.f = new g();
        }
        return this.f;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final ILoggerReporter loggerReporter() {
        if (this.h == null) {
            this.h = new ILoggerReporter() { // from class: com.kwad.components.core.offline.init.kwai.f.2
                @Override // com.kwad.components.offline.api.core.api.ILoggerReporter
                public final void reportEvent(String str, BusinessType businessType, String str2, JSONObject jSONObject) {
                    k.a(str, businessType, str2, jSONObject);
                }

                @Override // com.kwad.components.offline.api.core.api.ILoggerReporter
                public final void reportEventWithRatio(float f, String str, BusinessType businessType, String str2, JSONObject jSONObject) {
                    k.a(f, str, businessType, com.kwai.adclient.kscommerciallogger.model.d.t, str2, jSONObject);
                }
            };
        }
        return this.h;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final INet net() {
        if (this.d == null) {
            this.d = new e();
        }
        return this.d;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IZipper zipper() {
        if (this.c == null) {
            this.c = new i();
        }
        return this.c;
    }
}
