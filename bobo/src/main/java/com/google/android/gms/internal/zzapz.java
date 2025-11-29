package com.google.android.gms.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.util.zzd;

public class zzapz {
    private final zzaqc zzdta;

    protected zzapz(zzaqc zzaqc) {
        zzbq.checkNotNull(zzaqc);
        this.zzdta = zzaqc;
    }

    private final void zza(int i, String str, Object obj, Object obj2, Object obj3) {
        zzaqc zzaqc = this.zzdta;
        zzarv zzxh = zzaqc != null ? zzaqc.zzxh() : null;
        if (zzxh != null) {
            String str2 = zzarl.zzdvy.get();
            if (Log.isLoggable(str2, i)) {
                Log.println(i, str2, zzarv.zzc(str, obj, obj2, obj3));
            }
            if (i >= 5) {
                zzxh.zzb(i, str, obj, obj2, obj3);
                return;
            }
            return;
        }
        String str3 = zzarl.zzdvy.get();
        if (Log.isLoggable(str3, i)) {
            Log.println(i, str3, zzc(str, obj, obj2, obj3));
        }
    }

    protected static String zzc(String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        String zzm = zzm(obj);
        String zzm2 = zzm(obj2);
        String zzm3 = zzm(obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        if (!TextUtils.isEmpty(zzm)) {
            sb.append(str2);
            sb.append(zzm);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(zzm2)) {
            sb.append(str2);
            sb.append(zzm2);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(zzm3)) {
            sb.append(str2);
            sb.append(zzm3);
        }
        return sb.toString();
    }

    private static String zzm(Object obj) {
        return obj == null ? "" : obj instanceof String ? (String) obj : obj instanceof Boolean ? obj == Boolean.TRUE ? "true" : "false" : obj instanceof Throwable ? ((Throwable) obj).toString() : obj.toString();
    }

    public static boolean zzpz() {
        return Log.isLoggable(zzarl.zzdvy.get(), 2);
    }

    /* access modifiers changed from: protected */
    public final Context getContext() {
        return this.zzdta.getContext();
    }

    public final void zza(String str, Object obj) {
        zza(2, str, obj, null, null);
    }

    public final void zza(String str, Object obj, Object obj2) {
        zza(2, str, obj, obj2, null);
    }

    public final void zza(String str, Object obj, Object obj2, Object obj3) {
        zza(3, str, obj, obj2, obj3);
    }

    public final void zzb(String str, Object obj) {
        zza(3, str, obj, null, null);
    }

    public final void zzb(String str, Object obj, Object obj2) {
        zza(3, str, obj, obj2, null);
    }

    public final void zzb(String str, Object obj, Object obj2, Object obj3) {
        zza(5, str, obj, obj2, obj3);
    }

    public final void zzc(String str, Object obj) {
        zza(4, str, obj, null, null);
    }

    public final void zzc(String str, Object obj, Object obj2) {
        zza(5, str, obj, obj2, null);
    }

    public final void zzd(String str, Object obj) {
        zza(5, str, obj, null, null);
    }

    public final void zzd(String str, Object obj, Object obj2) {
        zza(6, str, obj, obj2, null);
    }

    public final void zzdu(String str) {
        zza(2, str, null, null, null);
    }

    public final void zzdv(String str) {
        zza(3, str, null, null, null);
    }

    public final void zzdw(String str) {
        zza(4, str, null, null, null);
    }

    public final void zzdx(String str) {
        zza(5, str, null, null, null);
    }

    public final void zzdy(String str) {
        zza(6, str, null, null, null);
    }

    public final void zze(String str, Object obj) {
        zza(6, str, obj, null, null);
    }

    public final zzaqc zzwr() {
        return this.zzdta;
    }

    /* access modifiers changed from: protected */
    public final zzd zzws() {
        return this.zzdta.zzws();
    }

    /* access modifiers changed from: protected */
    public final zzarv zzwt() {
        return this.zzdta.zzwt();
    }

    /* access modifiers changed from: protected */
    public final zzard zzwu() {
        return this.zzdta.zzwu();
    }

    /* access modifiers changed from: protected */
    public final zzj zzwv() {
        return this.zzdta.zzwv();
    }

    public final GoogleAnalytics zzww() {
        return this.zzdta.zzxi();
    }

    /* access modifiers changed from: protected */
    public final zzapr zzwx() {
        return this.zzdta.zzwx();
    }

    /* access modifiers changed from: protected */
    public final zzari zzwy() {
        return this.zzdta.zzwy();
    }

    /* access modifiers changed from: protected */
    public final zzasm zzwz() {
        return this.zzdta.zzwz();
    }

    /* access modifiers changed from: protected */
    public final zzarz zzxa() {
        return this.zzdta.zzxa();
    }

    /* access modifiers changed from: protected */
    public final zzaqu zzxb() {
        return this.zzdta.zzxl();
    }

    /* access modifiers changed from: protected */
    public final zzapq zzxc() {
        return this.zzdta.zzxk();
    }

    /* access modifiers changed from: protected */
    public final zzaqn zzxd() {
        return this.zzdta.zzxd();
    }

    /* access modifiers changed from: protected */
    public final zzarh zzxe() {
        return this.zzdta.zzxe();
    }
}
