package com.google.android.gms.internal.consent_sdk;

import android.annotation.TargetApi;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: classes6.dex */
public final class zzbf extends WebViewClient {
    public final /* synthetic */ zzbe zza;

    public zzbf(zzbe zzbeVar) {
        this.zza = zzbeVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        boolean zza;
        zzbj zzbjVar;
        zzbe zzbeVar = this.zza;
        zza = zzbe.zza(str);
        if (zza) {
            zzbjVar = this.zza.zzb;
            zzbjVar.zza(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        boolean z;
        zzbj unused;
        z = this.zza.zzc;
        if (!z) {
            unused = this.zza.zzb;
            this.zza.zzc = true;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        zzbj zzbjVar;
        zzbjVar = this.zza.zzb;
        zzbjVar.zza(i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(24)
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        boolean zza;
        zzbj zzbjVar;
        String uri = webResourceRequest.getUrl().toString();
        zzbe zzbeVar = this.zza;
        zza = zzbe.zza(uri);
        if (!zza) {
            return false;
        }
        zzbjVar = this.zza.zzb;
        zzbjVar.zza(uri);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        boolean zza;
        zzbj zzbjVar;
        zzbe zzbeVar = this.zza;
        zza = zzbe.zza(str);
        if (!zza) {
            return false;
        }
        zzbjVar = this.zza.zzb;
        zzbjVar.zza(str);
        return true;
    }
}
