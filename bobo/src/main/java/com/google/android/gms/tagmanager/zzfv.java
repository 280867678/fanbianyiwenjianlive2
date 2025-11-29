package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Locale;

final class zzfv implements zzbe {
    private final Context mContext;
    private final String zzczb;
    private final zzfy zzkjy;
    private final zzfx zzkjz;

    zzfv(Context context, zzfx zzfx) {
        this(new zzfw(), context, zzfx);
    }

    private zzfv(zzfy zzfy, Context context, zzfx zzfx) {
        this.zzkjy = zzfy;
        this.mContext = context.getApplicationContext();
        this.zzkjz = zzfx;
        String str = Build.VERSION.RELEASE;
        Locale locale = Locale.getDefault();
        String str2 = null;
        if (!(locale == null || locale.getLanguage() == null || locale.getLanguage().length() == 0)) {
            StringBuilder sb = new StringBuilder();
            sb.append(locale.getLanguage().toLowerCase());
            if (!(locale.getCountry() == null || locale.getCountry().length() == 0)) {
                sb.append("-");
                sb.append(locale.getCountry().toLowerCase());
            }
            str2 = sb.toString();
        }
        this.zzczb = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", "GoogleTagManager", "4.00", str, str2, Build.MODEL, Build.ID);
    }

    private static URL zzd(zzbx zzbx) {
        try {
            return new URL(zzbx.zzbfa());
        } catch (MalformedURLException unused) {
            zzdj.e("Error trying to parse the GTM url.");
            return null;
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbe
    public final void zzal(List<zzbx> list) {
        int min = Math.min(list.size(), 40);
        boolean z = true;
        for (int i = 0; i < min; i++) {
            zzbx zzbx = list.get(i);
            URL zzd = zzd(zzbx);
            if (zzd == null) {
                zzdj.zzcu("No destination: discarding hit.");
                this.zzkjz.zzb(zzbx);
            } else {
                InputStream inputStream = null;
                try {
                    HttpURLConnection zzc = this.zzkjy.zzc(zzd);
                    if (z) {
                        try {
                            zzdo.zzej(this.mContext);
                            z = false;
                        } catch (Throwable th) {
                            if (0 != 0) {
                                inputStream.close();
                            }
                            zzc.disconnect();
                            throw th;
                        }
                    }
                    zzc.setRequestProperty("User-Agent", this.zzczb);
                    int responseCode = zzc.getResponseCode();
                    InputStream inputStream2 = zzc.getInputStream();
                    if (responseCode != 200) {
                        StringBuilder sb = new StringBuilder(25);
                        sb.append("Bad response: ");
                        sb.append(responseCode);
                        zzdj.zzcu(sb.toString());
                        this.zzkjz.zzc(zzbx);
                    } else {
                        this.zzkjz.zza(zzbx);
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    zzc.disconnect();
                } catch (IOException e) {
                    String valueOf = String.valueOf(e.getClass().getSimpleName());
                    zzdj.zzcu(valueOf.length() != 0 ? "Exception sending hit: ".concat(valueOf) : new String("Exception sending hit: "));
                    zzdj.zzcu(e.getMessage());
                    this.zzkjz.zzc(zzbx);
                }
            }
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbe
    public final boolean zzbeq() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzdj.v("...no network connectivity");
        return false;
    }
}
