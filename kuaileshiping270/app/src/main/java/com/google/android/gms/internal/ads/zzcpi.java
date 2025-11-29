package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.overlay.zzl;
import com.google.android.gms.ads.internal.util.zzbv;
import com.google.android.gms.ads.internal.util.zzcm;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zza;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.Predicate;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;
import org.json.JSONObject;

@VisibleForTesting
@ParametersAreNonnullByDefault
@SuppressLint({"ViewConstructor"})
/* loaded from: classes6.dex */
public final class zzcpi extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, zzcop {
    public static final /* synthetic */ int zza = 0;
    @GuardedBy("this")
    public boolean zzA;
    @GuardedBy("this")
    public boolean zzB;
    @GuardedBy("this")
    public zzbnv zzC;
    @GuardedBy("this")
    public zzbnt zzD;
    @GuardedBy("this")
    public zzazn zzE;
    @GuardedBy("this")
    public int zzF;
    @GuardedBy("this")
    public int zzG;
    public zzblv zzH;
    public final zzblv zzI;
    public zzblv zzJ;
    public final zzblw zzK;
    public int zzL;
    public int zzM;
    public int zzN;
    @GuardedBy("this")
    public zzl zzO;
    @GuardedBy("this")
    public boolean zzP;
    public final zzcm zzQ;
    public Map<String, zzcnf> zzV;
    public final zzbay zzX;
    public final zzcqd zzb;
    public final zzalt zzc;
    public final zzbmi zzd;
    public final zzcjf zze;
    public com.google.android.gms.ads.internal.zzl zzf;
    public final zza zzg;
    public final DisplayMetrics zzh;
    public final float zzi;
    public zzfdn zzj;
    public zzfdq zzk;
    public zzcow zzn;
    @GuardedBy("this")
    public zzl zzo;
    @GuardedBy("this")
    public IObjectWrapper zzp;
    @GuardedBy("this")
    public zzcqe zzq;
    @GuardedBy("this")
    public final String zzr;
    @GuardedBy("this")
    public boolean zzs;
    @GuardedBy("this")
    public boolean zzt;
    @GuardedBy("this")
    public boolean zzu;
    @GuardedBy("this")
    public boolean zzv;
    @GuardedBy("this")
    public Boolean zzw;
    @GuardedBy("this")
    public zzcpl zzz;
    public boolean zzl = false;
    public boolean zzm = false;
    @GuardedBy("this")
    public boolean zzx = true;
    @GuardedBy("this")
    public final String zzy = "";
    public int zzR = -1;
    public int zzS = -1;
    public int zzT = -1;
    public int zzU = -1;
    public final WindowManager zzW = (WindowManager) getContext().getSystemService("window");

