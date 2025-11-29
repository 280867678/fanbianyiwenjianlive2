package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserModel;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Iterator;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

@ParametersAreNonnullByDefault
@TargetApi(14)
/* loaded from: classes6.dex */
public final class zzayz extends Thread {
    public final zzayq zzd;
    public boolean zza = false;
    public boolean zzb = false;
    public final Object zzc = new Object();
    public final int zzf = zzbmq.zzd.zze().intValue();
    public final int zzg = zzbmq.zza.zze().intValue();
    public final int zzh = zzbmq.zze.zze().intValue();
    public final int zzi = zzbmq.zzc.zze().intValue();
    public final int zzj = ((Integer) zzbgq.zzc().zzb(zzblj.zzN)).intValue();
    public final int zzk = ((Integer) zzbgq.zzc().zzb(zzblj.zzO)).intValue();
    public final int zzl = ((Integer) zzbgq.zzc().zzb(zzblj.zzP)).intValue();
    public final int zze = zzbmq.zzf.zze().intValue();
    public final String zzm = (String) zzbgq.zzc().zzb(zzblj.zzR);
    public final boolean zzn = ((Boolean) zzbgq.zzc().zzb(zzblj.zzS)).booleanValue();
    public final boolean zzo = ((Boolean) zzbgq.zzc().zzb(zzblj.zzT)).booleanValue();
    public final boolean zzp = ((Boolean) zzbgq.zzc().zzb(zzblj.zzU)).booleanValue();

