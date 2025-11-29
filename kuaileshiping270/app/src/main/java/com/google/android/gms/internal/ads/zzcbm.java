package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes6.dex */
public interface zzcbm {
    @Nullable
    IObjectWrapper zza(String str, WebView webView, String str2, String str3, @Nullable String str4, zzcbo zzcboVar, zzcbn zzcbnVar, @Nullable String str5);

    @Nullable
    IObjectWrapper zzb(String str, WebView webView, String str2, String str3, @Nullable String str4, String str5, zzcbo zzcboVar, zzcbn zzcbnVar, @Nullable String str6);

    @Nullable
    String zzc(Context context);

    void zzd(IObjectWrapper iObjectWrapper, View view);

    void zze(IObjectWrapper iObjectWrapper);

    void zzg(IObjectWrapper iObjectWrapper, View view);

    void zzh(IObjectWrapper iObjectWrapper);

    boolean zzi(Context context);
}