    @VisibleForTesting
    public zzcpi(zzcqd zzcqdVar, zzcqe zzcqeVar, String str, boolean z, boolean z2, zzalt zzaltVar, zzbmi zzbmiVar, zzcjf zzcjfVar, zzbly zzblyVar, com.google.android.gms.ads.internal.zzl zzlVar, zza zzaVar, zzbay zzbayVar, zzfdn zzfdnVar, zzfdq zzfdqVar) {
        super(zzcqdVar);
        zzfdq zzfdqVar2;
        this.zzb = zzcqdVar;
        this.zzq = zzcqeVar;
        this.zzr = str;
        this.zzu = z;
        this.zzc = zzaltVar;
        this.zzd = zzbmiVar;
        this.zze = zzcjfVar;
        this.zzf = zzlVar;
        this.zzg = zzaVar;
        zzt.zzp();
        DisplayMetrics zzy = com.google.android.gms.ads.internal.util.zzt.zzy(this.zzW);
        this.zzh = zzy;
        this.zzi = zzy.density;
        this.zzX = zzbayVar;
        this.zzj = zzfdnVar;
        this.zzk = zzfdqVar;
        this.zzQ = new zzcm(this.zzb.zza(), this, this, null);
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e) {
            zzciz.zzh("Unable to enable Javascript.", e);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(2);
        }
        settings.setUserAgentString(zzt.zzp().zzd(zzcqdVar, zzcjfVar.zza));
        zzt.zzq().zzf(getContext(), settings);
        setDownloadListener(this);
        zzaU();
        if (PlatformVersion.isAtLeastJellyBeanMR1()) {
            addJavascriptInterface(new zzcpp(this, new zzcpn(this), null), "googleAdsJsInterface");
        }
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        zzbc();
        zzblw zzblwVar = new zzblw(new zzbly(true, "make_wv", this.zzr));
        this.zzK = zzblwVar;
        zzblwVar.zza().zzc(null);
        if (!(!((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue() || (zzfdqVar2 = this.zzk) == null || zzfdqVar2.zzb == null)) {
            this.zzK.zza().zzd("gqi", this.zzk.zzb);
        }
        this.zzK.zza();
        zzblv zzf = zzbly.zzf();
        this.zzI = zzf;
        this.zzK.zzb("native:view_create", zzf);
        this.zzJ = null;
        this.zzH = null;
        zzt.zzq().zze(zzcqdVar);
        zzt.zzo().zzp();
    }

    private final synchronized void zzaU() {
        zzfdn zzfdnVar = this.zzj;
        if (zzfdnVar != null && zzfdnVar.zzak) {
            zzciz.zze("Disabling hardware acceleration on an overlay.");
            zzaW();
            return;
        }
        if (!this.zzu && !this.zzq.zzi()) {
            if (Build.VERSION.SDK_INT < 18) {
                zzciz.zze("Disabling hardware acceleration on an AdView.");
                zzaW();
                return;
            }
            zzciz.zze("Enabling hardware acceleration on an AdView.");
            zzaY();
            return;
        }
        zzciz.zze("Enabling hardware acceleration on an overlay.");
        zzaY();
    }

    private final synchronized void zzaV() {
        if (!this.zzP) {
            this.zzP = true;
            zzt.zzo().zzo();
        }
    }

    private final synchronized void zzaW() {
        if (!this.zzv) {
            setLayerType(1, null);
        }
        this.zzv = true;
    }

    private final void zzaX(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("isVisible", true != z ? "0" : "1");
        zzd("onAdVisibilityChanged", hashMap);
    }

    private final synchronized void zzaY() {
        if (this.zzv) {
            setLayerType(0, null);
        }
        this.zzv = false;
    }

    private final synchronized void zzaZ(String str) {
        try {
            super.loadUrl("about:blank");
        } catch (Throwable th) {
            zzt.zzo().zzs(th, "AdWebViewImpl.loadUrlUnsafe");
            zzciz.zzk("Could not call loadUrl in destroy(). ", th);
        }
    }

    private final void zzba() {
        zzblq.zza(this.zzK.zza(), this.zzI, "aeh2");
    }

    private final synchronized void zzbb() {
        Map<String, zzcnf> map = this.zzV;
        if (map != null) {
            for (zzcnf zzcnfVar : map.values()) {
                zzcnfVar.release();
            }
        }
        this.zzV = null;
    }

    private final void zzbc() {
        zzblw zzblwVar = this.zzK;
        if (zzblwVar != null) {
            zzbly zza2 = zzblwVar.zza();
            zzblo zzf = zzt.zzo().zzf();
            if (zzf != null) {
                zzf.zzf(zza2);
            }
        }
    }

    private final synchronized void zzbd() {
        Boolean zzk = zzt.zzo().zzk();
        this.zzw = zzk;
        if (zzk == null) {
            try {
                evaluateJavascript("(function(){})()", null);
                zzaS(Boolean.TRUE);
            } catch (IllegalStateException unused) {
                zzaS(Boolean.FALSE);
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcop
    public final synchronized void destroy() {
        zzbc();
        this.zzQ.zza();
        zzl zzlVar = this.zzo;
        if (zzlVar != null) {
            zzlVar.zzb();
            this.zzo.zzl();
            this.zzo = null;
        }
        this.zzp = null;
        this.zzn.zzy();
        this.zzE = null;
        this.zzf = null;
        setOnClickListener(null);
        setOnTouchListener(null);
        if (!this.zzt) {
            zzt.zzy().zzd(this);
            zzbb();
            this.zzt = true;
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzhn)).booleanValue()) {
                zze.zza("Initiating WebView self destruct sequence in 3...");
                zze.zza("Loading blank page in WebView, 2...");
                zzaZ("about:blank");
                return;
            }
            zze.zza("Destroying the WebView immediately...");
            zzW();
        }
    }

    @Override // android.webkit.WebView
    @TargetApi(19)
    public final synchronized void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (zzaB()) {
            zzciz.zzl("#004 The webview is destroyed. Ignoring action.", null);
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                return;
            }
            return;
        }
        super.evaluateJavascript(str, valueCallback);
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (!this.zzt) {
                    this.zzn.zzy();
                    zzt.zzy().zzd(this);
                    zzbb();
                    zzaV();
                }
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcop
    public final synchronized void loadData(String str, String str2, String str3) {
        if (!zzaB()) {
            super.loadData(str, str2, str3);
        } else {
            zzciz.zzj("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcop
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!zzaB()) {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            zzciz.zzj("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcop
    public final synchronized void loadUrl(String str) {
        if (!zzaB()) {
            super.loadUrl(str);
        } else {
            zzciz.zzj("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbes
    public final void onAdClicked() {
        zzcow zzcowVar = this.zzn;
        if (zzcowVar != null) {
            zzcowVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!zzaB()) {
            this.zzQ.zzc();
        }
        boolean z = this.zzA;
        zzcow zzcowVar = this.zzn;
        if (zzcowVar != null && zzcowVar.zzK()) {
            if (!this.zzB) {
                this.zzn.zza();
                this.zzn.zzb();
                this.zzB = true;
            }
            zzaT();
            z = true;
        }
        zzaX(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        zzcow zzcowVar;
        synchronized (this) {
            if (!zzaB()) {
                this.zzQ.zzd();
            }
            super.onDetachedFromWindow();
            if (this.zzB && (zzcowVar = this.zzn) != null && zzcowVar.zzK() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                this.zzn.zza();
                this.zzn.zzb();
                this.zzB = false;
            }
        }
        zzaX(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            zzt.zzp();
            com.google.android.gms.ads.internal.util.zzt.zzQ(getContext(), intent);
        } catch (ActivityNotFoundException unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(str4).length());
            sb.append("Couldn't find an Activity to view url/mimetype: ");
            sb.append(str);
            sb.append(" / ");
            sb.append(str4);
            zzciz.zze(sb.toString());
        }
    }

    @Override // android.webkit.WebView, android.view.View
    @TargetApi(21)
    public final void onDraw(Canvas canvas) {
        if (!zzaB()) {
            if (Build.VERSION.SDK_INT != 21 || !canvas.isHardwareAccelerated() || isAttachedToWindow()) {
                super.onDraw(canvas);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > 0.0f && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < 0.0f && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > 0.0f && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < 0.0f && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean zzaT = zzaT();
        zzl zzN = zzN();
        if (zzN != null && zzaT) {
            zzN.zzm();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01c9 A[Catch: all -> 0x01ef, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x000d, B:10:0x0013, B:12:0x0017, B:15:0x0021, B:17:0x0029, B:20:0x002e, B:22:0x0036, B:24:0x0048, B:27:0x004d, B:29:0x0054, B:33:0x005e, B:36:0x0063, B:39:0x0076, B:43:0x0082, B:45:0x0088, B:48:0x0095, B:50:0x009d, B:52:0x00af, B:55:0x00b6, B:57:0x00d2, B:58:0x00d7, B:59:0x00db, B:62:0x00e0, B:65:0x00e5, B:67:0x00ed, B:70:0x00fa, B:79:0x0120, B:81:0x0127, B:86:0x012f, B:88:0x0141, B:90:0x014f, B:99:0x0164, B:101:0x01b1, B:102:0x01b5, B:104:0x01bc, B:109:0x01c9, B:111:0x01cf, B:112:0x01d2, B:114:0x01d6, B:115:0x01df, B:118:0x01ea), top: B:123:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0141 A[Catch: all -> 0x01ef, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x000d, B:10:0x0013, B:12:0x0017, B:15:0x0021, B:17:0x0029, B:20:0x002e, B:22:0x0036, B:24:0x0048, B:27:0x004d, B:29:0x0054, B:33:0x005e, B:36:0x0063, B:39:0x0076, B:43:0x0082, B:45:0x0088, B:48:0x0095, B:50:0x009d, B:52:0x00af, B:55:0x00b6, B:57:0x00d2, B:58:0x00d7, B:59:0x00db, B:62:0x00e0, B:65:0x00e5, B:67:0x00ed, B:70:0x00fa, B:79:0x0120, B:81:0x0127, B:86:0x012f, B:88:0x0141, B:90:0x014f, B:99:0x0164, B:101:0x01b1, B:102:0x01b5, B:104:0x01bc, B:109:0x01c9, B:111:0x01cf, B:112:0x01d2, B:114:0x01d6, B:115:0x01df, B:118:0x01ea), top: B:123:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0164 A[Catch: all -> 0x01ef, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x000d, B:10:0x0013, B:12:0x0017, B:15:0x0021, B:17:0x0029, B:20:0x002e, B:22:0x0036, B:24:0x0048, B:27:0x004d, B:29:0x0054, B:33:0x005e, B:36:0x0063, B:39:0x0076, B:43:0x0082, B:45:0x0088, B:48:0x0095, B:50:0x009d, B:52:0x00af, B:55:0x00b6, B:57:0x00d2, B:58:0x00d7, B:59:0x00db, B:62:0x00e0, B:65:0x00e5, B:67:0x00ed, B:70:0x00fa, B:79:0x0120, B:81:0x0127, B:86:0x012f, B:88:0x0141, B:90:0x014f, B:99:0x0164, B:101:0x01b1, B:102:0x01b5, B:104:0x01bc, B:109:0x01c9, B:111:0x01cf, B:112:0x01d2, B:114:0x01d6, B:115:0x01df, B:118:0x01ea), top: B:123:0x0001 }] */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    @android.annotation.SuppressLint({"DrawAllocation"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void onMeasure(int r9, int r10) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcpi.onMeasure(int, int):void");
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcop
    public final void onPause() {
        if (!zzaB()) {
            try {
                super.onPause();
            } catch (Exception e) {
                zzciz.zzh("Could not pause webview.", e);
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcop
    public final void onResume() {
        if (!zzaB()) {
            try {
                super.onResume();
            } catch (Exception e) {
                zzciz.zzh("Could not resume webview.", e);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.zzn.zzK() || this.zzn.zzI()) {
            zzalt zzaltVar = this.zzc;
            if (zzaltVar != null) {
                zzaltVar.zzd(motionEvent);
            }
            zzbmi zzbmiVar = this.zzd;
            if (zzbmiVar != null) {
                zzbmiVar.zzb(motionEvent);
            }
        } else {
            synchronized (this) {
                zzbnv zzbnvVar = this.zzC;
                if (zzbnvVar != null) {
                    zzbnvVar.zzd(motionEvent);
                }
            }
        }
        if (zzaB()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcop
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof zzcow) {
            this.zzn = (zzcow) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (!zzaB()) {
            try {
                super.stopLoading();
            } catch (Exception e) {
                zzciz.zzh("Could not stop loading webview.", e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final void zzA(int i) {
        this.zzM = i;
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final void zzB(boolean z) {
        this.zzn.zzB(false);
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final synchronized void zzC(int i) {
        this.zzL = i;
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final void zzD(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzclh
    public final synchronized void zzE(zzcpl zzcplVar) {
        if (this.zzz != null) {
            zzciz.zzg("Attempt to create multiple AdWebViewVideoControllers.");
        } else {
            this.zzz = zzcplVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzcog
    public final zzfdn zzF() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final Context zzG() {
        return this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzcpz
    public final View zzH() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final WebView zzI() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final WebViewClient zzJ() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzcpx
    public final zzalt zzK() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized zzazn zzL() {
        return this.zzE;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized zzbnv zzM() {
        return this.zzC;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized zzl zzN() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized zzl zzO() {
        return this.zzO;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final /* synthetic */ zzcqc zzP() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzcpw
    public final synchronized zzcqe zzQ() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzcpm
    public final zzfdq zzR() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized IObjectWrapper zzS() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final zzfxa<String> zzT() {
        zzbmi zzbmiVar = this.zzd;
        return zzbmiVar == null ? zzfwq.zzi(null) : zzbmiVar.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized String zzU() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzV(zzfdn zzfdnVar, zzfdq zzfdqVar) {
        this.zzj = zzfdnVar;
        this.zzk = zzfdqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzW() {
        zze.zza("Destroying WebView!");
        zzaV();
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcph(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzX() {
        zzba();
        HashMap hashMap = new HashMap(1);
        hashMap.put(VersionTable.COLUMN_VERSION, this.zze.zza);
        zzd("onhide", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzY(int i) {
        if (i == 0) {
            zzblq.zza(this.zzK.zza(), this.zzI, "aebb2");
        }
        zzba();
        this.zzK.zza();
        this.zzK.zza().zzd("close_type", String.valueOf(i));
        HashMap hashMap = new HashMap(2);
        hashMap.put("closetype", String.valueOf(i));
        hashMap.put(VersionTable.COLUMN_VERSION, this.zze.zza);
        zzd("onhide", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzZ() {
        if (this.zzH == null) {
            zzblq.zza(this.zzK.zza(), this.zzI, "aes2");
            this.zzK.zza();
            zzblv zzf = zzbly.zzf();
            this.zzH = zzf;
            this.zzK.zzb("native:view_show", zzf);
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put(VersionTable.COLUMN_VERSION, this.zze.zza);
        zzd("onshow", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zzbux
    public final void zza(String str) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final boolean zzaA(final boolean z, final int i) {
        destroy();
        this.zzX.zzb(new zzbax() { // from class: com.google.android.gms.internal.ads.zzcpf
            @Override // com.google.android.gms.internal.ads.zzbax
            public final void zza(zzbcl zzbclVar) {
                boolean z2 = z;
                int i2 = i;
                int i3 = zzcpi.zza;
                zzbeq zza2 = zzber.zza();
                if (zza2.zzc() != z2) {
                    zza2.zza(z2);
                }
                zza2.zzb(i2);
                zzbclVar.zzj(zza2.zzah());
            }
        });
        this.zzX.zzc(10003);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized boolean zzaB() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized boolean zzaC() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final boolean zzaD() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized boolean zzaE() {
        return this.zzx;
    }

    @Override // com.google.android.gms.internal.ads.zzcpu
    public final void zzaF(zzc zzcVar, boolean z) {
        this.zzn.zzr(zzcVar, z);
    }

    @Override // com.google.android.gms.internal.ads.zzcpu
    public final void zzaG(zzbv zzbvVar, zzehh zzehhVar, zzdyz zzdyzVar, zzfio zzfioVar, String str, String str2, int i) {
        this.zzn.zzs(zzbvVar, zzehhVar, zzdyzVar, zzfioVar, str, str2, i);
    }

    @Override // com.google.android.gms.internal.ads.zzcpu
    public final void zzaH(boolean z, int i, boolean z2) {
        this.zzn.zzt(z, i, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzcpu
    public final void zzaI(boolean z, int i, String str, boolean z2) {
        this.zzn.zzv(z, i, str, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzcpu
    public final void zzaJ(boolean z, int i, String str, String str2, boolean z2) {
        this.zzn.zzw(z, i, str, str2, z2);
    }

    public final zzcow zzaL() {
        return this.zzn;
    }

    @VisibleForTesting
    public final synchronized Boolean zzaM() {
        return this.zzw;
    }

    @TargetApi(19)
    public final synchronized void zzaP(String str, ValueCallback<String> valueCallback) {
        if (!zzaB()) {
            evaluateJavascript(str, null);
        } else {
            zzciz.zzj("#004 The webview is destroyed. Ignoring action.");
        }
    }

    public final void zzaQ(String str) {
        if (PlatformVersion.isAtLeastKitKat()) {
            if (zzaM() == null) {
                zzbd();
            }
            if (zzaM().booleanValue()) {
                zzaP(str, null);
            } else {
                zzaR(str.length() != 0 ? "javascript:".concat(str) : new String("javascript:"));
            }
        } else {
            zzaR(str.length() != 0 ? "javascript:".concat(str) : new String("javascript:"));
        }
    }

    public final synchronized void zzaR(String str) {
        if (!zzaB()) {
            loadUrl(str);
        } else {
            zzciz.zzj("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @VisibleForTesting
    public final void zzaS(Boolean bool) {
        synchronized (this) {
            this.zzw = bool;
        }
        zzt.zzo().zzt(bool);
    }

    public final boolean zzaT() {
        int i;
        int i2;
        boolean z = false;
        if (!this.zzn.zzJ() && !this.zzn.zzK()) {
            return false;
        }
        zzbgo.zzb();
        DisplayMetrics displayMetrics = this.zzh;
        int zzq = zzcis.zzq(displayMetrics, displayMetrics.widthPixels);
        zzbgo.zzb();
        DisplayMetrics displayMetrics2 = this.zzh;
        int zzq2 = zzcis.zzq(displayMetrics2, displayMetrics2.heightPixels);
        Activity zza2 = this.zzb.zza();
        if (zza2 == null || zza2.getWindow() == null) {
            i2 = zzq;
            i = zzq2;
        } else {
            zzt.zzp();
            int[] zzU = com.google.android.gms.ads.internal.util.zzt.zzU(zza2);
            zzbgo.zzb();
            i2 = zzcis.zzq(this.zzh, zzU[0]);
            zzbgo.zzb();
            i = zzcis.zzq(this.zzh, zzU[1]);
        }
        int i3 = this.zzS;
        if (i3 == zzq && this.zzR == zzq2 && this.zzT == i2 && this.zzU == i) {
            return false;
        }
        if (!(i3 == zzq && this.zzR == zzq2)) {
            z = true;
        }
        this.zzS = zzq;
        this.zzR = zzq2;
        this.zzT = i2;
        this.zzU = i;
        new zzcaq(this, "").zzi(zzq, zzq2, i2, i, this.zzh.density, this.zzW.getDefaultDisplay().getRotation());
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzaa() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzab(boolean z) {
        this.zzn.zzh(z);
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzac() {
        this.zzQ.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzad(String str, String str2, String str3) {
        String str4;
        if (!zzaB()) {
            String[] strArr = new String[1];
            String str5 = (String) zzbgq.zzc().zzb(zzblj.zzK);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(VersionTable.COLUMN_VERSION, str5);
                jSONObject.put("sdk", "Google Mobile Ads");
                jSONObject.put("sdkVersion", "12.4.51-000");
                str4 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
            } catch (JSONException e) {
                zzciz.zzk("Unable to build MRAID_ENV", e);
                str4 = null;
            }
            strArr[0] = str4;
            super.loadDataWithBaseURL(str, zzcpv.zza(str2, strArr), "text/html", "UTF-8", null);
            return;
        }
        zzciz.zzj("#004 The webview is destroyed. Ignoring action.");
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzae() {
        if (this.zzJ == null) {
            this.zzK.zza();
            zzblv zzf = zzbly.zzf();
            this.zzJ = zzf;
            this.zzK.zzb("native:view_load", zzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzaf(String str, zzbrt<? super zzcop> zzbrtVar) {
        zzcow zzcowVar = this.zzn;
        if (zzcowVar != null) {
            zzcowVar.zzx(str, zzbrtVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzag() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzah(zzl zzlVar) {
        this.zzo = zzlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzai(zzcqe zzcqeVar) {
        this.zzq = zzcqeVar;
        requestLayout();
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzaj(zzazn zzaznVar) {
        this.zzE = zzaznVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzak(boolean z) {
        this.zzx = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzal() {
        setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzam(Context context) {
        this.zzb.setBaseContext(context);
        this.zzQ.zze(this.zzb.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzan(boolean z) {
        zzl zzlVar = this.zzo;
        if (zzlVar != null) {
            zzlVar.zzw(this.zzn.zzJ(), z);
        } else {
            this.zzs = z;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzao(zzbnt zzbntVar) {
        this.zzD = zzbntVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzap(boolean z) {
        boolean z2 = this.zzu;
        this.zzu = z;
        zzaU();
        if (z != z2) {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzL)).booleanValue() || !this.zzq.zzi()) {
                new zzcaq(this, "").zzk(true != z ? "default" : "expanded");
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzaq(zzbnv zzbnvVar) {
        this.zzC = zzbnvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzar(IObjectWrapper iObjectWrapper) {
        this.zzp = iObjectWrapper;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzas(int i) {
        zzl zzlVar = this.zzo;
        if (zzlVar != null) {
            zzlVar.zzy(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzat(zzl zzlVar) {
        this.zzO = zzlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzau(boolean z) {
        zzl zzlVar;
        int i = this.zzF;
        int i2 = 1;
        if (true != z) {
            i2 = -1;
        }
        int i3 = i + i2;
        this.zzF = i3;
        if (i3 <= 0 && (zzlVar = this.zzo) != null) {
            zzlVar.zzC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized void zzav(boolean z) {
        if (z) {
            setBackgroundColor(0);
        }
        zzl zzlVar = this.zzo;
        if (zzlVar != null) {
            zzlVar.zzz(z);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzaw(String str, zzbrt<? super zzcop> zzbrtVar) {
        zzcow zzcowVar = this.zzn;
        if (zzcowVar != null) {
            zzcowVar.zzG(str, zzbrtVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final void zzax(String str, Predicate<zzbrt<? super zzcop>> predicate) {
        zzcow zzcowVar = this.zzn;
        if (zzcowVar != null) {
            zzcowVar.zzH(str, predicate);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized boolean zzay() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzcop
    public final synchronized boolean zzaz() {
        return this.zzF > 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbux
    public final void zzb(String str, String str2) {
        StringBuilder sb = new StringBuilder(str.length() + 3 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("(");
        sb.append(str2);
        sb.append(");");
        zzaQ(sb.toString());
    }

    @Override // com.google.android.gms.ads.internal.zzl
    public final synchronized void zzbv() {
        com.google.android.gms.ads.internal.zzl zzlVar = this.zzf;
        if (zzlVar != null) {
            zzlVar.zzbv();
        }
    }

    @Override // com.google.android.gms.ads.internal.zzl
    public final synchronized void zzbw() {
        com.google.android.gms.ads.internal.zzl zzlVar = this.zzf;
        if (zzlVar != null) {
            zzlVar.zzbw();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final zzckw zzbx() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzaya
    public final void zzc(zzaxz zzaxzVar) {
        synchronized (this) {
            this.zzA = zzaxzVar.zzj;
        }
        zzaX(zzaxzVar.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzbuk
    public final void zzd(String str, Map<String, ?> map) {
        try {
            zze(str, zzt.zzp().zzf(map));
        } catch (JSONException unused) {
            zzciz.zzj("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuk
    public final void zze(String str, JSONObject jSONObject) {
        String str2;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String jSONObject2 = jSONObject.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("(window.AFMA_ReceiveMessage || function() {})('");
        sb.append(str);
        sb.append("',");
        sb.append(jSONObject2);
        sb.append(");");
        String sb2 = sb.toString();
        if (sb2.length() != 0) {
            str2 = "Dispatching AFMA event: ".concat(sb2);
        } else {
            str2 = new String("Dispatching AFMA event: ");
        }
        zzciz.zze(str2);
        zzaQ(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final int zzf() {
        return this.zzN;
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final int zzg() {
        return this.zzM;
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final synchronized int zzh() {
        return this.zzL;
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final int zzi() {
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final int zzj() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzcpq, com.google.android.gms.internal.ads.zzclh
    public final Activity zzk() {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbux
    public final void zzl(String str, JSONObject jSONObject) {
        zzb(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzclh
    public final zza zzm() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final zzblv zzn() {
        return this.zzI;
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzclh
    public final zzblw zzo() {
        return this.zzK;
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzcpy, com.google.android.gms.internal.ads.zzclh
    public final zzcjf zzp() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzdmd
    public final void zzq() {
        zzcow zzcowVar = this.zzn;
        if (zzcowVar != null) {
            zzcowVar.zzq();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final synchronized zzcnf zzr(String str) {
        Map<String, zzcnf> map = this.zzV;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzclh
    public final synchronized zzcpl zzs() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final synchronized String zzt() {
        zzfdq zzfdqVar = this.zzk;
        if (zzfdqVar == null) {
            return null;
        }
        return zzfdqVar.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final synchronized String zzu() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzcop, com.google.android.gms.internal.ads.zzclh
    public final synchronized void zzv(String str, zzcnf zzcnfVar) {
        if (this.zzV == null) {
            this.zzV = new HashMap();
        }
        this.zzV.put(str, zzcnfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final void zzw() {
        zzl zzN = zzN();
        if (zzN != null) {
            zzN.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final void zzx(boolean z, long j) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("success", true != z ? "0" : "1");
        hashMap.put(ScriptTagPayloadReader.KEY_DURATION, Long.toString(j));
        zzd("onCacheAccessComplete", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final synchronized void zzy() {
        zzbnt zzbntVar = this.zzD;
        if (zzbntVar != null) {
            final zzdty zzdtyVar = (zzdty) zzbntVar;
            com.google.android.gms.ads.internal.util.zzt.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdtw
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        zzdty.this.zzd();
                    } catch (RemoteException e) {
                        zzciz.zzl("#007 Could not call remote method.", e);
                    }
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzclh
    public final void zzz(int i) {
        this.zzN = i;
    }
}
