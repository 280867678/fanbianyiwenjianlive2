package com.kwad.components.ad.splashscreen.d;

import android.content.Context;
import com.kwad.components.ad.splashscreen.e;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public abstract class a extends com.kwad.sdk.core.download.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private AdTemplate f2425a;

    /* renamed from: b  reason: collision with root package name */
    private AdInfo f2426b;
    private Context c;

    public a(Context context, AdTemplate adTemplate) {
        this.f2425a = adTemplate;
        this.f2426b = d.i(adTemplate);
        this.c = context;
    }

    private void b(int i) {
        a(com.kwad.sdk.core.response.a.b.i(this.f2426b) ? e.a(this.f2425a, this.f2426b, i) : com.kwad.sdk.core.response.a.b.k(this.f2426b) ? e.b(this.f2426b, i) : e.a(this.f2426b, i));
    }

    @Override // com.kwad.sdk.core.download.kwai.a
    public final void a(int i) {
        b(4);
    }

    public final void a(AdTemplate adTemplate) {
        this.f2425a = adTemplate;
    }

    protected abstract void a(String str);

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFailed() {
        b(7);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFinished() {
        b(8);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onIdle() {
        b(0);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onInstalled() {
        b(12);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onProgressUpdate(int i) {
        b(2);
    }
}
