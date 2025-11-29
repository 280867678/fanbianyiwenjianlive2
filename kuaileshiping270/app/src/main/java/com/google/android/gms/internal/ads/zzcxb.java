package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Build;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.gms.ads.internal.util.zzaf;
import com.google.android.gms.ads.internal.zzt;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzcxb implements zzbwa<zzcxe> {
    public final Context zza;
    public final zzaxw zzb;
    public final PowerManager zzc;

    public zzcxb(Context context, zzaxw zzaxwVar) {
        this.zza = context;
        this.zzb = zzaxwVar;
        this.zzc = (PowerManager) context.getSystemService("power");
    }

    /* renamed from: zza */
    public final JSONObject zzb(zzcxe zzcxeVar) throws JSONException {
        JSONObject jSONObject;
        boolean z;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        zzaxz zzaxzVar = zzcxeVar.zzf;
        if (zzaxzVar == null) {
            jSONObject = new JSONObject();
        } else if (this.zzb.zzd() != null) {
            boolean z2 = zzaxzVar.zza;
            JSONObject jSONObject3 = new JSONObject();
            JSONObject put = jSONObject3.put("afmaVersion", this.zzb.zzb()).put("activeViewJSON", this.zzb.zzd()).put("timestamp", zzcxeVar.zzd).put("adFormat", this.zzb.zza()).put("hashCode", this.zzb.zzc()).put("isMraid", false);
            boolean z3 = zzcxeVar.zzc;
            JSONObject put2 = put.put("isStopped", false).put("isPaused", zzcxeVar.zzb).put("isNative", this.zzb.zze());
            if (Build.VERSION.SDK_INT >= 20) {
                z = this.zzc.isInteractive();
            } else {
                z = this.zzc.isScreenOn();
            }
            put2.put("isScreenOn", z).put("appMuted", zzt.zzr().zze()).put("appVolume", zzt.zzr().zza()).put("deviceVolume", zzaf.zzb(this.zza.getApplicationContext()));
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzef)).booleanValue()) {
                AudioManager audioManager = (AudioManager) this.zza.getApplicationContext().getSystemService("audio");
                Integer valueOf = audioManager == null ? null : Integer.valueOf(audioManager.getMode());
                if (valueOf != null) {
                    jSONObject3.put("audioMode", valueOf);
                }
            }
            Rect rect = new Rect();
            Display defaultDisplay = ((WindowManager) this.zza.getSystemService("window")).getDefaultDisplay();
            rect.right = defaultDisplay.getWidth();
            rect.bottom = defaultDisplay.getHeight();
            jSONObject3.put("windowVisibility", zzaxzVar.zzb).put("isAttachedToWindow", z2).put("viewBox", new JSONObject().put("top", zzaxzVar.zzc.top).put("bottom", zzaxzVar.zzc.bottom).put(TtmlNode.LEFT, zzaxzVar.zzc.left).put(TtmlNode.RIGHT, zzaxzVar.zzc.right)).put("adBox", new JSONObject().put("top", zzaxzVar.zzd.top).put("bottom", zzaxzVar.zzd.bottom).put(TtmlNode.LEFT, zzaxzVar.zzd.left).put(TtmlNode.RIGHT, zzaxzVar.zzd.right)).put("globalVisibleBox", new JSONObject().put("top", zzaxzVar.zze.top).put("bottom", zzaxzVar.zze.bottom).put(TtmlNode.LEFT, zzaxzVar.zze.left).put(TtmlNode.RIGHT, zzaxzVar.zze.right)).put("globalVisibleBoxVisible", zzaxzVar.zzf).put("localVisibleBox", new JSONObject().put("top", zzaxzVar.zzg.top).put("bottom", zzaxzVar.zzg.bottom).put(TtmlNode.LEFT, zzaxzVar.zzg.left).put(TtmlNode.RIGHT, zzaxzVar.zzg.right)).put("localVisibleBoxVisible", zzaxzVar.zzh).put("hitBox", new JSONObject().put("top", zzaxzVar.zzi.top).put("bottom", zzaxzVar.zzi.bottom).put(TtmlNode.LEFT, zzaxzVar.zzi.left).put(TtmlNode.RIGHT, zzaxzVar.zzi.right)).put("screenDensity", this.zza.getResources().getDisplayMetrics().density);
            jSONObject3.put("isVisible", zzcxeVar.zza);
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzba)).booleanValue()) {
                JSONArray jSONArray2 = new JSONArray();
                List<Rect> list = zzaxzVar.zzk;
                if (list != null) {
                    for (Rect rect2 : list) {
                        jSONArray2.put(new JSONObject().put("top", rect2.top).put("bottom", rect2.bottom).put(TtmlNode.LEFT, rect2.left).put(TtmlNode.RIGHT, rect2.right));
                    }
                }
                jSONObject3.put("scrollableContainerBoxes", jSONArray2);
            }
            if (!TextUtils.isEmpty(zzcxeVar.zze)) {
                jSONObject3.put("doneReasonCode", WebvttCueParser.TAG_UNDERLINE);
            }
            jSONObject = jSONObject3;
        } else {
            throw new JSONException("Active view Info cannot be null.");
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}
