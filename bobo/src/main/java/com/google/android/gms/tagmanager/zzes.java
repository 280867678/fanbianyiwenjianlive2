package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.zzbr;
import com.google.android.gms.internal.zzdja;
import com.google.android.gms.internal.zzdjl;
import com.google.android.gms.internal.zzdjm;
import com.google.android.gms.internal.zzdjn;
import com.google.android.gms.internal.zzfjs;
import com.google.android.gms.tagmanager.zzei;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

final class zzes implements Runnable {
    private final Context mContext;
    private final String zzkdd;
    private volatile String zzkeb;
    private final zzdjm zzkia;
    private final String zzkib;
    private zzdi<zzbr> zzkic;
    private volatile zzal zzkid;
    private volatile String zzkie;

    private zzes(Context context, String str, zzdjm zzdjm, zzal zzal) {
        this.mContext = context;
        this.zzkia = zzdjm;
        this.zzkdd = str;
        this.zzkid = zzal;
        String valueOf = String.valueOf(str);
        this.zzkib = valueOf.length() != 0 ? "/r?id=".concat(valueOf) : new String("/r?id=");
        this.zzkeb = this.zzkib;
        this.zzkie = null;
    }

    public zzes(Context context, String str, zzal zzal) {
        this(context, str, new zzdjm(), zzal);
    }

    public final void run() {
        boolean z;
        if (this.zzkic != null) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                zzdj.v("...no network connectivity");
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                this.zzkic.zzei(zzda.zzkgo);
                return;
            }
            zzdj.v("Start loading resource from network ...");
            String zzbei = this.zzkid.zzbei();
            String str = this.zzkeb;
            StringBuilder sb = new StringBuilder(String.valueOf(zzbei).length() + String.valueOf(str).length() + "&v=a65833898".length());
            sb.append(zzbei);
            sb.append(str);
            sb.append("&v=a65833898");
            String sb2 = sb.toString();
            if (this.zzkie != null && !this.zzkie.trim().equals("")) {
                String valueOf = String.valueOf(sb2);
                String str2 = this.zzkie;
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + "&pv=".length() + String.valueOf(str2).length());
                sb3.append(valueOf);
                sb3.append("&pv=");
                sb3.append(str2);
                sb2 = sb3.toString();
            }
            if (zzei.zzbfo().zzbfp().equals(zzei.zza.CONTAINER_DEBUG)) {
                String valueOf2 = String.valueOf(sb2);
                sb2 = "&gtm_debug=x".length() != 0 ? valueOf2.concat("&gtm_debug=x") : new String(valueOf2);
            }
            zzdjl zzbjj = zzdjm.zzbjj();
            InputStream inputStream = null;
            try {
                inputStream = zzbjj.zzmy(sb2);
            } catch (FileNotFoundException unused) {
                String str3 = this.zzkdd;
                StringBuilder sb4 = new StringBuilder(String.valueOf(sb2).length() + 79 + String.valueOf(str3).length());
                sb4.append("No data is retrieved from the given url: ");
                sb4.append(sb2);
                sb4.append(". Make sure container_id: ");
                sb4.append(str3);
                sb4.append(" is correct.");
                zzdj.zzcu(sb4.toString());
                this.zzkic.zzei(zzda.zzkgq);
                zzbjj.close();
                return;
            } catch (zzdjn unused2) {
                String valueOf3 = String.valueOf(sb2);
                zzdj.zzcu(valueOf3.length() != 0 ? "Error when loading resource for url: ".concat(valueOf3) : new String("Error when loading resource for url: "));
                this.zzkic.zzei(zzda.zzkgr);
            } catch (IOException e) {
                String message = e.getMessage();
                StringBuilder sb5 = new StringBuilder(String.valueOf(sb2).length() + 40 + String.valueOf(message).length());
                sb5.append("Error when loading resources from url: ");
                sb5.append(sb2);
                sb5.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb5.append(message);
                zzdj.zzc(sb5.toString(), e);
                this.zzkic.zzei(zzda.zzkgp);
                zzbjj.close();
                return;
            } catch (Throwable th) {
                zzbjj.close();
                throw th;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                zzdja.zzb(inputStream, byteArrayOutputStream);
                zzbr zzbr = (zzbr) zzfjs.zza(new zzbr(), byteArrayOutputStream.toByteArray());
                String valueOf4 = String.valueOf(zzbr);
                StringBuilder sb6 = new StringBuilder(String.valueOf(valueOf4).length() + 43);
                sb6.append("Successfully loaded supplemented resource: ");
                sb6.append(valueOf4);
                zzdj.v(sb6.toString());
                if (zzbr.zzyi == null && zzbr.zzyh.length == 0) {
                    String valueOf5 = String.valueOf(this.zzkdd);
                    zzdj.v(valueOf5.length() != 0 ? "No change for container: ".concat(valueOf5) : new String("No change for container: "));
                }
                this.zzkic.onSuccess(zzbr);
                zzbjj.close();
                zzdj.v("Load resource from network finished.");
            } catch (IOException e2) {
                String message2 = e2.getMessage();
                StringBuilder sb7 = new StringBuilder(String.valueOf(sb2).length() + 51 + String.valueOf(message2).length());
                sb7.append("Error when parsing downloaded resources from url: ");
                sb7.append(sb2);
                sb7.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb7.append(message2);
                zzdj.zzc(sb7.toString(), e2);
                this.zzkic.zzei(zzda.zzkgq);
                zzbjj.close();
            }
        } else {
            throw new IllegalStateException("callback must be set before execute");
        }
    }

    /* access modifiers changed from: package-private */
    public final void zza(zzdi<zzbr> zzdi) {
        this.zzkic = zzdi;
    }

    /* access modifiers changed from: package-private */
    public final void zzlf(String str) {
        if (str == null) {
            str = this.zzkib;
        } else {
            String valueOf = String.valueOf(str);
            zzdj.zzbx(valueOf.length() != 0 ? "Setting CTFE URL path: ".concat(valueOf) : new String("Setting CTFE URL path: "));
        }
        this.zzkeb = str;
    }

    /* access modifiers changed from: package-private */
    public final void zzlv(String str) {
        String valueOf = String.valueOf(str);
        zzdj.zzbx(valueOf.length() != 0 ? "Setting previous container version: ".concat(valueOf) : new String("Setting previous container version: "));
        this.zzkie = str;
    }
}
