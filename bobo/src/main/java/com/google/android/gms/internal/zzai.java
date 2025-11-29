package com.google.android.gms.internal;

import android.os.SystemClock;
import com.amazonaws.services.s3.Headers;
import com.amazonaws.services.s3.internal.Constants;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class zzai implements zzm {
    private static boolean DEBUG = zzae.DEBUG;
    @Deprecated
    private zzaq zzbp;
    private final zzah zzbq;
    private zzaj zzbr;

    public zzai(zzah zzah) {
        this(zzah, new zzaj(4096));
    }

    private zzai(zzah zzah, zzaj zzaj) {
        this.zzbq = zzah;
        this.zzbp = zzah;
        this.zzbr = zzaj;
    }

    @Deprecated
    public zzai(zzaq zzaq) {
        this(zzaq, new zzaj(4096));
    }

    @Deprecated
    private zzai(zzaq zzaq, zzaj zzaj) {
        this.zzbp = zzaq;
        this.zzbq = new zzag(zzaq);
        this.zzbr = zzaj;
    }

    private static List<zzl> zza(List<zzl> list, zzc zzc) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            for (zzl zzl : list) {
                treeSet.add(zzl.getName());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        if (zzc.zzg != null) {
            if (!zzc.zzg.isEmpty()) {
                for (zzl zzl2 : zzc.zzg) {
                    if (!treeSet.contains(zzl2.getName())) {
                        arrayList.add(zzl2);
                    }
                }
            }
        } else if (!zzc.zzf.isEmpty()) {
            for (Map.Entry<String, String> entry : zzc.zzf.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new zzl(entry.getKey(), entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    private static void zza(String str, zzr<?> zzr, zzad zzad) throws zzad {
        zzaa zzi = zzr.zzi();
        int zzh = zzr.zzh();
        try {
            zzi.zza(zzad);
            zzr.zzb(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(zzh)));
        } catch (zzad e) {
            zzr.zzb(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(zzh)));
            throw e;
        }
    }

    private final byte[] zza(InputStream inputStream, int i) throws IOException, zzab {
        zzat zzat = new zzat(this.zzbr, i);
        if (inputStream != null) {
            try {
                byte[] zzb = this.zzbr.zzb(1024);
                while (true) {
                    int read = inputStream.read(zzb);
                    if (read == -1) {
                        break;
                    }
                    zzat.write(zzb, 0, read);
                }
                byte[] byteArray = zzat.toByteArray();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                        zzae.zza("Error occurred when closing InputStream", new Object[0]);
                    }
                }
                this.zzbr.zza(zzb);
                zzat.close();
                return byteArray;
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                        zzae.zza("Error occurred when closing InputStream", new Object[0]);
                    }
                }
                this.zzbr.zza(null);
                zzat.close();
                throw th;
            }
        } else {
            throw new zzab();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00fb, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00fc, code lost:
        r17 = r5;
        r10 = null;
        r13 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0102, code lost:
        r0 = r10.getStatusCode();
        com.google.android.gms.internal.zzae.zzc("Unexpected response code %d for %s", java.lang.Integer.valueOf(r0), r27.getUrl());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0119, code lost:
        if (r13 != null) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x011b, code lost:
        r5 = new com.google.android.gms.internal.zzp(r0, r13, false, android.os.SystemClock.elapsedRealtime() - r3, (java.util.List<com.google.android.gms.internal.zzl>) r17);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x012b, code lost:
        if (r0 == 401) goto L_0x0155;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0134, code lost:
        if (r0 < 400) goto L_0x0141;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0140, code lost:
        throw new com.google.android.gms.internal.zzg(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0143, code lost:
        if (r0 < 500) goto L_0x014f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x014e, code lost:
        throw new com.google.android.gms.internal.zzab(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0154, code lost:
        throw new com.google.android.gms.internal.zzab(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0155, code lost:
        r0 = new com.google.android.gms.internal.zza(r5);
        r5 = com.coremedia.iso.boxes.AuthorBox.TYPE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x015d, code lost:
        r0 = new com.google.android.gms.internal.zzo();
        r5 = "network";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x016a, code lost:
        throw new com.google.android.gms.internal.zzq(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x016b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x016c, code lost:
        r2 = java.lang.String.valueOf(r27.getUrl());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x017c, code lost:
        if (r2.length() != 0) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x017e, code lost:
        r2 = "Bad URL ".concat(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0183, code lost:
        r2 = new java.lang.String("Bad URL ");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x018b, code lost:
        throw new java.lang.RuntimeException(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x018c, code lost:
        r0 = new com.google.android.gms.internal.zzac();
        r5 = "socket";
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x016b A[ExcHandler: MalformedURLException (r0v2 'e' java.net.MalformedURLException A[CUSTOM_DECLARE]), Splitter:B:2:0x0010] */
    /* JADX WARNING: Removed duplicated region for block: B:81:? A[ExcHandler: SocketTimeoutException (unused java.net.SocketTimeoutException), SYNTHETIC, Splitter:B:2:0x0010] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0165 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.zzm
    public zzp zzc(zzr<?> zzr) throws zzad {
        String str;
        zzad zzad;
        zzap zzap;
        Map<String, String> map;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            List emptyList = Collections.emptyList();
            try {
                zzc zze = zzr.zze();
                if (zze == null) {
                    map = Collections.emptyMap();
                } else {
                    HashMap hashMap = new HashMap();
                    if (zze.zza != null) {
                        hashMap.put(Headers.GET_OBJECT_IF_NONE_MATCH, zze.zza);
                    }
                    if (zze.zzc > 0) {
                        hashMap.put(Headers.GET_OBJECT_IF_MODIFIED_SINCE, zzao.zzb(zze.zzc));
                    }
                    map = hashMap;
                }
                zzap = this.zzbq.zza(zzr, map);
                int statusCode = zzap.getStatusCode();
                List<zzl> zzp = zzap.zzp();
                if (statusCode == 304) {
                    zzc zze2 = zzr.zze();
                    if (zze2 == null) {
                        return new zzp((int) TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, (byte[]) null, true, SystemClock.elapsedRealtime() - elapsedRealtime, zzp);
                    }
                    return new zzp((int) TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, zze2.data, true, SystemClock.elapsedRealtime() - elapsedRealtime, zza(zzp, zze2));
                }
                InputStream content = zzap.getContent();
                byte[] zza = content != null ? zza(content, zzap.getContentLength()) : new byte[0];
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                if (DEBUG || elapsedRealtime2 > 3000) {
                    Object[] objArr = new Object[5];
                    objArr[0] = zzr;
                    objArr[1] = Long.valueOf(elapsedRealtime2);
                    objArr[2] = zza != null ? Integer.valueOf(zza.length) : Constants.NULL_VERSION_ID;
                    objArr[3] = Integer.valueOf(statusCode);
                    objArr[4] = Integer.valueOf(zzr.zzi().zzc());
                    zzae.zzb("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                }
                if (statusCode >= 200 && statusCode <= 299) {
                    return new zzp(statusCode, zza, false, SystemClock.elapsedRealtime() - elapsedRealtime, zzp);
                }
                throw new IOException();
            } catch (SocketTimeoutException unused) {
            } catch (MalformedURLException e) {
            } catch (IOException e2) {
                IOException e3 = e2;
                List list = emptyList;
                byte[] bArr = null;
                if (zzap == null) {
                }
            }
            zza(str, zzr, zzad);
        }
    }
}
