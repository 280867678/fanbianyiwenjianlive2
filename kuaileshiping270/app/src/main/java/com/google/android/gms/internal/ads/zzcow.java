package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.load.engine.GlideException;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.overlay.zzl;
import com.google.android.gms.ads.internal.overlay.zzm;
import com.google.android.gms.ads.internal.overlay.zzo;
import com.google.android.gms.ads.internal.overlay.zzw;
import com.google.android.gms.ads.internal.util.zzbv;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzb;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.util.Predicate;
import com.google.android.gms.common.util.VisibleForTesting;
import com.tencent.smtt.sdk.WebView;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import tv.danmaku.ijk.media.player.IMediaPlayer;

@VisibleForTesting
@ParametersAreNonnullByDefault
/* loaded from: classes6.dex */
public class zzcow extends WebViewClient implements zzcqc {
    public static final /* synthetic */ int zzb = 0;
    public boolean zzA;
    public View.OnAttachStateChangeListener zzC;
    @Nullable
    public zzcgf zza;
    public final zzcop zzc;
    @Nullable
    public final zzbay zzd;
    public zzbes zzg;
    public zzo zzh;
    public zzcqa zzi;
    public zzcqb zzj;
    public zzbqt zzk;
    public zzbqv zzl;
    public zzdmd zzm;
    public boolean zzn;
    public boolean zzo;
    @GuardedBy("lock")
    public boolean zzp;
    @GuardedBy("lock")
    public boolean zzq;
    @GuardedBy("lock")
    public boolean zzr;
    public zzw zzs;
    @Nullable
    public zzcap zzt;
    public zzb zzu;
    @Nullable
    public zzfjs zzw;
    public boolean zzx;
    public boolean zzy;
    public int zzz;
    public final HashMap<String, List<zzbrt<? super zzcop>>> zze = new HashMap<>();
    public final Object zzf = new Object();
    public zzcak zzv = null;
    public final HashSet<String> zzB = new HashSet<>(Arrays.asList(((String) zzbgq.zzc().zzb(zzblj.zzeb)).split(",")));

    public zzcow(zzcop zzcopVar, @Nullable zzbay zzbayVar, boolean z) {
        zzcap zzcapVar = new zzcap(zzcopVar, zzcopVar.zzG(), new zzbkt(zzcopVar.getContext()));
        this.zzd = zzbayVar;
        this.zzc = zzcopVar;
        this.zzp = z;
        this.zzt = zzcapVar;
    }

    public static WebResourceResponse zzM() {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzay)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    private final WebResourceResponse zzN(String str, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnection;
        String str2;
        String str3;
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i = 0;
            while (true) {
                i++;
                if (i <= 20) {
                    URLConnection openConnection = url.openConnection();
                    openConnection.setConnectTimeout(10000);
                    openConnection.setReadTimeout(10000);
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        openConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    if (openConnection instanceof HttpURLConnection) {
                        httpURLConnection = (HttpURLConnection) openConnection;
                        zzt.zzp().zzk(this.zzc.getContext(), this.zzc.zzp().zza, false, httpURLConnection, false, 60000);
                        zzciy zzciyVar = new zzciy(null);
                        zzciyVar.zzc(httpURLConnection, null);
                        int responseCode = httpURLConnection.getResponseCode();
                        zzciyVar.zze(httpURLConnection, responseCode);
                        if (responseCode < 300 || responseCode >= 400) {
                            break;
                        }
                        String headerField = httpURLConnection.getHeaderField("Location");
                        if (headerField == null) {
                            throw new IOException("Missing Location header in redirect");
                        } else if (headerField.startsWith(WebView.SCHEME_TEL)) {
                            return null;
                        } else {
                            URL url2 = new URL(url, headerField);
                            String protocol = url2.getProtocol();
                            if (protocol == null) {
                                zzciz.zzj("Protocol is null");
                                return zzM();
                            } else if (protocol.equals("http") || protocol.equals("https")) {
                                if (headerField.length() != 0) {
                                    str2 = "Redirecting to ".concat(headerField);
                                } else {
                                    str2 = new String("Redirecting to ");
                                }
                                zzciz.zze(str2);
                                httpURLConnection.disconnect();
                                url = url2;
                            } else {
                                if (protocol.length() != 0) {
                                    str3 = "Unsupported scheme: ".concat(protocol);
                                } else {
                                    str3 = new String("Unsupported scheme: ");
                                }
                                zzciz.zzj(str3);
                                return zzM();
                            }
                        }
                    } else {
                        throw new IOException("Invalid protocol.");
                    }
                } else {
                    TrafficStats.clearThreadStatsTag();
                    throw new IOException("Too many redirects (20)");
                }
            }
            zzt.zzp();
            return com.google.android.gms.ads.internal.util.zzt.zzT(httpURLConnection);
        } finally {
            TrafficStats.clearThreadStatsTag();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzO(Map<String, String> map, List<zzbrt<? super zzcop>> list, String str) {
        String str2;
        if (zze.zzc()) {
            if (str.length() != 0) {
                str2 = "Received GMSG: ".concat(str);
            } else {
                str2 = new String("Received GMSG: ");
            }
            zze.zza(str2);
            for (String str3 : map.keySet()) {
                String str4 = map.get(str3);
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 4 + String.valueOf(str4).length());
                sb.append(GlideException.IndentedAppendable.INDENT);
                sb.append(str3);
                sb.append(": ");
                sb.append(str4);
                zze.zza(sb.toString());
            }
        }
        for (zzbrt<? super zzcop> zzbrtVar : list) {
            zzbrtVar.zza(this.zzc, map);
        }
    }

