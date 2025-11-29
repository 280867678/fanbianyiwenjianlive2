package com.kwad.components.offline.tk.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.components.offline.api.core.soloader.SoLoadListener;
import com.kwad.components.offline.api.tk.ITkOfflineCompo;
import com.kwad.components.offline.api.tk.TkLoggerReporter;
import com.kwad.components.offline.api.tk.model.report.TKDownloadMsg;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.w;
import com.kwai.sodler.lib.a.f;
import com.kwai.sodler.lib.b.c;
import com.kwai.sodler.lib.c.b;
import com.kwai.sodler.lib.ext.PluginError;
import com.kwai.sodler.lib.ext.b;
import com.kwai.sodler.lib.i;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class a {
    private static long i;

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicBoolean f3024a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private static final String f3025b = w.a("lib%s.so", "tk_runtime_v0_0_8");
    private static final String c = w.a("lib%s.so", "tk_runtime_lite_v0_0_8");
    private static final String d = w.a("lib%s.so", "kwai-v8");
    private static final String e = w.a("lib%s.so", "kwai-v8-lite");
    private static final String f = w.a("lib%s.so", "kwad-fb");
    private static final String g = w.a("lib%s.so", "kwad-yoga");
    private static final String h = w.a("lib%s.so", "c++_shared");
    private static Boolean j = null;

    public static void a(Context context, final SoLoadListener soLoadListener) {
        String j2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        AtomicBoolean atomicBoolean = f3024a;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        HashMap<String, String> hashMap = new HashMap<>();
        boolean a2 = a();
        if (AbiUtil.b(context)) {
            j2 = d.k();
            if (TextUtils.isEmpty(j2)) {
                j2 = a2 ? "https://static.yximgs.com/udata/pkg/KS-Android-KSAdSDk/tachikoma/3.3.24.2/ks_so-tachikomaLiteArm64v8aRelease-3.3.24.2.apk" : "https://static.yximgs.com/udata/pkg/KS-Android-KSAdSDk/tachikoma/3.3.24.2/ks_so-tachikomaArm64v8aRelease-3.3.24.2.apk";
            }
            str = a2 ? "sotk-v8a-lite" : "sotk-v8a";
            str2 = a2 ? "db892c7b72a9636667bfc8ea7e9df0bc" : "40f3b3b81340519f51bfc19cb9ea2284";
            if (a2) {
                hashMap.put(c, "2711ba35c7345099edcc3f4526e0b59d");
                str7 = e;
                str8 = "005c29f4f5c26b21923dce9b72a0fc8d";
            } else {
                hashMap.put(f3025b, "09a2c11101651aa5e866979ad43f3df0");
                str7 = d;
                str8 = "cbed106d3241121e1ccb6a8bc152d53e";
            }
            hashMap.put(str7, str8);
            hashMap.put(f, "31f065607e6da6b741330d1df0b35460");
            hashMap.put(g, "76308532f64b68fd5a930c42cceec22b");
            str5 = h;
            str6 = "6ca7958ee0b0192a7c52c16faffaa8ba";
        } else {
            j2 = d.j();
            if (TextUtils.isEmpty(j2)) {
                j2 = a2 ? "https://static.yximgs.com/udata/pkg/KS-Android-KSAdSDk/tachikoma/3.3.24.2/ks_so-tachikomaLiteArmeabiv7aRelease-3.3.24.2.apk" : "https://static.yximgs.com/udata/pkg/KS-Android-KSAdSDk/tachikoma/3.3.24.2/ks_so-tachikomaArmeabiv7aRelease-3.3.24.2.apk";
            }
            str = a2 ? "sotk-v7a-lite" : "sotk-v7a";
            str2 = a2 ? "55ecca97822a39bc4b276d645ad35c09" : "9f22c0987957bb7abb016726b088ad78";
            if (a2) {
                hashMap.put(c, "d278819f65940c10a8b7313bf606bfff");
                str3 = e;
                str4 = "9798330679c11734503264cdfb118e76";
            } else {
                hashMap.put(f3025b, "b48f51dc240ddd4ffb5d8c75a5c5c820");
                str3 = d;
                str4 = "8674972563d49769d5d9a64744ac5749";
            }
            hashMap.put(str3, str4);
            hashMap.put(f, "eff11bebb8a3c872fa30b0484b460d12");
            hashMap.put(g, "2c6f402c6a565d2e6912b0013fa59380");
            str5 = h;
            str6 = "7cb16c2840085bbdf4be628e6604bac1";
        }
        hashMap.put(str5, str6);
        b bVar = new b();
        bVar.c = com.kwad.sdk.core.network.idc.a.a().a(j2);
        bVar.e = true;
        bVar.f3978a = str;
        bVar.f3979b = a2 ? "3.3.24.2-lite" : "3.3.24.2";
        bVar.g = false;
        bVar.f = str2;
        bVar.i = hashMap;
        final com.kwai.sodler.lib.a.a a3 = i.a().b().d().a(ITkOfflineCompo.PACKAGE_NAME);
        com.kwad.sdk.core.d.b.a("TkSoLoadHelper", "tkOfflineCompoPlugin: " + a3);
        if (a3 instanceof com.kwai.sodler.lib.kwai.a) {
            bVar.l = ((com.kwai.sodler.lib.kwai.a) a3).a();
        }
        com.kwai.sodler.kwai.a.a(context, bVar, new b.c() { // from class: com.kwad.components.offline.tk.a.a.1
            private void a() {
                soLoadListener.onLoaded();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwai.sodler.lib.ext.b.C0338b, com.kwai.sodler.lib.ext.b
            public void a(c cVar) {
                super.a((AnonymousClass1) cVar);
            }

            private void a(PluginError pluginError) {
                soLoadListener.onFailed(pluginError.getCode(), pluginError);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwai.sodler.lib.ext.b.C0338b, com.kwai.sodler.lib.ext.b
            /* renamed from: b */
            public void c(c cVar) {
                super.c((AnonymousClass1) cVar);
                long unused = a.i = SystemClock.elapsedRealtime();
                TkLoggerReporter.get().reportTKSODownload(ILoggerReporter.Category.APM_LOG, new TKDownloadMsg().setDownloadState(0).setRetryCount(cVar.k()).toJson());
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwai.sodler.lib.ext.b.C0338b, com.kwai.sodler.lib.ext.b
            /* renamed from: c */
            public void b(c cVar) {
                String str9;
                super.b((AnonymousClass1) cVar);
                if (cVar.c() == 1) {
                    TkLoggerReporter.get().reportTKSODownload(ILoggerReporter.Category.APM_LOG, new TKDownloadMsg().setRetryCount(cVar.k()).setDownloadTime(SystemClock.elapsedRealtime() - a.i).setDownloadState(1).toJson());
                    return;
                }
                if (cVar.g() != null) {
                    Throwable g2 = cVar.g();
                    if (g2 instanceof PluginError) {
                        str9 = String.valueOf(((PluginError) g2).getCode());
                        TkLoggerReporter.get().reportTKSODownload(ILoggerReporter.Category.ERROR_LOG, new TKDownloadMsg().setRetryCount(cVar.k()).setErrorReason(str9).setDownloadState(2).toJson());
                    }
                }
                str9 = "other";
                TkLoggerReporter.get().reportTKSODownload(ILoggerReporter.Category.ERROR_LOG, new TKDownloadMsg().setRetryCount(cVar.k()).setErrorReason(str9).setDownloadState(2).toJson());
            }

            @Override // com.kwai.sodler.lib.ext.b.C0338b, com.kwai.sodler.lib.ext.b
            public final /* bridge */ /* synthetic */ void a(f fVar, com.kwai.sodler.lib.a.a aVar) {
                a();
            }

            @Override // com.kwai.sodler.lib.ext.b.C0338b, com.kwai.sodler.lib.ext.b
            public final /* bridge */ /* synthetic */ void a(f fVar, PluginError pluginError) {
                a(pluginError);
            }
        });
    }

    public static boolean a() {
        if (j == null) {
            j = Boolean.valueOf(d.l());
        }
        return j.booleanValue();
    }
}
