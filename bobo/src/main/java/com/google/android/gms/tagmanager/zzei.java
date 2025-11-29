package com.google.android.gms.tagmanager;

import android.net.Uri;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* access modifiers changed from: package-private */
public class zzei {
    private static zzei zzkhm;
    private volatile String zzkdd = null;
    private volatile zza zzkhn = zza.NONE;
    private volatile String zzkho = null;
    private volatile String zzkhp = null;

    /* access modifiers changed from: package-private */
    public enum zza {
        NONE,
        CONTAINER,
        CONTAINER_DEBUG
    }

    zzei() {
    }

    static zzei zzbfo() {
        zzei zzei;
        synchronized (zzei.class) {
            if (zzkhm == null) {
                zzkhm = new zzei();
            }
            zzei = zzkhm;
        }
        return zzei;
    }

    private static String zzlu(String str) {
        return str.split("&")[0].split("=")[1];
    }

    /* access modifiers changed from: package-private */
    public final String getContainerId() {
        return this.zzkdd;
    }

    /* access modifiers changed from: package-private */
    public final zza zzbfp() {
        return this.zzkhn;
    }

    /* access modifiers changed from: package-private */
    public final String zzbfq() {
        return this.zzkho;
    }

    /* access modifiers changed from: package-private */
    public final synchronized boolean zzq(Uri uri) {
        try {
            String decode = URLDecoder.decode(uri.toString(), "UTF-8");
            if (decode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\?id=\\S+&gtm_auth=\\S+&gtm_preview=\\d+(&gtm_debug=x)?$")) {
                String valueOf = String.valueOf(decode);
                zzdj.v(valueOf.length() != 0 ? "Container preview url: ".concat(valueOf) : new String("Container preview url: "));
                this.zzkhn = decode.matches(".*?&gtm_debug=x$") ? zza.CONTAINER_DEBUG : zza.CONTAINER;
                this.zzkhp = uri.getQuery().replace("&gtm_debug=x", "");
                if (this.zzkhn == zza.CONTAINER || this.zzkhn == zza.CONTAINER_DEBUG) {
                    String valueOf2 = String.valueOf(this.zzkhp);
                    this.zzkho = valueOf2.length() != 0 ? "/r?".concat(valueOf2) : new String("/r?");
                }
                this.zzkdd = zzlu(this.zzkhp);
                return true;
            } else if (!decode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\?id=\\S+&gtm_preview=$")) {
                String valueOf3 = String.valueOf(decode);
                zzdj.zzcu(valueOf3.length() != 0 ? "Invalid preview uri: ".concat(valueOf3) : new String("Invalid preview uri: "));
                return false;
            } else if (!zzlu(uri.getQuery()).equals(this.zzkdd)) {
                return false;
            } else {
                String valueOf4 = String.valueOf(this.zzkdd);
                zzdj.v(valueOf4.length() != 0 ? "Exit preview mode for container: ".concat(valueOf4) : new String("Exit preview mode for container: "));
                this.zzkhn = zza.NONE;
                this.zzkho = null;
                return true;
            }
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }
}