    private final void zzP() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.zzC;
        if (onAttachStateChangeListener != null) {
            ((View) this.zzc).removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzQ(final View view, final zzcgf zzcgfVar, final int i) {
        if (zzcgfVar.zzi() && i > 0) {
            zzcgfVar.zzg(view);
            if (zzcgfVar.zzi()) {
                com.google.android.gms.ads.internal.util.zzt.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcor
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzcow.this.zzn(view, zzcgfVar, i);
                    }
                }, 100L);
            }
        }
    }

    public static final boolean zzR(boolean z, zzcop zzcopVar) {
        return z && !zzcopVar.zzQ().zzi() && !zzcopVar.zzU().equals("interstitial_mb");
    }

    @Override // com.google.android.gms.internal.ads.zzbes
    public final void onAdClicked() {
        zzbes zzbesVar = this.zzg;
        if (zzbesVar != null) {
            zzbesVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(android.webkit.WebView webView, String str) {
        String valueOf = String.valueOf(str);
        zze.zza(valueOf.length() != 0 ? "Loading resource: ".concat(valueOf) : new String("Loading resource: "));
        Uri parse = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(parse.getScheme()) && "mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            zzi(parse);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(android.webkit.WebView webView, String str) {
        synchronized (this.zzf) {
            if (this.zzc.zzaB()) {
                zze.zza("Blank page loaded, 1...");
                this.zzc.zzW();
                return;
            }
            this.zzx = true;
            zzcqb zzcqbVar = this.zzj;
            if (zzcqbVar != null) {
                zzcqbVar.zza();
                this.zzj = null;
            }
            zzg();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(android.webkit.WebView webView, int i, String str, String str2) {
        this.zzo = true;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public final boolean onRenderProcessGone(android.webkit.WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.zzc.zzaA(renderProcessGoneDetail.didCrash(), renderProcessGoneDetail.rendererPriorityAtExit());
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, String str) {
        return zzc(str, Collections.emptyMap());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(android.webkit.WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView webView, String str) {
        String valueOf = String.valueOf(str);
        zze.zza(valueOf.length() != 0 ? "AdWebView shouldOverrideUrlLoading: ".concat(valueOf) : new String("AdWebView shouldOverrideUrlLoading: "));
        Uri parse = Uri.parse(str);
        if (!"gmsg".equalsIgnoreCase(parse.getScheme()) || !"mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            if (this.zzn && webView == this.zzc.zzI()) {
                String scheme = parse.getScheme();
                if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    zzbes zzbesVar = this.zzg;
                    if (zzbesVar != null) {
                        zzbesVar.onAdClicked();
                        zzcgf zzcgfVar = this.zza;
                        if (zzcgfVar != null) {
                            zzcgfVar.zzh(str);
                        }
                        this.zzg = null;
                    }
                    zzdmd zzdmdVar = this.zzm;
                    if (zzdmdVar != null) {
                        zzdmdVar.zzq();
                        this.zzm = null;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            if (!this.zzc.zzI().willNotDraw()) {
                try {
                    zzalt zzK = this.zzc.zzK();
                    if (zzK != null && zzK.zzf(parse)) {
                        Context context = this.zzc.getContext();
                        zzcop zzcopVar = this.zzc;
                        parse = zzK.zza(parse, context, (View) zzcopVar, zzcopVar.zzk());
                    }
                } catch (zzalu unused) {
                    String valueOf2 = String.valueOf(str);
                    zzciz.zzj(valueOf2.length() != 0 ? "Unable to append parameter to URL: ".concat(valueOf2) : new String("Unable to append parameter to URL: "));
                }
                zzb zzbVar = this.zzu;
                if (zzbVar == null || zzbVar.zzc()) {
                    zzr(new zzc("android.intent.action.VIEW", parse.toString(), null, null, null, null, null, null), true);
                } else {
                    this.zzu.zzb(str);
                }
            } else {
                String valueOf3 = String.valueOf(str);
                zzciz.zzj(valueOf3.length() != 0 ? "AdWebView unable to handle URL: ".concat(valueOf3) : new String("AdWebView unable to handle URL: "));
            }
        } else {
            zzi(parse);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzA(int i, int i2) {
        zzcak zzcakVar = this.zzv;
        if (zzcakVar != null) {
            zzcakVar.zzd(i, i2);
        }
    }

    public final void zzB(boolean z) {
        this.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzC(boolean z) {
        synchronized (this.zzf) {
            this.zzr = z;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzD() {
        synchronized (this.zzf) {
            this.zzn = false;
            this.zzp = true;
            zzcjm.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcoq
                @Override // java.lang.Runnable
                public final void run() {
                    zzcow.this.zzm();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzE(boolean z) {
        synchronized (this.zzf) {
            this.zzq = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzF(zzcqb zzcqbVar) {
        this.zzj = zzcqbVar;
    }

    public final void zzG(String str, zzbrt<? super zzcop> zzbrtVar) {
        synchronized (this.zzf) {
            List<zzbrt<? super zzcop>> list = this.zze.get(str);
            if (list != null) {
                list.remove(zzbrtVar);
            }
        }
    }

    public final void zzH(String str, Predicate<zzbrt<? super zzcop>> predicate) {
        synchronized (this.zzf) {
            List<zzbrt<? super zzcop>> list = this.zze.get(str);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (zzbrt<? super zzcop> zzbrtVar : list) {
                    if (predicate.apply(zzbrtVar)) {
                        arrayList.add(zzbrtVar);
                    }
                }
                list.removeAll(arrayList);
            }
        }
    }

    public final boolean zzI() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzr;
        }
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final boolean zzJ() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzp;
        }
        return z;
    }

    public final boolean zzK() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzq;
        }
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzL(@Nullable zzbes zzbesVar, @Nullable zzbqt zzbqtVar, @Nullable zzo zzoVar, @Nullable zzbqv zzbqvVar, @Nullable zzw zzwVar, boolean z, @Nullable zzbrw zzbrwVar, @Nullable zzb zzbVar, @Nullable zzcar zzcarVar, @Nullable zzcgf zzcgfVar, @Nullable final zzehh zzehhVar, @Nullable final zzfjs zzfjsVar, @Nullable zzdyz zzdyzVar, @Nullable zzfio zzfioVar, @Nullable zzbru zzbruVar, @Nullable final zzdmd zzdmdVar) {
        zzb zzbVar2 = zzbVar == null ? new zzb(this.zzc.getContext(), zzcgfVar, null) : zzbVar;
        this.zzv = new zzcak(this.zzc, zzcarVar);
        this.zza = zzcgfVar;
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzaF)).booleanValue()) {
            zzx("/adMetadata", new zzbqs(zzbqtVar));
        }
        if (zzbqvVar != null) {
            zzx("/appEvent", new zzbqu(zzbqvVar));
        }
        zzx("/backButton", zzbrs.zzj);
        zzx("/refresh", zzbrs.zzk);
        zzx("/canOpenApp", zzbrs.zzb);
        zzx("/canOpenURLs", zzbrs.zza);
        zzx("/canOpenIntents", zzbrs.zzc);
        zzx("/close", zzbrs.zzd);
        zzx("/customClose", zzbrs.zze);
        zzx("/instrument", zzbrs.zzn);
        zzx("/delayPageLoaded", zzbrs.zzp);
        zzx("/delayPageClosed", zzbrs.zzq);
        zzx("/getLocationInfo", zzbrs.zzr);
        zzx("/log", zzbrs.zzg);
        zzx("/mraid", new zzbsa(zzbVar2, this.zzv, zzcarVar));
        zzcap zzcapVar = this.zzt;
        if (zzcapVar != null) {
            zzx("/mraidLoaded", zzcapVar);
        }
        zzx("/open", new zzbse(zzbVar2, this.zzv, zzehhVar, zzdyzVar, zzfioVar));
        zzx("/precache", new zzcng());
        zzx("/touch", zzbrs.zzi);
        zzx("/video", zzbrs.zzl);
        zzx("/videoMeta", zzbrs.zzm);
        if (zzehhVar == null || zzfjsVar == null) {
            zzx("/click", zzbrs.zza(zzdmdVar));
            zzx("/httpTrack", zzbrs.zzf);
        } else {
            zzx("/click", new zzbrt() { // from class: com.google.android.gms.internal.ads.zzfel
                @Override // com.google.android.gms.internal.ads.zzbrt
                public final void zza(Object obj, Map map) {
                    zzdmd zzdmdVar2 = zzdmd.this;
                    zzfjs zzfjsVar2 = zzfjsVar;
                    zzehh zzehhVar2 = zzehhVar;
                    zzcop zzcopVar = (zzcop) obj;
                    zzbrs.zzd(map, zzdmdVar2);
                    String str = (String) map.get(WebvttCueParser.TAG_UNDERLINE);
                    if (str == null) {
                        zzciz.zzj("URL missing from click GMSG.");
                    } else {
                        zzfwq.zzr(zzbrs.zzb(zzcopVar, str), new zzfen(zzcopVar, zzfjsVar2, zzehhVar2), zzcjm.zza);
                    }
                }
            });
            zzx("/httpTrack", new zzbrt() { // from class: com.google.android.gms.internal.ads.zzfem
                @Override // com.google.android.gms.internal.ads.zzbrt
                public final void zza(Object obj, Map map) {
                    zzfjs zzfjsVar2 = zzfjs.this;
                    zzehh zzehhVar2 = zzehhVar;
                    zzcog zzcogVar = (zzcog) obj;
                    String str = (String) map.get(WebvttCueParser.TAG_UNDERLINE);
                    if (str == null) {
                        zzciz.zzj("URL missing from httpTrack GMSG.");
                    } else if (!zzcogVar.zzF().zzag) {
                        zzfjsVar2.zzb(str);
                    } else {
                        zzehhVar2.zzd(new zzehj(zzt.zzA().currentTimeMillis(), ((zzcpm) zzcogVar).zzR().zzb, str, 2));
                    }
                }
            });
        }
        if (zzt.zzn().zzu(this.zzc.getContext())) {
            zzx("/logScionEvent", new zzbrz(this.zzc.getContext()));
        }
        if (zzbrwVar != null) {
            zzx("/setInterstitialProperties", new zzbrv(zzbrwVar, null));
        }
        if (zzbruVar != null) {
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgA)).booleanValue()) {
                zzx("/inspectorNetworkExtras", zzbruVar);
            }
        }
        this.zzg = zzbesVar;
        this.zzh = zzoVar;
        this.zzk = zzbqtVar;
        this.zzl = zzbqvVar;
        this.zzs = zzwVar;
        this.zzu = zzbVar2;
        this.zzm = zzdmdVar;
        this.zzn = z;
        this.zzw = zzfjsVar;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener zza() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final ViewTreeObserver.OnScrollChangedListener zzb() {
        synchronized (this.zzf) {
        }
        return null;
    }

    @Nullable
    public final WebResourceResponse zzc(String str, Map<String, String> map) {
        zzbah zzb2;
        try {
            if (!zzbmy.zza.zze().booleanValue() || this.zzw == null || !"oda".equals(Uri.parse(str).getScheme())) {
                String zzc = zzchj.zzc(str, this.zzc.getContext(), this.zzA);
                if (!zzc.equals(str)) {
                    return zzN(zzc, map);
                }
                zzbak zza = zzbak.zza(Uri.parse(str));
                if (zza != null && (zzb2 = zzt.zzc().zzb(zza)) != null && zzb2.zze()) {
                    return new WebResourceResponse("", "", zzb2.zzc());
                }
                if (!zzciy.zzl() || !zzbmu.zzb.zze().booleanValue()) {
                    return null;
                }
                return zzN(str, map);
            }
            this.zzw.zzb(str);
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        } catch (Exception | NoClassDefFoundError e) {
            zzt.zzo().zzs(e, "AdWebViewClient.interceptRequest");
            return zzM();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final zzb zzd() {
        return this.zzu;
    }

    public final void zzg() {
        if (this.zzi != null && ((this.zzx && this.zzz <= 0) || this.zzy || this.zzo)) {
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue() && this.zzc.zzo() != null) {
                zzblq.zza(this.zzc.zzo().zza(), this.zzc.zzn(), "awfllc");
            }
            zzcqa zzcqaVar = this.zzi;
            boolean z = false;
            if (!this.zzy && !this.zzo) {
                z = true;
            }
            zzcqaVar.zza(z);
            this.zzi = null;
        }
        this.zzc.zzae();
    }

    public final void zzh(boolean z) {
        this.zzA = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzi(Uri uri) {
        String str;
        String path = uri.getPath();
        List<zzbrt<? super zzcop>> list = this.zze.get(path);
        if (path == null || list == null) {
            String valueOf = String.valueOf(uri);
            String.valueOf(valueOf).length();
            zze.zza("No GMSG handler found for GMSG: ".concat(String.valueOf(valueOf)));
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzfh)).booleanValue() && zzt.zzo().zzf() != null) {
                final String substring = (path == null || path.length() < 2) ? "null" : path.substring(1);
                zzcjm.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcos
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = substring;
                        int i = zzcow.zzb;
                        zzt.zzo().zzf().zze(str2);
                    }
                });
                return;
            }
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzea)).booleanValue() && this.zzB.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) zzbgq.zzc().zzb(zzblj.zzec)).intValue()) {
                if (path.length() != 0) {
                    str = "Parsing gmsg query params on BG thread: ".concat(path);
                } else {
                    str = new String("Parsing gmsg query params on BG thread: ");
                }
                zze.zza(str);
                zzfwq.zzr(zzt.zzp().zzb(uri), new zzcou(this, list, path, uri), zzcjm.zze);
                return;
            }
        }
        zzt.zzp();
        zzO(com.google.android.gms.ads.internal.util.zzt.zzS(uri), list, path);
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzj() {
        zzbay zzbayVar = this.zzd;
        if (zzbayVar != null) {
            zzbayVar.zzc(IMediaPlayer.MEDIA_INFO_OPEN_INPUT);
        }
        this.zzy = true;
        zzg();
        this.zzc.destroy();
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzk() {
        synchronized (this.zzf) {
        }
        this.zzz++;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzl() {
        this.zzz--;
        zzg();
    }

    public final /* synthetic */ void zzm() {
        this.zzc.zzac();
        zzl zzN = this.zzc.zzN();
        if (zzN != null) {
            zzN.zzx();
        }
    }

    public final /* synthetic */ void zzn(View view, zzcgf zzcgfVar, int i) {
        zzQ(view, zzcgfVar, i - 1);
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzo(int i, int i2, boolean z) {
        zzcap zzcapVar = this.zzt;
        if (zzcapVar != null) {
            zzcapVar.zzb(i, i2);
        }
        zzcak zzcakVar = this.zzv;
        if (zzcakVar != null) {
            zzcakVar.zzc(i, i2, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzp() {
        zzcgf zzcgfVar = this.zza;
        if (zzcgfVar != null) {
            android.webkit.WebView zzI = this.zzc.zzI();
            if (ViewCompat.isAttachedToWindow(zzI)) {
                zzQ(zzI, zzcgfVar, 10);
                return;
            }
            zzP();
            zzcot zzcotVar = new zzcot(this, zzcgfVar);
            this.zzC = zzcotVar;
            ((View) this.zzc).addOnAttachStateChangeListener(zzcotVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmd
    public final void zzq() {
        zzdmd zzdmdVar = this.zzm;
        if (zzdmdVar != null) {
            zzdmdVar.zzq();
        }
    }

    public final void zzr(zzc zzcVar, boolean z) {
        boolean zzaC = this.zzc.zzaC();
        boolean zzR = zzR(zzaC, this.zzc);
        boolean z2 = true;
        if (!zzR && z) {
            z2 = false;
        }
        zzu(new AdOverlayInfoParcel(zzcVar, zzR ? null : this.zzg, zzaC ? null : this.zzh, this.zzs, this.zzc.zzp(), this.zzc, z2 ? null : this.zzm));
    }

    public final void zzs(zzbv zzbvVar, zzehh zzehhVar, zzdyz zzdyzVar, zzfio zzfioVar, String str, String str2, int i) {
        zzcop zzcopVar = this.zzc;
        zzu(new AdOverlayInfoParcel(zzcopVar, zzcopVar.zzp(), zzbvVar, zzehhVar, zzdyzVar, zzfioVar, str, str2, i));
    }

    public final void zzt(boolean z, int i, boolean z2) {
        boolean zzR = zzR(this.zzc.zzaC(), this.zzc);
        boolean z3 = true;
        if (!zzR && z2) {
            z3 = false;
        }
        zzbes zzbesVar = zzR ? null : this.zzg;
        zzo zzoVar = this.zzh;
        zzw zzwVar = this.zzs;
        zzcop zzcopVar = this.zzc;
        zzu(new AdOverlayInfoParcel(zzbesVar, zzoVar, zzwVar, zzcopVar, z, i, zzcopVar.zzp(), z3 ? null : this.zzm));
    }

    public final void zzu(AdOverlayInfoParcel adOverlayInfoParcel) {
        zzc zzcVar;
        zzcak zzcakVar = this.zzv;
        boolean zze = zzcakVar != null ? zzcakVar.zze() : false;
        zzt.zzj();
        zzm.zza(this.zzc.getContext(), adOverlayInfoParcel, !zze);
        zzcgf zzcgfVar = this.zza;
        if (zzcgfVar != null) {
            String str = adOverlayInfoParcel.zzl;
            if (str == null && (zzcVar = adOverlayInfoParcel.zza) != null) {
                str = zzcVar.zzb;
            }
            zzcgfVar.zzh(str);
        }
    }

    public final void zzv(boolean z, int i, String str, boolean z2) {
        boolean zzaC = this.zzc.zzaC();
        boolean zzR = zzR(zzaC, this.zzc);
        boolean z3 = true;
        if (!zzR && z2) {
            z3 = false;
        }
        zzbes zzbesVar = zzR ? null : this.zzg;
        zzcov zzcovVar = zzaC ? null : new zzcov(this.zzc, this.zzh);
        zzbqt zzbqtVar = this.zzk;
        zzbqv zzbqvVar = this.zzl;
        zzw zzwVar = this.zzs;
        zzcop zzcopVar = this.zzc;
        zzu(new AdOverlayInfoParcel(zzbesVar, zzcovVar, zzbqtVar, zzbqvVar, zzwVar, zzcopVar, z, i, str, zzcopVar.zzp(), z3 ? null : this.zzm));
    }

    public final void zzw(boolean z, int i, String str, String str2, boolean z2) {
        boolean zzaC = this.zzc.zzaC();
        boolean zzR = zzR(zzaC, this.zzc);
        boolean z3 = true;
        if (!zzR && z2) {
            z3 = false;
        }
        zzbes zzbesVar = zzR ? null : this.zzg;
        zzcov zzcovVar = zzaC ? null : new zzcov(this.zzc, this.zzh);
        zzbqt zzbqtVar = this.zzk;
        zzbqv zzbqvVar = this.zzl;
        zzw zzwVar = this.zzs;
        zzcop zzcopVar = this.zzc;
        zzu(new AdOverlayInfoParcel(zzbesVar, zzcovVar, zzbqtVar, zzbqvVar, zzwVar, zzcopVar, z, i, str, str2, zzcopVar.zzp(), z3 ? null : this.zzm));
    }

    public final void zzx(String str, zzbrt<? super zzcop> zzbrtVar) {
        synchronized (this.zzf) {
            List<zzbrt<? super zzcop>> list = this.zze.get(str);
            if (list == null) {
                list = new CopyOnWriteArrayList<>();
                this.zze.put(str, list);
            }
            list.add(zzbrtVar);
        }
    }

    public final void zzy() {
        zzcgf zzcgfVar = this.zza;
        if (zzcgfVar != null) {
            zzcgfVar.zze();
            this.zza = null;
        }
        zzP();
        synchronized (this.zzf) {
            this.zze.clear();
            this.zzg = null;
            this.zzh = null;
            this.zzi = null;
            this.zzj = null;
            this.zzk = null;
            this.zzl = null;
            this.zzn = false;
            this.zzp = false;
            this.zzq = false;
            this.zzs = null;
            this.zzu = null;
            this.zzt = null;
            zzcak zzcakVar = this.zzv;
            if (zzcakVar != null) {
                zzcakVar.zza(true);
                this.zzv = null;
            }
            this.zzw = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcqc
    public final void zzz(zzcqa zzcqaVar) {
        this.zzi = zzcqaVar;
    }
}
