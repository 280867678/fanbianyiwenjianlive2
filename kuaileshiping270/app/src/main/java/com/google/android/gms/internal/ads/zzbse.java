package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.PaintCompat;
import androidx.versionedparcelable.ParcelUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.overlay.zzu;
import com.google.android.gms.ads.internal.util.zzbv;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzb;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbes;
import com.google.android.gms.internal.ads.zzbuk;
import com.google.android.gms.internal.ads.zzcog;
import com.google.android.gms.internal.ads.zzcop;
import com.google.android.gms.internal.ads.zzcpm;
import com.google.android.gms.internal.ads.zzcpq;
import com.google.android.gms.internal.ads.zzcpu;
import com.google.android.gms.internal.ads.zzcpx;
import com.google.android.gms.internal.ads.zzcpz;
import com.google.android.gms.internal.ads.zzdmd;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzbse<T extends zzbes & zzcog & zzcop & zzbuk & zzcpm & zzcpq & zzcpu & zzdmd & zzcpx & zzcpz> implements zzbrt<T> {
    @Nullable
    public final zzb zza;
    @Nullable
    public final zzdyz zzb;
    @Nullable
    public final zzfio zzc;
    @Nullable
    public final zzcak zze;
    @Nullable
    public final zzehh zzf;
    public zzu zzg = null;
    public final zzcje zzd = new zzcje(null);

    public zzbse(zzb zzbVar, zzcak zzcakVar, zzehh zzehhVar, zzdyz zzdyzVar, zzfio zzfioVar) {
        this.zza = zzbVar;
        this.zze = zzcakVar;
        this.zzf = zzehhVar;
        this.zzb = zzdyzVar;
        this.zzc = zzfioVar;
    }

    public static int zzb(Map<String, String> map) {
        String str = map.get("o");
        if (str == null) {
            return -1;
        }
        if (TtmlNode.TAG_P.equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        if ("c".equalsIgnoreCase(str)) {
            return zzt.zzq().zzg();
        }
        return -1;
    }

    @VisibleForTesting
    public static Uri zzc(Context context, zzalt zzaltVar, Uri uri, View view, @Nullable Activity activity) {
        if (zzaltVar == null) {
            return uri;
        }
        try {
            return zzaltVar.zze(uri) ? zzaltVar.zza(uri, context, view, activity) : uri;
        } catch (zzalu unused) {
            return uri;
        } catch (Exception e) {
            zzt.zzo().zzs(e, "OpenGmsgHandler.maybeAddClickSignalsToUri");
            return uri;
        }
    }

    @VisibleForTesting
    public static Uri zzd(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException e) {
            String valueOf = String.valueOf(uri.toString());
            zzciz.zzh(valueOf.length() != 0 ? "Error adding click uptime parameter to url: ".concat(valueOf) : new String("Error adding click uptime parameter to url: "), e);
        }
        return uri;
    }

    public static boolean zzf(Map<String, String> map) {
        return "1".equals(map.get("custom_close"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00df, code lost:
        if (com.google.android.gms.internal.ads.zzbsd.zzc(r11, r5, r6, r7) == null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzh(T r18, java.util.Map<java.lang.String, java.lang.String> r19, boolean r20, java.lang.String r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbse.zzh(com.google.android.gms.internal.ads.zzbes, java.util.Map, boolean, java.lang.String, boolean):void");
    }

    private final void zzi(boolean z) {
        zzcak zzcakVar = this.zze;
        if (zzcakVar != null) {
            zzcakVar.zza(z);
        }
    }

    private final boolean zzj(T t, Context context, String str, String str2) {
        zzt.zzp();
        boolean zzJ = com.google.android.gms.ads.internal.util.zzt.zzJ(context);
        zzt.zzp();
        zzbv zzE = com.google.android.gms.ads.internal.util.zzt.zzE(context);
        zzdyz zzdyzVar = this.zzb;
        if (zzdyzVar != null) {
            zzehp.zzc(context, zzdyzVar, this.zzc, this.zzf, str2, "offline_open");
        }
        T t2 = t;
        boolean z = t2.zzQ().zzi() && t2.zzk() == null;
        if (zzJ) {
            this.zzf.zzh(this.zzd, str2);
            return false;
        }
        zzt.zzp();
        if (NotificationManagerCompat.from(context).areNotificationsEnabled() && zzE != null && !z) {
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgi)).booleanValue()) {
                if (t2.zzQ().zzi()) {
                    zzehp.zzh(t2.zzk(), null, zzE, this.zzf, this.zzb, this.zzc, str2, str);
                } else {
                    t.zzaG(zzE, this.zzf, this.zzb, this.zzc, str2, str, zzt.zzq().zzg());
                }
                zzdyz zzdyzVar2 = this.zzb;
                if (zzdyzVar2 != null) {
                    zzehp.zzc(context, zzdyzVar2, this.zzc, this.zzf, str2, "dialog_impression");
                }
                t.onAdClicked();
                return true;
            }
        }
        this.zzf.zzc(str2);
        if (this.zzb != null) {
            HashMap hashMap = new HashMap();
            zzt.zzp();
            if (!NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                hashMap.put("dialog_not_shown_reason", "notifications_disabled");
            } else if (zzE == null) {
                hashMap.put("dialog_not_shown_reason", "work_manager_unavailable");
            } else {
                if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzgi)).booleanValue()) {
                    hashMap.put("dialog_not_shown_reason", "notification_flow_disabled");
                } else if (z) {
                    hashMap.put("dialog_not_shown_reason", "fullscreen_no_activity");
                }
            }
            zzehp.zzd(context, this.zzb, this.zzc, this.zzf, str2, "dialog_not_shown", hashMap);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzk(int i) {
        if (this.zzb != null) {
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgq)).booleanValue()) {
                zzfio zzfioVar = this.zzc;
                zzfin zzb = zzfin.zzb("cct_action");
                zzb.zza("cct_open_status", zzbmg.zza(i));
                zzfioVar.zzb(zzb);
                return;
            }
            zzdyy zza = this.zzb.zza();
            zza.zzb("action", "cct_action");
            zza.zzb("cct_open_status", zzbmg.zza(i));
            zza.zzf();
        }
    }

    /* renamed from: zze */
    public final void zza(T t, Map<String, String> map) {
        boolean z;
        Object obj;
        HashMap hashMap;
        T t2 = t;
        String zzc = zzchj.zzc(map.get(WebvttCueParser.TAG_UNDERLINE), t2.getContext(), true);
        String str = map.get(ParcelUtils.INNER_BUNDLE_KEY);
        if (str == null) {
            zzciz.zzj("Action missing from an open GMSG.");
            return;
        }
        zzb zzbVar = this.zza;
        if (zzbVar == null || zzbVar.zzc()) {
            zzfdn zzF = t2.zzF();
            zzfdq zzR = t2.zzR();
            boolean z2 = false;
            String str2 = "";
            if (zzF == null || zzR == null) {
                z = false;
            } else {
                z = zzF.zzag;
                str2 = zzR.zzb;
            }
            boolean z3 = !((Boolean) zzbgq.zzc().zzb(zzblj.zzhk)).booleanValue() || !map.containsKey("sc") || !map.get("sc").equals("0");
            if ("expand".equalsIgnoreCase(str)) {
                if (t2.zzaC()) {
                    zzciz.zzj("Cannot expand WebView that is already expanded.");
                    return;
                }
                zzi(false);
                t.zzaH(zzf(map), zzb(map), z3);
            } else if ("webapp".equalsIgnoreCase(str)) {
                zzi(false);
                if (zzc != null) {
                    t.zzaI(zzf(map), zzb(map), zzc, z3);
                } else {
                    t.zzaJ(zzf(map), zzb(map), map.get("html"), map.get("baseurl"), z3);
                }
            } else if ("chrome_custom_tab".equalsIgnoreCase(str)) {
                Context context = t2.getContext();
                if (((Boolean) zzbgq.zzc().zzb(zzblj.zzdc)).booleanValue()) {
                    if (((Boolean) zzbgq.zzc().zzb(zzblj.zzdi)).booleanValue()) {
                        zze.zza("User opt out chrome custom tab.");
                    } else {
                        if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzdg)).booleanValue()) {
                            z2 = true;
                            break;
                        }
                        String str3 = (String) zzbgq.zzc().zzb(zzblj.zzdh);
                        if (!str3.isEmpty() && context != null) {
                            String packageName = context.getPackageName();
                            for (String str4 : zzfqp.zzc(zzfps.zzb(WebvttCueParser.CHAR_SEMI_COLON)).zzd(str3)) {
                                if (str4.equals(packageName)) {
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                    }
                }
                boolean zzg = zzbmh.zzg(t2.getContext());
                if (z2) {
                    if (!zzg) {
                        zzk(4);
                    } else {
                        zzi(true);
                        if (TextUtils.isEmpty(zzc)) {
                            zzciz.zzj("Cannot open browser with null or empty url");
                            zzk(7);
                            return;
                        }
                        Uri zzd = zzd(zzc(t2.getContext(), t2.zzK(), Uri.parse(zzc), t2.zzH(), t2.zzk()));
                        if (!z || this.zzf == null || !zzj(t, t2.getContext(), zzd.toString(), str2)) {
                            this.zzg = new zzbsb(this);
                            t.zzaF(new zzc(null, zzd.toString(), null, null, null, null, null, null, ObjectWrapper.wrap(this.zzg).asBinder(), true), z3);
                            return;
                        }
                        return;
                    }
                }
                map.put("use_first_package", "true");
                map.put("use_running_process", "true");
                zzh(t, map, z, str2, z3);
            } else if ("app".equalsIgnoreCase(str) && "true".equalsIgnoreCase(map.get("system_browser"))) {
                zzh(t, map, z, str2, z3);
            } else if (!"open_app".equalsIgnoreCase(str)) {
                zzi(true);
                String str5 = map.get("intent_url");
                Intent intent = null;
                if (!TextUtils.isEmpty(str5)) {
                    try {
                        intent = Intent.parseUri(str5, 0);
                    } catch (URISyntaxException e) {
                        String valueOf = String.valueOf(str5);
                        zzciz.zzh(valueOf.length() != 0 ? "Error parsing the url: ".concat(valueOf) : new String("Error parsing the url: "), e);
                    }
                }
                Intent intent2 = intent;
                if (!(intent2 == null || intent2.getData() == null)) {
                    Uri data = intent2.getData();
                    if (!Uri.EMPTY.equals(data)) {
                        Uri zzd2 = zzd(zzc(t2.getContext(), t2.zzK(), data, t2.zzH(), t2.zzk()));
                        if (!TextUtils.isEmpty(intent2.getType())) {
                            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzga)).booleanValue()) {
                                intent2.setDataAndType(zzd2, intent2.getType());
                            }
                        }
                        intent2.setData(zzd2);
                    }
                }
                boolean z4 = ((Boolean) zzbgq.zzc().zzb(zzblj.zzgm)).booleanValue() && "intent_async".equalsIgnoreCase(str) && map.containsKey("event_id");
                HashMap hashMap2 = new HashMap();
                if (z4) {
                    hashMap = hashMap2;
                    obj = TtmlNode.TAG_P;
                    this.zzg = new zzbsc(this, z3, t, hashMap2, map);
                    z3 = false;
                } else {
                    hashMap = hashMap2;
                    obj = TtmlNode.TAG_P;
                }
                if (intent2 == null) {
                    HashMap hashMap3 = hashMap;
                    if (!TextUtils.isEmpty(zzc)) {
                        zzc = zzd(zzc(t2.getContext(), t2.zzK(), Uri.parse(zzc), t2.zzH(), t2.zzk())).toString();
                    }
                    if (!z || this.zzf == null || !zzj(t, t2.getContext(), zzc, str2)) {
                        t.zzaF(new zzc(map.get(WebvttCueParser.TAG_ITALIC), zzc, map.get(PaintCompat.EM_STRING), map.get(obj), map.get("c"), map.get("f"), map.get("e"), this.zzg), z3);
                    } else if (z4) {
                        hashMap3.put(map.get("event_id"), Boolean.TRUE);
                        t.zzd("openIntentAsync", hashMap3);
                    }
                } else if (!z || this.zzf == null || !zzj(t, t2.getContext(), intent2.getData().toString(), str2)) {
                    t.zzaF(new zzc(intent2, this.zzg), z3);
                } else if (z4) {
                    HashMap hashMap4 = hashMap;
                    hashMap4.put(map.get("event_id"), Boolean.TRUE);
                    t.zzd("openIntentAsync", hashMap4);
                }
            } else if (((Boolean) zzbgq.zzc().zzb(zzblj.zzfZ)).booleanValue()) {
                zzi(true);
                String str6 = map.get(TtmlNode.TAG_P);
                if (str6 == null) {
                    zzciz.zzj("Package name missing from open app action.");
                } else if (!z || this.zzf == null || !zzj(t, t2.getContext(), str6, str2)) {
                    PackageManager packageManager = t2.getContext().getPackageManager();
                    if (packageManager == null) {
                        zzciz.zzj("Cannot get package manager from open app action.");
                        return;
                    }
                    Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str6);
                    if (launchIntentForPackage != null) {
                        t.zzaF(new zzc(launchIntentForPackage, this.zzg), z3);
                    }
                }
            }
        } else {
            this.zza.zzb(zzc);
        }
    }
}
