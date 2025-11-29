package com.kwad.components.core.b;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.alibaba.android.arouter.utils.Consts;
import com.ksad.download.DownloadTask;
import com.kuaishou.aegon.Aegon;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.core.config.c;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.config.item.i;
import com.kwad.sdk.core.config.item.n;
import com.kwad.sdk.core.d.b;
import com.kwad.sdk.core.report.s;
import com.kwad.sdk.crash.b;
import com.kwad.sdk.crash.e;
import com.kwad.sdk.crash.g;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.utils.ao;
import com.kwad.sdk.utils.j;
import com.kwai.CpuMemoryProfiler;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f2517a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.components.core.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0276a {
        public static String a(Context context) {
            File file = new File(b(context), "kwad_ex");
            if (!file.exists()) {
                file.mkdir();
            }
            return file.getAbsolutePath();
        }

        private static File b(Context context) {
            File file = null;
            if (Build.VERSION.SDK_INT >= 29) {
                return new File(context.getExternalFilesDir(null).getAbsolutePath());
            }
            if (Build.VERSION.SDK_INT >= 24) {
                file = context.getDataDir();
            }
            if (file == null) {
                file = new File(Environment.getDataDirectory().getPath() + "/data/" + context.getPackageName());
                if (!file.exists()) {
                    return new File("/data/data/" + context.getPackageName());
                }
            }
            return file;
        }
    }

    private static String a(String str) {
        try {
            int indexOf = str.indexOf(46, str.indexOf(46) + 1);
            if (indexOf <= 0) {
                return null;
            }
            return str.substring(0, indexOf);
        } catch (Throwable th) {
            b.b(th);
            return null;
        }
    }

    public static void a(Context context, SdkConfig sdkConfig) {
        if (context == null || sdkConfig == null) {
            return;
        }
        try {
            if (f2517a) {
                return;
            }
            b.a("KsAdExceptionCollectorHelper", "init");
            com.kwad.sdk.crash.a.a(b(context, sdkConfig));
            f2517a = true;
        } catch (Throwable th) {
            b.b(th);
        }
    }

    public static void a(Throwable th) {
        if (f2517a) {
            com.kwad.sdk.crash.a.a(th);
        } else if (com.kwad.components.core.a.c.booleanValue()) {
            throw new RuntimeException("reportSdkCaughtException before init");
        }
    }

    private static String[] a() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(a(KsAdSDKImpl.class.getName()));
            arrayList.add(a(DownloadTask.class.getName()));
        } catch (Throwable th) {
            b.b(th);
        }
        try {
            arrayList.add(a(CpuMemoryProfiler.class.getName()));
            arrayList.add(a(Aegon.class.getName()));
        } catch (Throwable th2) {
            b.b(th2);
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private static com.kwad.sdk.crash.b b(Context context, final SdkConfig sdkConfig) {
        final Context applicationContext = context.getApplicationContext();
        return new b.a().a(applicationContext).a(((i) d.a(applicationContext, c.am)).d()).b(((i) d.a(applicationContext, c.an)).d()).c(KsAdSDKImpl.get().getIsExternal()).b(((n) d.a(applicationContext, c.ao)).b()).a(((n) d.a(applicationContext, c.ap)).b()).h(ExceptionMessage.getSdkCrashVersionName(KsAdSDKImpl.get().getSDKVersion(), 1)).a(KsAdSDKImpl.get().getSDKVersionCode()).i(ExceptionMessage.getSdkCrashVersionName(KsAdSDKImpl.get().getApiVersion(), 1)).b(KsAdSDKImpl.get().getApiVersionCode()).c(1).g("com.kwad.sdk").j(sdkConfig.appId).k(sdkConfig.appName).l(applicationContext.getPackageName()).m(j.a(applicationContext)).d(ao.e()).c("Android").e(sdkConfig.appId).f(C0276a.a(applicationContext)).a(new g() { // from class: com.kwad.components.core.b.a.2
            @Override // com.kwad.sdk.crash.g
            public final com.kwad.sdk.crash.model.message.a a() {
                com.kwad.sdk.crash.model.message.a aVar = new com.kwad.sdk.crash.model.message.a();
                aVar.a(s.b());
                aVar.a("mKsadAppId", SdkConfig.this.appId);
                aVar.a("mKsadAppName", SdkConfig.this.appName);
                aVar.a("mKsadAppPackageName", applicationContext.getPackageName());
                aVar.a("mKsadAppVersion", j.a(applicationContext));
                aVar.a("mKsadSdkName", "com.kwad.sdk");
                aVar.a("mKsadSdkVersion", ExceptionMessage.getSdkCrashVersionName(KsAdSDKImpl.get().getSDKVersion(), 1));
                aVar.a("mKsadSdKVersionCode", KsAdSDKImpl.get().getSDKVersionCode());
                aVar.a("mKsadSdkApiVersion", ExceptionMessage.getSdkCrashVersionName(KsAdSDKImpl.get().getApiVersion(), 1));
                aVar.a("mKsadSdKApiVersionCode", KsAdSDKImpl.get().getApiVersionCode());
                aVar.a("mKsadSdkType", 1);
                return aVar;
            }
        }).a(new e() { // from class: com.kwad.components.core.b.a.1
            @Override // com.kwad.sdk.crash.e
            public final void a(int i, ExceptionMessage exceptionMessage) {
                if (i == 1 || i == 3 || i == 4) {
                    com.kwad.sdk.core.d.b.a("KsAdExceptionCollectorHelper", "onOccurred crashType=" + i);
                }
            }
        }).a(a()).b(b()).a();
    }

    private static String[] b() {
        String[] strArr = new String[1];
        try {
            String name = com.kwad.sdk.crash.c.class.getName();
            strArr[0] = name.substring(0, name.lastIndexOf(Consts.DOT));
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.b(th);
        }
        return strArr;
    }
}
