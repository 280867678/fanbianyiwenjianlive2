package com.google.android.gms.iid;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.gms.common.util.zzq;
import com.microsoft.appcenter.Constants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.interfaces.RSAPrivateKey;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

public final class zzl {
    private static String zzifp = null;
    private static boolean zzifq = false;
    private static int zzifr;
    private static int zzifs;
    private static int zzift;
    private static BroadcastReceiver zzifu;
    private Context zzair;
    private PendingIntent zzicn;
    private Messenger zzicr;
    private Map<String, Object> zzifv = new HashMap();
    private Messenger zzifw;
    private MessengerCompat zzifx;
    private long zzify;
    private long zzifz;
    private int zziga;
    private int zzigb;
    private long zzigc;

    public zzl(Context context) {
        this.zzair = context;
    }

    private static String zza(KeyPair keyPair, String... strArr) {
        String str;
        try {
            byte[] bytes = TextUtils.join(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, strArr).getBytes("UTF-8");
            try {
                PrivateKey privateKey = keyPair.getPrivate();
                Signature instance = Signature.getInstance(privateKey instanceof RSAPrivateKey ? "SHA256withRSA" : "SHA256withECDSA");
                instance.initSign(privateKey);
                instance.update(bytes);
                return InstanceID.zzo(instance.sign());
            } catch (GeneralSecurityException e) {
                e = e;
                str = "Unable to sign registration request";
                Log.e("InstanceID/Rpc", str, e);
                return null;
            }
        } catch (UnsupportedEncodingException e2) {
            e = e2;
            str = "Unable to encode string";
            Log.e("InstanceID/Rpc", str, e);
            return null;
        }
    }

    private static boolean zza(PackageManager packageManager) {
        for (ResolveInfo resolveInfo : packageManager.queryBroadcastReceivers(new Intent("com.google.iid.TOKEN_REQUEST"), 0)) {
            if (zza(packageManager, resolveInfo.activityInfo.packageName, "com.google.iid.TOKEN_REQUEST")) {
                zzifq = true;
                return true;
            }
        }
        return false;
    }

