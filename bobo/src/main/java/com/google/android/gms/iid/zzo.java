package com.google.android.gms.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.zzv;
import com.slzhibo.library.utils.LogConstants;
import java.io.File;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public final class zzo {
    private Context zzair;
    private SharedPreferences zzige;

    public zzo(Context context) {
        this(context, "com.google.android.gms.appid");
    }

    private zzo(Context context, String str) {
        this.zzair = context;
        this.zzige = context.getSharedPreferences(str, 0);
        String valueOf = String.valueOf(str);
        File file = new File(zzv.getNoBackupFilesDir(this.zzair), "-no-backup".length() != 0 ? valueOf.concat("-no-backup") : new String(valueOf));
        if (!file.exists()) {
            try {
                if (file.createNewFile() && !isEmpty()) {
                    Log.i("InstanceID/Store", "App restored, clearing state");
                    InstanceIDListenerService.zza(this.zzair, this);
                }
            } catch (IOException e) {
                if (Log.isLoggable("InstanceID/Store", 3)) {
                    String valueOf2 = String.valueOf(e.getMessage());
                    Log.d("InstanceID/Store", valueOf2.length() != 0 ? "Error creating file in no backup dir: ".concat(valueOf2) : new String("Error creating file in no backup dir: "));
                }
            }
        }
    }

    private final synchronized void zza(SharedPreferences.Editor editor, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + "|S|".length() + String.valueOf(str2).length());
        sb.append(str);
        sb.append("|S|");
        sb.append(str2);
        editor.putString(sb.toString(), str3);
    }

    private static String zzd(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + "|T|".length() + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    /* access modifiers changed from: package-private */
    public final synchronized String get(String str) {
        return this.zzige.getString(str, null);
    }

    /* access modifiers changed from: package-private */
    public final synchronized String get(String str, String str2) {
        SharedPreferences sharedPreferences;
        StringBuilder sb;
        sharedPreferences = this.zzige;
        sb = new StringBuilder(String.valueOf(str).length() + "|S|".length() + String.valueOf(str2).length());
        sb.append(str);
        sb.append("|S|");
        sb.append(str2);
        return sharedPreferences.getString(sb.toString(), null);
    }

    public final boolean isEmpty() {
        return this.zzige.getAll().isEmpty();
    }

    public final synchronized void zza(String str, String str2, String str3, String str4, String str5) {
        String zzd = zzd(str, str2, str3);
        SharedPreferences.Editor edit = this.zzige.edit();
        edit.putString(zzd, str4);
        edit.putString(LogConstants.APP_VERSION, str5);
        edit.putString("lastToken", Long.toString(System.currentTimeMillis() / 1000));
        edit.commit();
    }

    public final synchronized void zzavj() {
        this.zzige.edit().clear().commit();
    }

    /* access modifiers changed from: package-private */
    public final synchronized KeyPair zzc(String str, long j) {
        KeyPair zzavc;
        zzavc = zza.zzavc();
        SharedPreferences.Editor edit = this.zzige.edit();
        zza(edit, str, "|P|", InstanceID.zzo(zzavc.getPublic().getEncoded()));
        zza(edit, str, "|K|", InstanceID.zzo(zzavc.getPrivate().getEncoded()));
        zza(edit, str, "cre", Long.toString(j));
        edit.commit();
        return zzavc;
    }

    public final synchronized String zze(String str, String str2, String str3) {
        return this.zzige.getString(zzd(str, str2, str3), null);
    }

    public final synchronized void zzf(String str, String str2, String str3) {
        String zzd = zzd(str, str2, str3);
        SharedPreferences.Editor edit = this.zzige.edit();
        edit.remove(zzd);
        edit.commit();
    }

    public final synchronized void zzhz(String str) {
        SharedPreferences.Editor edit = this.zzige.edit();
        for (String str2 : this.zzige.getAll().keySet()) {
            if (str2.startsWith(str)) {
                edit.remove(str2);
            }
        }
        edit.commit();
    }

    public final void zzia(String str) {
        zzhz(String.valueOf(str).concat("|T|"));
    }

    /* access modifiers changed from: package-private */
    public final KeyPair zzib(String str) {
        String str2 = get(str, "|P|");
        String str3 = get(str, "|K|");
        if (!(str2 == null || str3 == null)) {
            try {
                byte[] decode = Base64.decode(str2, 8);
                byte[] decode2 = Base64.decode(str3, 8);
                KeyFactory instance = KeyFactory.getInstance("RSA");
                return new KeyPair(instance.generatePublic(new X509EncodedKeySpec(decode)), instance.generatePrivate(new PKCS8EncodedKeySpec(decode2)));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
                sb.append("Invalid key stored ");
                sb.append(valueOf);
                Log.w("InstanceID/Store", sb.toString());
                InstanceIDListenerService.zza(this.zzair, this);
            }
        }
        return null;
    }
}
