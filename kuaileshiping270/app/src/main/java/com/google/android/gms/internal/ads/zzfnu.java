package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzfnu implements zzfmk {
    public final Object zza;
    public final zzfnv zzb;
    public final zzfog zzc;
    public final zzfmh zzd;

    public zzfnu(@NonNull Object obj, @NonNull zzfnv zzfnvVar, @NonNull zzfog zzfogVar, @NonNull zzfmh zzfmhVar) {
        this.zza = obj;
        this.zzb = zzfnvVar;
        this.zzc = zzfogVar;
        this.zzd = zzfmhVar;
    }

    @Nullable
    public static String zzi(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        zzakb zza = zzakc.zza();
        zza.zzc(5);
        zza.zza(zzgjf.zzv(bArr));
        return Base64.encodeToString(zza.zzah().zzar(), 11);
    }

    @Nullable
    private final synchronized byte[] zzj(Map<String, String> map, Map<String, Object> map2) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e) {
            this.zzd.zzc(2007, System.currentTimeMillis() - currentTimeMillis, e);
            return null;
        }
        return (byte[]) this.zza.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(this.zza, null, map2);
    }

    @Override // com.google.android.gms.internal.ads.zzfmk
    @Nullable
    public final synchronized String zza(Context context, String str, String str2, View view, Activity activity) {
        Map<String, Object> zza;
        zza = this.zzc.zza();
        zza.put("f", "c");
        zza.put("ctx", context);
        zza.put("cs", str2);
        zza.put("aid", null);
        zza.put("view", view);
        zza.put("act", activity);
        return zzi(zzj(null, zza));
    }

    @Override // com.google.android.gms.internal.ads.zzfmk
    @Nullable
    public final synchronized String zzb(Context context, String str, View view, Activity activity) {
        Map<String, Object> zzc;
        zzc = this.zzc.zzc();
        zzc.put("f", WebvttCueParser.TAG_VOICE);
        zzc.put("ctx", context);
        zzc.put("aid", null);
        zzc.put("view", view);
        zzc.put("act", null);
        return zzi(zzj(null, zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzfmk
    @Nullable
    public final synchronized String zzc(Context context, String str) {
        Map<String, Object> zzb;
        zzb = this.zzc.zzb();
        zzb.put("f", "q");
        zzb.put("ctx", context);
        zzb.put("aid", null);
        return zzi(zzj(null, zzb));
    }

    @Override // com.google.android.gms.internal.ads.zzfmk
    public final synchronized void zzd(String str, MotionEvent motionEvent) throws zzfoe {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            HashMap hashMap = new HashMap();
            hashMap.put(SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME, new Throwable());
            hashMap.put("aid", null);
            hashMap.put("evt", motionEvent);
            this.zza.getClass().getDeclaredMethod("he", Map.class).invoke(this.zza, hashMap);
            this.zzd.zzd(3003, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e) {
            throw new zzfoe(2005, e);
        }
    }

    public final synchronized int zze() throws zzfoe {
        try {
        } catch (Exception e) {
            throw new zzfoe(2006, e);
        }
        return ((Integer) this.zza.getClass().getDeclaredMethod("lcs", new Class[0]).invoke(this.zza, new Object[0])).intValue();
    }

    public final zzfnv zzf() {
        return this.zzb;
    }

    public final synchronized void zzg() throws zzfoe {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.zza.getClass().getDeclaredMethod("close", new Class[0]).invoke(this.zza, new Object[0]);
            this.zzd.zzd(3001, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e) {
            throw new zzfoe(2003, e);
        }
    }

    public final synchronized boolean zzh() throws zzfoe {
        try {
        } catch (Exception e) {
            throw new zzfoe(2001, e);
        }
        return ((Boolean) this.zza.getClass().getDeclaredMethod("init", new Class[0]).invoke(this.zza, new Object[0])).booleanValue();
    }
}
