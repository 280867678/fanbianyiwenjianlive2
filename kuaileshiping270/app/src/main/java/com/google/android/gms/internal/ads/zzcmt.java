package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.ads.internal.util.zzcl;
import com.google.android.gms.ads.internal.util.zze;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public final class zzcmt implements zzbrt<zzclh> {
    public boolean zza;

    public static int zzb(Context context, Map<String, String> map, String str, int i) {
        String str2 = map.get(str);
        if (str2 != null) {
            try {
                zzbgo.zzb();
                i = zzcis.zzs(context, Integer.parseInt(str2));
            } catch (NumberFormatException unused) {
                StringBuilder sb = new StringBuilder(str.length() + 34 + str2.length());
                sb.append("Could not parse ");
                sb.append(str);
                sb.append(" in a video GMSG: ");
                sb.append(str2);
                zzciz.zzj(sb.toString());
            }
        }
        if (zze.zzc()) {
            StringBuilder sb2 = new StringBuilder(str.length() + 48 + String.valueOf(str2).length());
            sb2.append("Parse pixels for ");
            sb2.append(str);
            sb2.append(", got string ");
            sb2.append(str2);
            sb2.append(", int ");
            sb2.append(i);
            sb2.append(".");
            zze.zza(sb2.toString());
        }
        return i;
    }

    public static void zzc(zzckv zzckvVar, Map<String, String> map) {
        String str = map.get("minBufferMs");
        String str2 = map.get("maxBufferMs");
        String str3 = map.get("bufferForPlaybackMs");
        String str4 = map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = map.get("socketReceiveBufferSize");
        if (str != null) {
            try {
                zzckvVar.zzz(Integer.parseInt(str));
            } catch (NumberFormatException unused) {
                zzciz.zzj(String.format("Could not parse buffer parameters in loadControl video GMSG: (%s, %s)", str, str2));
                return;
            }
        }
        if (str2 != null) {
            zzckvVar.zzy(Integer.parseInt(str2));
        }
        if (str3 != null) {
            zzckvVar.zzw(Integer.parseInt(str3));
        }
        if (str4 != null) {
            zzckvVar.zzx(Integer.parseInt(str4));
        }
        if (str5 != null) {
            zzckvVar.zzB(Integer.parseInt(str5));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final /* bridge */ /* synthetic */ void zza(zzclh zzclhVar, Map map) {
        int i;
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        String str4;
        String[] split;
        zzclh zzclhVar2 = zzclhVar;
        String str5 = (String) map.get("action");
        if (str5 == null) {
            zzciz.zzj("Action missing from video GMSG.");
            return;
        }
        if (zzciz.zzm(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String jSONObject2 = jSONObject.toString();
            StringBuilder sb = new StringBuilder(str5.length() + 13 + String.valueOf(jSONObject2).length());
            sb.append("Video GMSG: ");
            sb.append(str5);
            sb.append(" ");
            sb.append(jSONObject2);
            zzciz.zze(sb.toString());
        }
        if (NotificationCompat.WearableExtender.KEY_BACKGROUND.equals(str5)) {
            String str6 = (String) map.get(TtmlNode.ATTR_TTS_COLOR);
            if (TextUtils.isEmpty(str6)) {
                zzciz.zzj("Color parameter missing from background video GMSG.");
                return;
            }
            try {
                zzclhVar2.setBackgroundColor(Color.parseColor(str6));
            } catch (IllegalArgumentException unused) {
                zzciz.zzj("Invalid color parameter in background video GMSG.");
            }
        } else if ("playerBackground".equals(str5)) {
            String str7 = (String) map.get(TtmlNode.ATTR_TTS_COLOR);
            if (TextUtils.isEmpty(str7)) {
                zzciz.zzj("Color parameter missing from playerBackground video GMSG.");
                return;
            }
            try {
                zzclhVar2.zzD(Color.parseColor(str7));
            } catch (IllegalArgumentException unused2) {
                zzciz.zzj("Invalid color parameter in playerBackground video GMSG.");
            }
        } else {
            if ("decoderProps".equals(str5)) {
                String str8 = (String) map.get("mimeTypes");
                if (str8 == null) {
                    zzciz.zzj("No MIME types specified for decoder properties inspection.");
                    HashMap hashMap = new HashMap();
                    hashMap.put(NotificationCompat.CATEGORY_EVENT, "decoderProps");
                    hashMap.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, "missingMimeTypes");
                    zzclhVar2.zzd("onVideoEvent", hashMap);
                    return;
                }
                HashMap hashMap2 = new HashMap();
                for (String str9 : str8.split(",")) {
                    hashMap2.put(str9, zzcl.zza(str9.trim()));
                }
                HashMap hashMap3 = new HashMap();
                hashMap3.put(NotificationCompat.CATEGORY_EVENT, "decoderProps");
                hashMap3.put("mimeTypes", hashMap2);
                zzclhVar2.zzd("onVideoEvent", hashMap3);
                return;
            }
            zzckw zzbx = zzclhVar2.zzbx();
            if (zzbx == null) {
                zzciz.zzj("Could not get underlay container for a video GMSG.");
                return;
            }
            boolean equals = "new".equals(str5);
            boolean equals2 = "position".equals(str5);
            if (equals || equals2) {
                Context context = zzclhVar2.getContext();
                int zzb = zzb(context, map, "x", 0);
                int zzb2 = zzb(context, map, "y", 0);
                int zzb3 = zzb(context, map, "w", -1);
                if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzcw)).booleanValue()) {
                    if (zze.zzc()) {
                        int zzj = zzclhVar2.zzj();
                        StringBuilder sb2 = new StringBuilder(110);
                        sb2.append("Calculate width with original width ");
                        sb2.append(zzb3);
                        sb2.append(", videoHost.getVideoBoundingWidth() ");
                        sb2.append(zzj);
                        sb2.append(", x ");
                        sb2.append(zzb);
                        sb2.append(".");
                        zze.zza(sb2.toString());
                    }
                    i = Math.min(zzb3, zzclhVar2.zzj() - zzb);
                } else if (zzb3 == -1) {
                    i = zzclhVar2.zzj();
                } else {
                    i = Math.min(zzb3, zzclhVar2.zzj());
                }
                int i4 = i;
                int zzb4 = zzb(context, map, "h", -1);
                if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzcw)).booleanValue()) {
                    if (zze.zzc()) {
                        int zzi = zzclhVar2.zzi();
                        StringBuilder sb3 = new StringBuilder(113);
                        sb3.append("Calculate height with original height ");
                        sb3.append(zzb4);
                        sb3.append(", videoHost.getVideoBoundingHeight() ");
                        sb3.append(zzi);
                        sb3.append(", y ");
                        sb3.append(zzb2);
                        sb3.append(".");
                        zze.zza(sb3.toString());
                    }
                    i2 = Math.min(zzb4, zzclhVar2.zzi() - zzb2);
                } else if (zzb4 == -1) {
                    i2 = zzclhVar2.zzi();
                } else {
                    i2 = Math.min(zzb4, zzclhVar2.zzi());
                }
                int i5 = i2;
                try {
                    i3 = Integer.parseInt((String) map.get("player"));
                } catch (NumberFormatException unused3) {
                    i3 = 0;
                }
                boolean parseBoolean = Boolean.parseBoolean((String) map.get("spherical"));
                if (!equals || zzbx.zza() != null) {
                    zzbx.zzb(zzb, zzb2, i4, i5);
                    return;
                }
                zzbx.zzc(zzb, zzb2, i4, i5, i3, parseBoolean, new zzclg((String) map.get("flags")));
                zzckv zza = zzbx.zza();
                if (zza != null) {
                    zzc(zza, map);
                    return;
                }
                return;
            }
            zzcpl zzs = zzclhVar2.zzs();
            if (zzs != null) {
                if ("timeupdate".equals(str5)) {
                    String str10 = (String) map.get("currentTime");
                    if (str10 == null) {
                        zzciz.zzj("currentTime parameter missing from timeupdate video GMSG.");
                        return;
                    }
                    try {
                        zzs.zzt(Float.parseFloat(str10));
                        return;
                    } catch (NumberFormatException unused4) {
                        if (str10.length() != 0) {
                            str4 = "Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str10);
                        } else {
                            str4 = new String("Could not parse currentTime parameter from timeupdate video GMSG: ");
                        }
                        zzciz.zzj(str4);
                        return;
                    }
                } else if ("skip".equals(str5)) {
                    zzs.zzu();
                    return;
                }
            }
            zzckv zza2 = zzbx.zza();
            if (zza2 == null) {
                HashMap hashMap4 = new HashMap();
                hashMap4.put(NotificationCompat.CATEGORY_EVENT, "no_video_view");
                zzclhVar2.zzd("onVideoEvent", hashMap4);
            } else if ("click".equals(str5)) {
                Context context2 = zzclhVar2.getContext();
                int zzb5 = zzb(context2, map, "x", 0);
                int zzb6 = zzb(context2, map, "y", 0);
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, zzb5, zzb6, 0);
                zza2.zzv(obtain);
                obtain.recycle();
            } else if ("currentTime".equals(str5)) {
                String str11 = (String) map.get("time");
                if (str11 == null) {
                    zzciz.zzj("Time parameter missing from currentTime video GMSG.");
                    return;
                }
                try {
                    zza2.zzu((int) (Float.parseFloat(str11) * 1000.0f));
                } catch (NumberFormatException unused5) {
                    if (str11.length() != 0) {
                        str3 = "Could not parse time parameter from currentTime video GMSG: ".concat(str11);
                    } else {
                        str3 = new String("Could not parse time parameter from currentTime video GMSG: ");
                    }
                    zzciz.zzj(str3);
                }
            } else if ("hide".equals(str5)) {
                zza2.setVisibility(4);
            } else if ("load".equals(str5)) {
                zza2.zzp();
            } else if ("loadControl".equals(str5)) {
                zzc(zza2, map);
            } else if ("muted".equals(str5)) {
                if (Boolean.parseBoolean((String) map.get("muted"))) {
                    zza2.zzq();
                } else {
                    zza2.zzG();
                }
            } else if ("pause".equals(str5)) {
                zza2.zzs();
            } else if ("play".equals(str5)) {
                zza2.zzt();
            } else if ("show".equals(str5)) {
                zza2.setVisibility(0);
            } else if ("src".equals(str5)) {
                String str12 = (String) map.get("src");
                Integer num = null;
                if (map.containsKey("periodicReportIntervalMs")) {
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) map.get("periodicReportIntervalMs")));
                    } catch (NumberFormatException unused6) {
                        String str13 = (String) map.get("periodicReportIntervalMs");
                        String.valueOf(str13).length();
                        zzciz.zzj("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ".concat(String.valueOf(str13)));
                    }
                }
                String[] strArr = {str12};
                String str14 = (String) map.get("demuxed");
                if (str14 != null) {
                    try {
                        JSONArray jSONArray = new JSONArray(str14);
                        String[] strArr2 = new String[jSONArray.length()];
                        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                            strArr2[i6] = jSONArray.getString(i6);
                        }
                        strArr = strArr2;
                    } catch (JSONException unused7) {
                        if (str14.length() != 0) {
                            str2 = "Malformed demuxed URL list for playback: ".concat(str14);
                        } else {
                            str2 = new String("Malformed demuxed URL list for playback: ");
                        }
                        zzciz.zzj(str2);
                        strArr = new String[]{str12};
                    }
                }
                if (num != null) {
                    zzclhVar2.zzC(num.intValue());
                }
                zza2.zzC(str12, strArr);
            } else if ("touchMove".equals(str5)) {
                Context context3 = zzclhVar2.getContext();
                zza2.zzF(zzb(context3, map, "dx", 0), zzb(context3, map, "dy", 0));
                if (!this.zza) {
                    zzclhVar2.zzw();
                    this.zza = true;
                }
            } else if ("volume".equals(str5)) {
                String str15 = (String) map.get("volume");
                if (str15 == null) {
                    zzciz.zzj("Level parameter missing from volume video GMSG.");
                    return;
                }
                try {
                    zza2.zzE(Float.parseFloat(str15));
                } catch (NumberFormatException unused8) {
                    if (str15.length() != 0) {
                        str = "Could not parse volume parameter from volume video GMSG: ".concat(str15);
                    } else {
                        str = new String("Could not parse volume parameter from volume video GMSG: ");
                    }
                    zzciz.zzj(str);
                }
            } else if ("watermark".equals(str5)) {
                zza2.zzm();
            } else {
                zzciz.zzj(str5.length() != 0 ? "Unknown video action: ".concat(str5) : new String("Unknown video action: "));
            }
        }
    }
}
