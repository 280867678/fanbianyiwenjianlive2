package com.kwad.sdk.api.loader;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.loader.SecurityChecker;
import com.kwad.sdk.api.loader.a;
import com.kwad.sdk.api.loader.f;
import com.kwad.sdk.api.loader.i;
import com.umeng.analytics.pro.am;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes6.dex */
final class l {

    /* loaded from: classes6.dex */
    static abstract class a<T> implements c<T> {

        /* renamed from: a  reason: collision with root package name */
        c f3084a;

        a(c cVar) {
            this.f3084a = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b implements f<a.C0302a> {

        /* renamed from: a  reason: collision with root package name */
        IKsAdSDK f3085a;

        /* renamed from: b  reason: collision with root package name */
        private String f3086b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(String str, IKsAdSDK iKsAdSDK) {
            this.f3086b = str;
            this.f3085a = iKsAdSDK;
        }

        @Override // com.kwad.sdk.api.loader.l.f
        public final void a(final c<a.C0302a> cVar) {
            try {
                final com.kwad.sdk.api.loader.f fVar = new com.kwad.sdk.api.loader.f(this.f3086b, this.f3085a);
                final f.a aVar = new f.a() { // from class: com.kwad.sdk.api.loader.l.b.1
                    @Override // com.kwad.sdk.api.loader.f.a
                    public final void a(a.b bVar) {
                        if (bVar.f3061a == 1 && bVar.c != null) {
                            cVar.a(bVar.c);
                        } else {
                            new RuntimeException("UpdateData is illegal");
                        }
                        try {
                            if (b.this.f3085a == null || b.this.f3085a.getContext() == null) {
                                return;
                            }
                            com.kwad.sdk.api.loader.d a2 = com.kwad.sdk.api.loader.d.a(b.this.f3085a.getContext());
                            if (a2.f3064a) {
                                Log.d("test.chen", "AutoRevertHandler cancel:");
                            }
                            a2.e.set(true);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                };
                j.a(new Runnable() { // from class: com.kwad.sdk.api.loader.f.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.this.a(aVar);
                    }
                });
            } catch (Exception unused) {
            }
        }
    }

    /* loaded from: classes6.dex */
    public interface c<T> {
        void a(T t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class d implements f<a.C0302a> {

        /* renamed from: a  reason: collision with root package name */
        f<a.C0302a> f3089a;

        /* renamed from: b  reason: collision with root package name */
        Context f3090b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public d(f<a.C0302a> fVar, Context context) {
            this.f3089a = fVar;
            this.f3090b = context;
        }

        @Override // com.kwad.sdk.api.loader.l.f
        public final void a(final c<a.C0302a> cVar) {
            this.f3089a.a(new a<a.C0302a>(cVar) { // from class: com.kwad.sdk.api.loader.l.d.1
                @Override // com.kwad.sdk.api.loader.l.c
                public final /* synthetic */ void a(Object obj) {
                    final a.C0302a c0302a = (a.C0302a) obj;
                    Context context = d.this.f3090b;
                    String str = c0302a.e;
                    File a2 = com.kwad.sdk.api.loader.h.a(context);
                    final File file = new File(a2, "dynamic-" + System.currentTimeMillis() + "-" + str + ".apk");
                    final IKsAdSDK ksAdSDKImpl = Loader.get().getKsAdSDKImpl();
                    if (ksAdSDKImpl != null) {
                        ksAdSDKImpl.reportBatchEvent(60, null);
                    }
                    final long currentTimeMillis = System.currentTimeMillis();
                    i.a(c0302a.f3060b, file.getPath(), new i.a() { // from class: com.kwad.sdk.api.loader.l.d.1.1
                        @Override // com.kwad.sdk.api.loader.i.a
                        public final void a() {
                            try {
                                com.kwad.sdk.api.loader.h.a(file);
                            } catch (Exception unused) {
                            }
                            if (ksAdSDKImpl != null) {
                                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                                HashMap hashMap = new HashMap();
                                hashMap.put(ReportAction.KEY_DOWNLOAD_DURATION, Long.valueOf(currentTimeMillis2));
                                ksAdSDKImpl.reportBatchEvent(62, hashMap);
                            }
                            new RuntimeException("Download failed.");
                        }

                        @Override // com.kwad.sdk.api.loader.i.a
                        public final void a(File file2) {
                            c0302a.f = file2;
                            cVar.a(c0302a);
                            if (ksAdSDKImpl != null) {
                                HashMap hashMap = new HashMap();
                                hashMap.put(ReportAction.KEY_DOWNLOAD_DURATION, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                                ksAdSDKImpl.reportBatchEvent(61, hashMap);
                            }
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class e implements f<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        f<a.C0302a> f3094a;

        /* renamed from: b  reason: collision with root package name */
        Context f3095b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public e(f<a.C0302a> fVar, Context context) {
            this.f3094a = fVar;
            this.f3095b = context;
        }

        static String a(Context context) {
            String processName = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : "";
            if (!TextUtils.isEmpty(processName)) {
                return processName;
            }
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(null, new Object[0]);
                if (invoke instanceof String) {
                    processName = (String) invoke;
                }
            } catch (Throwable unused) {
            }
            if (!TextUtils.isEmpty(processName)) {
                return processName;
            }
            int myPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService(TTDownloadField.TT_ACTIVITY)).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return processName;
        }

        @Override // com.kwad.sdk.api.loader.l.f
        public final void a(final c<Boolean> cVar) {
            this.f3094a.a(new c<a.C0302a>() { // from class: com.kwad.sdk.api.loader.l.e.1
                @Override // com.kwad.sdk.api.loader.l.c
                public final /* synthetic */ void a(a.C0302a c0302a) {
                    a.C0302a c0302a2 = c0302a;
                    try {
                        Context context = e.this.f3095b;
                        if (!context.getApplicationContext().getPackageName().equals(e.a(context))) {
                            new RuntimeException("not main process");
                            return;
                        }
                        IKsAdSDK ksAdSDKImpl = Loader.get().getKsAdSDKImpl();
                        if (ksAdSDKImpl != null) {
                            ksAdSDKImpl.reportBatchEvent(63, null);
                        }
                        if (!com.kwad.sdk.api.loader.b.a(e.this.f3095b, c0302a2.f.getPath(), c0302a2.e)) {
                            throw new RuntimeException("Apk pre install failed");
                        }
                        com.kwad.sdk.api.loader.g.a(e.this.f3095b, com.kwad.sdk.api.loader.g.f3071a, c0302a2.e);
                        cVar.a(Boolean.TRUE);
                        com.kwad.sdk.api.loader.h.a(c0302a2.f);
                        if (ksAdSDKImpl == null) {
                            return;
                        }
                        ksAdSDKImpl.reportBatchEvent(64, null);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    /* loaded from: classes6.dex */
    public interface f<T> {
        void a(c<T> cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class g implements f<a.C0302a> {

        /* renamed from: a  reason: collision with root package name */
        f<a.C0302a> f3098a;

        /* renamed from: b  reason: collision with root package name */
        Context f3099b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public g(f<a.C0302a> fVar, Context context) {
            this.f3098a = fVar;
            this.f3099b = context;
        }

        @Override // com.kwad.sdk.api.loader.l.f
        public final void a(final c<a.C0302a> cVar) {
            this.f3098a.a(new a<a.C0302a>(cVar) { // from class: com.kwad.sdk.api.loader.l.g.1
                @Override // com.kwad.sdk.api.loader.l.c
                public final /* synthetic */ void a(Object obj) {
                    final a.C0302a c0302a = (a.C0302a) obj;
                    if (c0302a == null || c0302a.f == null) {
                        return;
                    }
                    final File file = c0302a.f;
                    final SecurityChecker.a aVar = new SecurityChecker.a() { // from class: com.kwad.sdk.api.loader.l.g.1.1
                        @Override // com.kwad.sdk.api.loader.SecurityChecker.a
                        public final void a(boolean z, SecurityChecker.State state) {
                            if (z) {
                                cVar.a(c0302a);
                                return;
                            }
                            com.kwad.sdk.api.loader.h.a(c0302a.f);
                            new RuntimeException("Security check failed. state = ".concat(String.valueOf(state)));
                        }
                    };
                    j.a(new Runnable() { // from class: com.kwad.sdk.api.loader.SecurityChecker.1
                        /* JADX WARN: Removed duplicated region for block: B:21:0x005b A[Catch: Exception -> 0x0068, TRY_LEAVE, TryCatch #0 {Exception -> 0x0068, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0012, B:9:0x0018, B:11:0x0024, B:15:0x0033, B:21:0x005b, B:29:0x0045), top: B:2:0x0004 }] */
                        /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
                        /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            a aVar2;
                            SecurityChecker.f3054a = State.INIT;
                            try {
                                boolean z = true;
                                if (c0302a != null) {
                                    File file2 = file;
                                    SecurityChecker.f3054a = State.DATA_VALID;
                                    if (file2 != null && file2.exists() && file2.getName().endsWith(".apk") && file2.length() > 0) {
                                        File file3 = file;
                                        String str = c0302a.c;
                                        SecurityChecker.f3054a = State.MD5;
                                        if (TextUtils.isEmpty(str) ? false : str.toLowerCase().equals(q.a(file3).toLowerCase())) {
                                            if (z) {
                                                SecurityChecker.f3054a = State.SUCCESS;
                                            }
                                            aVar2 = aVar;
                                            if (aVar2 != null) {
                                                return;
                                            }
                                            aVar2.a(z, SecurityChecker.f3054a);
                                            return;
                                        }
                                    }
                                }
                                z = false;
                                if (z) {
                                }
                                aVar2 = aVar;
                                if (aVar2 != null) {
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class h implements f<a.C0302a> {

        /* renamed from: a  reason: collision with root package name */
        f<a.C0302a> f3103a;

        /* renamed from: b  reason: collision with root package name */
        Context f3104b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public h(f<a.C0302a> fVar, Context context) {
            this.f3103a = fVar;
            this.f3104b = context;
        }

        @Override // com.kwad.sdk.api.loader.l.f
        public final void a(final c<a.C0302a> cVar) {
            this.f3103a.a(new c<a.C0302a>() { // from class: com.kwad.sdk.api.loader.l.h.1
                @Override // com.kwad.sdk.api.loader.l.c
                public final /* synthetic */ void a(a.C0302a c0302a) {
                    a.C0302a c0302a2 = c0302a;
                    if (c0302a2 != null) {
                        r.a(h.this.f3104b, am.aU, c0302a2.d);
                        r.a(h.this.f3104b, "lastUpdateTime", System.currentTimeMillis());
                        boolean z = false;
                        if (c0302a2.f3059a == -1) {
                            Loader.get();
                            String a2 = Loader.a(h.this.f3104b);
                            com.kwad.sdk.api.loader.g.a(h.this.f3104b, com.kwad.sdk.api.loader.g.f3072b, "");
                            new RuntimeException("DynamicType == -1, curVersion: ".concat(String.valueOf(a2)));
                            return;
                        }
                        String str = c0302a2.e;
                        Loader.get();
                        if (com.kwad.sdk.api.loader.g.a(str, Loader.a(h.this.f3104b))) {
                            if (c0302a2.f3059a == 1) {
                                z = true;
                            }
                            if (z) {
                                cVar.a(c0302a2);
                                Log.w("maple", "new Verson: " + c0302a2.e);
                                return;
                            }
                        }
                        StringBuilder sb = new StringBuilder("No new sdkVersion. remote sdkVersion:");
                        sb.append(c0302a2.e);
                        sb.append(" currentDynamicVersion:");
                        Loader.get();
                        sb.append(Loader.a(h.this.f3104b));
                        sb.append(" dynamicType:");
                        sb.append(c0302a2.f3059a);
                        new RuntimeException(sb.toString());
                    }
                }
            });
        }
    }
}
