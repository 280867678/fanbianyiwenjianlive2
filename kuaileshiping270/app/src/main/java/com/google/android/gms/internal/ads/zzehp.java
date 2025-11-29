package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.AdService;
import com.google.android.gms.ads.impl.C2141R;
import com.google.android.gms.ads.internal.overlay.zzl;
import com.google.android.gms.ads.internal.util.zzbv;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzehp extends zzcbf {
    public final Context zza;
    public final zzdyz zzb;
    public final zzcje zzc;
    public final zzehh zzd;
    public final zzfio zze;

    public zzehp(Context context, zzehh zzehhVar, zzcje zzcjeVar, zzdyz zzdyzVar, zzfio zzfioVar) {
        this.zza = context;
        this.zzb = zzdyzVar;
        this.zzc = zzcjeVar;
        this.zzd = zzehhVar;
        this.zze = zzfioVar;
    }

    public static void zzc(Context context, zzdyz zzdyzVar, zzfio zzfioVar, zzehh zzehhVar, String str, String str2) {
        zzd(context, zzdyzVar, zzfioVar, zzehhVar, str, str2, new HashMap());
    }

    public static void zzd(Context context, zzdyz zzdyzVar, zzfio zzfioVar, zzehh zzehhVar, String str, String str2, Map<String, String> map) {
        String str3;
        String str4 = "offline";
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgq)).booleanValue()) {
            zzfin zzb = zzfin.zzb(str2);
            zzb.zza("gqi", str);
            zzt.zzp();
            if (true == com.google.android.gms.ads.internal.util.zzt.zzJ(context)) {
                str4 = "online";
            }
            zzb.zza("device_connectivity", str4);
            zzb.zza("event_timestamp", String.valueOf(zzt.zzA().currentTimeMillis()));
            for (Map.Entry<String, String> entry : map.entrySet()) {
                zzb.zza(entry.getKey(), entry.getValue());
            }
            str3 = zzfioVar.zza(zzb);
        } else {
            zzdyy zza = zzdyzVar.zza();
            zza.zzb("gqi", str);
            zza.zzb("action", str2);
            zzt.zzp();
            if (true == com.google.android.gms.ads.internal.util.zzt.zzJ(context)) {
                str4 = "online";
            }
            zza.zzb("device_connectivity", str4);
            zza.zzb("event_timestamp", String.valueOf(zzt.zzA().currentTimeMillis()));
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                zza.zzb(entry2.getKey(), entry2.getValue());
            }
            str3 = zza.zze();
        }
        zzehhVar.zzd(new zzehj(zzt.zzA().currentTimeMillis(), str, str3, 2));
    }

    public static void zzh(final Activity activity, @Nullable final zzl zzlVar, final zzbv zzbvVar, final zzehh zzehhVar, final zzdyz zzdyzVar, final zzfio zzfioVar, final String str, final String str2) {
        zzt.zzp();
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, zzt.zzq().zzk());
        final Resources zzd = zzt.zzo().zzd();
        builder.setTitle(zzd == null ? "Open ad when you're back online." : zzd.getString(C2141R.string.offline_opt_in_title)).setMessage(zzd == null ? "We'll send you a notification with a link to the advertiser site." : zzd.getString(C2141R.string.offline_opt_in_message)).setPositiveButton(zzd == null ? "OK" : zzd.getString(C2141R.string.offline_opt_in_confirm), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzehm
            /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
                if (r0.zzf(com.google.android.gms.dynamic.ObjectWrapper.wrap(r10), r14, r13) == false) goto L10;
             */
            @Override // android.content.DialogInterface.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onClick(android.content.DialogInterface r19, int r20) {
                /*
                    r18 = this;
                    r1 = r18
                    com.google.android.gms.internal.ads.zzdyz r9 = com.google.android.gms.internal.ads.zzdyz.this
                    android.app.Activity r10 = r2
                    com.google.android.gms.internal.ads.zzfio r11 = r3
                    com.google.android.gms.internal.ads.zzehh r12 = r4
                    java.lang.String r13 = r5
                    com.google.android.gms.ads.internal.util.zzbv r0 = r6
                    java.lang.String r14 = r7
                    android.content.res.Resources r15 = r8
                    com.google.android.gms.ads.internal.overlay.zzl r8 = r9
                    if (r9 == 0) goto L34
                    java.util.HashMap r7 = new java.util.HashMap
                    r7.<init>()
                    java.lang.String r2 = "dialog_action"
                    java.lang.String r3 = "confirm"
                    r7.put(r2, r3)
                    java.lang.String r16 = "dialog_click"
                    r2 = r10
                    r3 = r9
                    r4 = r11
                    r5 = r12
                    r6 = r13
                    r17 = r7
                    r7 = r16
                    r1 = r8
                    r8 = r17
                    com.google.android.gms.internal.ads.zzehp.zzd(r2, r3, r4, r5, r6, r7, r8)
                    goto L35
                L34:
                    r1 = r8
                L35:
                    com.google.android.gms.dynamic.IObjectWrapper r2 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch: android.os.RemoteException -> L40
                    boolean r0 = r0.zzf(r2, r14, r13)     // Catch: android.os.RemoteException -> L40
                    if (r0 != 0) goto L55
                    goto L46
                L40:
                    r0 = move-exception
                    java.lang.String r2 = "Failed to schedule offline notification poster."
                    com.google.android.gms.internal.ads.zzciz.zzh(r2, r0)
                L46:
                    r12.zzc(r13)
                    if (r9 == 0) goto L55
                    java.lang.String r7 = "offline_notification_worker_not_scheduled"
                    r2 = r10
                    r3 = r9
                    r4 = r11
                    r5 = r12
                    r6 = r13
                    com.google.android.gms.internal.ads.zzehp.zzc(r2, r3, r4, r5, r6, r7)
                L55:
                    com.google.android.gms.ads.internal.zzt.zzp()
                    com.google.android.gms.ads.internal.util.zzae r0 = com.google.android.gms.ads.internal.zzt.zzq()
                    android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder
                    int r0 = r0.zzk()
                    r2.<init>(r10, r0)
                    if (r15 != 0) goto L6a
                    java.lang.String r0 = "You'll get a notification with the link when you're back online"
                    goto L70
                L6a:
                    int r0 = com.google.android.gms.ads.impl.C2141R.string.offline_opt_in_confirmation
                    java.lang.String r0 = r15.getString(r0)
                L70:
                    android.app.AlertDialog$Builder r0 = r2.setMessage(r0)
                    com.google.android.gms.internal.ads.zzehk r3 = new com.google.android.gms.internal.ads.zzehk
                    r3.<init>()
                    r0.setOnCancelListener(r3)
                    android.app.AlertDialog r0 = r2.create()
                    r0.show()
                    java.util.Timer r2 = new java.util.Timer
                    r2.<init>()
                    com.google.android.gms.internal.ads.zzeho r3 = new com.google.android.gms.internal.ads.zzeho
                    r3.<init>(r0, r2, r1)
                    r0 = 3000(0xbb8, double:1.482E-320)
                    r2.schedule(r3, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzehm.onClick(android.content.DialogInterface, int):void");
            }
        }).setNegativeButton(zzd == null ? "No thanks" : zzd.getString(C2141R.string.offline_opt_in_decline), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzehn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                zzehh zzehhVar2 = zzehh.this;
                String str3 = str;
                zzdyz zzdyzVar2 = zzdyzVar;
                Activity activity2 = activity;
                zzfio zzfioVar2 = zzfioVar;
                zzl zzlVar2 = zzlVar;
                zzehhVar2.zzc(str3);
                if (zzdyzVar2 != null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("dialog_action", "dismiss");
                    zzehp.zzd(activity2, zzdyzVar2, zzfioVar2, zzehhVar2, str3, "dialog_click", hashMap);
                }
                if (zzlVar2 != null) {
                    zzlVar2.zzb();
                }
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzehl
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                zzehh zzehhVar2 = zzehh.this;
                String str3 = str;
                zzdyz zzdyzVar2 = zzdyzVar;
                Activity activity2 = activity;
                zzfio zzfioVar2 = zzfioVar;
                zzl zzlVar2 = zzlVar;
                zzehhVar2.zzc(str3);
                if (zzdyzVar2 != null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("dialog_action", "dismiss");
                    zzehp.zzd(activity2, zzdyzVar2, zzfioVar2, zzehhVar2, str3, "dialog_click", hashMap);
                }
                if (zzlVar2 != null) {
                    zzlVar2.zzb();
                }
            }
        });
        builder.create().show();
    }

    private final void zzi(String str, String str2, Map<String, String> map) {
        zzd(this.zza, this.zzb, this.zze, this.zzd, str, str2, map);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zze(Intent intent) {
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
            String stringExtra2 = intent.getStringExtra("gws_query_id");
            String stringExtra3 = intent.getStringExtra("uri");
            zzt.zzp();
            boolean zzJ = com.google.android.gms.ads.internal.util.zzt.zzJ(this.zza);
            HashMap hashMap = new HashMap();
            char c = 2;
            if (stringExtra.equals("offline_notification_clicked")) {
                hashMap.put("offline_notification_action", "offline_notification_clicked");
                if (true == zzJ) {
                    c = 1;
                }
                hashMap.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                hashMap.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                try {
                    Context context = this.zza;
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                    if (launchIntentForPackage == null) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW");
                        launchIntentForPackage.setData(Uri.parse(stringExtra3));
                    }
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    hashMap.put("olaa", "olas");
                } catch (ActivityNotFoundException unused) {
                    hashMap.put("olaa", "olaf");
                }
            } else {
                hashMap.put("offline_notification_action", "offline_notification_dismissed");
            }
            zzi(stringExtra2, "offline_notification_action", hashMap);
            try {
                SQLiteDatabase writableDatabase = this.zzd.getWritableDatabase();
                if (c == 1) {
                    this.zzd.zzg(writableDatabase, this.zzc, stringExtra2);
                } else {
                    zzehh.zzi(writableDatabase, stringExtra2);
                }
            } catch (SQLiteException e) {
                zzciz.zzg("Failed to get writable offline buffering database: ".concat(e.toString()));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzf() {
        zzehh zzehhVar = this.zzd;
        final zzcje zzcjeVar = this.zzc;
        zzehhVar.zze(new zzfhh() { // from class: com.google.android.gms.internal.ads.zzeha
            @Override // com.google.android.gms.internal.ads.zzfhh
            public final Object zza(Object obj) {
                zzehh.zzj((SQLiteDatabase) obj, zzcje.this);
                return null;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzg(IObjectWrapper iObjectWrapper, String str, String str2) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzt.zzp();
        if (PlatformVersion.isAtLeastO()) {
            NotificationChannel notificationChannel = new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", 2);
            notificationChannel.setShowBadge(false);
            ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        }
        Intent intent = new Intent();
        intent.setClass(context, AdService.class);
        intent.setAction("offline_notification_clicked");
        intent.putExtra("offline_notification_action", "offline_notification_clicked");
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str);
        PendingIntent zza = zzfpl.zza(context, 0, intent, zzfpl.zza | 1073741824, 0);
        Intent intent2 = new Intent();
        intent2.setClass(context, AdService.class);
        intent2.setAction("offline_notification_dismissed");
        intent2.putExtra("offline_notification_action", "offline_notification_dismissed");
        intent2.putExtra("gws_query_id", str2);
        PendingIntent zza2 = zzfpl.zza(context, 0, intent2, zzfpl.zza | 1073741824, 0);
        Resources zzd = zzt.zzo().zzd();
        ((NotificationManager) context.getSystemService("notification")).notify(str2, 54321, new NotificationCompat.Builder(context, "offline_notification_channel").setContentTitle(zzd == null ? "View the ad you saved when you were offline" : zzd.getString(C2141R.string.offline_notification_title)).setContentText(zzd == null ? "Tap to open ad" : zzd.getString(C2141R.string.offline_notification_text)).setAutoCancel(true).setDeleteIntent(zza2).setContentIntent(zza).setSmallIcon(context.getApplicationInfo().icon).build());
        zzi(str2, "offline_notification_impression", new HashMap());
    }
}