    public zzayz() {
        zzayq zzayqVar = new zzayq();
        this.zzd = zzayqVar;
        setName("ContentFetchTask");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        while (true) {
            try {
                Context zzb = zzt.zzb().zzb();
                if (zzb != null) {
                    ActivityManager activityManager = (ActivityManager) zzb.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
                    KeyguardManager keyguardManager = (KeyguardManager) zzb.getSystemService("keyguard");
                    if (activityManager != null && keyguardManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ActivityManager.RunningAppProcessInfo next = it.next();
                            if (Process.myPid() == next.pid) {
                                if (next.importance == 100 && !keyguardManager.inKeyguardRestrictedInputMode() && (powerManager = (PowerManager) zzb.getSystemService("power")) != null && powerManager.isScreenOn()) {
                                    try {
                                        Activity zza = zzt.zzb().zza();
                                        if (zza == null) {
                                            zzciz.zze("ContentFetchThread: no activity. Sleeping.");
                                            zzf();
                                        } else {
                                            View view = null;
                                            try {
                                                if (!(zza.getWindow() == null || zza.getWindow().getDecorView() == null)) {
                                                    view = zza.getWindow().getDecorView().findViewById(16908290);
                                                }
                                            } catch (Exception e) {
                                                zzt.zzo().zzs(e, "ContentFetchTask.extractContent");
                                                zzciz.zze("Failed getting root view of activity. Content not extracted.");
                                            }
                                            if (view != null) {
                                                view.post(new zzayv(this, view));
                                            }
                                        }
                                    } catch (InterruptedException e2) {
                                        zzciz.zzh("Error in ContentFetchTask", e2);
                                    } catch (Exception e3) {
                                        zzciz.zzh("Error in ContentFetchTask", e3);
                                        zzt.zzo().zzs(e3, "ContentFetchTask.run");
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                zzt.zzo().zzs(th, "ContentFetchTask.isInForeground");
            }
            zzciz.zze("ContentFetchTask: sleeping");
            zzf();
            Thread.sleep(this.zze * 1000);
            synchronized (this.zzc) {
                while (this.zzb) {
                    try {
                        zzciz.zze("ContentFetchTask: waiting");
                        this.zzc.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    public final zzayp zza() {
        return this.zzd.zza(this.zzp);
    }

    @VisibleForTesting
    public final zzayy zzb(@Nullable View view, zzayp zzaypVar) {
        if (view == null) {
            return new zzayy(this, 0, 0);
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new zzayy(this, 0, 0);
            }
            zzaypVar.zzk(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new zzayy(this, 1, 0);
        } else if ((view instanceof WebView) && !(view instanceof zzcop)) {
            WebView webView = (WebView) view;
            if (!PlatformVersion.isAtLeastKitKat()) {
                return new zzayy(this, 0, 0);
            }
            zzaypVar.zzh();
            webView.post(new zzayx(this, zzaypVar, webView, globalVisibleRect));
            return new zzayy(this, 0, 1);
        } else if (!(view instanceof ViewGroup)) {
            return new zzayy(this, 0, 0);
        } else {
            ViewGroup viewGroup = (ViewGroup) view;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                zzayy zzb = zzb(viewGroup.getChildAt(i3), zzaypVar);
                i += zzb.zza;
                i2 += zzb.zzb;
            }
            return new zzayy(this, i, i2);
        }
    }

    @VisibleForTesting
    public final void zzc(View view) {
        try {
            zzayp zzaypVar = new zzayp(this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzo);
            Context zzb = zzt.zzb().zzb();
            if (zzb != null && !TextUtils.isEmpty(this.zzm)) {
                String str = (String) view.getTag(zzb.getResources().getIdentifier((String) zzbgq.zzc().zzb(zzblj.zzQ), "id", zzb.getPackageName()));
                if (str != null && str.equals(this.zzm)) {
                    return;
                }
            }
            zzayy zzb2 = zzb(view, zzaypVar);
            zzaypVar.zzm();
            if (zzb2.zza == 0 && zzb2.zzb == 0) {
                return;
            }
            if (zzb2.zzb == 0 && zzaypVar.zzc() == 0) {
                return;
            }
            if (zzb2.zzb == 0 && this.zzd.zzd(zzaypVar)) {
                return;
            }
            this.zzd.zzb(zzaypVar);
        } catch (Exception e) {
            zzciz.zzh("Exception in fetchContentOnUIThread", e);
            zzt.zzo().zzs(e, "ContentFetchTask.fetchContent");
        }
    }

    @VisibleForTesting
    public final void zzd(zzayp zzaypVar, WebView webView, String str, boolean z) {
        zzaypVar.zzg();
        try {
            if (!TextUtils.isEmpty(str)) {
                String optString = new JSONObject(str).optString("text");
                if (this.zzn || TextUtils.isEmpty(webView.getTitle())) {
                    zzaypVar.zzl(optString, z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    String title = webView.getTitle();
                    StringBuilder sb = new StringBuilder(String.valueOf(title).length() + 1 + String.valueOf(optString).length());
                    sb.append(title);
                    sb.append("\n");
                    sb.append(optString);
                    zzaypVar.zzl(sb.toString(), z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            if (zzaypVar.zzo()) {
                this.zzd.zzc(zzaypVar);
            }
        } catch (JSONException unused) {
            zzciz.zze("Json string may be malformed.");
        } catch (Throwable th) {
            zzciz.zzf("Failed to get webview content.", th);
            zzt.zzo().zzs(th, "ContentFetchTask.processWebViewContent");
        }
    }

    public final void zze() {
        synchronized (this.zzc) {
            if (this.zza) {
                zzciz.zze("Content hash thread already started, quiting...");
                return;
            }
            this.zza = true;
            start();
        }
    }

    public final void zzf() {
        synchronized (this.zzc) {
            this.zzb = true;
            StringBuilder sb = new StringBuilder(42);
            sb.append("ContentFetchThread: paused, mPause = ");
            sb.append(true);
            zzciz.zze(sb.toString());
        }
    }

    public final void zzg() {
        synchronized (this.zzc) {
            this.zzb = false;
            this.zzc.notifyAll();
            zzciz.zze("ContentFetchThread: wakeup");
        }
    }

    public final boolean zzh() {
        return this.zzb;
    }
}
