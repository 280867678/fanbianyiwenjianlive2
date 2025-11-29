package com.google.android.gms.iid;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.util.ArrayMap;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.slzhibo.library.utils.LogConstants;
import java.io.IOException;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

public class InstanceID {
    public static final String ERROR_BACKOFF = "RETRY_LATER";
    public static final String ERROR_MAIN_THREAD = "MAIN_THREAD";
    public static final String ERROR_MISSING_INSTANCEID_SERVICE = "MISSING_INSTANCEID_SERVICE";
    public static final String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    public static final String ERROR_TIMEOUT = "TIMEOUT";
    private static Map<String, InstanceID> zzifg = new ArrayMap();
    private static zzo zzifh;
    private static zzl zzifi;
    private static String zzifm;
    private Context mContext;
    private KeyPair zzifj;
    private String zzifk = "";
    private long zzifl;

    private InstanceID(Context context, String str, Bundle bundle) {
        this.mContext = context.getApplicationContext();
        this.zzifk = str;
    }

    public static InstanceID getInstance(Context context) {
        return getInstance(context, null);
    }

    @KeepForSdk
    public static synchronized InstanceID getInstance(Context context, Bundle bundle) {
        InstanceID instanceID;
        synchronized (InstanceID.class) {
            String string = bundle == null ? "" : bundle.getString("subtype");
            if (string == null) {
                string = "";
            }
            Context applicationContext = context.getApplicationContext();
            if (zzifh == null) {
                zzifh = new zzo(applicationContext);
                zzifi = new zzl(applicationContext);
            }
            zzifm = Integer.toString(zzdm(applicationContext));
            instanceID = zzifg.get(string);
            if (instanceID == null) {
                instanceID = new InstanceID(applicationContext, string, bundle);
                zzifg.put(string, instanceID);
            }
        }
        return instanceID;
    }

    static String zza(KeyPair keyPair) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(keyPair.getPublic().getEncoded());
            digest[0] = (byte) ((digest[0] & 15) + 112);
            return Base64.encodeToString(digest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("InstanceID", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    private final KeyPair zzave() {
        if (this.zzifj == null) {
            this.zzifj = zzifh.zzib(this.zzifk);
        }
        if (this.zzifj == null) {
            this.zzifl = System.currentTimeMillis();
            this.zzifj = zzifh.zzc(this.zzifk, this.zzifl);
        }
        return this.zzifj;
    }

    public static zzo zzavg() {
        return zzifh;
    }

    static int zzdm(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("Never happens: can't find own package ");
            sb.append(valueOf);
            Log.w("InstanceID", sb.toString());
            return 0;
        }
    }

    static String zzdn(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("Never happens: can't find own package ");
            sb.append(valueOf);
            Log.w("InstanceID", sb.toString());
            return null;
        }
    }

    static String zzo(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    public void deleteInstanceID() throws IOException {
        zza("*", "*", null);
        zzavf();
    }

    public void deleteToken(String str, String str2) throws IOException {
        zza(str, str2, null);
    }

    public long getCreationTime() {
        String str;
        if (this.zzifl == 0 && (str = zzifh.get(this.zzifk, "cre")) != null) {
            this.zzifl = Long.parseLong(str);
        }
        return this.zzifl;
    }

    public String getId() {
        return zza(zzave());
    }

    @KeepForSdk
    public String getSubtype() {
        return this.zzifk;
    }

    public String getToken(String str, String str2) throws IOException {
        return getToken(str, str2, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0057 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0058  */
    public String getToken(String str, String str2, Bundle bundle) throws IOException {
        boolean z;
        String zze;
        String str3;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            String str4 = zzifh.get(LogConstants.APP_VERSION);
            boolean z2 = false;
            boolean z3 = true;
            if (!(str4 == null || !str4.equals(zzifm) || (str3 = zzifh.get("lastToken")) == null)) {
                if ((System.currentTimeMillis() / 1000) - Long.valueOf(Long.parseLong(str3)).longValue() <= 604800) {
                    z = false;
                    zze = !z ? null : zzifh.zze(this.zzifk, str, str2);
                    if (zze == null) {
                        return zze;
                    }
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    if (bundle.getString("ttl") != null) {
                        z3 = false;
                    }
                    if (!"jwt".equals(bundle.getString("type"))) {
                        z2 = z3;
                    }
                    String zzb = zzb(str, str2, bundle);
                    if (zzb != null && z2) {
                        zzifh.zza(this.zzifk, str, str2, zzb, zzifm);
                    }
                    return zzb;
                }
            }
            z = true;
            if (!z) {
            }
            if (zze == null) {
            }
        } else {
            throw new IOException("MAIN_THREAD");
        }
    }

    public final void zza(String str, String str2, Bundle bundle) throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            zzifh.zzf(this.zzifk, str, str2);
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("sender", str);
            if (str2 != null) {
                bundle.putString("scope", str2);
            }
            bundle.putString("subscription", str);
            bundle.putString("delete", "1");
            bundle.putString("X-delete", "1");
            bundle.putString("subtype", "".equals(this.zzifk) ? str : this.zzifk);
            if (!"".equals(this.zzifk)) {
                str = this.zzifk;
            }
            bundle.putString("X-subtype", str);
            zzl.zzj(zzifi.zza(bundle, zzave()));
            return;
        }
        throw new IOException("MAIN_THREAD");
    }

    public final void zzavf() {
        this.zzifl = 0;
        zzifh.zzhz(String.valueOf(this.zzifk).concat("|"));
        this.zzifj = null;
    }

    public final String zzb(String str, String str2, Bundle bundle) throws IOException {
        if (str2 != null) {
            bundle.putString("scope", str2);
        }
        bundle.putString("sender", str);
        String str3 = "".equals(this.zzifk) ? str : this.zzifk;
        if (!bundle.containsKey("legacy.register")) {
            bundle.putString("subscription", str);
            bundle.putString("subtype", str3);
            bundle.putString("X-subscription", str);
            bundle.putString("X-subtype", str3);
        }
        return zzl.zzj(zzifi.zza(bundle, zzave()));
    }
}