    private static boolean zza(PackageManager packageManager, String str, String str2) {
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", str) == 0) {
            return zzb(packageManager, str);
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 56 + String.valueOf(str2).length());
        sb.append("Possible malicious package ");
        sb.append(str);
        sb.append(" declares ");
        sb.append(str2);
        sb.append(" without permission");
        Log.w("InstanceID/Rpc", sb.toString());
        return false;
    }

    private final void zzae(Object obj) {
        synchronized (getClass()) {
            for (String str : this.zzifv.keySet()) {
                Object obj2 = this.zzifv.get(str);
                this.zzifv.put(str, obj);
                zze(obj2, obj);
            }
        }
    }

    private final void zzavh() {
        if (this.zzicr == null) {
            zzdp(this.zzair);
            this.zzicr = new Messenger(new zzm(this, Looper.getMainLooper()));
        }
    }

    private static synchronized String zzavi() {
        String num;
        synchronized (zzl.class) {
            int i = zzift;
            zzift = i + 1;
            num = Integer.toString(i);
        }
        return num;
    }

    /* JADX WARNING: Removed duplicated region for block: B:61:0x0228 A[SYNTHETIC] */
    private final Intent zzb(Bundle bundle, KeyPair keyPair) throws IOException {
        Intent intent;
        ConditionVariable conditionVariable = new ConditionVariable();
        String zzavi = zzavi();
        synchronized (getClass()) {
            this.zzifv.put(zzavi, conditionVariable);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.zzigc;
        if (j == 0 || elapsedRealtime > j) {
            zzavh();
            if (zzifp != null) {
                this.zzify = SystemClock.elapsedRealtime();
                Intent intent2 = new Intent(zzifq ? "com.google.iid.TOKEN_REQUEST" : "com.google.android.c2dm.intent.REGISTER");
                intent2.setPackage(zzifp);
                bundle.putString("gmsv", Integer.toString(zzdq(this.zzair)));
                bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
                bundle.putString("app_ver", Integer.toString(InstanceID.zzdm(this.zzair)));
                bundle.putString("app_ver_name", InstanceID.zzdn(this.zzair));
                bundle.putString("cliv", "iid-11910000");
                bundle.putString("appid", InstanceID.zza(keyPair));
                String zzo = InstanceID.zzo(keyPair.getPublic().getEncoded());
                bundle.putString("pub2", zzo);
                bundle.putString("sig", zza(keyPair, this.zzair.getPackageName(), zzo));
                intent2.putExtras(bundle);
                zzi(intent2);
                this.zzify = SystemClock.elapsedRealtime();
                StringBuilder sb = new StringBuilder(String.valueOf(zzavi).length() + 5);
                sb.append("|ID|");
                sb.append(zzavi);
                sb.append("|");
                intent2.putExtra("kid", sb.toString());
                StringBuilder sb2 = new StringBuilder(String.valueOf(zzavi).length() + 5);
                sb2.append("|ID|");
                sb2.append(zzavi);
                sb2.append("|");
                intent2.putExtra("X-kid", sb2.toString());
                boolean equals = "com.google.android.gsf".equals(zzifp);
                String stringExtra = intent2.getStringExtra("useGsf");
                if (stringExtra != null) {
                    equals = "1".equals(stringExtra);
                }
                if (Log.isLoggable("InstanceID/Rpc", 3)) {
                    String valueOf = String.valueOf(intent2.getExtras());
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 8);
                    sb3.append("Sending ");
                    sb3.append(valueOf);
                    Log.d("InstanceID/Rpc", sb3.toString());
                }
                if (this.zzifw != null) {
                    intent2.putExtra("google.messenger", this.zzicr);
                    Message obtain = Message.obtain();
                    obtain.obj = intent2;
                    try {
                        this.zzifw.send(obtain);
                    } catch (RemoteException unused) {
                        if (Log.isLoggable("InstanceID/Rpc", 3)) {
                            Log.d("InstanceID/Rpc", "Messenger failed, fallback to startService");
                        }
                    }
                    conditionVariable.block(30000);
                    synchronized (getClass()) {
                        Object remove = this.zzifv.remove(zzavi);
                        if (remove instanceof Intent) {
                            intent = (Intent) remove;
                        } else if (remove instanceof String) {
                            throw new IOException((String) remove);
                        } else {
                            String valueOf2 = String.valueOf(remove);
                            StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf2).length() + 12);
                            sb4.append("No response ");
                            sb4.append(valueOf2);
                            Log.w("InstanceID/Rpc", sb4.toString());
                            throw new IOException(InstanceID.ERROR_TIMEOUT);
                        }
                    }
                    return intent;
                }
                if (equals) {
                    synchronized (this) {
                        if (zzifu == null) {
                            zzifu = new zzn(this);
                            if (Log.isLoggable("InstanceID/Rpc", 3)) {
                                Log.d("InstanceID/Rpc", "Registered GSF callback receiver");
                            }
                            IntentFilter intentFilter = new IntentFilter("com.google.android.c2dm.intent.REGISTRATION");
                            intentFilter.addCategory(this.zzair.getPackageName());
                            this.zzair.registerReceiver(zzifu, intentFilter, "com.google.android.c2dm.permission.SEND", null);
                        }
                    }
                } else {
                    intent2.putExtra("google.messenger", this.zzicr);
                    intent2.putExtra("messenger2", "1");
                    if (this.zzifx != null) {
                        Message obtain2 = Message.obtain();
                        obtain2.obj = intent2;
                        try {
                            this.zzifx.send(obtain2);
                        } catch (RemoteException unused2) {
                            if (Log.isLoggable("InstanceID/Rpc", 3)) {
                                Log.d("InstanceID/Rpc", "Messenger failed, fallback to startService");
                            }
                        }
                        conditionVariable.block(30000);
                        synchronized (getClass()) {
                        }
                    }
                    if (!zzifq) {
                        this.zzair.startService(intent2);
                        conditionVariable.block(30000);
                        synchronized (getClass()) {
                        }
                    }
                }
                this.zzair.sendBroadcast(intent2);
                conditionVariable.block(30000);
                synchronized (getClass()) {
                }
            } else {
                throw new IOException(InstanceID.ERROR_MISSING_INSTANCEID_SERVICE);
            }
        } else {
            int i = this.zzigb;
            StringBuilder sb5 = new StringBuilder(78);
            sb5.append("Backoff mode, next request attempt: ");
            sb5.append(j - elapsedRealtime);
            sb5.append(" interval: ");
            sb5.append(i);
            Log.w("InstanceID/Rpc", sb5.toString());
            throw new IOException(InstanceID.ERROR_BACKOFF);
        }
    }

    private static boolean zzb(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            zzifp = applicationInfo.packageName;
            zzifs = applicationInfo.uid;
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean zzdo(Context context) {
        if (zzifp != null) {
            zzdp(context);
        }
        return zzifq;
    }

    public static String zzdp(Context context) {
        boolean z;
        String str = zzifp;
        if (str != null) {
            return str;
        }
        zzifr = Process.myUid();
        PackageManager packageManager = context.getPackageManager();
        if (!zzq.isAtLeastO()) {
            Iterator<ResolveInfo> it2 = packageManager.queryIntentServices(new Intent("com.google.android.c2dm.intent.REGISTER"), 0).iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (zza(packageManager, it2.next().serviceInfo.packageName, "com.google.android.c2dm.intent.REGISTER")) {
                        zzifq = false;
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                return zzifp;
            }
        }
        if (zza(packageManager)) {
            return zzifp;
        }
        Log.w("InstanceID/Rpc", "Failed to resolve IID implementation package, falling back");
        if (zzb(packageManager, "com.google.android.gms")) {
            zzifq = zzq.isAtLeastO();
            return zzifp;
        } else if (zzq.zzamn() || !zzb(packageManager, "com.google.android.gsf")) {
            Log.w("InstanceID/Rpc", "Google Play services is missing, unable to get tokens");
            return null;
        } else {
            zzifq = false;
            return zzifp;
        }
    }

    private static int zzdq(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(zzdp(context), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    private static void zze(Object obj, Object obj2) {
        if (obj instanceof ConditionVariable) {
            ((ConditionVariable) obj).open();
        }
        if (obj instanceof Messenger) {
            Messenger messenger = (Messenger) obj;
            Message obtain = Message.obtain();
            obtain.obj = obj2;
            try {
                messenger.send(obtain);
            } catch (RemoteException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
                sb.append("Failed to send response ");
                sb.append(valueOf);
                Log.w("InstanceID/Rpc", sb.toString());
            }
        }
    }

    private final synchronized void zzi(Intent intent) {
        if (this.zzicn == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            this.zzicn = PendingIntent.getBroadcast(this.zzair, 0, intent2, 0);
        }
        intent.putExtra("app", this.zzicn);
    }

    private final void zzi(String str, Object obj) {
        synchronized (getClass()) {
            Object obj2 = this.zzifv.get(str);
            this.zzifv.put(str, obj);
            zze(obj2, obj);
        }
    }

    static String zzj(Intent intent) throws IOException {
        if (intent != null) {
            String stringExtra = intent.getStringExtra("registration_id");
            if (stringExtra == null) {
                stringExtra = intent.getStringExtra("unregistered");
            }
            intent.getLongExtra("Retry-After", 0);
            if (stringExtra != null) {
                return stringExtra;
            }
            String stringExtra2 = intent.getStringExtra("error");
            if (stringExtra2 != null) {
                throw new IOException(stringExtra2);
            }
            String valueOf = String.valueOf(intent.getExtras());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 29);
            sb.append("Unexpected response from GCM ");
            sb.append(valueOf);
            Log.w("InstanceID/Rpc", sb.toString(), new Throwable());
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    /* access modifiers changed from: package-private */
    public final Intent zza(Bundle bundle, KeyPair keyPair) throws IOException {
        Intent zzb = zzb(bundle, keyPair);
        if (zzb == null || !zzb.hasExtra("google.messenger")) {
            return zzb;
        }
        Intent zzb2 = zzb(bundle, keyPair);
        if (zzb2 == null || !zzb2.hasExtra("google.messenger")) {
            return zzb2;
        }
        return null;
    }

    public final void zzc(Message message) {
        if (message != null) {
            if (message.obj instanceof Intent) {
                Intent intent = (Intent) message.obj;
                intent.setExtrasClassLoader(MessengerCompat.class.getClassLoader());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof MessengerCompat) {
                        this.zzifx = (MessengerCompat) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        this.zzifw = (Messenger) parcelableExtra;
                    }
                }
                zzk((Intent) message.obj);
                return;
            }
            Log.w("InstanceID/Rpc", "Dropping invalid message");
        }
    }

    public final void zzk(Intent intent) {
        String str;
        String str2;
        if (intent != null) {
            String action = intent.getAction();
            if ("com.google.android.c2dm.intent.REGISTRATION".equals(action) || "com.google.android.gms.iid.InstanceID".equals(action)) {
                String stringExtra = intent.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent.getStringExtra("unregistered");
                }
                if (stringExtra == null) {
                    String stringExtra2 = intent.getStringExtra("error");
                    if (stringExtra2 == null) {
                        String valueOf = String.valueOf(intent.getExtras());
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 49);
                        sb.append("Unexpected response, no error or registration id ");
                        sb.append(valueOf);
                        Log.w("InstanceID/Rpc", sb.toString());
                        return;
                    }
                    if (Log.isLoggable("InstanceID/Rpc", 3)) {
                        String valueOf2 = String.valueOf(stringExtra2);
                        Log.d("InstanceID/Rpc", valueOf2.length() != 0 ? "Received InstanceID error ".concat(valueOf2) : new String("Received InstanceID error "));
                    }
                    if (stringExtra2.startsWith("|")) {
                        String[] split = stringExtra2.split("\\|");
                        if (!"ID".equals(split[1])) {
                            String valueOf3 = String.valueOf(stringExtra2);
                            Log.w("InstanceID/Rpc", valueOf3.length() != 0 ? "Unexpected structured response ".concat(valueOf3) : new String("Unexpected structured response "));
                        }
                        if (split.length > 2) {
                            String str3 = split[2];
                            String str4 = split[3];
                            if (str4.startsWith(Constants.COMMON_SCHEMA_PREFIX_SEPARATOR)) {
                                str4 = str4.substring(1);
                            }
                            str2 = str3;
                            stringExtra2 = str4;
                        } else {
                            stringExtra2 = "UNKNOWN";
                            str2 = null;
                        }
                        intent.putExtra("error", stringExtra2);
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        zzae(stringExtra2);
                    } else {
                        zzi(str2, stringExtra2);
                    }
                    long longExtra = intent.getLongExtra("Retry-After", 0);
                    if (longExtra > 0) {
                        this.zzifz = SystemClock.elapsedRealtime();
                        this.zzigb = ((int) longExtra) * 1000;
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        int i = this.zzigb;
                        this.zzigc = elapsedRealtime + ((long) i);
                        StringBuilder sb2 = new StringBuilder(52);
                        sb2.append("Explicit request from server to backoff: ");
                        sb2.append(i);
                        Log.w("InstanceID/Rpc", sb2.toString());
                    } else if (("SERVICE_NOT_AVAILABLE".equals(stringExtra2) || "AUTHENTICATION_FAILED".equals(stringExtra2)) && "com.google.android.gsf".equals(zzifp)) {
                        this.zziga++;
                        int i2 = this.zziga;
                        if (i2 >= 3) {
                            if (i2 == 3) {
                                this.zzigb = new Random().nextInt(1000) + 1000;
                            }
                            this.zzigb <<= 1;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                            int i3 = this.zzigb;
                            this.zzigc = elapsedRealtime2 + ((long) i3);
                            StringBuilder sb3 = new StringBuilder(String.valueOf(stringExtra2).length() + 31);
                            sb3.append("Backoff due to ");
                            sb3.append(stringExtra2);
                            sb3.append(" for ");
                            sb3.append(i3);
                            Log.w("InstanceID/Rpc", sb3.toString());
                        }
                    }
                } else {
                    this.zzify = SystemClock.elapsedRealtime();
                    this.zzigc = 0;
                    this.zziga = 0;
                    this.zzigb = 0;
                    if (stringExtra.startsWith("|")) {
                        String[] split2 = stringExtra.split("\\|");
                        if (!"ID".equals(split2[1])) {
                            String valueOf4 = String.valueOf(stringExtra);
                            Log.w("InstanceID/Rpc", valueOf4.length() != 0 ? "Unexpected structured response ".concat(valueOf4) : new String("Unexpected structured response "));
                        }
                        str = split2[2];
                        if (split2.length > 4) {
                            if ("SYNC".equals(split2[3])) {
                                Context context = this.zzair;
                                Intent intent2 = new Intent("com.google.android.gms.iid.InstanceID");
                                intent2.putExtra("CMD", "SYNC");
                                intent2.setClassName(context, "com.google.android.gms.gcm.GcmReceiver");
                                context.sendBroadcast(intent2);
                            } else if ("RST".equals(split2[3])) {
                                Context context2 = this.zzair;
                                InstanceID.getInstance(context2);
                                InstanceIDListenerService.zza(context2, InstanceID.zzavg());
                                intent.removeExtra("registration_id");
                                zzi(str, intent);
                                return;
                            }
                        }
                        String str5 = split2[split2.length - 1];
                        if (str5.startsWith(Constants.COMMON_SCHEMA_PREFIX_SEPARATOR)) {
                            str5 = str5.substring(1);
                        }
                        intent.putExtra("registration_id", str5);
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        zzae(intent);
                    } else {
                        zzi(str, intent);
                    }
                }
            } else if (Log.isLoggable("InstanceID/Rpc", 3)) {
                String valueOf5 = String.valueOf(intent.getAction());
                Log.d("InstanceID/Rpc", valueOf5.length() != 0 ? "Unexpected response ".concat(valueOf5) : new String("Unexpected response "));
            }
        } else if (Log.isLoggable("InstanceID/Rpc", 3)) {
            Log.d("InstanceID/Rpc", "Unexpected response: null");
        }
    }
}
