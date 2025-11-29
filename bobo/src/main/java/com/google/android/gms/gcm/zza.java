package com.google.android.gms.gcm;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import com.google.android.gms.R;
import com.google.android.gms.common.util.zzq;
import com.microsoft.appcenter.ingestion.models.properties.StringTypedProperty;
import java.util.Iterator;
import java.util.List;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicInteger;
import kbuild.autoconf;
import org.json.JSONArray;
import org.json.JSONException;

final class zza {
    static zza zzibw;
    private final Context mContext;
    private String zzibx;
    private final AtomicInteger zziby = new AtomicInteger((int) SystemClock.elapsedRealtime());

    private zza(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private final Bundle zzauu() {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = this.mContext.getPackageManager().getApplicationInfo(this.mContext.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return (applicationInfo == null || applicationInfo.metaData == null) ? Bundle.EMPTY : applicationInfo.metaData;
    }

    static synchronized zza zzdj(Context context) {
        zza zza;
        synchronized (zza.class) {
            if (zzibw == null) {
                zzibw = new zza(context);
            }
            zza = zzibw;
        }
        return zza;
    }

    static boolean zzdk(Context context) {
        if (((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        int myPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it2 = runningAppProcesses.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it2.next();
                if (next.pid == myPid) {
                    if (next.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static String zze(Bundle bundle, String str) {
        String string = bundle.getString(str);
        return string == null ? bundle.getString(str.replace("gcm.n.", "gcm.notification.")) : string;
    }

    private final String zzf(Bundle bundle, String str) {
        String zze = zze(bundle, str);
        if (!TextUtils.isEmpty(zze)) {
            return zze;
        }
        String valueOf = String.valueOf(str);
        String zze2 = zze(bundle, "_loc_key".length() != 0 ? valueOf.concat("_loc_key") : new String(valueOf));
        if (TextUtils.isEmpty(zze2)) {
            return null;
        }
        Resources resources = this.mContext.getResources();
        int identifier = resources.getIdentifier(zze2, StringTypedProperty.TYPE, this.mContext.getPackageName());
        if (identifier == 0) {
            String valueOf2 = String.valueOf(str);
            String substring = ("_loc_key".length() != 0 ? valueOf2.concat("_loc_key") : new String(valueOf2)).substring(6);
            StringBuilder sb = new StringBuilder(String.valueOf(substring).length() + 49 + String.valueOf(zze2).length());
            sb.append(substring);
            sb.append(" resource not found: ");
            sb.append(zze2);
            sb.append(" Default value will be used.");
            Log.w("GcmNotification", sb.toString());
            return null;
        }
        String valueOf3 = String.valueOf(str);
        String zze3 = zze(bundle, "_loc_args".length() != 0 ? valueOf3.concat("_loc_args") : new String(valueOf3));
        if (TextUtils.isEmpty(zze3)) {
            return resources.getString(identifier);
        }
        try {
            JSONArray jSONArray = new JSONArray(zze3);
            Object[] objArr = new String[jSONArray.length()];
            for (int i = 0; i < objArr.length; i++) {
                objArr[i] = jSONArray.opt(i);
            }
            return resources.getString(identifier, objArr);
        } catch (JSONException unused) {
            String valueOf4 = String.valueOf(str);
            String substring2 = ("_loc_args".length() != 0 ? valueOf4.concat("_loc_args") : new String(valueOf4)).substring(6);
            StringBuilder sb2 = new StringBuilder(String.valueOf(substring2).length() + 41 + String.valueOf(zze3).length());
            sb2.append("Malformed ");
            sb2.append(substring2);
            sb2.append(": ");
            sb2.append(zze3);
            sb2.append("  Default value will be used.");
            Log.w("GcmNotification", sb2.toString());
            return null;
        } catch (MissingFormatArgumentException e) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(zze2).length() + 58 + String.valueOf(zze3).length());
            sb3.append("Missing format argument for ");
            sb3.append(zze2);
            sb3.append(": ");
            sb3.append(zze3);
            sb3.append(" Default value will be used.");
            Log.w("GcmNotification", sb3.toString(), e);
            return null;
        }
    }

    static void zzr(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Iterator<String> it2 = bundle.keySet().iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            String string = bundle.getString(next);
            if (next.startsWith("gcm.notification.")) {
                next = next.replace("gcm.notification.", "gcm.n.");
            }
            if (next.startsWith("gcm.n.")) {
                if (!"gcm.n.e".equals(next)) {
                    bundle2.putString(next.substring(6), string);
                }
                it2.remove();
            }
        }
        String string2 = bundle2.getString("sound2");
        if (string2 != null) {
            bundle2.remove("sound2");
            bundle2.putString("sound", string2);
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle(TransferService.INTENT_KEY_NOTIFICATION, bundle2);
        }
    }

    private final PendingIntent zzt(Bundle bundle) {
        Intent intent;
        String zze = zze(bundle, "gcm.n.click_action");
        if (!TextUtils.isEmpty(zze)) {
            intent = new Intent(zze);
            intent.setPackage(this.mContext.getPackageName());
            intent.setFlags(268435456);
        } else {
            intent = this.mContext.getPackageManager().getLaunchIntentForPackage(this.mContext.getPackageName());
            if (intent == null) {
                Log.w("GcmNotification", "No activity found to launch app");
                return null;
            }
        }
        Bundle bundle2 = new Bundle(bundle);
        GcmListenerService.zzq(bundle2);
        intent.putExtras(bundle2);
        for (String str : bundle2.keySet()) {
            if (str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                intent.removeExtra(str);
            }
        }
        return PendingIntent.getActivity(this.mContext, this.zziby.getAndIncrement(), intent, 1073741824);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0190  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0206  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x020f  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0218  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0221  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0226  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0239  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x024e  */
    public final boolean zzs(Bundle bundle) {
        int i;
        String zze;
        String zze2;
        Uri uri;
        PendingIntent zzt;
        Notification notification;
        String zze3;
        String str;
        CharSequence zzf = zzf(bundle, "gcm.n.title");
        if (TextUtils.isEmpty(zzf)) {
            zzf = this.mContext.getApplicationInfo().loadLabel(this.mContext.getPackageManager());
        }
        String zzf2 = zzf(bundle, "gcm.n.body");
        String zze4 = zze(bundle, "gcm.n.icon");
        if (!TextUtils.isEmpty(zze4)) {
            Resources resources = this.mContext.getResources();
            i = resources.getIdentifier(zze4, "drawable", this.mContext.getPackageName());
            if (i == 0 && (i = resources.getIdentifier(zze4, "mipmap", this.mContext.getPackageName())) == 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(zze4).length() + 57);
                sb.append("Icon resource ");
                sb.append(zze4);
                sb.append(" not found. Notification will use app icon.");
                Log.w("GcmNotification", sb.toString());
            }
            zze = zze(bundle, "gcm.n.color");
            zze2 = zze(bundle, "gcm.n.sound2");
            String str2 = null;
            if (!TextUtils.isEmpty(zze2)) {
                uri = null;
            } else if (autoconf.CONFIG_BUILD_CONFIG_NAME.equals(zze2) || this.mContext.getResources().getIdentifier(zze2, "raw", this.mContext.getPackageName()) == 0) {
                uri = RingtoneManager.getDefaultUri(2);
            } else {
                String packageName = this.mContext.getPackageName();
                StringBuilder sb2 = new StringBuilder("android.resource://".length() + 5 + String.valueOf(packageName).length() + String.valueOf(zze2).length());
                sb2.append("android.resource://");
                sb2.append(packageName);
                sb2.append("/raw/");
                sb2.append(zze2);
                uri = Uri.parse(sb2.toString());
            }
            zzt = zzt(bundle);
            if (zzq.isAtLeastO() || this.mContext.getApplicationInfo().targetSdkVersion <= 25) {
                NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(this.mContext).setAutoCancel(true).setSmallIcon(i);
                if (!TextUtils.isEmpty(zzf)) {
                    smallIcon.setContentTitle(zzf);
                }
                if (!TextUtils.isEmpty(zzf2)) {
                    smallIcon.setContentText(zzf2);
                }
                if (!TextUtils.isEmpty(zze)) {
                    smallIcon.setColor(Color.parseColor(zze));
                }
                if (uri != null) {
                    smallIcon.setSound(uri);
                }
                if (zzt != null) {
                    smallIcon.setContentIntent(zzt);
                }
                notification = smallIcon.build();
            } else {
                String zze5 = zze(bundle, "gcm.n.android_channel_id");
                if (zzq.isAtLeastO()) {
                    NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService(NotificationManager.class);
                    if (!TextUtils.isEmpty(zze5)) {
                        if (notificationManager.getNotificationChannel(zze5) == null) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(zze5).length() + 122);
                            sb3.append("Notification Channel requested (");
                            sb3.append(zze5);
                            sb3.append(") has not been created by the app. Manifest configuration, or default, value will be used.");
                            Log.w("GcmNotification", sb3.toString());
                        }
                        str2 = zze5;
                    }
                    zze5 = this.zzibx;
                    if (zze5 == null) {
                        this.zzibx = zzauu().getString("com.google.android.gms.gcm.default_notification_channel_id");
                        if (TextUtils.isEmpty(this.zzibx)) {
                            str = "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.";
                            Log.w("GcmNotification", str);
                            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                            }
                            this.zzibx = "fcm_fallback_notification_channel";
                        } else if (notificationManager.getNotificationChannel(this.zzibx) == null) {
                            str = "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.";
                            Log.w("GcmNotification", str);
                            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                                notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", this.mContext.getString(R.string.gcm_fallback_notification_channel_label), 3));
                            }
                            this.zzibx = "fcm_fallback_notification_channel";
                        }
                        str2 = this.zzibx;
                    }
                    str2 = zze5;
                }
                Notification.Builder smallIcon2 = new Notification.Builder(this.mContext).setAutoCancel(true).setSmallIcon(i);
                if (!TextUtils.isEmpty(zzf)) {
                    smallIcon2.setContentTitle(zzf);
                }
                if (!TextUtils.isEmpty(zzf2)) {
                    smallIcon2.setContentText(zzf2);
                    smallIcon2.setStyle(new Notification.BigTextStyle().bigText(zzf2));
                }
                if (!TextUtils.isEmpty(zze)) {
                    smallIcon2.setColor(Color.parseColor(zze));
                }
                if (uri != null) {
                    smallIcon2.setSound(uri);
                }
                if (zzt != null) {
                    smallIcon2.setContentIntent(zzt);
                }
                if (str2 != null) {
                    smallIcon2.setChannelId(str2);
                }
                notification = smallIcon2.build();
            }
            zze3 = zze(bundle, "gcm.n.tag");
            if (Log.isLoggable("GcmNotification", 3)) {
                Log.d("GcmNotification", "Showing notification");
            }
            NotificationManager notificationManager2 = (NotificationManager) this.mContext.getSystemService(TransferService.INTENT_KEY_NOTIFICATION);
            if (TextUtils.isEmpty(zze3)) {
                long uptimeMillis = SystemClock.uptimeMillis();
                StringBuilder sb4 = new StringBuilder(37);
                sb4.append("GCM-Notification:");
                sb4.append(uptimeMillis);
                zze3 = sb4.toString();
            }
            notificationManager2.notify(zze3, 0, notification);
            return true;
        }
        int i2 = this.mContext.getApplicationInfo().icon;
        i = i2 == 0 ? 17301651 : i2;
        zze = zze(bundle, "gcm.n.color");
        zze2 = zze(bundle, "gcm.n.sound2");
        String str22 = null;
        if (!TextUtils.isEmpty(zze2)) {
        }
        zzt = zzt(bundle);
        if (zzq.isAtLeastO()) {
        }
        NotificationCompat.Builder smallIcon3 = new NotificationCompat.Builder(this.mContext).setAutoCancel(true).setSmallIcon(i);
        if (!TextUtils.isEmpty(zzf)) {
        }
        if (!TextUtils.isEmpty(zzf2)) {
        }
        if (!TextUtils.isEmpty(zze)) {
        }
        if (uri != null) {
        }
        if (zzt != null) {
        }
        notification = smallIcon3.build();
        zze3 = zze(bundle, "gcm.n.tag");
        if (Log.isLoggable("GcmNotification", 3)) {
        }
        NotificationManager notificationManager22 = (NotificationManager) this.mContext.getSystemService(TransferService.INTENT_KEY_NOTIFICATION);
        if (TextUtils.isEmpty(zze3)) {
        }
        notificationManager22.notify(zze3, 0, notification);
        return true;
    }
}
