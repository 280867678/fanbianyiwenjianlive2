package com.google.android.gms.internal;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class zzal implements zzb {
    private final Map<String, zzam> zzbx;
    private long zzby;
    private final File zzbz;
    private final int zzca;

    public zzal(File file) {
        this(file, 5242880);
    }

    private zzal(File file, int i) {
        this.zzbx = new LinkedHashMap(16, 0.75f, true);
        this.zzby = 0;
        this.zzbz = file;
        this.zzca = 5242880;
    }

    private final synchronized void remove(String str) {
        boolean delete = zze(str).delete();
        removeEntry(str);
        if (!delete) {
            zzae.zzb("Could not delete cache entry for key=%s, filename=%s", str, zzd(str));
        }
    }

    private final void removeEntry(String str) {
        zzam remove = this.zzbx.remove(str);
        if (remove != null) {
            this.zzby -= remove.zzcb;
        }
    }

    private static int zza(InputStream inputStream) throws IOException {
        int read = inputStream.read();
        if (read != -1) {
            return read;
        }
        throw new EOFException();
    }

    private static InputStream zza(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }

    static String zza(zzan zzan) throws IOException {
        return new String(zza(zzan, zzc(zzan)), "UTF-8");
    }

    static void zza(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write(i >>> 24);
    }

    static void zza(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) ((int) j));
        outputStream.write((byte) ((int) (j >>> 8)));
        outputStream.write((byte) ((int) (j >>> 16)));
        outputStream.write((byte) ((int) (j >>> 24)));
        outputStream.write((byte) ((int) (j >>> 32)));
        outputStream.write((byte) ((int) (j >>> 40)));
        outputStream.write((byte) ((int) (j >>> 48)));
        outputStream.write((byte) ((int) (j >>> 56)));
    }

    static void zza(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        zza(outputStream, (long) bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    private final void zza(String str, zzam zzam) {
        if (!this.zzbx.containsKey(str)) {
            this.zzby += zzam.zzcb;
        } else {
            this.zzby += zzam.zzcb - this.zzbx.get(str).zzcb;
        }
        this.zzbx.put(str, zzam);
    }

    private static byte[] zza(zzan zzan, long j) throws IOException {
        long zzn = zzan.zzn();
        if (j >= 0 && j <= zzn) {
            int i = (int) j;
            if (((long) i) == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(zzan).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sb = new StringBuilder(73);
        sb.append("streamToBytes length=");
        sb.append(j);
        sb.append(", maxLength=");
        sb.append(zzn);
        throw new IOException(sb.toString());
    }

    static int zzb(InputStream inputStream) throws IOException {
        return (zza(inputStream) << 24) | zza(inputStream) | 0 | (zza(inputStream) << 8) | (zza(inputStream) << 16);
    }

    static List<zzl> zzb(zzan zzan) throws IOException {
        int zzb = zzb((InputStream) zzan);
        List<zzl> emptyList = zzb == 0 ? Collections.emptyList() : new ArrayList<>(zzb);
        for (int i = 0; i < zzb; i++) {
            emptyList.add(new zzl(zza(zzan).intern(), zza(zzan).intern()));
        }
        return emptyList;
    }

    static long zzc(InputStream inputStream) throws IOException {
        return (((long) zza(inputStream)) & 255) | 0 | ((((long) zza(inputStream)) & 255) << 8) | ((((long) zza(inputStream)) & 255) << 16) | ((((long) zza(inputStream)) & 255) << 24) | ((((long) zza(inputStream)) & 255) << 32) | ((((long) zza(inputStream)) & 255) << 40) | ((((long) zza(inputStream)) & 255) << 48) | ((255 & ((long) zza(inputStream))) << 56);
    }

    private static String zzd(String str) {
        int length = str.length() / 2;
        String valueOf = String.valueOf(String.valueOf(str.substring(0, length).hashCode()));
        String valueOf2 = String.valueOf(String.valueOf(str.substring(length).hashCode()));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    private final File zze(String str) {
        return new File(this.zzbz, zzd(str));
    }

    @Override // com.google.android.gms.internal.zzb
    public final synchronized void initialize() {
        if (!this.zzbz.exists()) {
            if (!this.zzbz.mkdirs()) {
                zzae.zzc("Unable to create cache dir %s", this.zzbz.getAbsolutePath());
            }
            return;
        }
        File[] listFiles = this.zzbz.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                try {
                    long length = file.length();
                    zzan zzan = new zzan(new BufferedInputStream(zza(file)), length);
                    try {
                        zzam zzc = zzam.zzc(zzan);
                        zzc.zzcb = length;
                        zza(zzc.key, zzc);
                    } finally {
                        zzan.close();
                    }
                } catch (IOException unused) {
                    file.delete();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.zzb
    public final synchronized zzc zza(String str) {
        zzam zzam = this.zzbx.get(str);
        if (zzam == null) {
            return null;
        }
        File zze = zze(str);
        try {
            zzan zzan = new zzan(new BufferedInputStream(zza(zze)), zze.length());
            try {
                zzam zzc = zzam.zzc(zzan);
                if (!TextUtils.equals(str, zzc.key)) {
                    zzae.zzb("%s: key=%s, found=%s", zze.getAbsolutePath(), str, zzc.key);
                    removeEntry(str);
                    return null;
                }
                byte[] zza = zza(zzan, zzan.zzn());
                zzc zzc2 = new zzc();
                zzc2.data = zza;
                zzc2.zza = zzam.zza;
                zzc2.zzb = zzam.zzb;
                zzc2.zzc = zzam.zzc;
                zzc2.zzd = zzam.zzd;
                zzc2.zze = zzam.zze;
                zzc2.zzf = zzao.zza(zzam.zzg);
                zzc2.zzg = Collections.unmodifiableList(zzam.zzg);
                zzan.close();
                return zzc2;
            } finally {
                zzan.close();
            }
        } catch (IOException e) {
            zzae.zzb("%s: %s", zze.getAbsolutePath(), e.toString());
            remove(str);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.zzb
    public final synchronized void zza(String str, zzc zzc) {
        long j;
        Iterator<Map.Entry<String, zzam>> it2;
        long length = (long) zzc.data.length;
        if (this.zzby + length >= ((long) this.zzca)) {
            if (zzae.DEBUG) {
                zzae.zza("Pruning old cache entries.", new Object[0]);
            }
            long j2 = this.zzby;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Iterator<Map.Entry<String, zzam>> it3 = this.zzbx.entrySet().iterator();
            int i = 0;
            while (true) {
                if (!it3.hasNext()) {
                    j = j2;
                    break;
                }
                zzam value = it3.next().getValue();
                if (zze(value.key).delete()) {
                    j = j2;
                    it2 = it3;
                    this.zzby -= value.zzcb;
                } else {
                    j = j2;
                    it2 = it3;
                    zzae.zzb("Could not delete cache entry for key=%s, filename=%s", value.key, zzd(value.key));
                }
                it2.remove();
                i++;
                if (((float) (this.zzby + length)) < ((float) this.zzca) * 0.9f) {
                    break;
                }
                j2 = j;
                it3 = it2;
            }
            if (zzae.DEBUG) {
                zzae.zza("pruned %d files, %d bytes, %d ms", Integer.valueOf(i), Long.valueOf(this.zzby - j), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
            }
        }
        File zze = zze(str);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(zze));
            zzam zzam = new zzam(str, zzc);
            if (zzam.zza(bufferedOutputStream)) {
                bufferedOutputStream.write(zzc.data);
                bufferedOutputStream.close();
                zza(str, zzam);
            } else {
                bufferedOutputStream.close();
                zzae.zzb("Failed to write header for %s", zze.getAbsolutePath());
                throw new IOException();
            }
        } catch (IOException unused) {
            if (!zze.delete()) {
                zzae.zzb("Could not clean up file %s", zze.getAbsolutePath());
            }
        }
    }
}
