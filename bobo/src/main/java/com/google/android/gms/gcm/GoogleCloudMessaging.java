package com.google.android.gms.gcm;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.support.annotation.RequiresPermission;
import android.support.v4.util.ArrayMap;
import com.google.android.gms.iid.InstanceID;
import com.google.android.gms.iid.zzl;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class GoogleCloudMessaging {
    public static final String ERROR_MAIN_THREAD = "MAIN_THREAD";
    public static final String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    public static final String INSTANCE_ID_SCOPE = "GCM";
    @Deprecated
    public static final String MESSAGE_TYPE_DELETED = "deleted_messages";
    @Deprecated
    public static final String MESSAGE_TYPE_MESSAGE = "gcm";
    @Deprecated
    public static final String MESSAGE_TYPE_SEND_ERROR = "send_error";
    @Deprecated
    public static final String MESSAGE_TYPE_SEND_EVENT = "send_event";
    private static GoogleCloudMessaging zzicm;
    private static final AtomicInteger zzicp = new AtomicInteger(1);
    private Context zzair;
    private PendingIntent zzicn;
    private final Map<String, Handler> zzico = Collections.synchronizedMap(new ArrayMap());
    private final BlockingQueue<Intent> zzicq = new LinkedBlockingQueue();
    private Messenger zzicr = new Messenger(new zzc(this, Looper.getMainLooper()));

    public static synchronized GoogleCloudMessaging getInstance(Context context) {
        GoogleCloudMessaging googleCloudMessaging;
        synchronized (GoogleCloudMessaging.class) {
            if (zzicm == null) {
                GoogleCloudMessaging googleCloudMessaging2 = new GoogleCloudMessaging();
                zzicm = googleCloudMessaging2;
                googleCloudMessaging2.zzair = context.getApplicationContext();
            }
            googleCloudMessaging = zzicm;
        }
        return googleCloudMessaging;
    }

    @Deprecated
    private final Intent zza(Bundle bundle, boolean z) throws IOException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        } else if (zzdl(this.zzair) >= 0) {
            Intent intent = new Intent(z ? "com.google.iid.TOKEN_REQUEST" : "com.google.android.c2dm.intent.REGISTER");
            intent.setPackage(zzl.zzdp(this.zzair));
            zzg(intent);
            int andIncrement = zzicp.getAndIncrement();
            StringBuilder sb = new StringBuilder("google.rpc".length() + 11);
            sb.append("google.rpc");
            sb.append(andIncrement);
            intent.putExtra("google.message_id", sb.toString());
            intent.putExtras(bundle);
            intent.putExtra("google.messenger", this.zzicr);
            if (z) {
                this.zzair.sendBroadcast(intent);
            } else {
                this.zzair.startService(intent);
            }
            try {
                return this.zzicq.poll(30000, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                throw new IOException(e.getMessage());
            }
        } else {
            throw new IOException("Google Play Services missing");
        }
    }

    @Deprecated
    private final synchronized String zza(boolean z, String... strArr) throws IOException {
        String zzdp = zzl.zzdp(this.zzair);
        if (zzdp != null) {
            String zzd = zzd(strArr);
            Bundle bundle = new Bundle();
            if (zzdp.contains(".gsf")) {
                bundle.putString("legacy.sender", zzd);
                return InstanceID.getInstance(this.zzair).getToken(zzd, INSTANCE_ID_SCOPE, bundle);
            }
            bundle.putString("sender", zzd);
            Intent zza = zza(bundle, z);
            if (zza != null) {
                String stringExtra = zza.getStringExtra("registration_id");
                if (stringExtra != null) {
                    return stringExtra;
                }
                String stringExtra2 = zza.getStringExtra("error");
                if (stringExtra2 != null) {
                    throw new IOException(stringExtra2);
                }
                throw new IOException("SERVICE_NOT_AVAILABLE");
            }
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    private final synchronized void zzauw() {
        if (this.zzicn != null) {
            this.zzicn.cancel();
            this.zzicn = null;
        }
    }

    private static String zzd(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("No senderIds");
        }
        StringBuilder sb = new StringBuilder(strArr[0]);
        for (int i = 1; i < strArr.length; i++) {
            sb.append(',');
            sb.append(strArr[i]);
        }
        return sb.toString();
    }

    public static int zzdl(Context context) {
        String zzdp = zzl.zzdp(context);
        if (zzdp == null) {
            return -1;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(zzdp, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return -1;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    /* access modifiers changed from: private */
    public final boolean zzf(Intent intent) {
        Handler remove;
        String stringExtra = intent.getStringExtra("In-Reply-To");
        if (stringExtra == null && intent.hasExtra("error")) {
            stringExtra = intent.getStringExtra("google.message_id");
        }
        if (stringExtra == null || (remove = this.zzico.remove(stringExtra)) == null) {
            return false;
        }
        Message obtain = Message.obtain();
        obtain.obj = intent;
        return remove.sendMessage(obtain);
    }

    private final synchronized void zzg(Intent intent) {
        if (this.zzicn == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            this.zzicn = PendingIntent.getBroadcast(this.zzair, 0, intent2, 0);
        }
        intent.putExtra("app", this.zzicn);
    }

    public void close() {
        zzicm = null;
        zza.zzibw = null;
        zzauw();
    }

    public String getMessageType(Intent intent) {
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction())) {
            return null;
        }
        String stringExtra = intent.getStringExtra("message_type");
        return stringExtra != null ? stringExtra : MESSAGE_TYPE_MESSAGE;
    }

    @RequiresPermission("com.google.android.c2dm.permission.RECEIVE")
    @Deprecated
    public synchronized String register(String... strArr) throws IOException {
        return zza(zzl.zzdo(this.zzair), strArr);
    }

    @RequiresPermission("com.google.android.c2dm.permission.RECEIVE")
    public void send(String str, String str2, long j, Bundle bundle) throws IOException {
        if (str != null) {
            String zzdp = zzl.zzdp(this.zzair);
            if (zzdp != null) {
                Intent intent = new Intent("com.google.android.gcm.intent.SEND");
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                zzg(intent);
                intent.setPackage(zzdp);
                intent.putExtra("google.to", str);
                intent.putExtra("google.message_id", str2);
                intent.putExtra("google.ttl", Long.toString(j));
                int indexOf = str.indexOf(64);
                String substring = indexOf > 0 ? str.substring(0, indexOf) : str;
                InstanceID.getInstance(this.zzair);
                intent.putExtra("google.from", InstanceID.zzavg().zze("", substring, INSTANCE_ID_SCOPE));
                if (zzdp.contains(".gsf")) {
                    Bundle bundle2 = new Bundle();
                    for (String str3 : bundle.keySet()) {
                        Object obj = bundle.get(str3);
                        if (obj instanceof String) {
                            String valueOf = String.valueOf(str3);
                            bundle2.putString(valueOf.length() != 0 ? "gcm.".concat(valueOf) : new String("gcm."), (String) obj);
                        }
                    }
                    bundle2.putString("google.to", str);
                    bundle2.putString("google.message_id", str2);
                    InstanceID.getInstance(this.zzair).zzb(INSTANCE_ID_SCOPE, "upstream", bundle2);
                    return;
                }
                this.zzair.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
                return;
            }
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        throw new IllegalArgumentException("Missing 'to'");
    }

    @RequiresPermission("com.google.android.c2dm.permission.RECEIVE")
    public void send(String str, String str2, Bundle bundle) throws IOException {
        send(str, str2, -1, bundle);
    }

    @RequiresPermission("com.google.android.c2dm.permission.RECEIVE")
    @Deprecated
    public synchronized void unregister() throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            InstanceID.getInstance(this.zzair).deleteInstanceID();
        } else {
            throw new IOException("MAIN_THREAD");
        }
    }
}
