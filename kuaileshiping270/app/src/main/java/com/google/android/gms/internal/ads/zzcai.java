package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.CalendarContract;
import android.text.TextUtils;
import com.google.android.gms.ads.impl.C2141R;
import com.google.android.gms.ads.internal.zzt;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzcai extends zzcaq {
    public final Map<String, String> zza;
    public final Context zzb;
    public final String zzc = zze("description");
    public final String zzf = zze("summary");
    public final long zzd = zzd("start_ticks");
    public final long zze = zzd("end_ticks");
    public final String zzg = zze("location");

    public zzcai(zzcop zzcopVar, Map<String, String> map) {
        super(zzcopVar, "createCalendarEvent");
        this.zza = map;
        this.zzb = zzcopVar.zzk();
    }

    private final long zzd(String str) {
        String str2 = this.zza.get(str);
        if (str2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private final String zze(String str) {
        return TextUtils.isEmpty(this.zza.get(str)) ? "" : this.zza.get(str);
    }

    @TargetApi(14)
    public final Intent zzb() {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.putExtra("title", this.zzc);
        data.putExtra("eventLocation", this.zzg);
        data.putExtra("description", this.zzf);
        long j = this.zzd;
        if (j > -1) {
            data.putExtra("beginTime", j);
        }
        long j2 = this.zze;
        if (j2 > -1) {
            data.putExtra("endTime", j2);
        }
        data.setFlags(268435456);
        return data;
    }

    public final void zzc() {
        if (this.zzb == null) {
            zzg("Activity context is not available.");
            return;
        }
        zzt.zzp();
        if (!new zzbkt(this.zzb).zzb()) {
            zzg("This feature is not available on the device.");
            return;
        }
        zzt.zzp();
        AlertDialog.Builder builder = new AlertDialog.Builder(this.zzb);
        Resources zzd = zzt.zzo().zzd();
        builder.setTitle(zzd != null ? zzd.getString(C2141R.string.f1208s5) : "Create calendar event");
        builder.setMessage(zzd != null ? zzd.getString(C2141R.string.f1209s6) : "Allow Ad to create a calendar event?");
        builder.setPositiveButton(zzd != null ? zzd.getString(C2141R.string.f1206s3) : "Accept", new zzcag(this));
        builder.setNegativeButton(zzd != null ? zzd.getString(C2141R.string.f1207s4) : "Decline", new zzcah(this));
        builder.create().show();
    }
}
