package com.google.android.gms.internal;

import android.content.Context;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

public final class zzbeu implements zzbeb {
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private static final zzcup zzfkh = new zzcup(zzcue.zzks("com.google.android.gms.clearcut.public")).zzku("gms:playlog:service:sampling_").zzkv("LogSampling__");
    private static Map<String, zzcui<String>> zzfki = null;
    private static Boolean zzfkj = null;
    private static Long zzfkk = null;
    private final Context zzair;

    public zzbeu(Context context) {
        this.zzair = context;
        if (zzfki == null) {
            zzfki = new HashMap();
        }
        Context context2 = this.zzair;
        if (context2 != null) {
            zzcui.zzdz(context2);
        }
    }

    private static boolean zzcb(Context context) {
        if (zzfkj == null) {
            zzfkj = Boolean.valueOf(zzbhf.zzdb(context).checkCallingOrSelfPermission("com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
        }
        return zzfkj.booleanValue();
    }

    private static zzbev zzfw(String str) {
        String str2;
        int i;
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(44);
        if (indexOf >= 0) {
            String substring = str.substring(0, indexOf);
            i = indexOf + 1;
            str2 = substring;
        } else {
            str2 = "";
            i = 0;
        }
        int indexOf2 = str.indexOf(47, i);
        if (indexOf2 <= 0) {
            String valueOf = String.valueOf(str);
            Log.e("LogSamplerImpl", valueOf.length() != 0 ? "Failed to parse the rule: ".concat(valueOf) : new String("Failed to parse the rule: "));
            return null;
        }
        try {
            long parseLong = Long.parseLong(str.substring(i, indexOf2));
            long parseLong2 = Long.parseLong(str.substring(indexOf2 + 1));
            if (parseLong >= 0 && parseLong2 >= 0) {
                return new zzbev(str2, parseLong, parseLong2);
            }
            StringBuilder sb = new StringBuilder(72);
            sb.append("negative values not supported: ");
            sb.append(parseLong);
            sb.append("/");
            sb.append(parseLong2);
            Log.e("LogSamplerImpl", sb.toString());
            return null;
        } catch (NumberFormatException e) {
            String valueOf2 = String.valueOf(str);
            Log.e("LogSamplerImpl", valueOf2.length() != 0 ? "parseLong() failed while parsing: ".concat(valueOf2) : new String("parseLong() failed while parsing: "), e);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.zzbeb
    public final boolean zzg(String str, int i) {
        long j;
        byte[] bArr;
        long j2;
        long j3;
        String str2 = null;
        if (str == null || str.isEmpty()) {
            str = i >= 0 ? String.valueOf(i) : null;
        }
        if (str == null) {
            return true;
        }
        Context context = this.zzair;
        if (context != null && zzcb(context)) {
            zzcui<String> zzcui = zzfki.get(str);
            if (zzcui == null) {
                zzcui = zzfkh.zzaw(str, null);
                zzfki.put(str, zzcui);
            }
            str2 = zzcui.get();
        }
        zzbev zzfw = zzfw(str2);
        if (zzfw == null) {
            return true;
        }
        String str3 = zzfw.zzfkl;
        Context context2 = this.zzair;
        if (zzfkk == null) {
            if (context2 != null) {
                zzfkk = zzcb(context2) ? Long.valueOf(zzdmf.getLong(context2.getContentResolver(), "android_id", 0)) : 0L;
            } else {
                j = 0;
                if (str3 != null || str3.isEmpty()) {
                    bArr = ByteBuffer.allocate(8).putLong(j).array();
                } else {
                    byte[] bytes = str3.getBytes(UTF_8);
                    ByteBuffer allocate = ByteBuffer.allocate(bytes.length + 8);
                    allocate.put(bytes);
                    allocate.putLong(j);
                    bArr = allocate.array();
                }
                long zzj = zzbep.zzj(bArr);
                j2 = zzfw.zzfkm;
                j3 = zzfw.zzfkn;
                if (j2 >= 0 || j3 < 0) {
                    StringBuilder sb = new StringBuilder(72);
                    sb.append("negative values not supported: ");
                    sb.append(j2);
                    sb.append("/");
                    sb.append(j3);
                    throw new IllegalArgumentException(sb.toString());
                } else if (j3 <= 0) {
                    return false;
                } else {
                    return ((zzj > 0 ? 1 : (zzj == 0 ? 0 : -1)) >= 0 ? zzj % j3 : (((Long.MAX_VALUE % j3) + 1) + ((zzj & Long.MAX_VALUE) % j3)) % j3) < j2;
                }
            }
        }
        j = zzfkk.longValue();
        if (str3 != null) {
        }
        bArr = ByteBuffer.allocate(8).putLong(j).array();
        long zzj2 = zzbep.zzj(bArr);
        j2 = zzfw.zzfkm;
        j3 = zzfw.zzfkn;
        if (j2 >= 0) {
        }
        StringBuilder sb2 = new StringBuilder(72);
        sb2.append("negative values not supported: ");
        sb2.append(j2);
        sb2.append("/");
        sb2.append(j3);
        throw new IllegalArgumentException(sb2.toString());
    }
}
